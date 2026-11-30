// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ia8 implements jac {
    public final mv3 a;
    public final ae1 b = new ae1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public rwb e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public ia8(mv3 mv3Var) {
        this.a = mv3Var;
    }

    @Override // jac
    public final void a(int i, i18 i18Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        mv3 mv3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    xjd.f("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        llb.c();
                        return;
                    }
                    if (this.j != -1) {
                        xjd.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    mv3Var.e();
                }
            }
            if (i18Var.c == 0) {
                mv3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (i18Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                ae1 ae1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(i18Var, ae1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(i18Var, ae1Var.b, Math.min(10, this.i)) && b(i18Var, null, this.i)) {
                        ae1Var.l(i5);
                        if (this.f) {
                            ae1Var.n(4);
                            ae1Var.n(1);
                            ae1Var.n(1);
                            long f = (ae1Var.f(b3) << 30) | (ae1Var.f(15) << 15) | ae1Var.f(15);
                            ae1Var.n(1);
                            if (!this.h && this.g) {
                                ae1Var.n(4);
                                ae1Var.n(1);
                                ae1Var.n(1);
                                ae1Var.n(1);
                                this.e.b((ae1Var.f(b3) << 30) | (ae1Var.f(15) << 15) | ae1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        mv3Var.g(i6, j);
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
                        llb.c();
                        return;
                    }
                    int a = i18Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        i18Var.M(i18Var.b + a);
                    }
                    mv3Var.b(i18Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            mv3Var.e();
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
                i18Var.O(i18Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(i18 i18Var, byte[] bArr, int i) {
        int min = Math.min(i18Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            i18Var.O(min);
        } else {
            i18Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    @Override // jac
    public final void c(rwb rwbVar, r84 r84Var, iac iacVar) {
        this.e = rwbVar;
        this.a.h(r84Var, iacVar);
    }

    @Override // jac
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        ae1 ae1Var = this.b;
        ae1Var.l(0);
        int f = ae1Var.f(24);
        if (f != 1) {
            b00.p(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        ae1Var.n(8);
        int f2 = ae1Var.f(16);
        ae1Var.n(5);
        this.k = ae1Var.e();
        ae1Var.n(2);
        this.f = ae1Var.e();
        this.g = ae1Var.e();
        ae1Var.n(6);
        int f3 = ae1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            xjd.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
