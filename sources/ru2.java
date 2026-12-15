// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        IntSupplier pz9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            pz9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            pz9Var = new pz9(this.d);
        }
        su2 su2Var = new su2(s(), pz9Var, this.f, this.g, this.h, this.a);
        q(yu2Var, su2Var);
        return su2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            ji6.j(o40.i(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
