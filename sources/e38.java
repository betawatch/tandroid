// default package

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class e38 extends f38 {
    public final l7 P;

    public e38(Context context) {
        super(context, null);
        l7 l7Var = new l7((byte) 5, context, this);
        this.P = l7Var;
        l7Var.setTextSize(1, 18.0f);
        cke.X(l7Var, aje.A6, null);
        cke.D(l7Var, aje.B6, null);
        l7Var.setBackground(null);
        l7Var.setSingleLine(true);
        l7Var.setInputType(1);
        l7Var.setTypeface(Typeface.DEFAULT);
        cke.l(l7Var, 30, aje.f6, null);
        l7Var.setCursorWidth(1.5f);
        l7Var.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        e(l7Var);
        addView(l7Var, nqh.e(-1, -2, 16));
    }

    public EditTextBoldCursor getEditText() {
        return this.P;
    }

    public void setHint(String str) {
        setText(str);
    }

    @Override // f38, tie
    public final void updateColors() {
        super.updateColors();
        try {
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
