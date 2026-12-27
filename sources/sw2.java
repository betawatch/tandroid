// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class sw2 extends lw2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final tw2 v(zw2 zw2Var) {
        IntSupplier j7aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            j7aVar = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            j7aVar = new j7a(this.d);
        }
        tw2 tw2Var = new tw2(s(), j7aVar, this.f, this.g, this.h, this.a);
        q(zw2Var, tw2Var);
        return tw2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            no6.j(w50.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
