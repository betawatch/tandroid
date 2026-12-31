// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ps2 extends is2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final qs2 v(oh2 oh2Var) {
        IntSupplier tu9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            tu9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            tu9Var = new tu9(this.d);
        }
        qs2 qs2Var = new qs2(s(), tu9Var, this.f, this.g, this.h, this.a);
        q(oh2Var, qs2Var);
        return qs2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            qf6.j(c50.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
