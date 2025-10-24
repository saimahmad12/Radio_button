package com.example.radio_quiz;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
TextView txt1;
RadioGroup g1,g2,g3,g4,g5;
Button btn1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txt1=findViewById(R.id.score_tv);
        g1=findViewById(R.id.group_1);
        g2=findViewById(R.id.group_2);
        g3=findViewById(R.id.group_3);
        g4=findViewById(R.id.group_4);
        g5=findViewById(R.id.group_5);
        btn1=findViewById(R.id.button_submit);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int score=0;

                int selectedid1=g1.getCheckedRadioButtonId();
                if(selectedid1==R.id.q1o3)
                {
                    score+=1;
                }

                int selectedid2= g2.getCheckedRadioButtonId();
                if(selectedid2==R.id.q2o3)
                {
                    score+=1;
                }

                int selectedid3=g3.getCheckedRadioButtonId();
                if(selectedid3==R.id.q3o1);
                {
                    score+=1;
                }

                int selectedid4=g4.getCheckedRadioButtonId();
                if(selectedid4==R.id.q4o4)
                {
                    score+=1;
                }

                int selectedid5=g5.getCheckedRadioButtonId();
                if(selectedid5==R.id.q5o1)
                {
                    score+=1;
                }

                txt1.setText("Score:"+score+"/5");
                Toast.makeText(MainActivity.this, "Your Score"+score+"Out of 5", Toast.LENGTH_SHORT).show();
            }
        });
    }
}