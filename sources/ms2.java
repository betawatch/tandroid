// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ms2 extends fs2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final ns2 v(ts2 ts2Var) {
        IntSupplier fu9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            fu9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            fu9Var = new fu9(this.d);
        }
        ns2 ns2Var = new ns2(s(), fu9Var, this.f, this.g, this.h, this.a);
        q(ts2Var, ns2Var);
        return ns2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            wd6.i(b00.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
