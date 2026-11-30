// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class an2 extends FrameLayout {
    public final TextView a;
    public final xm2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ cn2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public an2(cn2 cn2Var, Context context) {
        super(context);
        this.f = cn2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        addView(textView, rwe.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        xm2 xm2Var = new xm2(cn2Var, context);
        this.b = xm2Var;
        addView(xm2Var, rwe.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(xrb.b0(hl.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(xd6.M0(2131751311, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(hl.o());
        editTextBoldCursor.addTextChangedListener(new qy(this));
        editTextBoldCursor.setOnFocusChangeListener(new ts0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new mh(b));
        addView(editTextBoldCursor, rwe.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(xd6.M0(2131747383, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(xd6.M0(2131747385, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(xd6.M0(2131747386, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        xm2 xm2Var = this.b;
        xm2Var.d = fn2.o(xm2Var.e.p1, lq7.d4);
        xm2Var.a();
        xm2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        cn2 cn2Var = this.f;
        if (b == 0) {
            editTextBoldCursor.setText(String.valueOf(Color.red(cn2Var.p1)));
        } else if (b == 1) {
            editTextBoldCursor.setText(String.valueOf(Color.green(cn2Var.p1)));
        } else if (b == 2) {
            editTextBoldCursor.setText(String.valueOf(Color.blue(cn2Var.p1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(52.0f), TLObject.FLAG_30));
    }
}
