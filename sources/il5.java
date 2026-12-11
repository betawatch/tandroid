// default package

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class il5 implements la4 {
    public na4 b;
    public kd3 c;
    public xi2 d;
    public ln7 e;
    public int g;
    public long h;
    public int i;
    public final o58 a = new o58(16);
    public long j = -1;
    public byte f = 0;

    @Override // la4
    public final int b(ma4 ma4Var, e31 e31Var) {
        while (true) {
            byte b = this.f;
            if (b == 0) {
                int i = this.i;
                o58 o58Var = this.a;
                if (i == 0) {
                    if (!((kd3) ma4Var).c(o58Var.a, 0, 8, true)) {
                        na4 na4Var = this.b;
                        na4Var.getClass();
                        na4Var.B();
                        this.b.Q0(new yd0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    o58Var.N(0);
                    this.h = o58Var.C();
                    this.g = o58Var.m();
                }
                long j = this.h;
                if (j == 1) {
                    ((kd3) ma4Var).c(o58Var.a, 8, 8, false);
                    this.i += 8;
                    j = o58Var.G();
                    this.h = j;
                }
                if (this.g == 1836086884) {
                    long j2 = ((kd3) ma4Var).d;
                    this.j = j2;
                    long j3 = this.i;
                    an7 an7Var = new an7(0L, j2 - j3, -9223372036854775807L, j2, j - j3);
                    na4 na4Var2 = this.b;
                    na4Var2.getClass();
                    dac o0 = na4Var2.o0(1024, 4);
                    rr4 rr4Var = new rr4();
                    rr4Var.r = tl7.n("image/heic");
                    rr4Var.l = new kl7(an7Var);
                    gwb.v(rr4Var, o0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            } else if (b == 1) {
                ((kd3) ma4Var).l((int) (this.h - this.i), false);
                this.i = 0;
                this.f = (byte) 0;
            } else {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            return -1;
                        }
                        xpb.b();
                        return 0;
                    }
                    if (this.d == null || ma4Var != this.c) {
                        kd3 kd3Var = (kd3) ma4Var;
                        this.c = kd3Var;
                        this.d = new xi2(kd3Var, this.j);
                    }
                    ln7 ln7Var = this.e;
                    ln7Var.getClass();
                    int b2 = ln7Var.b(this.d, e31Var);
                    if (b2 == 1) {
                        e31Var.a += this.j;
                    }
                    return b2;
                }
                if (this.e == null) {
                    this.e = new ln7(zmb.B, 8);
                }
                xi2 xi2Var = new xi2((kd3) ma4Var, this.j);
                this.d = xi2Var;
                if (this.e.c(xi2Var)) {
                    ln7 ln7Var2 = this.e;
                    long j4 = this.j;
                    na4 na4Var3 = this.b;
                    na4Var3.getClass();
                    ln7Var2.f(new xi2(j4, na4Var3, (byte) 8));
                    this.f = (byte) 3;
                } else {
                    na4 na4Var4 = this.b;
                    na4Var4.getClass();
                    na4Var4.B();
                    this.b.Q0(new yd0(-9223372036854775807L));
                    this.f = (byte) 4;
                }
            }
        }
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        return jxe.a((kd3) ma4Var, true);
    }

    @Override // la4
    public final void d(long j, long j2) {
        if (j != 0) {
            if (this.f == 3) {
                ln7 ln7Var = this.e;
                ln7Var.getClass();
                ln7Var.d(j, j2);
                return;
            }
            return;
        }
        this.f = (byte) 0;
        this.i = 0;
        this.j = -1L;
        if (this.e != null) {
            this.e = null;
        }
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.b = na4Var;
    }

    @Override // la4
    public final void release() {
        ln7 ln7Var = this.e;
        if (ln7Var != null) {
            ln7Var.getClass();
            this.e = null;
        }
    }

    @Override // la4
    public final la4 a() {
        return this;
    }
}
