package com.example.brandbolt;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.cardview.widget.CardView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText inputKeyword;
    private CardView resultsCard;
    private LinearLayout resultsList;
    private AppCompatButton btnGenerate, btnShare, btnReset;

    private List<String> generatedNames = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputKeyword = findViewById(R.id.inputKeyword);
        resultsCard = findViewById(R.id.resultsCardBrandBolt);
        resultsList = findViewById(R.id.resultsListBrandBolt);
        btnGenerate = findViewById(R.id.btnGenerate);
        btnShare = findViewById(R.id.btnShareBrandBolt);
        btnReset = findViewById(R.id.btnResetBrandBolt);

        btnGenerate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String keyword = inputKeyword.getText().toString().trim();
                if (TextUtils.isEmpty(keyword)) {
                    Toast.makeText(MainActivity.this, "Please enter a keyword or industry", Toast.LENGTH_SHORT).show();
                    return;
                }
                generateBrandNames(keyword);
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputKeyword.setText("");
                resultsCard.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
                resultsList.removeAllViews();
                generatedNames.clear();
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareBrandNames();
            }
        });
    }

    private void generateBrandNames(String keyword) {
        generatedNames = getBrandNames(keyword);
        resultsList.removeAllViews();

        for (String name : generatedNames) {
            TextView tv = new TextView(this);
            tv.setText(name);
            tv.setTextSize(20);
            tv.setTextColor(getResources().getColor(android.R.color.black));
            tv.setPadding(0, 10, 0, 10);
            resultsList.addView(tv);
        }

        resultsCard.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    // Example brand name generator logic (basic combos—customize as needed)
    private List<String> getBrandNames(String keyword) {
        String cap = capitalize(keyword);
        List<String> list = new ArrayList<>();
        list.add(cap + "ly");
        list.add("Go" + cap);
        list.add(cap + "Bolt");
        list.add("Get" + cap);
        list.add(cap + "Nest");
        list.add("Nova" + cap);
        list.add(cap + "ify");
        list.add("Bright" + cap);
        list.add(cap + "Labs");
        list.add("Up" + cap);
        return list;
    }

    private String capitalize(String word) {
        if (TextUtils.isEmpty(word)) return word;
        return word.substring(0,1).toUpperCase(Locale.ROOT) + word.substring(1);
    }

    private void shareBrandNames() {
        if (generatedNames.isEmpty()) return;
        StringBuilder sb = new StringBuilder();
        sb.append("Brand name ideas:\n");
        for (String name : generatedNames) {
            sb.append("- ").append(name).append("\n");
        }
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, sb.toString());
        startActivity(Intent.createChooser(shareIntent, "Share Brand Names"));
    }
}