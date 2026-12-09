// default package

import java.util.Collections;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j56 implements nx3 {
    public final String a;
    public final int b;
    public final z58 c;
    public final kf1 d;
    public jac e;
    public String f;
    public ur4 g;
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

    public j56(String str, int i) {
        this.a = str;
        this.b = i;
        z58 z58Var = new z58(1024);
        this.c = z58Var;
        byte[] bArr = z58Var.a;
        this.d = new kf1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // nx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(z58 z58Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (z58Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    z58 z58Var2 = this.c;
                    kf1 kf1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | z58Var.A();
                        this.j = A;
                        if (A > z58Var2.a.length) {
                            z58Var2.K(A);
                            byte[] bArr = z58Var2.a;
                            kf1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            bqb.b();
                            return;
                        }
                        int min = Math.min(z58Var.a(), this.j - this.i);
                        z58Var.k(this.i, min, kf1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            kf1Var.l(0);
                            if (!kf1Var.e()) {
                                this.m = true;
                                int f2 = kf1Var.f(1);
                                int f3 = f2 == 1 ? kf1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw c68.a(null, null);
                                }
                                if (f2 == 1) {
                                    kf1Var.f((kf1Var.f(2) + 1) << 3);
                                }
                                if (!kf1Var.e()) {
                                    throw c68.a(null, null);
                                }
                                this.o = kf1Var.f(6);
                                int f4 = kf1Var.f(4);
                                int f5 = kf1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw c68.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (kf1Var.c << 3) + kf1Var.d;
                                    int b2 = kf1Var.b();
                                    h1 j = ip2.j(kf1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - kf1Var.b();
                                    kf1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    kf1Var.g(b3, bArr2);
                                    tr4 tr4Var = new tr4();
                                    tr4Var.a = this.f;
                                    tr4Var.r = gm7.n("video/mp2t");
                                    tr4Var.s = gm7.n("audio/mp4a-latm");
                                    tr4Var.k = this.v;
                                    tr4Var.M = this.u;
                                    tr4Var.O = this.s;
                                    tr4Var.v = Collections.singletonList(bArr2);
                                    tr4Var.d = this.a;
                                    tr4Var.f = this.b;
                                    ur4 ur4Var = new ur4(tr4Var);
                                    if (!ur4Var.equals(this.g)) {
                                        this.g = ur4Var;
                                        this.t = 1024000000 / ur4Var.P;
                                        this.e.g(ur4Var);
                                    }
                                } else {
                                    int b4 = kf1Var.b();
                                    h1 j2 = ip2.j(kf1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    kf1Var.n(kf1Var.f((kf1Var.f(2) + 1) << 3) - (b4 - kf1Var.b()));
                                }
                                int f6 = kf1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    kf1Var.n(8);
                                } else if (f6 == 1) {
                                    kf1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    kf1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        bqb.b();
                                        return;
                                    }
                                    kf1Var.n(1);
                                }
                                boolean e2 = kf1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = kf1Var.f((kf1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = kf1Var.e();
                                            this.r = (this.r << 8) + kf1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (kf1Var.e()) {
                                    kf1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw c68.a(null, null);
                            }
                            if (this.o != 0) {
                                throw c68.a(null, null);
                            }
                            if (this.p != 0) {
                                throw c68.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = kf1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (kf1Var.c << 3) + kf1Var.d;
                            if ((i4 & 7) == 0) {
                                z58Var2.N(i4 >> 3);
                            } else {
                                kf1Var.g(i3 << 3, z58Var2.a);
                                z58Var2.N(0);
                            }
                            this.e.e(i3, z58Var2);
                            p5f.p(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                kf1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = z58Var.A();
                    if ((A2 & dv7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (z58Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // nx3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // nx3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // nx3
    public final void h(oa4 oa4Var, yec yecVar) {
        yecVar.a();
        yecVar.b();
        this.e = oa4Var.m0(yecVar.d, 1);
        yecVar.b();
        this.f = yecVar.e;
    }

    @Override // nx3
    public final void e() {
    }

    @Override // nx3
    public final void f() {
    }
}
