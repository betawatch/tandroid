// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dja extends i41 {
    public int c;

    @Override // a41, c6c
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(j6c.qj);
            xf0 xf0Var = this.a;
            if (xf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                xf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
