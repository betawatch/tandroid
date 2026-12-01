// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
