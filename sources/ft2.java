// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ft2 extends ys2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final gt2 v(mt2 mt2Var) {
        IntSupplier hv9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            hv9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            hv9Var = new hv9(this.d);
        }
        gt2 gt2Var = new gt2(s(), hv9Var, this.f, this.g, this.h, this.a);
        q(mt2Var, gt2Var);
        return gt2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            ue6.j(m00.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
