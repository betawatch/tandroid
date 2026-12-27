// default package

import java.util.Collections;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lc6 implements y14 {
    public final String a;
    public final int b;
    public final td8 c;
    public final wg1 d;
    public m4e e;
    public String f;
    public bx4 g;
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

    public lc6(String str, int i) {
        this.a = str;
        this.b = i;
        td8 td8Var = new td8(1024);
        this.c = td8Var;
        byte[] bArr = td8Var.a;
        this.d = new wg1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // y14
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(td8 td8Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (td8Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    td8 td8Var2 = this.c;
                    wg1 wg1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | td8Var.A();
                        this.j = A;
                        if (A > td8Var2.a.length) {
                            td8Var2.K(A);
                            byte[] bArr = td8Var2.a;
                            wg1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            ujd.a();
                            return;
                        }
                        int min = Math.min(td8Var.a(), this.j - this.i);
                        td8Var.k(this.i, min, wg1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            wg1Var.l(0);
                            if (!wg1Var.e()) {
                                this.m = true;
                                int f2 = wg1Var.f(1);
                                int f3 = f2 == 1 ? wg1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw wd8.a(null, null);
                                }
                                if (f2 == 1) {
                                    wg1Var.f((wg1Var.f(2) + 1) << 3);
                                }
                                if (!wg1Var.e()) {
                                    throw wd8.a(null, null);
                                }
                                this.o = wg1Var.f(6);
                                int f4 = wg1Var.f(4);
                                int f5 = wg1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw wd8.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (wg1Var.c << 3) + wg1Var.d;
                                    int b2 = wg1Var.b();
                                    g1 j = sr2.j(wg1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - wg1Var.b();
                                    wg1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    wg1Var.g(b3, bArr2);
                                    ax4 ax4Var = new ax4();
                                    ax4Var.a = this.f;
                                    ax4Var.r = ht7.n("video/mp2t");
                                    ax4Var.s = ht7.n("audio/mp4a-latm");
                                    ax4Var.k = this.v;
                                    ax4Var.M = this.u;
                                    ax4Var.O = this.s;
                                    ax4Var.v = Collections.singletonList(bArr2);
                                    ax4Var.d = this.a;
                                    ax4Var.f = this.b;
                                    bx4 bx4Var = new bx4(ax4Var);
                                    if (!bx4Var.equals(this.g)) {
                                        this.g = bx4Var;
                                        this.t = 1024000000 / bx4Var.P;
                                        this.e.g(bx4Var);
                                    }
                                } else {
                                    int b4 = wg1Var.b();
                                    g1 j2 = sr2.j(wg1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    wg1Var.n(wg1Var.f((wg1Var.f(2) + 1) << 3) - (b4 - wg1Var.b()));
                                }
                                int f6 = wg1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    wg1Var.n(8);
                                } else if (f6 == 1) {
                                    wg1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    wg1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        ujd.a();
                                        return;
                                    }
                                    wg1Var.n(1);
                                }
                                boolean e2 = wg1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = wg1Var.f((wg1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = wg1Var.e();
                                            this.r = (this.r << 8) + wg1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (wg1Var.e()) {
                                    wg1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw wd8.a(null, null);
                            }
                            if (this.o != 0) {
                                throw wd8.a(null, null);
                            }
                            if (this.p != 0) {
                                throw wd8.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = wg1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (wg1Var.c << 3) + wg1Var.d;
                            if ((i4 & 7) == 0) {
                                td8Var2.N(i4 >> 3);
                            } else {
                                wg1Var.g(i3 << 3, td8Var2.a);
                                td8Var2.N(0);
                            }
                            this.e.e(i3, td8Var2);
                            v2h.q(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                wg1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = td8Var.A();
                    if ((A2 & q28.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (td8Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // y14
    public final void c() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // y14
    public final void f(int i, long j) {
        this.l = j;
    }

    @Override // y14
    public final void g(nf4 nf4Var, j9e j9eVar) {
        j9eVar.a();
        j9eVar.b();
        this.e = nf4Var.D0(j9eVar.d, 1);
        j9eVar.b();
        this.f = j9eVar.e;
    }

    @Override // y14
    public final void d() {
    }

    @Override // y14
    public final void e() {
    }
}
