// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t7a extends f31 {
    public int c;

    @Override // x21, otb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(wtb.yj);
            af0 af0Var = this.a;
            if (af0Var != null && themedColor != this.c) {
                this.c = themedColor;
                af0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
