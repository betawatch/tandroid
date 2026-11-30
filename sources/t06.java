// default package

import java.util.Collections;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class t06 implements jv3 {
    public final String a;
    public final int b;
    public final b08 c;
    public final be1 d;
    public o4c e;
    public String f;
    public ip4 g;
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

    public t06(String str, int i) {
        this.a = str;
        this.b = i;
        b08 b08Var = new b08(1024);
        this.c = b08Var;
        byte[] bArr = b08Var.a;
        this.d = new be1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // jv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(b08 b08Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (b08Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    b08 b08Var2 = this.c;
                    be1 be1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | b08Var.A();
                        this.j = A;
                        if (A > b08Var2.a.length) {
                            b08Var2.K(A);
                            byte[] bArr = b08Var2.a;
                            be1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            wtb.g();
                            return;
                        }
                        int min = Math.min(b08Var.a(), this.j - this.i);
                        b08Var.k(this.i, min, be1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            be1Var.l(0);
                            if (!be1Var.e()) {
                                this.m = true;
                                int f2 = be1Var.f(1);
                                int f3 = f2 == 1 ? be1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw e08.a(null, null);
                                }
                                if (f2 == 1) {
                                    be1Var.f((be1Var.f(2) + 1) << 3);
                                }
                                if (!be1Var.e()) {
                                    throw e08.a(null, null);
                                }
                                this.o = be1Var.f(6);
                                int f4 = be1Var.f(4);
                                int f5 = be1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw e08.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (be1Var.c << 3) + be1Var.d;
                                    int b2 = be1Var.b();
                                    h1 j = sn2.j(be1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - be1Var.b();
                                    be1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    be1Var.g(b3, bArr2);
                                    hp4 hp4Var = new hp4();
                                    hp4Var.a = this.f;
                                    hp4Var.r = lh7.n("video/mp2t");
                                    hp4Var.s = lh7.n("audio/mp4a-latm");
                                    hp4Var.k = this.v;
                                    hp4Var.M = this.u;
                                    hp4Var.O = this.s;
                                    hp4Var.v = Collections.singletonList(bArr2);
                                    hp4Var.d = this.a;
                                    hp4Var.f = this.b;
                                    ip4 ip4Var = new ip4(hp4Var);
                                    if (!ip4Var.equals(this.g)) {
                                        this.g = ip4Var;
                                        this.t = 1024000000 / ip4Var.P;
                                        this.e.g(ip4Var);
                                    }
                                } else {
                                    int b4 = be1Var.b();
                                    h1 j2 = sn2.j(be1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    be1Var.n(be1Var.f((be1Var.f(2) + 1) << 3) - (b4 - be1Var.b()));
                                }
                                int f6 = be1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    be1Var.n(8);
                                } else if (f6 == 1) {
                                    be1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    be1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        wtb.g();
                                        return;
                                    }
                                    be1Var.n(1);
                                }
                                boolean e2 = be1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = be1Var.f((be1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = be1Var.e();
                                            this.r = (this.r << 8) + be1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (be1Var.e()) {
                                    be1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw e08.a(null, null);
                            }
                            if (this.o != 0) {
                                throw e08.a(null, null);
                            }
                            if (this.p != 0) {
                                throw e08.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = be1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (be1Var.c << 3) + be1Var.d;
                            if ((i4 & 7) == 0) {
                                b08Var2.N(i4 >> 3);
                            } else {
                                be1Var.g(i3 << 3, b08Var2.a);
                                b08Var2.N(0);
                            }
                            this.e.e(i3, b08Var2);
                            yye.p(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                be1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = b08Var.A();
                    if ((A2 & ep7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (b08Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // jv3
    public final void d() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // jv3
    public final void g(int i, long j) {
        this.l = j;
    }

    @Override // jv3
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.e = p84Var.e0(b9cVar.d, 1);
        b9cVar.b();
        this.f = b9cVar.e;
    }

    @Override // jv3
    public final void e() {
    }

    @Override // jv3
    public final void f() {
    }
}
