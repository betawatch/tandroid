// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class jdd extends idd {
    public xw5 n;

    public jdd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar, windowInsets);
        this.n = null;
    }

    @Override // odd
    public rdd b() {
        return rdd.h(null, this.c.consumeStableInsets());
    }

    @Override // odd
    public rdd c() {
        return rdd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // odd
    public final xw5 i() {
        xw5 xw5Var = this.n;
        if (xw5Var != null) {
            return xw5Var;
        }
        WindowInsets windowInsets = this.c;
        xw5 b = xw5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // odd
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // odd
    public void s(xw5 xw5Var) {
        this.n = xw5Var;
    }
}
