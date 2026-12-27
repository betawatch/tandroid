// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ar2 extends FrameLayout {
    public final TextView a;
    public final xq2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ dr2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ar2(dr2 dr2Var, Context context) {
        super(context);
        this.f = dr2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        addView(textView, hyg.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        xq2 xq2Var = new xq2(dr2Var, context);
        this.b = xq2Var;
        addView(xq2Var, hyg.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(fqd.Z(an.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(oo6.M0(2131751277, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(an.o());
        editTextBoldCursor.addTextChangedListener(new f10(this));
        editTextBoldCursor.setOnFocusChangeListener(new lv0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new gj(b));
        addView(editTextBoldCursor, hyg.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(oo6.M0(2131747229, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(oo6.M0(2131747231, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(oo6.M0(2131747232, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        xq2 xq2Var = this.b;
        xq2Var.d = fr2.p(xq2Var.e.o1, q28.d4);
        xq2Var.a();
        xq2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        dr2 dr2Var = this.f;
        if (b == 0) {
            editTextBoldCursor.setText(String.valueOf(Color.red(dr2Var.o1)));
        } else if (b == 1) {
            editTextBoldCursor.setText(String.valueOf(Color.green(dr2Var.o1)));
        } else if (b == 2) {
            editTextBoldCursor.setText(String.valueOf(Color.blue(dr2Var.o1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(52.0f), TLObject.FLAG_30));
    }
}
