// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class gad extends jad {
    public final WindowInsets.Builder c;

    public gad(tad tadVar) {
        super(tadVar);
        WindowInsets g = tadVar.g();
        this.c = g != null ? wl1.i(g) : wl1.h();
    }

    @Override // jad
    public tad b() {
        a();
        tad h = tad.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // jad
    public void d(nu5 nu5Var) {
        this.c.setMandatorySystemGestureInsets(nu5Var.d());
    }

    @Override // jad
    public void e(nu5 nu5Var) {
        this.c.setStableInsets(nu5Var.d());
    }

    @Override // jad
    public void f(nu5 nu5Var) {
        this.c.setSystemGestureInsets(nu5Var.d());
    }

    @Override // jad
    public void g(nu5 nu5Var) {
        this.c.setSystemWindowInsets(nu5Var.d());
    }

    @Override // jad
    public void h(nu5 nu5Var) {
        this.c.setTappableElementInsets(nu5Var.d());
    }

    public gad() {
        this.c = wl1.h();
    }
}
