// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class fdd extends edd {
    public uw5 n;

    public fdd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar, windowInsets);
        this.n = null;
    }

    @Override // kdd
    public ndd b() {
        return ndd.h(null, this.c.consumeStableInsets());
    }

    @Override // kdd
    public ndd c() {
        return ndd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // kdd
    public final uw5 i() {
        uw5 uw5Var = this.n;
        if (uw5Var != null) {
            return uw5Var;
        }
        WindowInsets windowInsets = this.c;
        uw5 b = uw5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // kdd
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // kdd
    public void s(uw5 uw5Var) {
        this.n = uw5Var;
    }
}
