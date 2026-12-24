// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jr2 extends FrameLayout {
    public final TextView a;
    public final gr2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ mr2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr2(mr2 mr2Var, Context context) {
        super(context);
        this.f = mr2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cn.o());
        addView(textView, mgf.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        gr2 gr2Var = new gr2(mr2Var, context);
        this.b = gr2Var;
        addView(gr2Var, mgf.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(l8c.Z(cn.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(xo6.M0(2131751277, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(cn.o());
        editTextBoldCursor.addTextChangedListener(new h10(this));
        editTextBoldCursor.setOnFocusChangeListener(new qv0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new hj(b));
        addView(editTextBoldCursor, mgf.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(xo6.M0(2131747226, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(xo6.M0(2131747228, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(xo6.M0(2131747229, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        gr2 gr2Var = this.b;
        gr2Var.d = or2.p(gr2Var.e.o1, j38.d4);
        gr2Var.a();
        gr2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        mr2 mr2Var = this.f;
        if (b == 0) {
            editTextBoldCursor.setText(String.valueOf(Color.red(mr2Var.o1)));
        } else if (b == 1) {
            editTextBoldCursor.setText(String.valueOf(Color.green(mr2Var.o1)));
        } else if (b == 2) {
            editTextBoldCursor.setText(String.valueOf(Color.blue(mr2Var.o1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(52.0f), TLObject.FLAG_30));
    }
}
