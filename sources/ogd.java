// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class ogd extends rgd {
    public final WindowInsets.Builder c;

    public ogd(bhd bhdVar) {
        super(bhdVar);
        WindowInsets g = bhdVar.g();
        this.c = g != null ? bw1.i(g) : bw1.h();
    }

    @Override // rgd
    public bhd b() {
        a();
        bhd h = bhd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // rgd
    public void e(hx5 hx5Var) {
        this.c.setMandatorySystemGestureInsets(hx5Var.d());
    }

    @Override // rgd
    public void f(hx5 hx5Var) {
        this.c.setStableInsets(hx5Var.d());
    }

    @Override // rgd
    public void g(hx5 hx5Var) {
        this.c.setSystemGestureInsets(hx5Var.d());
    }

    @Override // rgd
    public void h(hx5 hx5Var) {
        this.c.setSystemWindowInsets(hx5Var.d());
    }

    @Override // rgd
    public void i(hx5 hx5Var) {
        this.c.setTappableElementInsets(hx5Var.d());
    }

    public ogd() {
        this.c = bw1.h();
    }
}
