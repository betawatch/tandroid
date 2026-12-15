// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class add extends ddd {
    public final WindowInsets.Builder c;

    public add(ndd nddVar) {
        super(nddVar);
        WindowInsets g = nddVar.g();
        this.c = g != null ? iw1.i(g) : iw1.h();
    }

    @Override // ddd
    public ndd b() {
        a();
        ndd h = ndd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // ddd
    public void e(uw5 uw5Var) {
        this.c.setMandatorySystemGestureInsets(uw5Var.d());
    }

    @Override // ddd
    public void f(uw5 uw5Var) {
        this.c.setStableInsets(uw5Var.d());
    }

    @Override // ddd
    public void g(uw5 uw5Var) {
        this.c.setSystemGestureInsets(uw5Var.d());
    }

    @Override // ddd
    public void h(uw5 uw5Var) {
        this.c.setSystemWindowInsets(uw5Var.d());
    }

    @Override // ddd
    public void i(uw5 uw5Var) {
        this.c.setTappableElementInsets(uw5Var.d());
    }

    public add() {
        this.c = iw1.h();
    }
}
