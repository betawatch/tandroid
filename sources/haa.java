// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class haa extends q31 {
    public int c;

    @Override // i31, fwb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(nwb.wj);
            lf0 lf0Var = this.a;
            if (lf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                lf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
