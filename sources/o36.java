// default package

import java.util.Collections;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class o36 implements dx3 {
    public final String a;
    public final int b;
    public final d38 c;
    public final ze1 d;
    public v7c e;
    public String f;
    public dr4 g;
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

    public o36(String str, int i) {
        this.a = str;
        this.b = i;
        d38 d38Var = new d38(1024);
        this.c = d38Var;
        byte[] bArr = d38Var.a;
        this.d = new ze1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // dx3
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
                    ze1 ze1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | d38Var.A();
                        this.j = A;
                        if (A > d38Var2.a.length) {
                            d38Var2.K(A);
                            byte[] bArr = d38Var2.a;
                            ze1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            knb.c();
                            return;
                        }
                        int min = Math.min(d38Var.a(), this.j - this.i);
                        d38Var.k(this.i, min, ze1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            ze1Var.l(0);
                            if (!ze1Var.e()) {
                                this.m = true;
                                int f2 = ze1Var.f(1);
                                int f3 = f2 == 1 ? ze1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw g38.a(null, null);
                                }
                                if (f2 == 1) {
                                    ze1Var.f((ze1Var.f(2) + 1) << 3);
                                }
                                if (!ze1Var.e()) {
                                    throw g38.a(null, null);
                                }
                                this.o = ze1Var.f(6);
                                int f4 = ze1Var.f(4);
                                int f5 = ze1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw g38.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (ze1Var.c << 3) + ze1Var.d;
                                    int b2 = ze1Var.b();
                                    h1 j = yo2.j(ze1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - ze1Var.b();
                                    ze1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    ze1Var.g(b3, bArr2);
                                    cr4 cr4Var = new cr4();
                                    cr4Var.a = this.f;
                                    cr4Var.r = jk7.n("video/mp2t");
                                    cr4Var.s = jk7.n("audio/mp4a-latm");
                                    cr4Var.k = this.v;
                                    cr4Var.M = this.u;
                                    cr4Var.O = this.s;
                                    cr4Var.v = Collections.singletonList(bArr2);
                                    cr4Var.d = this.a;
                                    cr4Var.f = this.b;
                                    dr4 dr4Var = new dr4(cr4Var);
                                    if (!dr4Var.equals(this.g)) {
                                        this.g = dr4Var;
                                        this.t = 1024000000 / dr4Var.P;
                                        this.e.g(dr4Var);
                                    }
                                } else {
                                    int b4 = ze1Var.b();
                                    h1 j2 = yo2.j(ze1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    ze1Var.n(ze1Var.f((ze1Var.f(2) + 1) << 3) - (b4 - ze1Var.b()));
                                }
                                int f6 = ze1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    ze1Var.n(8);
                                } else if (f6 == 1) {
                                    ze1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    ze1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        knb.c();
                                        return;
                                    }
                                    ze1Var.n(1);
                                }
                                boolean e2 = ze1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = ze1Var.f((ze1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = ze1Var.e();
                                            this.r = (this.r << 8) + ze1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (ze1Var.e()) {
                                    ze1Var.n(8);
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
                                f = ze1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (ze1Var.c << 3) + ze1Var.d;
                            if ((i4 & 7) == 0) {
                                d38Var2.N(i4 >> 3);
                            } else {
                                ze1Var.g(i3 << 3, d38Var2.a);
                                d38Var2.N(0);
                            }
                            this.e.e(i3, d38Var2);
                            w2f.p(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                ze1Var.n((int) this.r);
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

    @Override // dx3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // dx3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // dx3
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.e = ha4Var.e0(jccVar.d, 1);
        jccVar.b();
        this.f = jccVar.e;
    }

    @Override // dx3
    public final void e() {
    }

    @Override // dx3
    public final void f() {
    }
}
