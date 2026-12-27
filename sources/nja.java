// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nja extends b51 {
    public int c;

    @Override // t41, ypd
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(fqd.qj);
            vg0 vg0Var = this.a;
            if (vg0Var != null && themedColor != this.c) {
                this.c = themedColor;
                vg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
