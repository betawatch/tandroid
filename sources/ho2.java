// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ho2 extends FrameLayout {
    public final TextView a;
    public final eo2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ jo2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho2(jo2 jo2Var, Context context) {
        super(context);
        this.f = jo2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        addView(textView, sye.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        eo2 eo2Var = new eo2(jo2Var, context);
        this.b = eo2Var;
        addView(eo2Var, sye.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(wtb.b0(ol.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(of6.M0(2131751311, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(ol.o());
        editTextBoldCursor.addTextChangedListener(new pz(this));
        editTextBoldCursor.setOnFocusChangeListener(new rt0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new th(b));
        addView(editTextBoldCursor, sye.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(of6.M0(2131747378, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(of6.M0(2131747380, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(of6.M0(2131747381, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        eo2 eo2Var = this.b;
        eo2Var.d = lo2.o(eo2Var.e.l1, ds7.d4);
        eo2Var.a();
        eo2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        jo2 jo2Var = this.f;
        if (b == 0) {
            editTextBoldCursor.setText(String.valueOf(Color.red(jo2Var.l1)));
        } else if (b == 1) {
            editTextBoldCursor.setText(String.valueOf(Color.green(jo2Var.l1)));
        } else if (b == 2) {
            editTextBoldCursor.setText(String.valueOf(Color.blue(jo2Var.l1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(52.0f), TLObject.FLAG_30));
    }
}
