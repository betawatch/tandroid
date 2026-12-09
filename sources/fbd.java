// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class fbd extends ibd {
    public final WindowInsets.Builder c;

    public fbd(sbd sbdVar) {
        super(sbdVar);
        WindowInsets g = sbdVar.g();
        this.c = g != null ? hm1.i(g) : hm1.h();
    }

    @Override // ibd
    public sbd b() {
        a();
        sbd h = sbd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // ibd
    public void d(yv5 yv5Var) {
        this.c.setMandatorySystemGestureInsets(yv5Var.d());
    }

    @Override // ibd
    public void e(yv5 yv5Var) {
        this.c.setStableInsets(yv5Var.d());
    }

    @Override // ibd
    public void f(yv5 yv5Var) {
        this.c.setSystemGestureInsets(yv5Var.d());
    }

    @Override // ibd
    public void g(yv5 yv5Var) {
        this.c.setSystemWindowInsets(yv5Var.d());
    }

    @Override // ibd
    public void h(yv5 yv5Var) {
        this.c.setTappableElementInsets(yv5Var.d());
    }

    public fbd() {
        this.c = hm1.h();
    }
}
