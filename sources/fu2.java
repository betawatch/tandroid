// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class fu2 extends yt2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final gu2 v(cl2 cl2Var) {
        IntSupplier r0aVar;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            r0aVar = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            r0aVar = new r0a(this.d);
        }
        gu2 gu2Var = new gu2(s(), r0aVar, this.f, this.g, this.h, this.a);
        q(cl2Var, gu2Var);
        return gu2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            ej6.j(h50.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
