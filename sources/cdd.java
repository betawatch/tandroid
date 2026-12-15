// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class cdd extends fdd {
    public final WindowInsets.Builder c;

    public cdd(pdd pddVar) {
        super(pddVar);
        WindowInsets g = pddVar.g();
        this.c = g != null ? iw1.i(g) : iw1.h();
    }

    @Override // fdd
    public pdd b() {
        a();
        pdd h = pdd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // fdd
    public void e(vw5 vw5Var) {
        this.c.setMandatorySystemGestureInsets(vw5Var.d());
    }

    @Override // fdd
    public void f(vw5 vw5Var) {
        this.c.setStableInsets(vw5Var.d());
    }

    @Override // fdd
    public void g(vw5 vw5Var) {
        this.c.setSystemGestureInsets(vw5Var.d());
    }

    @Override // fdd
    public void h(vw5 vw5Var) {
        this.c.setSystemWindowInsets(vw5Var.d());
    }

    @Override // fdd
    public void i(vw5 vw5Var) {
        this.c.setTappableElementInsets(vw5Var.d());
    }

    public cdd() {
        this.c = iw1.h();
    }
}
