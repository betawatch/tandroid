// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        IntSupplier mz9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            mz9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            mz9Var = new mz9(this.d);
        }
        su2 su2Var = new su2(s(), mz9Var, this.f, this.g, this.h, this.a);
        q(yu2Var, su2Var);
        return su2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            gi6.j(o40.i(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
