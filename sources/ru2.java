// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        IntSupplier jz9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            jz9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            jz9Var = new jz9(this.d);
        }
        su2 su2Var = new su2(s(), jz9Var, this.f, this.g, this.h, this.a);
        q(yu2Var, su2Var);
        return su2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            ei6.j(o40.i(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
