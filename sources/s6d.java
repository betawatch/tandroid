// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class s6d extends r6d {
    public os5 n;

    public s6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar, windowInsets);
        this.n = null;
    }

    @Override // x6d
    public a7d b() {
        return a7d.h(null, this.c.consumeStableInsets());
    }

    @Override // x6d
    public a7d c() {
        return a7d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // x6d
    public final os5 i() {
        os5 os5Var = this.n;
        if (os5Var != null) {
            return os5Var;
        }
        WindowInsets windowInsets = this.c;
        os5 b = os5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // x6d
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // x6d
    public void s(os5 os5Var) {
        this.n = os5Var;
    }
}
