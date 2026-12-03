// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class q8d extends t8d {
    public final WindowInsets.Builder c;

    public q8d(d9d d9dVar) {
        super(d9dVar);
        WindowInsets g = d9dVar.g();
        this.c = g != null ? xl1.i(g) : xl1.h();
    }

    @Override // t8d
    public d9d b() {
        a();
        d9d h = d9d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // t8d
    public void d(gu5 gu5Var) {
        this.c.setMandatorySystemGestureInsets(gu5Var.d());
    }

    @Override // t8d
    public void e(gu5 gu5Var) {
        this.c.setStableInsets(gu5Var.d());
    }

    @Override // t8d
    public void f(gu5 gu5Var) {
        this.c.setSystemGestureInsets(gu5Var.d());
    }

    @Override // t8d
    public void g(gu5 gu5Var) {
        this.c.setSystemWindowInsets(gu5Var.d());
    }

    @Override // t8d
    public void h(gu5 gu5Var) {
        this.c.setTappableElementInsets(gu5Var.d());
    }

    public q8d() {
        this.c = xl1.h();
    }
}
