// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class t3g extends s3g {
    public ex5 n;

    public t3g(b4g b4gVar, WindowInsets windowInsets) {
        super(b4gVar, windowInsets);
        this.n = null;
    }

    @Override // y3g
    public b4g b() {
        return b4g.h(null, this.c.consumeStableInsets());
    }

    @Override // y3g
    public b4g c() {
        return b4g.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // y3g
    public final ex5 i() {
        ex5 ex5Var = this.n;
        if (ex5Var != null) {
            return ex5Var;
        }
        WindowInsets windowInsets = this.c;
        ex5 b = ex5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // y3g
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // y3g
    public void s(ex5 ex5Var) {
        this.n = ex5Var;
    }
}
