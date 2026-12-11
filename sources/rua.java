// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rua implements la4 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public na4 f;
    public dac g;

    public rua(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // la4
    public final int b(ma4 ma4Var, e31 e31Var) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            xpb.b();
            return 0;
        }
        dac dacVar = this.g;
        dacVar.getClass();
        int f = dacVar.f(ma4Var, 1024, true);
        if (f != -1) {
            this.d += f;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        int i = this.b;
        int i2 = this.a;
        g5f.p((i2 == -1 || i == -1) ? false : true);
        o58 o58Var = new o58(i);
        ((kd3) ma4Var).d(o58Var.a, 0, i, false);
        return o58Var.H() == i2;
    }

    @Override // la4
    public final void d(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.f = na4Var;
        dac o0 = na4Var.o0(1024, 4);
        this.g = o0;
        rr4 rr4Var = new rr4();
        String str = this.c;
        rr4Var.r = tl7.n(str);
        rr4Var.s = tl7.n(str);
        gwb.v(rr4Var, o0);
        this.f.B();
        this.f.Q0(new tua());
        this.e = (byte) 1;
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
