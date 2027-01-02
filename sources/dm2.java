// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dm2 extends FrameLayout {
    public final TextView a;
    public final am2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ gm2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dm2(gm2 gm2Var, Context context) {
        super(context);
        this.f = gm2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pm.o());
        addView(textView, f2i.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        am2 am2Var = new am2(gm2Var, context);
        this.b = am2Var;
        addView(am2Var, f2i.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(eve.Z(pm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(md6.M0(2131751277, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(pm.o());
        editTextBoldCursor.addTextChangedListener(new l00(this));
        editTextBoldCursor.setOnFocusChangeListener(new xt0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new zi(b));
        addView(editTextBoldCursor, f2i.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(md6.M0(2131747196, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(md6.M0(2131747198, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(md6.M0(2131747199, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        am2 am2Var = this.b;
        am2Var.d = im2.p(am2Var.e.o1, jq7.d4);
        am2Var.a();
        am2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        gm2 gm2Var = this.f;
        if (b == 0) {
            editTextBoldCursor.setText(String.valueOf(Color.red(gm2Var.o1)));
        } else if (b == 1) {
            editTextBoldCursor.setText(String.valueOf(Color.green(gm2Var.o1)));
        } else if (b == 2) {
            editTextBoldCursor.setText(String.valueOf(Color.blue(gm2Var.o1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(52.0f), TLObject.FLAG_30));
    }
}
