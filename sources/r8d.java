// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class r8d extends u8d {
    public final WindowInsets.Builder c;

    public r8d(e9d e9dVar) {
        super(e9dVar);
        WindowInsets g = e9dVar.g();
        this.c = g != null ? wl1.i(g) : wl1.h();
    }

    @Override // u8d
    public e9d b() {
        a();
        e9d h = e9d.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // u8d
    public void d(fu5 fu5Var) {
        this.c.setMandatorySystemGestureInsets(fu5Var.d());
    }

    @Override // u8d
    public void e(fu5 fu5Var) {
        this.c.setStableInsets(fu5Var.d());
    }

    @Override // u8d
    public void f(fu5 fu5Var) {
        this.c.setSystemGestureInsets(fu5Var.d());
    }

    @Override // u8d
    public void g(fu5 fu5Var) {
        this.c.setSystemWindowInsets(fu5Var.d());
    }

    @Override // u8d
    public void h(fu5 fu5Var) {
        this.c.setTappableElementInsets(fu5Var.d());
    }

    public r8d() {
        this.c = wl1.h();
    }
}
