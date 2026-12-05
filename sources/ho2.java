// default package

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ho2 extends FrameLayout {
    public final TextView a;
    public final eo2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final /* synthetic */ ko2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho2(ko2 ko2Var, Context context) {
        super(context);
        this.f = ko2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        addView(textView, j0f.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        eo2 eo2Var = new eo2(ko2Var, context);
        this.b = eo2Var;
        addView(eo2Var, j0f.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(lvb.b0(pl.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(ag6.M0(2131751311, null), 6);
        byte b = 2;
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(pl.o());
        editTextBoldCursor.addTextChangedListener(new qz(this));
        editTextBoldCursor.setOnFocusChangeListener(new st0(this, b));
        editTextBoldCursor.setOnEditorActionListener(new uh(b));
        addView(editTextBoldCursor, j0f.e(72, 36, 85));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i == 0) {
            textView.setText(ag6.M0(2131747338, null).toUpperCase());
        } else if (i == 1) {
            textView.setText(ag6.M0(2131747340, null).toUpperCase());
        } else if (i == 2) {
            textView.setText(ag6.M0(2131747341, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        eo2 eo2Var = this.b;
        eo2Var.d = mo2.o(eo2Var.e.l1, rt7.d4);
        eo2Var.a();
        eo2Var.invalidate();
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
