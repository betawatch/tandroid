// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class o3g extends r3g {
    public final WindowInsets.Builder c;

    public o3g(b4g b4gVar) {
        super(b4gVar);
        WindowInsets g = b4gVar.g();
        this.c = g != null ? aw1.i(g) : aw1.h();
    }

    @Override // r3g
    public b4g b() {
        a();
        b4g h = b4g.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // r3g
    public void e(ex5 ex5Var) {
        this.c.setMandatorySystemGestureInsets(ex5Var.d());
    }

    @Override // r3g
    public void f(ex5 ex5Var) {
        this.c.setStableInsets(ex5Var.d());
    }

    @Override // r3g
    public void g(ex5 ex5Var) {
        this.c.setSystemGestureInsets(ex5Var.d());
    }

    @Override // r3g
    public void h(ex5 ex5Var) {
        this.c.setSystemWindowInsets(ex5Var.d());
    }

    @Override // r3g
    public void i(ex5 ex5Var) {
        this.c.setTappableElementInsets(ex5Var.d());
    }

    public o3g() {
        this.c = aw1.h();
    }
}
