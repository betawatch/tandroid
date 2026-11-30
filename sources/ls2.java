// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ls2 extends es2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final ms2 v(ss2 ss2Var) {
        IntSupplier ys9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            ys9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            ys9Var = new ys9(this.d);
        }
        ms2 ms2Var = new ms2(s(), ys9Var, this.f, this.g, this.h, this.a);
        q(ss2Var, ms2Var);
        return ms2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            kr5.i(b00.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
