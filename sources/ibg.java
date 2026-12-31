// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class ibg extends hbg {
    public ut5 n;

    public ibg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar, windowInsets);
        this.n = null;
    }

    @Override // nbg
    public qbg b() {
        return qbg.h(null, this.c.consumeStableInsets());
    }

    @Override // nbg
    public qbg c() {
        return qbg.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // nbg
    public final ut5 i() {
        ut5 ut5Var = this.n;
        if (ut5Var != null) {
            return ut5Var;
        }
        WindowInsets windowInsets = this.c;
        ut5 b = ut5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // nbg
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // nbg
    public void s(ut5 ut5Var) {
        this.n = ut5Var;
    }
}
