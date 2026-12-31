// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sf1 extends FrameLayout implements tue {
    public final EditTextBoldCursor a;
    public final TextView b;
    public final /* synthetic */ yf1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf1(yf1 yf1Var, Activity activity) {
        super(activity);
        this.c = yf1Var;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        this.a = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        bwe.D(editTextBoldCursor, ave.B6, null);
        int i = ave.A6;
        bwe.X(editTextBoldCursor, i, null);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        byte b = 5;
        editTextBoldCursor.setGravity((rf6.a0 ? 5 : 3) | 48);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(rf6.M0(2131743061, null));
        bwe.l(editTextBoldCursor, 30, i, null);
        editTextBoldCursor.setCursorSize(pm.M(19.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new u6(this, b));
        String str = yf1Var.r;
        long j = yf1Var.y;
        editTextBoldCursor.setText(str);
        editTextBoldCursor.addTextChangedListener(new u(this, (byte) 8));
        if (j != 0) {
            editTextBoldCursor.setEnabled(false);
        }
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setMaxLines(1);
        textView.setLines(1);
        textView.setPadding(0, 0, 0, 0);
        textView.setSingleLine(true);
        textView.setText(yf1Var.getMessagesController().S2 + "/");
        textView.setTextSize(1, 17.0f);
        bwe.X(textView, i, null);
        textView.setGravity((rf6.a0 ? 5 : 3) | 48);
        textView.setTranslationY(-pm.M(3.0f));
        linearLayout.addView(textView, g2i.q(-2, -2, 0.0f, 16, 21, 15, 0, 15));
        linearLayout.addView(editTextBoldCursor, g2i.q(-2, -2, 1.0f, 16, 0, 15, 21, 15));
        addView(linearLayout, g2i.e(-1, -1, 48));
        if (j != 0) {
            editTextBoldCursor.setAlpha(0.6f);
            textView.setAlpha(0.6f);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        try {
            this.a.setCursorColor(ave.v0(null, ave.A6, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
