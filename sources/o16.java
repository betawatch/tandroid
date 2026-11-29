// default package

import java.util.Collections;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class o16 implements fw3 {
    public final String a;
    public final int b;
    public final n08 c;
    public final ze1 d;
    public y4c e;
    public String f;
    public np4 g;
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

    public o16(String str, int i) {
        this.a = str;
        this.b = i;
        n08 n08Var = new n08(1024);
        this.c = n08Var;
        byte[] bArr = n08Var.a;
        this.d = new ze1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // fw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(n08 n08Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (n08Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    n08 n08Var2 = this.c;
                    ze1 ze1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | n08Var.A();
                        this.j = A;
                        if (A > n08Var2.a.length) {
                            n08Var2.K(A);
                            byte[] bArr = n08Var2.a;
                            ze1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            okb.c();
                            return;
                        }
                        int min = Math.min(n08Var.a(), this.j - this.i);
                        n08Var.k(this.i, min, ze1Var.b);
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
                                    throw q08.a(null, null);
                                }
                                if (f2 == 1) {
                                    ze1Var.f((ze1Var.f(2) + 1) << 3);
                                }
                                if (!ze1Var.e()) {
                                    throw q08.a(null, null);
                                }
                                this.o = ze1Var.f(6);
                                int f4 = ze1Var.f(4);
                                int f5 = ze1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw q08.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (ze1Var.c << 3) + ze1Var.d;
                                    int b2 = ze1Var.b();
                                    h1 j = po2.j(ze1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - ze1Var.b();
                                    ze1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    ze1Var.g(b3, bArr2);
                                    mp4 mp4Var = new mp4();
                                    mp4Var.a = this.f;
                                    mp4Var.r = hi7.n("video/mp2t");
                                    mp4Var.s = hi7.n("audio/mp4a-latm");
                                    mp4Var.k = this.v;
                                    mp4Var.M = this.u;
                                    mp4Var.O = this.s;
                                    mp4Var.v = Collections.singletonList(bArr2);
                                    mp4Var.d = this.a;
                                    mp4Var.f = this.b;
                                    np4 np4Var = new np4(mp4Var);
                                    if (!np4Var.equals(this.g)) {
                                        this.g = np4Var;
                                        this.t = 1024000000 / np4Var.P;
                                        this.e.g(np4Var);
                                    }
                                } else {
                                    int b4 = ze1Var.b();
                                    h1 j2 = po2.j(ze1Var, true);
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
                                        okb.c();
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
                                throw q08.a(null, null);
                            }
                            if (this.o != 0) {
                                throw q08.a(null, null);
                            }
                            if (this.p != 0) {
                                throw q08.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = ze1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (ze1Var.c << 3) + ze1Var.d;
                            if ((i4 & 7) == 0) {
                                n08Var2.N(i4 >> 3);
                            } else {
                                ze1Var.g(i3 << 3, n08Var2.a);
                                n08Var2.N(0);
                            }
                            this.e.e(i3, n08Var2);
                            kze.p(this.l != -9223372036854775807L);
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
                    ?? A2 = n08Var.A();
                    if ((A2 & op7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (n08Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // fw3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // fw3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // fw3
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.e = j94Var.e0(m9cVar.d, 1);
        m9cVar.b();
        this.f = m9cVar.e;
    }

    @Override // fw3
    public final void e() {
    }

    @Override // fw3
    public final void f() {
    }
}
