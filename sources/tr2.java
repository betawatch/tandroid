// default package

import java.util.function.IntSupplier;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class tr2 extends mr2 {
    public int d;
    public IntSupplier e;
    public int f;
    public int g;
    public Integer h;

    public final void u() {
        this.h = 25;
    }

    public final ur2 v(qg2 qg2Var) {
        IntSupplier kq9Var;
        IntSupplier intSupplier = this.e;
        if (intSupplier != null) {
            kq9Var = intSupplier;
        } else {
            int i = this.d;
            r(i >= this.f && i <= this.g, Integer.valueOf(i));
            kq9Var = new kq9(this.d);
        }
        ur2 ur2Var = new ur2(s(), kq9Var, this.f, this.g, this.h, this.a);
        q(qg2Var, ur2Var);
        return ur2Var;
    }

    public final void w(int i) {
        this.d = i;
        this.e = null;
    }

    public final void x(int i, int i2) {
        if (i > i2) {
            ld6.l(b50.h(i, i2, "range ", ".."));
        } else {
            this.f = i;
            this.g = i2;
        }
    }
}
