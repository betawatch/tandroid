// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class qf8 implements p1f {
    public final yy3 a;
    public final of1 b = new of1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public aoe e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public qf8(yy3 yy3Var) {
        this.a = yy3Var;
    }

    @Override // p1f
    public final void a(int i, z68 z68Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        yy3 yy3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    cdg.g("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        vce.a();
                        return;
                    }
                    if (this.j != -1) {
                        cdg.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    yy3Var.h();
                }
            }
            if (z68Var.c == 0) {
                yy3Var.i();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (z68Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                of1 of1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(z68Var, of1Var.b, 9)) {
                        this.c = c() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(z68Var, of1Var.b, Math.min(10, this.i)) && b(z68Var, null, this.i)) {
                        of1Var.l(i5);
                        if (this.f) {
                            of1Var.n(4);
                            of1Var.n(1);
                            of1Var.n(1);
                            long f = (of1Var.f(b3) << 30) | (of1Var.f(15) << 15) | of1Var.f(15);
                            of1Var.n(1);
                            if (!this.h && this.g) {
                                of1Var.n(4);
                                of1Var.n(1);
                                of1Var.n(1);
                                of1Var.n(1);
                                this.e.b((of1Var.f(b3) << 30) | (of1Var.f(15) << 15) | of1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        yy3Var.j(i6, j);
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
                        vce.a();
                        return;
                    }
                    int a = z68Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        z68Var.M(z68Var.b + a);
                    }
                    yy3Var.e(z68Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            yy3Var.h();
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
                z68Var.O(z68Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(z68 z68Var, byte[] bArr, int i) {
        int min = Math.min(z68Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            z68Var.O(min);
        } else {
            z68Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    public final boolean c() {
        of1 of1Var = this.b;
        of1Var.l(0);
        int f = of1Var.f(24);
        if (f != 1) {
            vs8.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        of1Var.n(8);
        int f2 = of1Var.f(16);
        of1Var.n(5);
        this.k = of1Var.e();
        of1Var.n(2);
        this.f = of1Var.e();
        this.g = of1Var.e();
        of1Var.n(6);
        int f3 = of1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            cdg.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }

    @Override // p1f
    public final void f(aoe aoeVar, yb4 yb4Var, o1f o1fVar) {
        this.e = aoeVar;
        this.a.k(yb4Var, o1fVar);
    }

    @Override // p1f
    public final void g() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.g();
    }
}
