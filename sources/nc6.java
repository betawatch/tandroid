// default package

import java.util.Collections;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nc6 implements z14 {
    public final String a;
    public final int b;
    public final te8 c;
    public final xg1 d;
    public z5e e;
    public String f;
    public cx4 g;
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

    public nc6(String str, int i) {
        this.a = str;
        this.b = i;
        te8 te8Var = new te8(1024);
        this.c = te8Var;
        byte[] bArr = te8Var.a;
        this.d = new xg1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // z14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(te8 te8Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (te8Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    te8 te8Var2 = this.c;
                    xg1 xg1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | te8Var.A();
                        this.j = A;
                        if (A > te8Var2.a.length) {
                            te8Var2.K(A);
                            byte[] bArr = te8Var2.a;
                            xg1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            dld.a();
                            return;
                        }
                        int min = Math.min(te8Var.a(), this.j - this.i);
                        te8Var.k(this.i, min, xg1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            xg1Var.l(0);
                            if (!xg1Var.e()) {
                                this.m = true;
                                int f2 = xg1Var.f(1);
                                int f3 = f2 == 1 ? xg1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw we8.a(null, null);
                                }
                                if (f2 == 1) {
                                    xg1Var.f((xg1Var.f(2) + 1) << 3);
                                }
                                if (!xg1Var.e()) {
                                    throw we8.a(null, null);
                                }
                                this.o = xg1Var.f(6);
                                int f4 = xg1Var.f(4);
                                int f5 = xg1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw we8.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (xg1Var.c << 3) + xg1Var.d;
                                    int b2 = xg1Var.b();
                                    g1 j = tr2.j(xg1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - xg1Var.b();
                                    xg1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    xg1Var.g(b3, bArr2);
                                    bx4 bx4Var = new bx4();
                                    bx4Var.a = this.f;
                                    bx4Var.r = vt7.n("video/mp2t");
                                    bx4Var.s = vt7.n("audio/mp4a-latm");
                                    bx4Var.k = this.v;
                                    bx4Var.M = this.u;
                                    bx4Var.O = this.s;
                                    bx4Var.v = Collections.singletonList(bArr2);
                                    bx4Var.d = this.a;
                                    bx4Var.f = this.b;
                                    cx4 cx4Var = new cx4(bx4Var);
                                    if (!cx4Var.equals(this.g)) {
                                        this.g = cx4Var;
                                        this.t = 1024000000 / cx4Var.P;
                                        this.e.g(cx4Var);
                                    }
                                } else {
                                    int b4 = xg1Var.b();
                                    g1 j2 = tr2.j(xg1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    xg1Var.n(xg1Var.f((xg1Var.f(2) + 1) << 3) - (b4 - xg1Var.b()));
                                }
                                int f6 = xg1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    xg1Var.n(8);
                                } else if (f6 == 1) {
                                    xg1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    xg1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        dld.a();
                                        return;
                                    }
                                    xg1Var.n(1);
                                }
                                boolean e2 = xg1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = xg1Var.f((xg1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = xg1Var.e();
                                            this.r = (this.r << 8) + xg1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (xg1Var.e()) {
                                    xg1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw we8.a(null, null);
                            }
                            if (this.o != 0) {
                                throw we8.a(null, null);
                            }
                            if (this.p != 0) {
                                throw we8.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = xg1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (xg1Var.c << 3) + xg1Var.d;
                            if ((i4 & 7) == 0) {
                                te8Var2.N(i4 >> 3);
                            } else {
                                xg1Var.g(i3 << 3, te8Var2.a);
                                te8Var2.N(0);
                            }
                            this.e.e(i3, te8Var2);
                            i4h.q(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                xg1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = te8Var.A();
                    if ((A2 & e38.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (te8Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // z14
    public final void c() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // z14
    public final void f(int i, long j) {
        this.l = j;
    }

    @Override // z14
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.e = of4Var.E0(vaeVar.d, 1);
        vaeVar.b();
        this.f = vaeVar.e;
    }

    @Override // z14
    public final void d() {
    }

    @Override // z14
    public final void e() {
    }
}
