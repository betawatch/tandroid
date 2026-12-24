// default package

import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class tm5 implements za4 {
    public bb4 b;
    public sd3 c;
    public jj2 d;
    public qp7 e;
    public int g;
    public long h;
    public int i;
    public final m88 a = new m88(16);
    public long j = -1;
    public byte f = 0;

    @Override // za4
    public final int b(ab4 ab4Var, b31 b31Var) {
        while (true) {
            byte b = this.f;
            if (b == 0) {
                int i = this.i;
                m88 m88Var = this.a;
                if (i == 0) {
                    if (!((sd3) ab4Var).c(m88Var.a, 0, 8, true)) {
                        bb4 bb4Var = this.b;
                        bb4Var.getClass();
                        bb4Var.j0();
                        this.b.u0(new zd0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    m88Var.N(0);
                    this.h = m88Var.C();
                    this.g = m88Var.m();
                }
                long j = this.h;
                if (j == 1) {
                    ((sd3) ab4Var).c(m88Var.a, 8, 8, false);
                    this.i += 8;
                    j = m88Var.G();
                    this.h = j;
                }
                if (this.g == 1836086884) {
                    long j2 = ((sd3) ab4Var).d;
                    this.j = j2;
                    long j3 = this.i;
                    fp7 fp7Var = new fp7(0L, j2 - j3, -9223372036854775807L, j2, j - j3);
                    bb4 bb4Var2 = this.b;
                    bb4Var2.getClass();
                    wec r0 = bb4Var2.r0(1024, 4);
                    hs4 hs4Var = new hs4();
                    hs4Var.r = yn7.n("image/heic");
                    hs4Var.l = new pn7(fp7Var);
                    m0c.v(hs4Var, r0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            } else if (b == 1) {
                ((sd3) ab4Var).m((int) (this.h - this.i), false);
                this.i = 0;
                this.f = (byte) 0;
            } else {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            return -1;
                        }
                        cub.a();
                        return 0;
                    }
                    if (this.d == null || ab4Var != this.c) {
                        sd3 sd3Var = (sd3) ab4Var;
                        this.c = sd3Var;
                        this.d = new jj2(sd3Var, this.j);
                    }
                    qp7 qp7Var = this.e;
                    qp7Var.getClass();
                    int b2 = qp7Var.b(this.d, b31Var);
                    if (b2 == 1) {
                        b31Var.a += this.j;
                    }
                    return b2;
                }
                if (this.e == null) {
                    this.e = new qp7(drb.B, 8);
                }
                jj2 jj2Var = new jj2((sd3) ab4Var, this.j);
                this.d = jj2Var;
                if (this.e.c(jj2Var)) {
                    qp7 qp7Var2 = this.e;
                    long j4 = this.j;
                    bb4 bb4Var3 = this.b;
                    bb4Var3.getClass();
                    qp7Var2.f(new jj2(j4, bb4Var3, (byte) 9));
                    this.f = (byte) 3;
                } else {
                    bb4 bb4Var4 = this.b;
                    bb4Var4.getClass();
                    bb4Var4.j0();
                    this.b.u0(new zd0(-9223372036854775807L));
                    this.f = (byte) 4;
                }
            }
        }
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        return u2f.a((sd3) ab4Var, true);
    }

    @Override // za4
    public final void d(long j, long j2) {
        if (j != 0) {
            if (this.f == 3) {
                qp7 qp7Var = this.e;
                qp7Var.getClass();
                qp7Var.d(j, j2);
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

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.b = bb4Var;
    }

    @Override // za4
    public final void release() {
        qp7 qp7Var = this.e;
        if (qp7Var != null) {
            qp7Var.getClass();
            this.e = null;
        }
    }

    @Override // za4
    public final za4 a() {
        return this;
    }
}
