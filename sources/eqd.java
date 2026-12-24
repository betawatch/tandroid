// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class eqd extends hqd {
    public final WindowInsets.Builder c;

    public eqd(rqd rqdVar) {
        super(rqdVar);
        WindowInsets g = rqdVar.g();
        this.c = g != null ? ay1.i(g) : ay1.h();
    }

    @Override // hqd
    public rqd b() {
        a();
        rqd h = rqd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // hqd
    public void e(b36 b36Var) {
        this.c.setMandatorySystemGestureInsets(b36Var.d());
    }

    @Override // hqd
    public void f(b36 b36Var) {
        this.c.setStableInsets(b36Var.d());
    }

    @Override // hqd
    public void g(b36 b36Var) {
        this.c.setSystemGestureInsets(b36Var.d());
    }

    @Override // hqd
    public void h(b36 b36Var) {
        this.c.setSystemWindowInsets(b36Var.d());
    }

    @Override // hqd
    public void i(b36 b36Var) {
        this.c.setTappableElementInsets(b36Var.d());
    }

    public eqd() {
        this.c = ay1.h();
    }
}
