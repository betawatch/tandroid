// default package

import java.util.Collections;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sc6 implements d24 {
    public final String a;
    public final int b;
    public final yd8 c;
    public final bh1 d;
    public llc e;
    public String f;
    public gx4 g;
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

    public sc6(String str, int i) {
        this.a = str;
        this.b = i;
        yd8 yd8Var = new yd8(1024);
        this.c = yd8Var;
        byte[] bArr = yd8Var.a;
        this.d = new bh1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // d24
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(yd8 yd8Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (yd8Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    yd8 yd8Var2 = this.c;
                    bh1 bh1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | yd8Var.A();
                        this.j = A;
                        if (A > yd8Var2.a.length) {
                            yd8Var2.K(A);
                            byte[] bArr = yd8Var2.a;
                            bh1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            qac.e();
                            return;
                        }
                        int min = Math.min(yd8Var.a(), this.j - this.i);
                        yd8Var.k(this.i, min, bh1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            bh1Var.l(0);
                            if (!bh1Var.e()) {
                                this.m = true;
                                int f2 = bh1Var.f(1);
                                int f3 = f2 == 1 ? bh1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw be8.a(null, null);
                                }
                                if (f2 == 1) {
                                    bh1Var.f((bh1Var.f(2) + 1) << 3);
                                }
                                if (!bh1Var.e()) {
                                    throw be8.a(null, null);
                                }
                                this.o = bh1Var.f(6);
                                int f4 = bh1Var.f(4);
                                int f5 = bh1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw be8.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (bh1Var.c << 3) + bh1Var.d;
                                    int b2 = bh1Var.b();
                                    g1 j = zr2.j(bh1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - bh1Var.b();
                                    bh1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    bh1Var.g(b3, bArr2);
                                    fx4 fx4Var = new fx4();
                                    fx4Var.a = this.f;
                                    fx4Var.r = lt7.n("video/mp2t");
                                    fx4Var.s = lt7.n("audio/mp4a-latm");
                                    fx4Var.k = this.v;
                                    fx4Var.M = this.u;
                                    fx4Var.O = this.s;
                                    fx4Var.v = Collections.singletonList(bArr2);
                                    fx4Var.d = this.a;
                                    fx4Var.f = this.b;
                                    gx4 gx4Var = new gx4(fx4Var);
                                    if (!gx4Var.equals(this.g)) {
                                        this.g = gx4Var;
                                        this.t = 1024000000 / gx4Var.P;
                                        this.e.g(gx4Var);
                                    }
                                } else {
                                    int b4 = bh1Var.b();
                                    g1 j2 = zr2.j(bh1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    bh1Var.n(bh1Var.f((bh1Var.f(2) + 1) << 3) - (b4 - bh1Var.b()));
                                }
                                int f6 = bh1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    bh1Var.n(8);
                                } else if (f6 == 1) {
                                    bh1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    bh1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        qac.e();
                                        return;
                                    }
                                    bh1Var.n(1);
                                }
                                boolean e2 = bh1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = bh1Var.f((bh1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = bh1Var.e();
                                            this.r = (this.r << 8) + bh1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (bh1Var.e()) {
                                    bh1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw be8.a(null, null);
                            }
                            if (this.o != 0) {
                                throw be8.a(null, null);
                            }
                            if (this.p != 0) {
                                throw be8.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = bh1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (bh1Var.c << 3) + bh1Var.d;
                            if ((i4 & 7) == 0) {
                                yd8Var2.N(i4 >> 3);
                            } else {
                                bh1Var.g(i3 << 3, yd8Var2.a);
                                yd8Var2.N(0);
                            }
                            this.e.e(i3, yd8Var2);
                            tjf.q(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                bh1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = yd8Var.A();
                    if ((A2 & v28.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (yd8Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // d24
    public final void c() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // d24
    public final void f(int i, long j) {
        this.l = j;
    }

    @Override // d24
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.e = tf4Var.m1(iqcVar.d, 1);
        iqcVar.b();
        this.f = iqcVar.e;
    }

    @Override // d24
    public final void d() {
    }

    @Override // d24
    public final void e() {
    }
}
