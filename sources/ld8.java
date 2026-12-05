// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ld8 implements zdc {
    public final fx3 a;
    public final af1 b = new af1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public h0c e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public ld8(fx3 fx3Var) {
        this.a = fx3Var;
    }

    @Override // zdc
    public final void a(int i, l48 l48Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        fx3 fx3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    qnd.f("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        xob.b();
                        return;
                    }
                    if (this.j != -1) {
                        qnd.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    fx3Var.e();
                }
            }
            if (l48Var.c == 0) {
                fx3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (l48Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                af1 af1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(l48Var, af1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(l48Var, af1Var.b, Math.min(10, this.i)) && b(l48Var, null, this.i)) {
                        af1Var.l(i5);
                        if (this.f) {
                            af1Var.n(4);
                            af1Var.n(1);
                            af1Var.n(1);
                            long f = (af1Var.f(b3) << 30) | (af1Var.f(15) << 15) | af1Var.f(15);
                            af1Var.n(1);
                            if (!this.h && this.g) {
                                af1Var.n(4);
                                af1Var.n(1);
                                af1Var.n(1);
                                af1Var.n(1);
                                this.e.b((af1Var.f(b3) << 30) | (af1Var.f(15) << 15) | af1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        fx3Var.g(i6, j);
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
                        xob.b();
                        return;
                    }
                    int a = l48Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        l48Var.M(l48Var.b + a);
                    }
                    fx3Var.b(l48Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            fx3Var.e();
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
                l48Var.O(l48Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(l48 l48Var, byte[] bArr, int i) {
        int min = Math.min(l48Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            l48Var.O(min);
        } else {
            l48Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    @Override // zdc
    public final void c(h0c h0cVar, ga4 ga4Var, ydc ydcVar) {
        this.e = h0cVar;
        this.a.h(ga4Var, ydcVar);
    }

    @Override // zdc
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        af1 af1Var = this.b;
        af1Var.l(0);
        int f = af1Var.f(24);
        if (f != 1) {
            a10.p(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        af1Var.n(8);
        int f2 = af1Var.f(16);
        af1Var.n(5);
        this.k = af1Var.e();
        af1Var.n(2);
        this.f = af1Var.e();
        this.g = af1Var.e();
        af1Var.n(6);
        int f3 = af1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            qnd.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
