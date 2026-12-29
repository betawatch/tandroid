// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fca extends a41 {
    public int c;

    @Override // t31, rle
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(yle.qj);
            cg0 cg0Var = this.a;
            if (cg0Var != null && themedColor != this.c) {
                this.c = themedColor;
                cg0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
