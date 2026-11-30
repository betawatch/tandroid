// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class n6d extends q6d {
    public final WindowInsets.Builder c;

    public n6d(a7d a7dVar) {
        super(a7dVar);
        WindowInsets g = a7dVar.g();
        this.c = g != null ? xk1.i(g) : xk1.h();
    }

    @Override // q6d
    public a7d b() {
        a();
        a7d h = a7d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // q6d
    public void d(os5 os5Var) {
        this.c.setMandatorySystemGestureInsets(os5Var.d());
    }

    @Override // q6d
    public void e(os5 os5Var) {
        this.c.setStableInsets(os5Var.d());
    }

    @Override // q6d
    public void f(os5 os5Var) {
        this.c.setSystemGestureInsets(os5Var.d());
    }

    @Override // q6d
    public void g(os5 os5Var) {
        this.c.setSystemWindowInsets(os5Var.d());
    }

    @Override // q6d
    public void h(os5 os5Var) {
        this.c.setTappableElementInsets(os5Var.d());
    }

    public n6d() {
        this.c = xk1.h();
    }
}
