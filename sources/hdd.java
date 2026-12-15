// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class hdd extends gdd {
    public vw5 n;

    public hdd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar, windowInsets);
        this.n = null;
    }

    @Override // mdd
    public pdd b() {
        return pdd.h(null, this.c.consumeStableInsets());
    }

    @Override // mdd
    public pdd c() {
        return pdd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // mdd
    public final vw5 i() {
        vw5 vw5Var = this.n;
        if (vw5Var != null) {
            return vw5Var;
        }
        WindowInsets windowInsets = this.c;
        vw5 b = vw5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // mdd
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // mdd
    public void s(vw5 vw5Var) {
        this.n = vw5Var;
    }
}
