package com.canadafacts;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerMood;
    Button btnGenerate, btnReset, btnCopy, btnShare;
    TextView textResult;

    String[] moods = {"Happy", "Sad", "Chill", "Broken", "Confused", "Other"};
    String[][] songs = {
            // Happy
            {
                    "Happy - Pharrell Williams",
                    "Best Day of My Life - American Authors",
                    "Can't Stop the Feeling! - Justin Timberlake",
                    "Uptown Funk - Mark Ronson ft. Bruno Mars",
                    "On Top of the World - Imagine Dragons",
                    "Good Life - OneRepublic",
                    "Shut Up and Dance - WALK THE MOON",
                    "High Hopes - Panic! At The Disco",
                    "Firework - Katy Perry",
                    "Walking on Sunshine - Katrina & The Waves",
                    "Count on Me - Bruno Mars",
                    "Sugar - Maroon 5",
                    "Wake Me Up - Avicii",
                    "Roar - Katy Perry",
                    "Feel It Still - Portugal. The Man"
            },
            // Sad
            {
                    "Someone Like You - Adele",
                    "Let Her Go - Passenger",
                    "Fix You - Coldplay",
                    "Happier - Marshmello ft. Bastille",
                    "Say Something - A Great Big World & Christina Aguilera",
                    "Too Good at Goodbyes - Sam Smith",
                    "Jealous - Labrinth",
                    "Skinny Love - Birdy",
                    "Stay With Me - Sam Smith",
                    "The Night We Met - Lord Huron",
                    "I Will Always Love You - Whitney Houston",
                    "All I Want - Kodaline",
                    "Lost Boy - Ruth B.",
                    "Creep - Radiohead",
                    "Let It Go - James Bay"
            },
            // Chill
            {
                    "Sunflower - Post Malone & Swae Lee",
                    "Location - Khalid",
                    "Better Together - Jack Johnson",
                    "Put It All On Me - Ed Sheeran",
                    "Banana Pancakes - Jack Johnson",
                    "Gravity - John Mayer",
                    "Coffee - beabadoobee",
                    "Paris in the Rain - Lauv",
                    "Bubbly - Colbie Caillat",
                    "Ocean Eyes - Billie Eilish",
                    "Sundress - A$AP Rocky",
                    "Electric Feel - MGMT",
                    "Lose It - Oh Wonder",
                    "Come Through - H.E.R.",
                    "All of Me - John Legend"
            },
            // Broken
            {
                    "Jar of Hearts - Christina Perri",
                    "Breakeven - The Script",
                    "Let Me Down Slowly - Alec Benjamin",
                    "I Fall Apart - Post Malone",
                    "Too Good at Goodbyes - Sam Smith",
                    "Un-break My Heart - Toni Braxton",
                    "Tears Dry On Their Own - Amy Winehouse",
                    "Irreplaceable - Beyoncé",
                    "Because of You - Kelly Clarkson",
                    "Back to December - Taylor Swift",
                    "Hard Place - H.E.R.",
                    "It Will Rain - Bruno Mars",
                    "Broken - Lovelytheband",
                    "Somebody That I Used To Know - Gotye",
                    "The One That Got Away - Katy Perry"
            },
            // Confused
            {
                    "Clarity - Zedd ft. Foxes",
                    "Lost - Frank Ocean",
                    "Mad World - Gary Jules",
                    "Unsteady - X Ambassadors",
                    "Stressed Out - Twenty One Pilots",
                    "Demons - Imagine Dragons",
                    "The Scientist - Coldplay",
                    "Some Nights - fun.",
                    "Let Me Go - Hailee Steinfeld & Alesso",
                    "Breathe Me - Sia",
                    "Lost Cause - Billie Eilish",
                    "Don't Know Why - Norah Jones",
                    "In My Blood - Shawn Mendes",
                    "Somebody Else - The 1975",
                    "Riptide - Vance Joy"
            },
            // Other
            {
                    "Bohemian Rhapsody - Queen",
                    "Shape of You - Ed Sheeran",
                    "Blinding Lights - The Weeknd",
                    "Believer - Imagine Dragons",
                    "Old Town Road - Lil Nas X",
                    "Radioactive - Imagine Dragons",
                    "Viva La Vida - Coldplay",
                    "Counting Stars - OneRepublic",
                    "Love Yourself - Justin Bieber",
                    "Closer - The Chainsmokers ft. Halsey",
                    "Cheap Thrills - Sia",
                    "Stitches - Shawn Mendes",
                    "Thinking Out Loud - Ed Sheeran",
                    "Senorita - Shawn Mendes & Camila Cabello",
                    "Memories - Maroon 5"
            }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerMood = findViewById(R.id.spinnerMood);
        btnGenerate = findViewById(R.id.btnGenerate);
        btnReset = findViewById(R.id.btnReset);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        textResult = findViewById(R.id.textResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, moods);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerMood.setAdapter(adapter);

        btnGenerate.setOnClickListener(v -> suggestSongs());
        btnReset.setOnClickListener(v -> resetAll());
        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());

        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }

    private void suggestSongs() {
        int idx = spinnerMood.getSelectedItemPosition();
        if (idx < 0 || idx >= songs.length) {
            Toast.makeText(this, "Please select a mood.", Toast.LENGTH_SHORT).show();
            return;
        }
        String[] songList = songs[idx];
        Random rnd = new Random();
        StringBuilder result = new StringBuilder();
        result.append("Mood: ").append(moods[idx]).append("\n\n");
        // Randomly pick 7 songs from the list
        int count = Math.min(7, songList.length);
        boolean[] used = new boolean[songList.length];
        for (int i = 0; i < count; i++) {
            int pick;
            do {
                pick = rnd.nextInt(songList.length);
            } while (used[pick]);
            used[pick] = true;
            result.append(i + 1).append(". ").append(songList[pick]).append("\n");
        }
        textResult.setText(result.toString());

        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void resetAll() {
        spinnerMood.setSelection(0);
        textResult.setText("");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }

    private void copyResult() {
        String result = textResult.getText().toString();
        if (!result.isEmpty()) {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("TuneMood Playlist", result);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Playlist copied to clipboard!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Nothing to copy!", Toast.LENGTH_SHORT).show();
        }
    }

    private void shareResult() {
        String result = textResult.getText().toString();
        if (!result.isEmpty()) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, result);
            startActivity(Intent.createChooser(shareIntent, "Share Playlist"));
        } else {
            Toast.makeText(this, "Nothing to share!", Toast.LENGTH_SHORT).show();
        }
    }
}