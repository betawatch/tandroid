// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class tzf extends wzf {
    public final WindowInsets.Builder c;

    public tzf(g0g g0gVar) {
        super(g0gVar);
        WindowInsets g = g0gVar.g();
        this.c = g != null ? aw1.i(g) : aw1.h();
    }

    @Override // wzf
    public g0g b() {
        a();
        g0g h = g0g.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // wzf
    public void e(dx5 dx5Var) {
        this.c.setMandatorySystemGestureInsets(dx5Var.d());
    }

    @Override // wzf
    public void f(dx5 dx5Var) {
        this.c.setStableInsets(dx5Var.d());
    }

    @Override // wzf
    public void g(dx5 dx5Var) {
        this.c.setSystemGestureInsets(dx5Var.d());
    }

    @Override // wzf
    public void h(dx5 dx5Var) {
        this.c.setSystemWindowInsets(dx5Var.d());
    }

    @Override // wzf
    public void i(dx5 dx5Var) {
        this.c.setTappableElementInsets(dx5Var.d());
    }

    public tzf() {
        this.c = aw1.h();
    }
}
