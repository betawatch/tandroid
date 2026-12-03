// default package

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qf1 extends FrameLayout implements otb {
    public final EditTextBoldCursor a;
    public final TextView b;
    public final /* synthetic */ wf1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qf1(wf1 wf1Var, Activity activity) {
        super(activity);
        this.c = wf1Var;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        this.a = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 17.0f);
        uub.D(editTextBoldCursor, wtb.H6, null);
        int i = wtb.G6;
        uub.X(editTextBoldCursor, i, null);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setSingleLine(true);
        byte b = 5;
        editTextBoldCursor.setGravity((of6.a0 ? 5 : 3) | 48);
        editTextBoldCursor.setInputType(180224);
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setHint(of6.M0(2131743289, null));
        uub.l(editTextBoldCursor, 30, i, null);
        editTextBoldCursor.setCursorSize(ol.M(19.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 4));
        String str = wf1Var.r;
        long j = wf1Var.y;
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
        textView.setText(wf1Var.getMessagesController().N2 + "/");
        textView.setTextSize(1, 17.0f);
        uub.X(textView, i, null);
        textView.setGravity((of6.a0 ? 5 : 3) | 48);
        textView.setTranslationY(-ol.M(3.0f));
        linearLayout.addView(textView, sye.q(-2, -2, 0.0f, 16, 21, 15, 0, 15));
        linearLayout.addView(editTextBoldCursor, sye.q(-2, -2, 1.0f, 16, 0, 15, 21, 15));
        addView(linearLayout, sye.e(-1, -1, 48));
        if (j != 0) {
            editTextBoldCursor.setAlpha(0.6f);
            textView.setAlpha(0.6f);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
    }

    @Override // otb
    public final void updateColors() {
        try {
            this.a.setCursorColor(wtb.w0(null, wtb.G6, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
