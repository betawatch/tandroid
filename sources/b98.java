// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class b98 implements c9c {
    public final jv3 a;
    public final be1 b = new be1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public kvb e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public b98(jv3 jv3Var) {
        this.a = jv3Var;
    }

    @Override // c9c
    public final void a(int i, b08 b08Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        jv3 jv3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    bid.f("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        wtb.g();
                        return;
                    }
                    if (this.j != -1) {
                        bid.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    jv3Var.e();
                }
            }
            if (b08Var.c == 0) {
                jv3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (b08Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                be1 be1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(b08Var, be1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(b08Var, be1Var.b, Math.min(10, this.i)) && b(b08Var, null, this.i)) {
                        be1Var.l(i5);
                        if (this.f) {
                            be1Var.n(4);
                            be1Var.n(1);
                            be1Var.n(1);
                            long f = (be1Var.f(b3) << 30) | (be1Var.f(15) << 15) | be1Var.f(15);
                            be1Var.n(1);
                            if (!this.h && this.g) {
                                be1Var.n(4);
                                be1Var.n(1);
                                be1Var.n(1);
                                be1Var.n(1);
                                this.e.b((be1Var.f(b3) << 30) | (be1Var.f(15) << 15) | be1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        jv3Var.g(i6, j);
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
                        wtb.g();
                        return;
                    }
                    int a = b08Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        b08Var.M(b08Var.b + a);
                    }
                    jv3Var.b(b08Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            jv3Var.e();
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
                b08Var.O(b08Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(b08 b08Var, byte[] bArr, int i) {
        int min = Math.min(b08Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            b08Var.O(min);
        } else {
            b08Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    @Override // c9c
    public final void c(kvb kvbVar, p84 p84Var, b9c b9cVar) {
        this.e = kvbVar;
        this.a.h(p84Var, b9cVar);
    }

    @Override // c9c
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        be1 be1Var = this.b;
        be1Var.l(0);
        int f = be1Var.f(24);
        if (f != 1) {
            b00.p(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        be1Var.n(8);
        int f2 = be1Var.f(16);
        be1Var.n(5);
        this.k = be1Var.e();
        be1Var.n(2);
        this.f = be1Var.e();
        this.g = be1Var.e();
        be1Var.n(6);
        int f3 = be1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            bid.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
