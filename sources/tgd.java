// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class tgd extends sgd {
    public hx5 n;

    public tgd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar, windowInsets);
        this.n = null;
    }

    @Override // ygd
    public bhd b() {
        return bhd.h(null, this.c.consumeStableInsets());
    }

    @Override // ygd
    public bhd c() {
        return bhd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // ygd
    public final hx5 i() {
        hx5 hx5Var = this.n;
        if (hx5Var != null) {
            return hx5Var;
        }
        WindowInsets windowInsets = this.c;
        hx5 b = hx5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // ygd
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // ygd
    public void s(hx5 hx5Var) {
        this.n = hx5Var;
    }
}
