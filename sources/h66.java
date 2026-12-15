// default package

import java.util.Collections;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class h66 implements cy3 {
    public final String a;
    public final int b;
    public final v68 c;
    public final nf1 d;
    public hcc e;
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

    public h66(String str, int i) {
        this.a = str;
        this.b = i;
        v68 v68Var = new v68(1024);
        this.c = v68Var;
        byte[] bArr = v68Var.a;
        this.d = new nf1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // cy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(v68 v68Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (v68Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    v68 v68Var2 = this.c;
                    nf1 nf1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | v68Var.A();
                        this.j = A;
                        if (A > v68Var2.a.length) {
                            v68Var2.K(A);
                            byte[] bArr = v68Var2.a;
                            nf1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            vrb.a();
                            return;
                        }
                        int min = Math.min(v68Var.a(), this.j - this.i);
                        v68Var.k(this.i, min, nf1Var.b);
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
                                    throw y68.a(null, null);
                                }
                                if (f2 == 1) {
                                    nf1Var.f((nf1Var.f(2) + 1) << 3);
                                }
                                if (!nf1Var.e()) {
                                    throw y68.a(null, null);
                                }
                                this.o = nf1Var.f(6);
                                int f4 = nf1Var.f(4);
                                int f5 = nf1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw y68.a(null, null);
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
                                    hs4 hs4Var = new hs4();
                                    hs4Var.a = this.f;
                                    hs4Var.r = wm7.n("video/mp2t");
                                    hs4Var.s = wm7.n("audio/mp4a-latm");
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
                                        vrb.a();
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
                                throw y68.a(null, null);
                            }
                            if (this.o != 0) {
                                throw y68.a(null, null);
                            }
                            if (this.p != 0) {
                                throw y68.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = nf1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (nf1Var.c << 3) + nf1Var.d;
                            if ((i4 & 7) == 0) {
                                v68Var2.N(i4 >> 3);
                            } else {
                                nf1Var.g(i3 << 3, v68Var2.a);
                                v68Var2.N(0);
                            }
                            this.e.e(i3, v68Var2);
                            o7f.p(this.l != -9223372036854775807L);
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
                    ?? A2 = v68Var.A();
                    if ((A2 & uv7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (v68Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // cy3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // cy3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // cy3
    public final void h(eb4 eb4Var, xgc xgcVar) {
        xgcVar.a();
        xgcVar.b();
        this.e = eb4Var.m0(xgcVar.d, 1);
        xgcVar.b();
        this.f = xgcVar.e;
    }

    @Override // cy3
    public final void e() {
    }

    @Override // cy3
    public final void f() {
    }
}
