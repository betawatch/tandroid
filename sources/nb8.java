// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class nb8 implements rbc {
    public final jw3 a;
    public final ne1 b = new ne1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public zxb e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public nb8(jw3 jw3Var) {
        this.a = jw3Var;
    }

    @Override // rbc
    public final void a(int i, n28 n28Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        jw3 jw3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    bld.f("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        rmb.c();
                        return;
                    }
                    if (this.j != -1) {
                        bld.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    jw3Var.e();
                }
            }
            if (n28Var.c == 0) {
                jw3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (n28Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                ne1 ne1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(n28Var, ne1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(n28Var, ne1Var.b, Math.min(10, this.i)) && b(n28Var, null, this.i)) {
                        ne1Var.l(i5);
                        if (this.f) {
                            ne1Var.n(4);
                            ne1Var.n(1);
                            ne1Var.n(1);
                            long f = (ne1Var.f(b3) << 30) | (ne1Var.f(15) << 15) | ne1Var.f(15);
                            ne1Var.n(1);
                            if (!this.h && this.g) {
                                ne1Var.n(4);
                                ne1Var.n(1);
                                ne1Var.n(1);
                                ne1Var.n(1);
                                this.e.b((ne1Var.f(b3) << 30) | (ne1Var.f(15) << 15) | ne1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        jw3Var.g(i6, j);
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
                        rmb.c();
                        return;
                    }
                    int a = n28Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        n28Var.M(n28Var.b + a);
                    }
                    jw3Var.b(n28Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            jw3Var.e();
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
                n28Var.O(n28Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(n28 n28Var, byte[] bArr, int i) {
        int min = Math.min(n28Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            n28Var.O(min);
        } else {
            n28Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    @Override // rbc
    public final void c(zxb zxbVar, m94 m94Var, qbc qbcVar) {
        this.e = zxbVar;
        this.a.h(m94Var, qbcVar);
    }

    @Override // rbc
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        ne1 ne1Var = this.b;
        ne1Var.l(0);
        int f = ne1Var.f(24);
        if (f != 1) {
            m00.p(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        ne1Var.n(8);
        int f2 = ne1Var.f(16);
        ne1Var.n(5);
        this.k = ne1Var.e();
        ne1Var.n(2);
        this.f = ne1Var.e();
        this.g = ne1Var.e();
        ne1Var.n(6);
        int f3 = ne1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            bld.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
