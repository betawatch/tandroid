// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class q8d extends t8d {
    public final WindowInsets.Builder c;

    public q8d(d9d d9dVar) {
        super(d9dVar);
        WindowInsets g = d9dVar.g();
        this.c = g != null ? wl1.i(g) : wl1.h();
    }

    @Override // t8d
    public d9d b() {
        a();
        d9d h = d9d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // t8d
    public void d(eu5 eu5Var) {
        this.c.setMandatorySystemGestureInsets(eu5Var.d());
    }

    @Override // t8d
    public void e(eu5 eu5Var) {
        this.c.setStableInsets(eu5Var.d());
    }

    @Override // t8d
    public void f(eu5 eu5Var) {
        this.c.setSystemGestureInsets(eu5Var.d());
    }

    @Override // t8d
    public void g(eu5 eu5Var) {
        this.c.setSystemWindowInsets(eu5Var.d());
    }

    @Override // t8d
    public void h(eu5 eu5Var) {
        this.c.setTappableElementInsets(eu5Var.d());
    }

    public q8d() {
        this.c = wl1.h();
    }
}
