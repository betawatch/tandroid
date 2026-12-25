// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uja extends g51 {
    public int c;

    @Override // y41, w6c
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(d7c.qj);
            yg0 yg0Var = this.a;
            if (yg0Var != null && themedColor != this.c) {
                this.c = themedColor;
                yg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
