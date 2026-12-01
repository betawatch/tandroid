// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class e7a extends t21 {
    public int c;

    @Override // l21, vsb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(ctb.yj);
            ne0 ne0Var = this.a;
            if (ne0Var != null && themedColor != this.c) {
                this.c = themedColor;
                ne0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
