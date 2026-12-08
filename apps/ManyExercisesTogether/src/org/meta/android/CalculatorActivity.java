package org.meta.android;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ToggleButton;

public class CalculatorActivity extends Activity {
	private int currentOp;
	/** Called when the activity is first created. */
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.calculator);
        currentOp=R.id.button_plus;
        
    	EditText textA=(EditText)findViewById(R.id.text_a);
    	EditText textB=(EditText)findViewById(R.id.text_b);
    	TextWatcher tw=new TextWatcher() {
		public void afterTextChanged(Editable s) {
		}
		public void beforeTextChanged(CharSequence s, int start, int count,
				int after) {
		}
		public void onTextChanged(CharSequence s, int start, int before,
				int count) {
			CalculatorActivity.this.calc();
		}
	};
	textA.addTextChangedListener(tw);
	textB.addTextChangedListener(tw);
    }
    public void onTextClick(View v) {
    	Log.d("calculator","text clicked");
    	onEqualsClick(v);
    }
    public void onToggleClick(View v) {
    	Log.d("calculator","v.id is "+v.getId()+", and currentOp is "+currentOp);
    	ToggleButton b=(ToggleButton)findViewById(currentOp);
    	b.setChecked(false);
    	currentOp=v.getId();
    	b=(ToggleButton)findViewById(currentOp);
    	b.setChecked(true);
    	calc();
    }
    public void onEqualsClick(View v) {
    	calc();
    }
    public void calc() {
    	Log.d("calculator","equals pressed");
    	EditText textA=(EditText)findViewById(R.id.text_a);
    	EditText textB=(EditText)findViewById(R.id.text_b);
    	EditText textResult=(EditText)findViewById(R.id.text_result);
    	try {
    		double valueA=Double.parseDouble(textA.getText().toString());
    		double valueB=Double.parseDouble(textB.getText().toString());    	
    		double result=0;
    		switch(currentOp) {
    			case R.id.button_plus:
    				result=valueA+valueB;
    				break;
    			case R.id.button_min:
    				result=valueA-valueB;
    				break;
    			case R.id.button_mul:
    				result=valueA*valueB;
    				break;
    			case R.id.button_div:
    				result=valueA/valueB;
    				break;
    			default:
    				throw new IllegalStateException("unknown operation "+currentOp);
    		}
    		textResult.setText(new Double(result).toString());
    	}
    	catch(NumberFormatException | IllegalStateException e) {
    		// don't do anything...
    	}
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
    	MenuInflater mi=getMenuInflater();
    	mi.inflate(R.menu.calculaormenu, menu);
    	return super.onCreateOptionsMenu(menu);
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
    	switch(item.getItemId()) {
    		case R.id.about:
    			//Toast.makeText(this, "Clicked on About", Toast.LENGTH_SHORT).show();
    			Intent i=new Intent(this, AboutActivity.class);
    			startActivity(i);
    			return true;
    		case R.id.exit:
    			finish();
    			return true;
    		default:
    			return false;
    	}
    }
    /*
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
    		ContextMenuInfo menuInfo) {
    	MenuInflater mi=getMenuInflater();
    	mi.inflate(R.menu.calculaormenu, menu);
    	super.onCreateContextMenu(menu, v, menuInfo);
    }
    */
}
