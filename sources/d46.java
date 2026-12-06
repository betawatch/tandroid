// default package

import java.util.Collections;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d46 implements jx3 {
    public final String a;
    public final int b;
    public final r48 c;
    public final ef1 d;
    public p9c e;
    public String f;
    public or4 g;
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

    public d46(String str, int i) {
        this.a = str;
        this.b = i;
        r48 r48Var = new r48(1024);
        this.c = r48Var;
        byte[] bArr = r48Var.a;
        this.d = new ef1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // jx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(r48 r48Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (r48Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    r48 r48Var2 = this.c;
                    ef1 ef1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | r48Var.A();
                        this.j = A;
                        if (A > r48Var2.a.length) {
                            r48Var2.K(A);
                            byte[] bArr = r48Var2.a;
                            ef1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            fpb.b();
                            return;
                        }
                        int min = Math.min(r48Var.a(), this.j - this.i);
                        r48Var.k(this.i, min, ef1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            ef1Var.l(0);
                            if (!ef1Var.e()) {
                                this.m = true;
                                int f2 = ef1Var.f(1);
                                int f3 = f2 == 1 ? ef1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw u48.a(null, null);
                                }
                                if (f2 == 1) {
                                    ef1Var.f((ef1Var.f(2) + 1) << 3);
                                }
                                if (!ef1Var.e()) {
                                    throw u48.a(null, null);
                                }
                                this.o = ef1Var.f(6);
                                int f4 = ef1Var.f(4);
                                int f5 = ef1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw u48.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (ef1Var.c << 3) + ef1Var.d;
                                    int b2 = ef1Var.b();
                                    h1 j = dp2.j(ef1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - ef1Var.b();
                                    ef1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    ef1Var.g(b3, bArr2);
                                    nr4 nr4Var = new nr4();
                                    nr4Var.a = this.f;
                                    nr4Var.r = al7.n("video/mp2t");
                                    nr4Var.s = al7.n("audio/mp4a-latm");
                                    nr4Var.k = this.v;
                                    nr4Var.M = this.u;
                                    nr4Var.O = this.s;
                                    nr4Var.v = Collections.singletonList(bArr2);
                                    nr4Var.d = this.a;
                                    nr4Var.f = this.b;
                                    or4 or4Var = new or4(nr4Var);
                                    if (!or4Var.equals(this.g)) {
                                        this.g = or4Var;
                                        this.t = 1024000000 / or4Var.P;
                                        this.e.g(or4Var);
                                    }
                                } else {
                                    int b4 = ef1Var.b();
                                    h1 j2 = dp2.j(ef1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    ef1Var.n(ef1Var.f((ef1Var.f(2) + 1) << 3) - (b4 - ef1Var.b()));
                                }
                                int f6 = ef1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    ef1Var.n(8);
                                } else if (f6 == 1) {
                                    ef1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    ef1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        fpb.b();
                                        return;
                                    }
                                    ef1Var.n(1);
                                }
                                boolean e2 = ef1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = ef1Var.f((ef1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = ef1Var.e();
                                            this.r = (this.r << 8) + ef1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (ef1Var.e()) {
                                    ef1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw u48.a(null, null);
                            }
                            if (this.o != 0) {
                                throw u48.a(null, null);
                            }
                            if (this.p != 0) {
                                throw u48.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = ef1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (ef1Var.c << 3) + ef1Var.d;
                            if ((i4 & 7) == 0) {
                                r48Var2.N(i4 >> 3);
                            } else {
                                ef1Var.g(i3 << 3, r48Var2.a);
                                r48Var2.N(0);
                            }
                            this.e.e(i3, r48Var2);
                            u4f.p(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                ef1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = r48Var.A();
                    if ((A2 & yt7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (r48Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // jx3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // jx3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // jx3
    public final void h(ka4 ka4Var, eec eecVar) {
        eecVar.a();
        eecVar.b();
        this.e = ka4Var.a0(eecVar.d, 1);
        eecVar.b();
        this.f = eecVar.e;
    }

    @Override // jx3
    public final void e() {
    }

    @Override // jx3
    public final void f() {
    }
}
