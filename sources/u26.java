// default package

import java.util.Collections;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class u26 implements kw3 {
    public final String a;
    public final int b;
    public final m28 c;
    public final ne1 d;
    public a7c e;
    public String f;
    public kq4 g;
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

    public u26(String str, int i) {
        this.a = str;
        this.b = i;
        m28 m28Var = new m28(1024);
        this.c = m28Var;
        byte[] bArr = m28Var.a;
        this.d = new ne1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // kw3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(m28 m28Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (m28Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    m28 m28Var2 = this.c;
                    ne1 ne1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | m28Var.A();
                        this.j = A;
                        if (A > m28Var2.a.length) {
                            m28Var2.K(A);
                            byte[] bArr = m28Var2.a;
                            ne1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            qmb.c();
                            return;
                        }
                        int min = Math.min(m28Var.a(), this.j - this.i);
                        m28Var.k(this.i, min, ne1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            ne1Var.l(0);
                            if (!ne1Var.e()) {
                                this.m = true;
                                int f2 = ne1Var.f(1);
                                int f3 = f2 == 1 ? ne1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw p28.a(null, null);
                                }
                                if (f2 == 1) {
                                    ne1Var.f((ne1Var.f(2) + 1) << 3);
                                }
                                if (!ne1Var.e()) {
                                    throw p28.a(null, null);
                                }
                                this.o = ne1Var.f(6);
                                int f4 = ne1Var.f(4);
                                int f5 = ne1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw p28.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (ne1Var.c << 3) + ne1Var.d;
                                    int b2 = ne1Var.b();
                                    h1 j = lo2.j(ne1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - ne1Var.b();
                                    ne1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    ne1Var.g(b3, bArr2);
                                    jq4 jq4Var = new jq4();
                                    jq4Var.a = this.f;
                                    jq4Var.r = pj7.n("video/mp2t");
                                    jq4Var.s = pj7.n("audio/mp4a-latm");
                                    jq4Var.k = this.v;
                                    jq4Var.M = this.u;
                                    jq4Var.O = this.s;
                                    jq4Var.v = Collections.singletonList(bArr2);
                                    jq4Var.d = this.a;
                                    jq4Var.f = this.b;
                                    kq4 kq4Var = new kq4(jq4Var);
                                    if (!kq4Var.equals(this.g)) {
                                        this.g = kq4Var;
                                        this.t = 1024000000 / kq4Var.P;
                                        this.e.g(kq4Var);
                                    }
                                } else {
                                    int b4 = ne1Var.b();
                                    h1 j2 = lo2.j(ne1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    ne1Var.n(ne1Var.f((ne1Var.f(2) + 1) << 3) - (b4 - ne1Var.b()));
                                }
                                int f6 = ne1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    ne1Var.n(8);
                                } else if (f6 == 1) {
                                    ne1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    ne1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        qmb.c();
                                        return;
                                    }
                                    ne1Var.n(1);
                                }
                                boolean e2 = ne1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = ne1Var.f((ne1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = ne1Var.e();
                                            this.r = (this.r << 8) + ne1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (ne1Var.e()) {
                                    ne1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw p28.a(null, null);
                            }
                            if (this.o != 0) {
                                throw p28.a(null, null);
                            }
                            if (this.p != 0) {
                                throw p28.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = ne1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (ne1Var.c << 3) + ne1Var.d;
                            if ((i4 & 7) == 0) {
                                m28Var2.N(i4 >> 3);
                            } else {
                                ne1Var.g(i3 << 3, m28Var2.a);
                                m28Var2.N(0);
                            }
                            this.e.e(i3, m28Var2);
                            x1f.p(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                ne1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = m28Var.A();
                    if ((A2 & nr7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (m28Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // kw3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // kw3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // kw3
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.e = n94Var.c0(nbcVar.d, 1);
        nbcVar.b();
        this.f = nbcVar.e;
    }

    @Override // kw3
    public final void e() {
    }

    @Override // kw3
    public final void f() {
    }
}
