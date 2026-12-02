// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class tn2 extends FrameLayout {
    public final TextView a;
    public final qn2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ vn2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn2(vn2 vn2Var, Context context) {
        super(context);
        this.f = vn2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        addView(textView, vxe.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        qn2 qn2Var = new qn2(vn2Var, context);
        this.b = qn2Var;
        addView(qn2Var, vxe.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(etb.b0(gl.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(ue6.M0(2131751311, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(gl.o());
        editTextBoldCursor.addTextChangedListener(new cz(this));
        editTextBoldCursor.setOnFocusChangeListener(new ft0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new lh(b));
        addView(editTextBoldCursor, vxe.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(ue6.M0(2131747378, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(ue6.M0(2131747380, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(ue6.M0(2131747381, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        qn2 qn2Var = this.b;
        qn2Var.d = yn2.o(qn2Var.e.l1, or7.d4);
        qn2Var.a();
        qn2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        vn2 vn2Var = this.f;
        if (b == 0) {
            editTextBoldCursor.setText(String.valueOf(Color.red(vn2Var.l1)));
        } else if (b == 1) {
            editTextBoldCursor.setText(String.valueOf(Color.green(vn2Var.l1)));
        } else if (b == 2) {
            editTextBoldCursor.setText(String.valueOf(Color.blue(vn2Var.l1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(52.0f), TLObject.FLAG_30));
    }
}
