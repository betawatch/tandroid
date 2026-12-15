// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ru2 extends lu2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final su2 v(yu2 yu2Var) {
        IntSupplier nz9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            nz9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            nz9Var = new nz9(this.d);
        }
        su2 su2Var = new su2(s(), nz9Var, this.f, this.g, this.h, this.a);
        q(yu2Var, su2Var);
        return su2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            hi6.j(o40.i(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
