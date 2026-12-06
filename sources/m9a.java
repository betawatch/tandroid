// default package

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m9a extends l31 {
    public int c;

    @Override // d31, kvb
    public final void updateColors() {
        super.updateColors();
        try {
            int themedColor = getThemedColor(svb.wj);
            gf0 gf0Var = this.a;
            if (gf0Var != null && themedColor != this.c) {
                this.c = themedColor;
                gf0Var.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.SRC_IN));
            }
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
