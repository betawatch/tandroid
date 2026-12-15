// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hba extends q31 {
    public int c;

    @Override // i31, vxb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(cyb.qj);
            mf0 mf0Var = this.a;
            if (mf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                mf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
