// default package

import java.util.Collections;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class e66 implements by3 {
    public final String a;
    public final int b;
    public final s68 c;
    public final nf1 d;
    public dcc e;
    public String f;
    public hs4 g;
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

    public e66(String str, int i) {
        this.a = str;
        this.b = i;
        s68 s68Var = new s68(1024);
        this.c = s68Var;
        byte[] bArr = s68Var.a;
        this.d = new nf1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // by3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(s68 s68Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (s68Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    s68 s68Var2 = this.c;
                    nf1 nf1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | s68Var.A();
                        this.j = A;
                        if (A > s68Var2.a.length) {
                            s68Var2.K(A);
                            byte[] bArr = s68Var2.a;
                            nf1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            prb.a();
                            return;
                        }
                        int min = Math.min(s68Var.a(), this.j - this.i);
                        s68Var.k(this.i, min, nf1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            nf1Var.l(0);
                            if (!nf1Var.e()) {
                                this.m = true;
                                int f2 = nf1Var.f(1);
                                int f3 = f2 == 1 ? nf1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw v68.a(null, null);
                                }
                                if (f2 == 1) {
                                    nf1Var.f((nf1Var.f(2) + 1) << 3);
                                }
                                if (!nf1Var.e()) {
                                    throw v68.a(null, null);
                                }
                                this.o = nf1Var.f(6);
                                int f4 = nf1Var.f(4);
                                int f5 = nf1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw v68.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (nf1Var.c << 3) + nf1Var.d;
                                    int b2 = nf1Var.b();
                                    h1 j = up2.j(nf1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - nf1Var.b();
                                    nf1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    nf1Var.g(b3, bArr2);
                                    gs4 gs4Var = new gs4();
                                    gs4Var.a = this.f;
                                    gs4Var.r = tm7.n("video/mp2t");
                                    gs4Var.s = tm7.n("audio/mp4a-latm");
                                    gs4Var.k = this.v;
                                    gs4Var.M = this.u;
                                    gs4Var.O = this.s;
                                    gs4Var.v = Collections.singletonList(bArr2);
                                    gs4Var.d = this.a;
                                    gs4Var.f = this.b;
                                    hs4 hs4Var = new hs4(gs4Var);
                                    if (!hs4Var.equals(this.g)) {
                                        this.g = hs4Var;
                                        this.t = 1024000000 / hs4Var.P;
                                        this.e.g(hs4Var);
                                    }
                                } else {
                                    int b4 = nf1Var.b();
                                    h1 j2 = up2.j(nf1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    nf1Var.n(nf1Var.f((nf1Var.f(2) + 1) << 3) - (b4 - nf1Var.b()));
                                }
                                int f6 = nf1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    nf1Var.n(8);
                                } else if (f6 == 1) {
                                    nf1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    nf1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        prb.a();
                                        return;
                                    }
                                    nf1Var.n(1);
                                }
                                boolean e2 = nf1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = nf1Var.f((nf1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = nf1Var.e();
                                            this.r = (this.r << 8) + nf1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (nf1Var.e()) {
                                    nf1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw v68.a(null, null);
                            }
                            if (this.o != 0) {
                                throw v68.a(null, null);
                            }
                            if (this.p != 0) {
                                throw v68.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = nf1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (nf1Var.c << 3) + nf1Var.d;
                            if ((i4 & 7) == 0) {
                                s68Var2.N(i4 >> 3);
                            } else {
                                nf1Var.g(i3 << 3, s68Var2.a);
                                s68Var2.N(0);
                            }
                            this.e.e(i3, s68Var2);
                            k7f.p(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                nf1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = s68Var.A();
                    if ((A2 & rv7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (s68Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // by3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // by3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // by3
    public final void h(db4 db4Var, tgc tgcVar) {
        tgcVar.a();
        tgcVar.b();
        this.e = db4Var.m0(tgcVar.d, 1);
        tgcVar.b();
        this.f = tgcVar.e;
    }

    @Override // by3
    public final void e() {
    }

    @Override // by3
    public final void f() {
    }
}
