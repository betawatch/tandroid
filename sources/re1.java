// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class re1 extends FrameLayout implements qrb {
    public final EditTextBoldCursor a;
    public final TextView b;
    public final /* synthetic */ xe1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public re1(xe1 xe1Var, Activity activity) {
        super(activity);
        this.c = xe1Var;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        this.a = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        vsb.D(editTextBoldCursor, xrb.H6, null);
        int i = xrb.G6;
        vsb.X(editTextBoldCursor, i, null);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        byte b = 5;
        editTextBoldCursor.setGravity((xd6.a0 ? 5 : 3) | 48);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(xd6.M0(2131743295, null));
        vsb.l(editTextBoldCursor, 30, i, null);
        editTextBoldCursor.setCursorSize(hl.M(19.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 4));
        String str = xe1Var.r;
        long j = xe1Var.y;
        editTextBoldCursor.setText(str);
        editTextBoldCursor.addTextChangedListener(new b7(this, b));
        if (j != 0) {
            editTextBoldCursor.setEnabled(false);
        }
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setMaxLines(1);
        textView.setLines(1);
        textView.setPadding(0, 0, 0, 0);
        textView.setSingleLine(true);
        textView.setText(xe1Var.getMessagesController().N2 + "/");
        textView.setTextSize(1, 17.0f);
        vsb.X(textView, i, null);
        textView.setGravity((xd6.a0 ? 5 : 3) | 48);
        textView.setTranslationY(-hl.M(3.0f));
        linearLayout.addView(textView, rwe.q(-2, -2, 0.0f, 16, 21, 15, 0, 15));
        linearLayout.addView(editTextBoldCursor, rwe.q(-2, -2, 1.0f, 16, 0, 15, 21, 15));
        addView(linearLayout, rwe.e(-1, -1, 48));
        if (j != 0) {
            editTextBoldCursor.setAlpha(0.6f);
            textView.setAlpha(0.6f);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        try {
            this.a.setCursorColor(xrb.w0(null, xrb.G6, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
