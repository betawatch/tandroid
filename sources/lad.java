// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class lad extends kad {
    public nu5 n;

    public lad(tad tadVar, WindowInsets windowInsets) {
        super(tadVar, windowInsets);
        this.n = null;
    }

    @Override // qad
    public tad b() {
        return tad.h(null, this.c.consumeStableInsets());
    }

    @Override // qad
    public tad c() {
        return tad.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // qad
    public final nu5 i() {
        nu5 nu5Var = this.n;
        if (nu5Var != null) {
            return nu5Var;
        }
        WindowInsets windowInsets = this.c;
        nu5 b = nu5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // qad
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // qad
    public void s(nu5 nu5Var) {
        this.n = nu5Var;
    }
}
