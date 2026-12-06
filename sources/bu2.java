// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class bu2 extends vt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final cu2 v(ju2 ju2Var) {
        IntSupplier rx9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            rx9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            rx9Var = new rx9(this.d);
        }
        cu2 cu2Var = new cu2(s(), rx9Var, this.f, this.g, this.h, this.a);
        q(ju2Var, cu2Var);
        return cu2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            eg6.i(f10.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
