// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class b6a extends i21 {
    public int c;

    @Override // a21, qrb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(xrb.yj);
            de0 de0Var = this.a;
            if (de0Var != null && themedColor != this.c) {
                this.c = themedColor;
                de0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
