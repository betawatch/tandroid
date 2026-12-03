// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class io2 extends FrameLayout {
    public final TextView a;
    public final fo2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ ko2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io2(ko2 ko2Var, Context context) {
        super(context);
        this.f = ko2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        addView(textView, sye.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        fo2 fo2Var = new fo2(ko2Var, context);
        this.b = fo2Var;
        addView(fo2Var, sye.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(wtb.b0(pl.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(qf6.M0(2131751311, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(pl.o());
        editTextBoldCursor.addTextChangedListener(new qz(this));
        editTextBoldCursor.setOnFocusChangeListener(new st0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new uh(b));
        addView(editTextBoldCursor, sye.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(qf6.M0(2131747378, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(qf6.M0(2131747380, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(qf6.M0(2131747381, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        fo2 fo2Var = this.b;
        fo2Var.d = mo2.o(fo2Var.e.l1, es7.d4);
        fo2Var.a();
        fo2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        ko2 ko2Var = this.f;
        if (b == 0) {
            editTextBoldCursor.setText(String.valueOf(Color.red(ko2Var.l1)));
        } else if (b == 1) {
            editTextBoldCursor.setText(String.valueOf(Color.green(ko2Var.l1)));
        } else if (b == 2) {
            editTextBoldCursor.setText(String.valueOf(Color.blue(ko2Var.l1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(52.0f), TLObject.FLAG_30));
    }
}
