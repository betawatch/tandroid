// default package

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ry7 extends sy7 {
    public final l7 M;

    public ry7(Context context) {
        super(context, null);
        l7 l7Var = new l7((byte) 5, context, this);
        this.M = l7Var;
        l7Var.setTextSize(1, 18.0f);
        cub.X(l7Var, etb.G6, null);
        cub.D(l7Var, etb.H6, null);
        l7Var.setBackground(null);
        l7Var.setSingleLine(true);
        l7Var.setInputType(1);
        l7Var.setTypeface(Typeface.DEFAULT);
        cub.l(l7Var, 30, etb.l6, null);
        l7Var.setCursorWidth(1.5f);
        l7Var.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        e(l7Var);
        addView(l7Var, vxe.e(-1, -2, 16));
    }

    public EditTextBoldCursor getEditText() {
        return this.M;
    }

    public void setHint(String str) {
        setText(str);
    }

    @Override // sy7, xsb
    public final void updateColors() {
        super.updateColors();
        try {
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
