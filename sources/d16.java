// default package

import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d16 implements wv3 {
    public final String a;
    public final int b;
    public final r18 c;
    public final ue1 d;
    public p8f e;
    public String f;
    public wo4 g;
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

    public d16(String str, int i) {
        this.a = str;
        this.b = i;
        r18 r18Var = new r18(1024);
        this.c = r18Var;
        byte[] bArr = r18Var.a;
        this.d = new ue1(bArr.length, bArr);
        this.l = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x019d, code lost:
    
        if (r23.m != false) goto L67;
     */
    /* JADX WARN: Type inference failed for: r1v31, types: [int, short] */
    @Override // wv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(r18 r18Var) {
        int f;
        boolean e;
        this.e.getClass();
        while (r18Var.a() > 0) {
            byte b = this.h;
            if (b != 0) {
                if (b != 1) {
                    r18 r18Var2 = this.c;
                    ue1 ue1Var = this.d;
                    if (b == 2) {
                        int A = ((this.k & (-225)) << 8) | r18Var.A();
                        this.j = A;
                        if (A > r18Var2.a.length) {
                            r18Var2.K(A);
                            byte[] bArr = r18Var2.a;
                            ue1Var.j(bArr.length, bArr);
                        }
                        this.i = 0;
                        this.h = (byte) 3;
                    } else {
                        if (b != 3) {
                            fce.a();
                            return;
                        }
                        int min = Math.min(r18Var.a(), this.j - this.i);
                        r18Var.k(this.i, min, ue1Var.b);
                        int i = this.i + min;
                        this.i = i;
                        if (i == this.j) {
                            ue1Var.l(0);
                            if (!ue1Var.e()) {
                                this.m = true;
                                int f2 = ue1Var.f(1);
                                int f3 = f2 == 1 ? ue1Var.f(1) : 0;
                                this.n = f3;
                                if (f3 != 0) {
                                    throw u18.a(null, null);
                                }
                                if (f2 == 1) {
                                    ue1Var.f((ue1Var.f(2) + 1) << 3);
                                }
                                if (!ue1Var.e()) {
                                    throw u18.a(null, null);
                                }
                                this.o = ue1Var.f(6);
                                int f4 = ue1Var.f(4);
                                int f5 = ue1Var.f(3);
                                if (f4 != 0 || f5 != 0) {
                                    throw u18.a(null, null);
                                }
                                if (f2 == 0) {
                                    int i2 = (ue1Var.c << 3) + ue1Var.d;
                                    int b2 = ue1Var.b();
                                    g1 j = vm2.j(ue1Var, true);
                                    this.v = j.c;
                                    this.s = j.a;
                                    this.u = j.b;
                                    int b3 = b2 - ue1Var.b();
                                    ue1Var.l(i2);
                                    byte[] bArr2 = new byte[(b3 + 7) / 8];
                                    ue1Var.g(b3, bArr2);
                                    vo4 vo4Var = new vo4();
                                    vo4Var.a = this.f;
                                    vo4Var.r = ch7.n("video/mp2t");
                                    vo4Var.s = ch7.n("audio/mp4a-latm");
                                    vo4Var.k = this.v;
                                    vo4Var.M = this.u;
                                    vo4Var.O = this.s;
                                    vo4Var.v = Collections.singletonList(bArr2);
                                    vo4Var.d = this.a;
                                    vo4Var.f = this.b;
                                    wo4 wo4Var = new wo4(vo4Var);
                                    if (!wo4Var.equals(this.g)) {
                                        this.g = wo4Var;
                                        this.t = 1024000000 / wo4Var.P;
                                        this.e.g(wo4Var);
                                    }
                                } else {
                                    int b4 = ue1Var.b();
                                    g1 j2 = vm2.j(ue1Var, true);
                                    this.v = j2.c;
                                    this.s = j2.a;
                                    this.u = j2.b;
                                    ue1Var.n(ue1Var.f((ue1Var.f(2) + 1) << 3) - (b4 - ue1Var.b()));
                                }
                                int f6 = ue1Var.f(3);
                                this.p = f6;
                                if (f6 == 0) {
                                    ue1Var.n(8);
                                } else if (f6 == 1) {
                                    ue1Var.n(9);
                                } else if (f6 == 3 || f6 == 4 || f6 == 5) {
                                    ue1Var.n(6);
                                } else {
                                    if (f6 != 6 && f6 != 7) {
                                        fce.a();
                                        return;
                                    }
                                    ue1Var.n(1);
                                }
                                boolean e2 = ue1Var.e();
                                this.q = e2;
                                this.r = 0L;
                                if (e2) {
                                    if (f2 == 1) {
                                        this.r = ue1Var.f((ue1Var.f(2) + 1) << 3);
                                    } else {
                                        do {
                                            e = ue1Var.e();
                                            this.r = (this.r << 8) + ue1Var.f(8);
                                        } while (e);
                                    }
                                }
                                if (ue1Var.e()) {
                                    ue1Var.n(8);
                                }
                            }
                            if (this.n != 0) {
                                throw u18.a(null, null);
                            }
                            if (this.o != 0) {
                                throw u18.a(null, null);
                            }
                            if (this.p != 0) {
                                throw u18.a(null, null);
                            }
                            int i3 = 0;
                            do {
                                f = ue1Var.f(8);
                                i3 += f;
                            } while (f == 255);
                            int i4 = (ue1Var.c << 3) + ue1Var.d;
                            if ((i4 & 7) == 0) {
                                r18Var2.N(i4 >> 3);
                            } else {
                                ue1Var.g(i3 << 3, r18Var2.a);
                                r18Var2.N(0);
                            }
                            this.e.e(i3, r18Var2);
                            d7i.q(this.l != -9223372036854775807L);
                            this.e.a(this.l, 1, i3, 0, null);
                            this.l += this.t;
                            if (this.q) {
                                ue1Var.n((int) this.r);
                            }
                            this.h = (byte) 0;
                        } else {
                            continue;
                        }
                    }
                } else {
                    ?? A2 = r18Var.A();
                    if ((A2 & jq7.A3) == 224) {
                        this.k = A2;
                        this.h = (byte) 2;
                    } else if (A2 != 86) {
                        this.h = (byte) 0;
                    }
                }
            } else if (r18Var.A() == 86) {
                this.h = (byte) 1;
            }
        }
    }

    @Override // wv3
    public final void b() {
        this.h = (byte) 0;
        this.l = -9223372036854775807L;
        this.m = false;
    }

    @Override // wv3
    public final void e(int i, long j) {
        this.l = j;
    }

    @Override // wv3
    public final void f(g84 g84Var, ldf ldfVar) {
        ldfVar.a();
        ldfVar.b();
        this.e = g84Var.D1(ldfVar.d, 1);
        ldfVar.b();
        this.f = ldfVar.e;
    }

    @Override // wv3
    public final void c() {
    }

    @Override // wv3
    public final void d() {
    }
}
