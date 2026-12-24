// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class pu2 extends ju2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final qu2 v(wu2 wu2Var) {
        IntSupplier i1aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            i1aVar = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            i1aVar = new i1a(this.d);
        }
        qu2 qu2Var = new qu2(s(), i1aVar, this.f, this.g, this.h, this.a);
        q(wu2Var, qu2Var);
        return qu2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            vi6.i(o40.i(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
