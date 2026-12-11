// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class oe8 implements uec {
    public final lx3 a;
    public final jf1 b = new jf1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public d1c e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public oe8(lx3 lx3Var) {
        this.a = lx3Var;
    }

    @Override // uec
    public final void a(int i, o58 o58Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        lx3 lx3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    hod.f("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        xpb.b();
                        return;
                    }
                    if (this.j != -1) {
                        hod.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    lx3Var.e();
                }
            }
            if (o58Var.c == 0) {
                lx3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (o58Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                jf1 jf1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(o58Var, jf1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(o58Var, jf1Var.b, Math.min(10, this.i)) && b(o58Var, null, this.i)) {
                        jf1Var.l(i5);
                        if (this.f) {
                            jf1Var.n(4);
                            jf1Var.n(1);
                            jf1Var.n(1);
                            long f = (jf1Var.f(b3) << 30) | (jf1Var.f(15) << 15) | jf1Var.f(15);
                            jf1Var.n(1);
                            if (!this.h && this.g) {
                                jf1Var.n(4);
                                jf1Var.n(1);
                                jf1Var.n(1);
                                jf1Var.n(1);
                                this.e.b((jf1Var.f(b3) << 30) | (jf1Var.f(15) << 15) | jf1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        lx3Var.g(i6, j);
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
                        xpb.b();
                        return;
                    }
                    int a = o58Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        o58Var.M(o58Var.b + a);
                    }
                    lx3Var.b(o58Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            lx3Var.e();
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
                o58Var.O(o58Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(o58 o58Var, byte[] bArr, int i) {
        int min = Math.min(o58Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            o58Var.O(min);
        } else {
            o58Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    @Override // uec
    public final void c(d1c d1cVar, na4 na4Var, tec tecVar) {
        this.e = d1cVar;
        this.a.h(na4Var, tecVar);
    }

    @Override // uec
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        jf1 jf1Var = this.b;
        jf1Var.l(0);
        int f = jf1Var.f(24);
        if (f != 1) {
            j10.p(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        jf1Var.n(8);
        int f2 = jf1Var.f(16);
        jf1Var.n(5);
        this.k = jf1Var.e();
        jf1Var.n(2);
        this.f = jf1Var.e();
        this.g = jf1Var.e();
        jf1Var.n(6);
        int f3 = jf1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            hod.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
