// default package

import java.util.Collections;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mb6 implements x04 {
    public final String a;
    public final int b;
    public final jd8 c;
    public final eg1 d;
    public rkc e;
    public String f;
    public ew4 g;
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

    public mb6(String str, int i) {
        this.a = str;
        this.b = i;
        jd8 jd8Var = new jd8(1024);
        this.c = jd8Var;
        byte[] bArr = jd8Var.a;
        this.d = new eg1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // x04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(jd8 jd8Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (jd8Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    jd8 jd8Var2 = this.c;
                    eg1 eg1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | jd8Var.A();
                        this.j = A;
                        if (A > jd8Var2.a.length) {
                            jd8Var2.K(A);
                            byte[] bArr = jd8Var2.a;
                            eg1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            wzb.a();
                            return;
                        }
                        int min = Math.min(jd8Var.a(), this.j - this.i);
                        jd8Var.k(this.i, min, eg1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            eg1Var.l(0);
                            if (!eg1Var.e()) {
                                this.m = true;
                                int f2 = eg1Var.f(1);
                                int f3 = f2 == 1 ? eg1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw md8.a(null, null);
                                }
                                if (f2 == 1) {
                                    eg1Var.f((eg1Var.f(2) + 1) << 3);
                                }
                                if (!eg1Var.e()) {
                                    throw md8.a(null, null);
                                }
                                this.o = eg1Var.f(6);
                                int f4 = eg1Var.f(4);
                                int f5 = eg1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw md8.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (eg1Var.c << 3) + eg1Var.d;
                                    int b2 = eg1Var.b();
                                    g1 j = yq2.j(eg1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - eg1Var.b();
                                    eg1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    eg1Var.g(b3, bArr2);
                                    dw4 dw4Var = new dw4();
                                    dw4Var.a = this.f;
                                    dw4Var.r = ns7.n("video/mp2t");
                                    dw4Var.s = ns7.n("audio/mp4a-latm");
                                    dw4Var.k = this.v;
                                    dw4Var.M = this.u;
                                    dw4Var.O = this.s;
                                    dw4Var.v = Collections.singletonList(bArr2);
                                    dw4Var.d = this.a;
                                    dw4Var.f = this.b;
                                    ew4 ew4Var = new ew4(dw4Var);
                                    if (!ew4Var.equals(this.g)) {
                                        this.g = ew4Var;
                                        this.t = 1024000000 / ew4Var.P;
                                        this.e.g(ew4Var);
                                    }
                                } else {
                                    int b4 = eg1Var.b();
                                    g1 j2 = yq2.j(eg1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    eg1Var.n(eg1Var.f((eg1Var.f(2) + 1) << 3) - (b4 - eg1Var.b()));
                                }
                                int f6 = eg1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    eg1Var.n(8);
                                } else if (f6 == 1) {
                                    eg1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    eg1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        wzb.a();
                                        return;
                                    }
                                    eg1Var.n(1);
                                }
                                boolean e2 = eg1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = eg1Var.f((eg1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = eg1Var.e();
                                            this.r = (this.r << 8) + eg1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (eg1Var.e()) {
                                    eg1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw md8.a(null, null);
                            }
                            if (this.o != 0) {
                                throw md8.a(null, null);
                            }
                            if (this.p != 0) {
                                throw md8.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = eg1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (eg1Var.c << 3) + eg1Var.d;
                            if ((i4 & 7) == 0) {
                                jd8Var2.N(i4 >> 3);
                            } else {
                                eg1Var.g(i3 << 3, jd8Var2.a);
                                jd8Var2.N(0);
                            }
                            this.e.e(i3, jd8Var2);
                            nif.q(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                eg1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = jd8Var.A();
                    if ((A2 & v18.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (jd8Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // x04
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // x04
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // x04
    public final void h(re4 re4Var, mpc mpcVar) {
        mpcVar.a();
        mpcVar.b();
        this.e = re4Var.I1(mpcVar.d, 1);
        mpcVar.b();
        this.f = mpcVar.e;
    }

    @Override // x04
    public final void e() {
    }

    @Override // x04
    public final void f() {
    }
}
