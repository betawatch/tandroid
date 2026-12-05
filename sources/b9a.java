// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b9a extends g31 {
    public int c;

    @Override // y21, evb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(lvb.yj);
            bf0 bf0Var = this.a;
            if (bf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                bf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
