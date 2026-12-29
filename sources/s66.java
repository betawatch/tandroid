// default package

import java.util.Collections;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class s66 implements zy3 {
    public final String a;
    public final int b;
    public final r88 c;
    public final pf1 d;
    public e0f e;
    public String f;
    public et4 g;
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

    public s66(String str, int i) {
        this.a = str;
        this.b = i;
        r88 r88Var = new r88(1024);
        this.c = r88Var;
        byte[] bArr = r88Var.a;
        this.d = new pf1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // zy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(r88 r88Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (r88Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    r88 r88Var2 = this.c;
                    pf1 pf1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | r88Var.A();
                        this.j = A;
                        if (A > r88Var2.a.length) {
                            r88Var2.K(A);
                            byte[] bArr = r88Var2.a;
                            pf1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            rfe.a();
                            return;
                        }
                        int min = Math.min(r88Var.a(), this.j - this.i);
                        r88Var.k(this.i, min, pf1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            pf1Var.l(0);
                            if (!pf1Var.e()) {
                                this.m = true;
                                int f2 = pf1Var.f(1);
                                int f3 = f2 == 1 ? pf1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw u88.a(null, null);
                                }
                                if (f2 == 1) {
                                    pf1Var.f((pf1Var.f(2) + 1) << 3);
                                }
                                if (!pf1Var.e()) {
                                    throw u88.a(null, null);
                                }
                                this.o = pf1Var.f(6);
                                int f4 = pf1Var.f(4);
                                int f5 = pf1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw u88.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (pf1Var.c << 3) + pf1Var.d;
                                    int b2 = pf1Var.b();
                                    g1 j = fp2.j(pf1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - pf1Var.b();
                                    pf1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    pf1Var.g(b3, bArr2);
                                    dt4 dt4Var = new dt4();
                                    dt4Var.a = this.f;
                                    dt4Var.r = xn7.n("video/mp2t");
                                    dt4Var.s = xn7.n("audio/mp4a-latm");
                                    dt4Var.k = this.v;
                                    dt4Var.M = this.u;
                                    dt4Var.O = this.s;
                                    dt4Var.v = Collections.singletonList(bArr2);
                                    dt4Var.d = this.a;
                                    dt4Var.f = this.b;
                                    et4 et4Var = new et4(dt4Var);
                                    if (!et4Var.equals(this.g)) {
                                        this.g = et4Var;
                                        this.t = 1024000000 / et4Var.P;
                                        this.e.g(et4Var);
                                    }
                                } else {
                                    int b4 = pf1Var.b();
                                    g1 j2 = fp2.j(pf1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    pf1Var.n(pf1Var.f((pf1Var.f(2) + 1) << 3) - (b4 - pf1Var.b()));
                                }
                                int f6 = pf1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    pf1Var.n(8);
                                } else if (f6 == 1) {
                                    pf1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    pf1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        rfe.a();
                                        return;
                                    }
                                    pf1Var.n(1);
                                }
                                boolean e2 = pf1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = pf1Var.f((pf1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = pf1Var.e();
                                            this.r = (this.r << 8) + pf1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (pf1Var.e()) {
                                    pf1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw u88.a(null, null);
                            }
                            if (this.o != 0) {
                                throw u88.a(null, null);
                            }
                            if (this.p != 0) {
                                throw u88.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = pf1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (pf1Var.c << 3) + pf1Var.d;
                            if ((i4 & 7) == 0) {
                                r88Var2.N(i4 >> 3);
                            } else {
                                pf1Var.g(i3 << 3, r88Var2.a);
                                r88Var2.N(0);
                            }
                            this.e.e(i3, r88Var2);
                            wyh.q(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                pf1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = r88Var.A();
                    if ((A2 & ex7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (r88Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // zy3
    public final void g() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // zy3
    public final void j(int i, long j) {
        this.l = j;
    }

    @Override // zy3
    public final void k(zb4 zb4Var, g5f g5fVar) {
        g5fVar.a();
        g5fVar.b();
        this.e = zb4Var.Z0(g5fVar.d, 1);
        g5fVar.b();
        this.f = g5fVar.e;
    }

    @Override // zy3
    public final void h() {
    }

    @Override // zy3
    public final void i() {
    }
}
