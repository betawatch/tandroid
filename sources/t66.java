// default package

import java.util.Collections;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class t66 implements dy3 {
    public final String a;
    public final int b;
    public final m88 c;
    public final jf1 d;
    public wec e;
    public String f;
    public is4 g;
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

    public t66(String str, int i) {
        this.a = str;
        this.b = i;
        m88 m88Var = new m88(1024);
        this.c = m88Var;
        byte[] bArr = m88Var.a;
        this.d = new jf1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // dy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(m88 m88Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (m88Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    m88 m88Var2 = this.c;
                    jf1 jf1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | m88Var.A();
                        this.j = A;
                        if (A > m88Var2.a.length) {
                            m88Var2.K(A);
                            byte[] bArr = m88Var2.a;
                            jf1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            cub.a();
                            return;
                        }
                        int min = Math.min(m88Var.a(), this.j - this.i);
                        m88Var.k(this.i, min, jf1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            jf1Var.l(0);
                            if (!jf1Var.e()) {
                                this.m = true;
                                int f2 = jf1Var.f(1);
                                int f3 = f2 == 1 ? jf1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw p88.a(null, null);
                                }
                                if (f2 == 1) {
                                    jf1Var.f((jf1Var.f(2) + 1) << 3);
                                }
                                if (!jf1Var.e()) {
                                    throw p88.a(null, null);
                                }
                                this.o = jf1Var.f(6);
                                int f4 = jf1Var.f(4);
                                int f5 = jf1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw p88.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (jf1Var.c << 3) + jf1Var.d;
                                    int b2 = jf1Var.b();
                                    h1 j = sp2.j(jf1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - jf1Var.b();
                                    jf1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    jf1Var.g(b3, bArr2);
                                    hs4 hs4Var = new hs4();
                                    hs4Var.a = this.f;
                                    hs4Var.r = yn7.n("video/mp2t");
                                    hs4Var.s = yn7.n("audio/mp4a-latm");
                                    hs4Var.k = this.v;
                                    hs4Var.M = this.u;
                                    hs4Var.O = this.s;
                                    hs4Var.v = Collections.singletonList(bArr2);
                                    hs4Var.d = this.a;
                                    hs4Var.f = this.b;
                                    is4 is4Var = new is4(hs4Var);
                                    if (!is4Var.equals(this.g)) {
                                        this.g = is4Var;
                                        this.t = 1024000000 / is4Var.P;
                                        this.e.g(is4Var);
                                    }
                                } else {
                                    int b4 = jf1Var.b();
                                    h1 j2 = sp2.j(jf1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    jf1Var.n(jf1Var.f((jf1Var.f(2) + 1) << 3) - (b4 - jf1Var.b()));
                                }
                                int f6 = jf1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    jf1Var.n(8);
                                } else if (f6 == 1) {
                                    jf1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    jf1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        cub.a();
                                        return;
                                    }
                                    jf1Var.n(1);
                                }
                                boolean e2 = jf1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = jf1Var.f((jf1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = jf1Var.e();
                                            this.r = (this.r << 8) + jf1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (jf1Var.e()) {
                                    jf1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw p88.a(null, null);
                            }
                            if (this.o != 0) {
                                throw p88.a(null, null);
                            }
                            if (this.p != 0) {
                                throw p88.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = jf1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (jf1Var.c << 3) + jf1Var.d;
                            if ((i4 & 7) == 0) {
                                m88Var2.N(i4 >> 3);
                            } else {
                                jf1Var.g(i3 << 3, m88Var2.a);
                                m88Var2.N(0);
                            }
                            this.e.e(i3, m88Var2);
                            uaf.p(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                jf1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = m88Var.A();
                    if ((A2 & xw7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (m88Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // dy3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // dy3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // dy3
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.e = bb4Var.r0(ljcVar.d, 1);
        ljcVar.b();
        this.f = ljcVar.e;
    }

    @Override // dy3
    public final void e() {
    }

    @Override // dy3
    public final void f() {
    }
}
