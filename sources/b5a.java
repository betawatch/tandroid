// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b5a extends h31 {
    public int c;

    @Override // z21, tqb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(brb.yj);
            df0 df0Var = this.a;
            if (df0Var != null && themedColor != this.c) {
                this.c = themedColor;
                df0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
