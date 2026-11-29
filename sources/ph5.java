// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ph5 implements h94 {
    public j94 b;
    public kc3 c;
    public gi2 d;
    public dk7 e;
    public int g;
    public long h;
    public int i;
    public final n08 a = new n08(16);
    public long j = -1;
    public byte f = 0;

    @Override // h94
    public final int b(i94 i94Var, v21 v21Var) {
        while (true) {
            byte b = this.f;
            if (b == 0) {
                int i = this.i;
                n08 n08Var = this.a;
                if (i == 0) {
                    if (!((kc3) i94Var).c(n08Var.a, 0, 8, true)) {
                        j94 j94Var = this.b;
                        j94Var.getClass();
                        j94Var.B();
                        this.b.m0(new qd0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    n08Var.N(0);
                    this.h = n08Var.C();
                    this.g = n08Var.m();
                }
                long j = this.h;
                if (j == 1) {
                    ((kc3) i94Var).c(n08Var.a, 8, 8, false);
                    this.i += 8;
                    j = n08Var.G();
                    this.h = j;
                }
                if (this.g == 1836086884) {
                    long j2 = ((kc3) i94Var).d;
                    this.j = j2;
                    long j3 = this.i;
                    sj7 sj7Var = new sj7(0L, j2 - j3, -9223372036854775807L, j2, j - j3);
                    j94 j94Var2 = this.b;
                    j94Var2.getClass();
                    y4c e0 = j94Var2.e0(1024, 4);
                    mp4 mp4Var = new mp4();
                    mp4Var.r = hi7.n("image/heic");
                    mp4Var.l = new yh7(sj7Var);
                    yqb.v(mp4Var, e0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            } else if (b == 1) {
                ((kc3) i94Var).m((int) (this.h - this.i), false);
                this.i = 0;
                this.f = (byte) 0;
            } else {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            return -1;
                        }
                        okb.c();
                        return 0;
                    }
                    if (this.d == null || i94Var != this.c) {
                        kc3 kc3Var = (kc3) i94Var;
                        this.c = kc3Var;
                        this.d = new gi2(kc3Var, this.j);
                    }
                    dk7 dk7Var = this.e;
                    dk7Var.getClass();
                    int b2 = dk7Var.b(this.d, v21Var);
                    if (b2 == 1) {
                        v21Var.a += this.j;
                    }
                    return b2;
                }
                if (this.e == null) {
                    this.e = new dk7(qhb.B, 8);
                }
                gi2 gi2Var = new gi2((kc3) i94Var, this.j);
                this.d = gi2Var;
                if (this.e.c(gi2Var)) {
                    dk7 dk7Var2 = this.e;
                    long j4 = this.j;
                    j94 j94Var3 = this.b;
                    j94Var3.getClass();
                    dk7Var2.f(new gi2(j4, j94Var3, (byte) 7));
                    this.f = (byte) 3;
                } else {
                    j94 j94Var4 = this.b;
                    j94Var4.getClass();
                    j94Var4.B();
                    this.b.m0(new qd0(-9223372036854775807L));
                    this.f = (byte) 4;
                }
            }
        }
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        return qre.a((kc3) i94Var, true);
    }

    @Override // h94
    public final void d(long j, long j2) {
        if (j != 0) {
            if (this.f == 3) {
                dk7 dk7Var = this.e;
                dk7Var.getClass();
                dk7Var.d(j, j2);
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

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        this.b = j94Var;
    }

    @Override // h94
    public final void release() {
        dk7 dk7Var = this.e;
        if (dk7Var != null) {
            dk7Var.getClass();
            this.e = null;
        }
    }

    @Override // h94
    public final h94 a() {
        return this;
    }
}
