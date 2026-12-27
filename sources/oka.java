// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oka extends c51 {
    public int c;

    @Override // u41, hrd
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(ord.qj);
            vg0 vg0Var = this.a;
            if (vg0Var != null && themedColor != this.c) {
                this.c = themedColor;
                vg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
