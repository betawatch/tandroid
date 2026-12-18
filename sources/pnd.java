// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class pnd extends snd {
    public final WindowInsets.Builder c;

    public pnd(cod codVar) {
        super(codVar);
        WindowInsets g = codVar.g();
        this.c = g != null ? bx1.i(g) : bx1.h();
    }

    @Override // snd
    public cod b() {
        a();
        cod h = cod.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // snd
    public void e(u16 u16Var) {
        this.c.setMandatorySystemGestureInsets(u16Var.d());
    }

    @Override // snd
    public void f(u16 u16Var) {
        this.c.setStableInsets(u16Var.d());
    }

    @Override // snd
    public void g(u16 u16Var) {
        this.c.setSystemGestureInsets(u16Var.d());
    }

    @Override // snd
    public void h(u16 u16Var) {
        this.c.setSystemWindowInsets(u16Var.d());
    }

    @Override // snd
    public void i(u16 u16Var) {
        this.c.setTappableElementInsets(u16Var.d());
    }

    public pnd() {
        this.c = bx1.h();
    }
}
