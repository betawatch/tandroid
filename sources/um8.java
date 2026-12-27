// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class um8 implements k9e {
    public final y14 a;
    public final wg1 b = new wg1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public lvd e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public um8(y14 y14Var) {
        this.a = y14Var;
    }

    @Override // k9e
    public final void a(int i, td8 td8Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        y14 y14Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    flf.g("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        ujd.a();
                        return;
                    }
                    if (this.j != -1) {
                        flf.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    y14Var.d();
                }
            }
            if (td8Var.c == 0) {
                y14Var.e();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (td8Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                wg1 wg1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (d(td8Var, wg1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (d(td8Var, wg1Var.b, Math.min(10, this.i)) && d(td8Var, null, this.i)) {
                        wg1Var.l(i5);
                        if (this.f) {
                            wg1Var.n(4);
                            wg1Var.n(1);
                            wg1Var.n(1);
                            long f = (wg1Var.f(b3) << 30) | (wg1Var.f(15) << 15) | wg1Var.f(15);
                            wg1Var.n(1);
                            if (!this.h && this.g) {
                                wg1Var.n(4);
                                wg1Var.n(1);
                                wg1Var.n(1);
                                wg1Var.n(1);
                                this.e.b((wg1Var.f(b3) << 30) | (wg1Var.f(15) << 15) | wg1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        y14Var.f(i6, j);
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
                        ujd.a();
                        return;
                    }
                    int a = td8Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        td8Var.M(td8Var.b + a);
                    }
                    y14Var.a(td8Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            y14Var.d();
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
                td8Var.O(td8Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    @Override // k9e
    public final void b(lvd lvdVar, nf4 nf4Var, j9e j9eVar) {
        this.e = lvdVar;
        this.a.g(nf4Var, j9eVar);
    }

    @Override // k9e
    public final void c() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.c();
    }

    public final boolean d(td8 td8Var, byte[] bArr, int i) {
        int min = Math.min(td8Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            td8Var.O(min);
        } else {
            td8Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    public final boolean e() {
        wg1 wg1Var = this.b;
        wg1Var.l(0);
        int f = wg1Var.f(24);
        if (f != 1) {
            g09.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        wg1Var.n(8);
        int f2 = wg1Var.f(16);
        wg1Var.n(5);
        this.k = wg1Var.e();
        wg1Var.n(2);
        this.f = wg1Var.e();
        this.g = wg1Var.e();
        wg1Var.n(6);
        int f3 = wg1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            flf.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
