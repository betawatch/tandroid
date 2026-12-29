// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ih8 implements h5f {
    public final zy3 a;
    public final pf1 b = new pf1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public bre e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public ih8(zy3 zy3Var) {
        this.a = zy3Var;
    }

    @Override // h5f
    public final void a(int i, r88 r88Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        zy3 zy3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    tgg.g("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        rfe.a();
                        return;
                    }
                    if (this.j != -1) {
                        tgg.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    zy3Var.h();
                }
            }
            if (r88Var.c == 0) {
                zy3Var.i();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (r88Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                pf1 pf1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(r88Var, pf1Var.b, 9)) {
                        this.c = c() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(r88Var, pf1Var.b, Math.min(10, this.i)) && b(r88Var, null, this.i)) {
                        pf1Var.l(i5);
                        if (this.f) {
                            pf1Var.n(4);
                            pf1Var.n(1);
                            pf1Var.n(1);
                            long f = (pf1Var.f(b3) << 30) | (pf1Var.f(15) << 15) | pf1Var.f(15);
                            pf1Var.n(1);
                            if (!this.h && this.g) {
                                pf1Var.n(4);
                                pf1Var.n(1);
                                pf1Var.n(1);
                                pf1Var.n(1);
                                this.e.b((pf1Var.f(b3) << 30) | (pf1Var.f(15) << 15) | pf1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        zy3Var.j(i6, j);
                        this.c = (byte) 3;
                        this.d = 0;
                        b3 = 3;
                        i4 = -1;
                        b2 = 2;
                        i5 = 0;
                    } else {
                        b = b3;
                        i2 = i5;
                    }
                } else {
                    if (b5 != b3) {
                        rfe.a();
                        return;
                    }
                    int a = r88Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        r88Var.M(r88Var.b + a);
                    }
                    zy3Var.e(r88Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            zy3Var.h();
                            this.c = (byte) 1;
                            this.d = i5;
                        }
                    }
                    i2 = i5;
                    b = b3;
                }
            } else {
                i2 = i5;
                b = b3;
                r88Var.O(r88Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(r88 r88Var, byte[] bArr, int i) {
        int min = Math.min(r88Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            r88Var.O(min);
        } else {
            r88Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    public final boolean c() {
        pf1 pf1Var = this.b;
        pf1Var.l(0);
        int f = pf1Var.f(24);
        if (f != 1) {
            nu8.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        pf1Var.n(8);
        int f2 = pf1Var.f(16);
        pf1Var.n(5);
        this.k = pf1Var.e();
        pf1Var.n(2);
        this.f = pf1Var.e();
        this.g = pf1Var.e();
        pf1Var.n(6);
        int f3 = pf1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            tgg.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }

    @Override // h5f
    public final void f(bre breVar, zb4 zb4Var, g5f g5fVar) {
        this.e = breVar;
        this.a.k(zb4Var, g5fVar);
    }

    @Override // h5f
    public final void g() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.g();
    }
}
