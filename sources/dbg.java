// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class dbg extends gbg {
    public final WindowInsets.Builder c;

    public dbg(qbg qbgVar) {
        super(qbgVar);
        WindowInsets g = qbgVar.g();
        this.c = g != null ? yu1.i(g) : yu1.h();
    }

    @Override // gbg
    public qbg b() {
        a();
        qbg h = qbg.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // gbg
    public void e(ut5 ut5Var) {
        this.c.setMandatorySystemGestureInsets(ut5Var.d());
    }

    @Override // gbg
    public void f(ut5 ut5Var) {
        this.c.setStableInsets(ut5Var.d());
    }

    @Override // gbg
    public void g(ut5 ut5Var) {
        this.c.setSystemGestureInsets(ut5Var.d());
    }

    @Override // gbg
    public void h(ut5 ut5Var) {
        this.c.setSystemWindowInsets(ut5Var.d());
    }

    @Override // gbg
    public void i(ut5 ut5Var) {
        this.c.setTappableElementInsets(ut5Var.d());
    }

    public dbg() {
        this.c = yu1.h();
    }
}
