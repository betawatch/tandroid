// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class edd extends hdd {
    public final WindowInsets.Builder c;

    public edd(rdd rddVar) {
        super(rddVar);
        WindowInsets g = rddVar.g();
        this.c = g != null ? iw1.i(g) : iw1.h();
    }

    @Override // hdd
    public rdd b() {
        a();
        rdd h = rdd.h(null, this.c.build());
        h.a.q(this.b);
        return h;
    }

    @Override // hdd
    public void e(xw5 xw5Var) {
        this.c.setMandatorySystemGestureInsets(xw5Var.d());
    }

    @Override // hdd
    public void f(xw5 xw5Var) {
        this.c.setStableInsets(xw5Var.d());
    }

    @Override // hdd
    public void g(xw5 xw5Var) {
        this.c.setSystemGestureInsets(xw5Var.d());
    }

    @Override // hdd
    public void h(xw5 xw5Var) {
        this.c.setSystemWindowInsets(xw5Var.d());
    }

    @Override // hdd
    public void i(xw5 xw5Var) {
        this.c.setTappableElementInsets(xw5Var.d());
    }

    public edd() {
        this.c = iw1.h();
    }
}
