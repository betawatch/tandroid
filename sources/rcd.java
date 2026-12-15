// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class rcd extends ucd {
    public final WindowInsets.Builder c;

    public rcd(edd eddVar) {
        super(eddVar);
        WindowInsets g = eddVar.g();
        this.c = g != null ? iw1.i(g) : iw1.h();
    }

    @Override // ucd
    public edd b() {
        a();
        edd h = edd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // ucd
    public void e(sw5 sw5Var) {
        this.c.setMandatorySystemGestureInsets(sw5Var.d());
    }

    @Override // ucd
    public void f(sw5 sw5Var) {
        this.c.setStableInsets(sw5Var.d());
    }

    @Override // ucd
    public void g(sw5 sw5Var) {
        this.c.setSystemGestureInsets(sw5Var.d());
    }

    @Override // ucd
    public void h(sw5 sw5Var) {
        this.c.setSystemWindowInsets(sw5Var.d());
    }

    @Override // ucd
    public void i(sw5 sw5Var) {
        this.c.setTappableElementInsets(sw5Var.d());
    }

    public rcd() {
        this.c = iw1.h();
    }
}
