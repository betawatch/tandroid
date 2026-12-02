// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class f7a extends t21 {
    public int c;

    @Override // l21, xsb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(etb.yj);
            ne0 ne0Var = this.a;
            if (ne0Var != null && themedColor != this.c) {
                this.c = themedColor;
                ne0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
