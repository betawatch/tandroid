// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oh1 extends FrameLayout implements hrd {
    public final EditTextBoldCursor a;
    public final TextView b;
    public final /* synthetic */ uh1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh1(uh1 uh1Var, Activity activity) {
        super(activity);
        this.c = uh1Var;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        this.a = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        qsd.D(editTextBoldCursor, ord.B6, null);
        int i = ord.A6;
        qsd.X(editTextBoldCursor, i, null);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        byte b = 5;
        editTextBoldCursor.setGravity((qo6.a0 ? 5 : 3) | 48);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(qo6.M0(2131743097, null));
        qsd.l(editTextBoldCursor, 30, i, null);
        editTextBoldCursor.setCursorSize(an.M(19.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new t6(this, b));
        String str = uh1Var.r;
        long j = uh1Var.y;
        editTextBoldCursor.setText(str);
        editTextBoldCursor.addTextChangedListener(new d7(this, (byte) 6));
        if (j != 0) {
            editTextBoldCursor.setEnabled(false);
        }
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setMaxLines(1);
        textView.setLines(1);
        textView.setPadding(0, 0, 0, 0);
        textView.setSingleLine(true);
        textView.setText(uh1Var.getMessagesController().S2 + "/");
        textView.setTextSize(1, 17.0f);
        qsd.X(textView, i, null);
        textView.setGravity((qo6.a0 ? 5 : 3) | 48);
        textView.setTranslationY(-an.M(3.0f));
        linearLayout.addView(textView, tzg.q(-2, -2, 0.0f, 16, 21, 15, 0, 15));
        linearLayout.addView(editTextBoldCursor, tzg.q(-2, -2, 1.0f, 16, 0, 15, 21, 15));
        addView(linearLayout, tzg.e(-1, -1, 48));
        if (j != 0) {
            editTextBoldCursor.setAlpha(0.6f);
            textView.setAlpha(0.6f);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.a.setCursorColor(ord.v0(null, ord.A6, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
