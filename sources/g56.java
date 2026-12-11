// default package

import java.util.Collections;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class g56 implements lx3 {
    public final String a;
    public final int b;
    public final o58 c;
    public final jf1 d;
    public dac e;
    public String f;
    public sr4 g;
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

    public g56(String str, int i) {
        this.a = str;
        this.b = i;
        o58 o58Var = new o58(1024);
        this.c = o58Var;
        byte[] bArr = o58Var.a;
        this.d = new jf1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // lx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(o58 o58Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (o58Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    o58 o58Var2 = this.c;
                    jf1 jf1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | o58Var.A();
                        this.j = A;
                        if (A > o58Var2.a.length) {
                            o58Var2.K(A);
                            byte[] bArr = o58Var2.a;
                            jf1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            xpb.b();
                            return;
                        }
                        int min = Math.min(o58Var.a(), this.j - this.i);
                        o58Var.k(this.i, min, jf1Var.b);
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
                                    throw r58.a(null, null);
                                }
                                if (f2 == 1) {
                                    jf1Var.f((jf1Var.f(2) + 1) << 3);
                                }
                                if (!jf1Var.e()) {
                                    throw r58.a(null, null);
                                }
                                this.o = jf1Var.f(6);
                                int f4 = jf1Var.f(4);
                                int f5 = jf1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw r58.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (jf1Var.c << 3) + jf1Var.d;
                                    int b2 = jf1Var.b();
                                    h1 j = ip2.j(jf1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - jf1Var.b();
                                    jf1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    jf1Var.g(b3, bArr2);
                                    rr4 rr4Var = new rr4();
                                    rr4Var.a = this.f;
                                    rr4Var.r = tl7.n("video/mp2t");
                                    rr4Var.s = tl7.n("audio/mp4a-latm");
                                    rr4Var.k = this.v;
                                    rr4Var.M = this.u;
                                    rr4Var.O = this.s;
                                    rr4Var.v = Collections.singletonList(bArr2);
                                    rr4Var.d = this.a;
                                    rr4Var.f = this.b;
                                    sr4 sr4Var = new sr4(rr4Var);
                                    if (!sr4Var.equals(this.g)) {
                                        this.g = sr4Var;
                                        this.t = 1024000000 / sr4Var.P;
                                        this.e.g(sr4Var);
                                    }
                                } else {
                                    int b4 = jf1Var.b();
                                    h1 j2 = ip2.j(jf1Var, true);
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
                                        xpb.b();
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
                                throw r58.a(null, null);
                            }
                            if (this.o != 0) {
                                throw r58.a(null, null);
                            }
                            if (this.p != 0) {
                                throw r58.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = jf1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (jf1Var.c << 3) + jf1Var.d;
                            if ((i4 & 7) == 0) {
                                o58Var2.N(i4 >> 3);
                            } else {
                                jf1Var.g(i3 << 3, o58Var2.a);
                                o58Var2.N(0);
                            }
                            this.e.e(i3, o58Var2);
                            g5f.p(this.l != -9223372036854775807L);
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
                    ?? A2 = o58Var.A();
                    if ((A2 & ru7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (o58Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // lx3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // lx3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // lx3
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.e = na4Var.o0(tecVar.d, 1);
        tecVar.b();
        this.f = tecVar.e;
    }

    @Override // lx3
    public final void e() {
    }

    @Override // lx3
    public final void f() {
    }
}
