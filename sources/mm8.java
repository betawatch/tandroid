// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mm8 implements npc {
    public final x04 a;
    public final eg1 b = new eg1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public pbc e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public mm8(x04 x04Var) {
        this.a = x04Var;
    }

    @Override // npc
    public final void a(int i, jd8 jd8Var) {
        int i2;
        byte b;
        long j;
        this.e.getClass();
        int i3 = i & 1;
        int i4 = -1;
        byte b2 = 2;
        int i5 = 0;
        byte b3 = 3;
        x04 x04Var = this.a;
        if (i3 != 0) {
            byte b4 = this.c;
            if (b4 != 0 && b4 != 1) {
                if (b4 == 2) {
                    v0e.g("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (b4 != 3) {
                        wzb.a();
                        return;
                    }
                    if (this.j != -1) {
                        v0e.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                    }
                    x04Var.e();
                }
            }
            if (jd8Var.c == 0) {
                x04Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i6 = i;
        while (jd8Var.a() > 0) {
            byte b5 = this.c;
            if (b5 != 0) {
                eg1 eg1Var = this.b;
                if (b5 == 1) {
                    b = b3;
                    if (b(jd8Var, eg1Var.b, 9)) {
                        this.c = e() ? (byte) 2 : (byte) 0;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                } else if (b5 == b2) {
                    if (b(jd8Var, eg1Var.b, Math.min(10, this.i)) && b(jd8Var, null, this.i)) {
                        eg1Var.l(i5);
                        if (this.f) {
                            eg1Var.n(4);
                            eg1Var.n(1);
                            eg1Var.n(1);
                            long f = (eg1Var.f(b3) << 30) | (eg1Var.f(15) << 15) | eg1Var.f(15);
                            eg1Var.n(1);
                            if (!this.h && this.g) {
                                eg1Var.n(4);
                                eg1Var.n(1);
                                eg1Var.n(1);
                                eg1Var.n(1);
                                this.e.b((eg1Var.f(b3) << 30) | (eg1Var.f(15) << 15) | eg1Var.f(15));
                                this.h = true;
                            }
                            j = this.e.b(f);
                        } else {
                            j = -9223372036854775807L;
                        }
                        i6 |= this.k ? 4 : 0;
                        x04Var.g(i6, j);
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
                        wzb.a();
                        return;
                    }
                    int a = jd8Var.a();
                    int i7 = this.j;
                    int i8 = i7 == i4 ? i5 : a - i7;
                    if (i8 > 0) {
                        a -= i8;
                        jd8Var.M(jd8Var.b + a);
                    }
                    x04Var.b(jd8Var);
                    int i9 = this.j;
                    if (i9 != i4) {
                        int i10 = i9 - a;
                        this.j = i10;
                        if (i10 == 0) {
                            x04Var.e();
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
                jd8Var.O(jd8Var.a());
            }
            b3 = b;
            i5 = i2;
            i4 = -1;
            b2 = 2;
        }
    }

    public final boolean b(jd8 jd8Var, byte[] bArr, int i) {
        int min = Math.min(jd8Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            jd8Var.O(min);
        } else {
            jd8Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        return i2 == i;
    }

    @Override // npc
    public final void c(pbc pbcVar, re4 re4Var, mpc mpcVar) {
        this.e = pbcVar;
        this.a.h(re4Var, mpcVar);
    }

    @Override // npc
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        eg1 eg1Var = this.b;
        eg1Var.l(0);
        int f = eg1Var.f(24);
        if (f != 1) {
            wz8.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        eg1Var.n(8);
        int f2 = eg1Var.f(16);
        eg1Var.n(5);
        this.k = eg1Var.e();
        eg1Var.n(2);
        this.f = eg1Var.e();
        this.g = eg1Var.e();
        eg1Var.n(6);
        int f3 = eg1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            v0e.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
