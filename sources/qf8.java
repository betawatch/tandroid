// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qf8 implements ngc {
    public final zx3 a;
    public final nf1 b = new nf1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public u2c e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public qf8(zx3 zx3Var) {
        this.a = zx3Var;
    }

    @Override // ngc
    public final void a(int i, p68 p68Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        zx3 zx3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    zpd.f("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        irb.a();
                        return;
                    }
                    if (this.j != -1) {
                        zpd.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    zx3Var.e();
                }
            }
            if (p68Var.c == 0) {
                zx3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (p68Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                nf1 nf1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(p68Var, nf1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(p68Var, nf1Var.b, Math.min(10, this.i)) && b(p68Var, null, this.i)) {
                        nf1Var.l(i5);
                        if (this.f) {
                            nf1Var.n(4);
                            nf1Var.n(1);
                            nf1Var.n(1);
                            long f = (nf1Var.f(b3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15);
                            nf1Var.n(1);
                            if (!this.h && this.g) {
                                nf1Var.n(4);
                                nf1Var.n(1);
                                nf1Var.n(1);
                                nf1Var.n(1);
                                this.e.b((nf1Var.f(b3) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        zx3Var.g(i6, j);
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
                        irb.a();
                        return;
                    }
                    int a = p68Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        p68Var.M(p68Var.b + a);
                    }
                    zx3Var.b(p68Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            zx3Var.e();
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
                p68Var.O(p68Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(p68 p68Var, byte[] bArr, int i) {
        int min = Math.min(p68Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            p68Var.O(min);
        } else {
            p68Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    @Override // ngc
    public final void c(u2c u2cVar, bb4 bb4Var, mgc mgcVar) {
        this.e = u2cVar;
        this.a.h(bb4Var, mgcVar);
    }

    @Override // ngc
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        nf1 nf1Var = this.b;
        nf1Var.l(0);
        int f = nf1Var.f(24);
        if (f != 1) {
            zs8.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        nf1Var.n(8);
        int f2 = nf1Var.f(16);
        nf1Var.n(5);
        this.k = nf1Var.e();
        nf1Var.n(2);
        this.f = nf1Var.e();
        this.g = nf1Var.e();
        nf1Var.n(6);
        int f3 = nf1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            zpd.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
