// default package

import android.content.Context;
import android.graphics.Typeface;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class k98 extends l98 {
    public final n7 P;

    public k98(Context context) {
        super(context, null);
        n7 n7Var = new n7((byte) 5, context, this);
        this.P = n7Var;
        n7Var.setTextSize(1, 18.0f);
        m7c.X(n7Var, j6c.A6, null);
        m7c.D(n7Var, j6c.B6, null);
        n7Var.setBackground(null);
        n7Var.setSingleLine(true);
        n7Var.setInputType(1);
        n7Var.setTypeface(Typeface.DEFAULT);
        m7c.l(n7Var, 30, j6c.f6, null);
        n7Var.setCursorWidth(1.5f);
        n7Var.setPadding(cm.M(15.0f), 0, cm.M(15.0f), 0);
        e(n7Var);
        addView(n7Var, zdf.e(-1, -2, 16));
    }

    public EditTextBoldCursor getEditText() {
        return this.P;
    }

    public void setHint(String str) {
        setText(str);
    }

    @Override // l98, c6c
    public final void updateColors() {
        super.updateColors();
        try {
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
