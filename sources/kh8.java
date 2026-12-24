// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class kh8 implements mjc {
    public final dy3 a;
    public final jf1 b = new jf1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public w5c e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public kh8(dy3 dy3Var) {
        this.a = dy3Var;
    }

    @Override // mjc
    public final void a(int i, m88 m88Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        dy3 dy3Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    rtd.f("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        cub.a();
                        return;
                    }
                    if (this.j != -1) {
                        rtd.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    dy3Var.e();
                }
            }
            if (m88Var.c == 0) {
                dy3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (m88Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                jf1 jf1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(m88Var, jf1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(m88Var, jf1Var.b, Math.min(10, this.i)) && b(m88Var, null, this.i)) {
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
                        dy3Var.g(i6, j);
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
                        cub.a();
                        return;
                    }
                    int a = m88Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        m88Var.M(m88Var.b + a);
                    }
                    dy3Var.b(m88Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            dy3Var.e();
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
                m88Var.O(m88Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(m88 m88Var, byte[] bArr, int i) {
        int min = Math.min(m88Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            m88Var.O(min);
        } else {
            m88Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    @Override // mjc
    public final void c(w5c w5cVar, bb4 bb4Var, ljc ljcVar) {
        this.e = w5cVar;
        this.a.h(bb4Var, ljcVar);
    }

    @Override // mjc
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
            vu8.q(f, "Unexpected start code prefix: ", "PesReader");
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
            rtd.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
