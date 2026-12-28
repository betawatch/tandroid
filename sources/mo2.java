// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mo2 extends FrameLayout {
    public final TextView a;
    public final jo2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ po2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo2(po2 po2Var, Context context) {
        super(context);
        this.f = po2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        addView(textView, nqh.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        jo2 jo2Var = new jo2(po2Var, context);
        this.b = jo2Var;
        addView(jo2Var, nqh.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(aje.Z(nm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(ki6.M0(2131751277, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(nm.o());
        editTextBoldCursor.addTextChangedListener(new q00(this));
        editTextBoldCursor.setOnFocusChangeListener(new lu0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new xi(b));
        addView(editTextBoldCursor, nqh.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(ki6.M0(2131747229, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(ki6.M0(2131747231, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(ki6.M0(2131747232, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        jo2 jo2Var = this.b;
        jo2Var.d = ro2.p(jo2Var.e.o1, yv7.d4);
        jo2Var.a();
        jo2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        po2 po2Var = this.f;
        if (b == 0) {
            editTextBoldCursor.setText(String.valueOf(Color.red(po2Var.o1)));
        } else if (b == 1) {
            editTextBoldCursor.setText(String.valueOf(Color.green(po2Var.o1)));
        } else if (b == 2) {
            editTextBoldCursor.setText(String.valueOf(Color.blue(po2Var.o1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(52.0f), TLObject.FLAG_30));
    }
}
