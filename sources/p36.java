// default package

import java.util.Collections;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class p36 implements ex3 {
    public final String a;
    public final int b;
    public final d38 c;
    public final af1 d;
    public v7c e;
    public String f;
    public er4 g;
    public byte h;
    public int i;
    public int j;
    public short k;
    public long l;
    public boolean m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public long r;
    public int s;
    public long t;
    public int u;
    public String v;

    public p36(String str, int i) {
        this.a = str;
        this.b = i;
        d38 d38Var = new d38(1024);
        this.c = d38Var;
        byte[] bArr = d38Var.a;
        this.d = new af1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // ex3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(d38 d38Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (d38Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    d38 d38Var2 = this.c;
                    af1 af1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | d38Var.A();
                        this.j = A;
                        if (A > d38Var2.a.length) {
                            d38Var2.K(A);
                            byte[] bArr = d38Var2.a;
                            af1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            knb.c();
                            return;
                        }
                        int min = Math.min(d38Var.a(), this.j - this.i);
                        d38Var.k(this.i, min, af1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            af1Var.l(0);
                            if (!af1Var.e()) {
                                this.m = true;
                                int f2 = af1Var.f(1);
                                int f3 = f2 == 1 ? af1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw g38.a(null, null);
                                }
                                if (f2 == 1) {
                                    af1Var.f((af1Var.f(2) + 1) << 3);
                                }
                                if (!af1Var.e()) {
                                    throw g38.a(null, null);
                                }
                                this.o = af1Var.f(6);
                                int f4 = af1Var.f(4);
                                int f5 = af1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw g38.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (af1Var.c << 3) + af1Var.d;
                                    int b2 = af1Var.b();
                                    h1 j = zo2.j(af1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - af1Var.b();
                                    af1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    af1Var.g(b3, bArr2);
                                    dr4 dr4Var = new dr4();
                                    dr4Var.a = this.f;
                                    dr4Var.r = jk7.n("video/mp2t");
                                    dr4Var.s = jk7.n("audio/mp4a-latm");
                                    dr4Var.k = this.v;
                                    dr4Var.M = this.u;
                                    dr4Var.O = this.s;
                                    dr4Var.v = Collections.singletonList(bArr2);
                                    dr4Var.d = this.a;
                                    dr4Var.f = this.b;
                                    er4 er4Var = new er4(dr4Var);
                                    if (!er4Var.equals(this.g)) {
                                        this.g = er4Var;
                                        this.t = 1024000000 / er4Var.P;
                                        this.e.g(er4Var);
                                    }
                                } else {
                                    int b4 = af1Var.b();
                                    h1 j2 = zo2.j(af1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    af1Var.n(af1Var.f((af1Var.f(2) + 1) << 3) - (b4 - af1Var.b()));
                                }
                                int f6 = af1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    af1Var.n(8);
                                } else if (f6 == 1) {
                                    af1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    af1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        knb.c();
                                        return;
                                    }
                                    af1Var.n(1);
                                }
                                boolean e2 = af1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = af1Var.f((af1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = af1Var.e();
                                            this.r = (this.r << 8) + af1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (af1Var.e()) {
                                    af1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw g38.a(null, null);
                            }
                            if (this.o != 0) {
                                throw g38.a(null, null);
                            }
                            if (this.p != 0) {
                                throw g38.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = af1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (af1Var.c << 3) + af1Var.d;
                            if ((i4 & 7) == 0) {
                                d38Var2.N(i4 >> 3);
                            } else {
                                af1Var.g(i3 << 3, d38Var2.a);
                                d38Var2.N(0);
                            }
                            this.e.e(i3, d38Var2);
                            v2f.p(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                af1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = d38Var.A();
                    if ((A2 & es7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (d38Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // ex3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // ex3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // ex3
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.e = ha4Var.e0(jccVar.d, 1);
        jccVar.b();
        this.f = jccVar.e;
    }

    @Override // ex3
    public final void e() {
    }

    @Override // ex3
    public final void f() {
    }
}
