// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class mad extends pad {
    public final WindowInsets.Builder c;

    public mad(zad zadVar) {
        super(zadVar);
        WindowInsets g = zadVar.g();
        this.c = g != null ? cm1.i(g) : cm1.h();
    }

    @Override // pad
    public zad b() {
        a();
        zad h = zad.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // pad
    public void d(uu5 uu5Var) {
        this.c.setMandatorySystemGestureInsets(uu5Var.d());
    }

    @Override // pad
    public void e(uu5 uu5Var) {
        this.c.setStableInsets(uu5Var.d());
    }

    @Override // pad
    public void f(uu5 uu5Var) {
        this.c.setSystemGestureInsets(uu5Var.d());
    }

    @Override // pad
    public void g(uu5 uu5Var) {
        this.c.setSystemWindowInsets(uu5Var.d());
    }

    @Override // pad
    public void h(uu5 uu5Var) {
        this.c.setTappableElementInsets(uu5Var.d());
    }

    public mad() {
        this.c = cm1.h();
    }
}
