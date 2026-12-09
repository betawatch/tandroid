// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class gu2 extends au2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final hu2 v(ou2 ou2Var) {
        IntSupplier ny9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            ny9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            ny9Var = new ny9(this.d);
        }
        hu2 hu2Var = new hu2(s(), ny9Var, this.f, this.g, this.h, this.a);
        q(ou2Var, hu2Var);
        return hu2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            jh6.j(k10.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
