// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class eu2 extends xt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final fu2 v(bl2 bl2Var) {
        IntSupplier yy9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            yy9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            yy9Var = new yy9(this.d);
        }
        fu2 fu2Var = new fu2(s(), yy9Var, this.f, this.g, this.h, this.a);
        q(bl2Var, fu2Var);
        return fu2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            ji6.l(h50.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
