// default package

import java.util.Collections;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class p66 implements yy3 {
    public final String a;
    public final int b;
    public final z68 c;
    public final of1 d;
    public axe e;
    public String f;
    public dt4 g;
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

    public p66(String str, int i) {
        this.a = str;
        this.b = i;
        z68 z68Var = new z68(1024);
        this.c = z68Var;
        byte[] bArr = z68Var.a;
        this.d = new of1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // yy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(z68 z68Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (z68Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    z68 z68Var2 = this.c;
                    of1 of1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | z68Var.A();
                        this.j = A;
                        if (A > z68Var2.a.length) {
                            z68Var2.K(A);
                            byte[] bArr = z68Var2.a;
                            of1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            vce.a();
                            return;
                        }
                        int min = Math.min(z68Var.a(), this.j - this.i);
                        z68Var.k(this.i, min, of1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            of1Var.l(0);
                            if (!of1Var.e()) {
                                this.m = true;
                                int f2 = of1Var.f(1);
                                int f3 = f2 == 1 ? of1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw c78.a(null, null);
                                }
                                if (f2 == 1) {
                                    of1Var.f((of1Var.f(2) + 1) << 3);
                                }
                                if (!of1Var.e()) {
                                    throw c78.a(null, null);
                                }
                                this.o = of1Var.f(6);
                                int f4 = of1Var.f(4);
                                int f5 = of1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw c78.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (of1Var.c << 3) + of1Var.d;
                                    int b2 = of1Var.b();
                                    g1 j = ep2.j(of1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - of1Var.b();
                                    of1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    of1Var.g(b3, bArr2);
                                    ct4 ct4Var = new ct4();
                                    ct4Var.a = this.f;
                                    ct4Var.r = sm7.n("video/mp2t");
                                    ct4Var.s = sm7.n("audio/mp4a-latm");
                                    ct4Var.k = this.v;
                                    ct4Var.M = this.u;
                                    ct4Var.O = this.s;
                                    ct4Var.v = Collections.singletonList(bArr2);
                                    ct4Var.d = this.a;
                                    ct4Var.f = this.b;
                                    dt4 dt4Var = new dt4(ct4Var);
                                    if (!dt4Var.equals(this.g)) {
                                        this.g = dt4Var;
                                        this.t = 1024000000 / dt4Var.P;
                                        this.e.g(dt4Var);
                                    }
                                } else {
                                    int b4 = of1Var.b();
                                    g1 j2 = ep2.j(of1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    of1Var.n(of1Var.f((of1Var.f(2) + 1) << 3) - (b4 - of1Var.b()));
                                }
                                int f6 = of1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    of1Var.n(8);
                                } else if (f6 == 1) {
                                    of1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    of1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        vce.a();
                                        return;
                                    }
                                    of1Var.n(1);
                                }
                                boolean e2 = of1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = of1Var.f((of1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = of1Var.e();
                                            this.r = (this.r << 8) + of1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (of1Var.e()) {
                                    of1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw c78.a(null, null);
                            }
                            if (this.o != 0) {
                                throw c78.a(null, null);
                            }
                            if (this.p != 0) {
                                throw c78.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = of1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (of1Var.c << 3) + of1Var.d;
                            if ((i4 & 7) == 0) {
                                z68Var2.N(i4 >> 3);
                            } else {
                                of1Var.g(i3 << 3, z68Var2.a);
                                z68Var2.N(0);
                            }
                            this.e.e(i3, z68Var2);
                            evh.q(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                of1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = z68Var.A();
                    if ((A2 & yv7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (z68Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // yy3
    public final void g() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // yy3
    public final void j(int i, long j) {
        this.l = j;
    }

    @Override // yy3
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.e = yb4Var.X0(o1fVar.d, 1);
        o1fVar.b();
        this.f = o1fVar.e;
    }

    @Override // yy3
    public final void h() {
    }

    @Override // yy3
    public final void i() {
    }
}
