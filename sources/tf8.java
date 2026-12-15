// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tf8 implements ugc {
    public final by3 a;
    public final nf1 b = new nf1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public c3c e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public tf8(by3 by3Var) {
        this.a = by3Var;
    }

    @Override // ugc
    public final void a(int i, s68 s68Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        by3 by3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    jqd.f("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        prb.a();
                        return;
                    }
                    if (this.j != -1) {
                        jqd.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    by3Var.e();
                }
            }
            if (s68Var.c == 0) {
                by3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (s68Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                nf1 nf1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(s68Var, nf1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(s68Var, nf1Var.b, Math.min(10, this.i)) && b(s68Var, null, this.i)) {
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
                        by3Var.g(i6, j);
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
                        prb.a();
                        return;
                    }
                    int a = s68Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        s68Var.M(s68Var.b + a);
                    }
                    by3Var.b(s68Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            by3Var.e();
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
                s68Var.O(s68Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(s68 s68Var, byte[] bArr, int i) {
        int min = Math.min(s68Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            s68Var.O(min);
        } else {
            s68Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    @Override // ugc
    public final void c(c3c c3cVar, db4 db4Var, tgc tgcVar) {
        this.e = c3cVar;
        this.a.h(db4Var, tgcVar);
    }

    @Override // ugc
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
            ct8.q(f, "Unexpected start code prefix: ", "PesReader");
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
            jqd.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
