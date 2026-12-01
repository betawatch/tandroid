// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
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
        IntSupplier iv9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            iv9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            iv9Var = new iv9(this.d);
        }
        gt2 gt2Var = new gt2(s(), iv9Var, this.f, this.g, this.h, this.a);
        q(mt2Var, gt2Var);
        return gt2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            te6.i(m00.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
