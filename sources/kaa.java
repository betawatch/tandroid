// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kaa extends z31 {
    public int c;

    @Override // s31, tie
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(aje.qj);
            cg0 cg0Var = this.a;
            if (cg0Var != null && themedColor != this.c) {
                this.c = themedColor;
                cg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
