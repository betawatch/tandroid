// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class u7a extends g31 {
    public int c;

    @Override // y21, ptb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(wtb.yj);
            bf0 bf0Var = this.a;
            if (bf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                bf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
