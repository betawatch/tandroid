// default package

import j$.util.Objects;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g4 implements x04 {
    public final /* synthetic */ byte a;
    public final eg1 b;
    public final jd8 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public rkc h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public ew4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                eg1 eg1Var = new eg1(16, new byte[16]);
                this.b = eg1Var;
                this.c = new jd8(eg1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
            default:
                eg1 eg1Var2 = new eg1(128, new byte[128]);
                this.b = eg1Var2;
                this.c = new jd8(eg1Var2.b);
                this.i = (byte) 0;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03d8  */
    @Override // x04
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(jd8 jd8Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        String str;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        long j;
        jd8 jd8Var2 = jd8Var;
        byte b = this.a;
        int i18 = this.e;
        String str2 = this.d;
        String str3 = this.f;
        eg1 eg1Var = this.b;
        long j2 = -9223372036854775807L;
        byte b2 = 0;
        byte b3 = 1;
        int i19 = 2;
        jd8 jd8Var3 = this.c;
        int i20 = 16;
        switch (b) {
            case 0:
                this.h.getClass();
                while (jd8Var2.a() > 0) {
                    int i21 = this.i;
                    if (i21 == 0) {
                        while (true) {
                            if (jd8Var.a() <= 0) {
                                jd8Var2 = jd8Var;
                                b2 = 0;
                                b3 = 1;
                                i19 = 2;
                            } else if (this.k) {
                                int A = jd8Var.A();
                                if (A == 119) {
                                    this.k = false;
                                    b3 = 1;
                                    this.i = (byte) 1;
                                    byte[] bArr = jd8Var3.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.j = 2;
                                    jd8Var2 = jd8Var;
                                    i19 = 2;
                                    b2 = 0;
                                } else {
                                    this.k = A == 11;
                                }
                            } else {
                                this.k = jd8Var.A() == 11;
                            }
                        }
                    } else if (i21 == b3) {
                        byte[] bArr2 = jd8Var3.a;
                        int min = Math.min(jd8Var2.a(), 128 - this.j);
                        jd8Var2.k(this.j, min, bArr2);
                        int i22 = this.j + min;
                        this.j = i22;
                        if (i22 == 128) {
                            eg1Var.l(b2);
                            int[] iArr = ej3.e;
                            int[] iArr2 = ej3.c;
                            int i23 = (eg1Var.c << 3) + eg1Var.d;
                            eg1Var.n(40);
                            byte b4 = eg1Var.f(5) > 10 ? b3 : (byte) 0;
                            eg1Var.l(i23);
                            if (b4 != 0) {
                                eg1Var.n(i20);
                                int f = eg1Var.f(i19);
                                int i24 = f != 0 ? f != b3 ? f != i19 ? -1 : i19 : b3 : 0;
                                eg1Var.n(3);
                                i4 = (eg1Var.f(11) + b3) << b3;
                                int f2 = eg1Var.f(i19);
                                if (f2 == 3) {
                                    i6 = ej3.d[eg1Var.f(i19)];
                                    i7 = 3;
                                    i8 = 6;
                                } else {
                                    int f3 = eg1Var.f(i19);
                                    int i25 = ej3.b[f3];
                                    i6 = iArr2[f2];
                                    i7 = f3;
                                    i8 = i25;
                                }
                                i3 = i8 << 8;
                                int i26 = (i4 * i6) / (i8 << 5);
                                int f4 = eg1Var.f(3);
                                boolean e = eg1Var.e();
                                i2 = iArr[f4] + (e ? 1 : 0);
                                eg1Var.n(10);
                                if (eg1Var.e()) {
                                    eg1Var.n(8);
                                }
                                if (f4 == 0) {
                                    eg1Var.n(5);
                                    if (eg1Var.e()) {
                                        eg1Var.n(8);
                                    }
                                }
                                if (i24 == 1 && eg1Var.e()) {
                                    eg1Var.n(16);
                                }
                                if (eg1Var.e()) {
                                    if (f4 > 2) {
                                        eg1Var.n(2);
                                    }
                                    if ((f4 & 1) == 0 || f4 <= 2) {
                                        i13 = 6;
                                    } else {
                                        i13 = 6;
                                        eg1Var.n(6);
                                    }
                                    if ((f4 & 4) != 0) {
                                        eg1Var.n(i13);
                                    }
                                    if (e && eg1Var.e()) {
                                        eg1Var.n(5);
                                    }
                                    if (i24 == 0) {
                                        if (eg1Var.e()) {
                                            i14 = 6;
                                            eg1Var.n(6);
                                        } else {
                                            i14 = 6;
                                        }
                                        if (f4 == 0 && eg1Var.e()) {
                                            eg1Var.n(i14);
                                        }
                                        if (eg1Var.e()) {
                                            eg1Var.n(i14);
                                        }
                                        int f5 = eg1Var.f(2);
                                        if (f5 == 1) {
                                            eg1Var.n(5);
                                        } else if (f5 == 2) {
                                            eg1Var.n(12);
                                        } else if (f5 == 3) {
                                            int f6 = eg1Var.f(5);
                                            if (eg1Var.e()) {
                                                eg1Var.n(5);
                                                if (eg1Var.e()) {
                                                    i16 = 4;
                                                    eg1Var.n(4);
                                                } else {
                                                    i16 = 4;
                                                }
                                                if (eg1Var.e()) {
                                                    eg1Var.n(i16);
                                                }
                                                if (eg1Var.e()) {
                                                    eg1Var.n(i16);
                                                }
                                                if (eg1Var.e()) {
                                                    eg1Var.n(i16);
                                                }
                                                if (eg1Var.e()) {
                                                    eg1Var.n(i16);
                                                }
                                                if (eg1Var.e()) {
                                                    eg1Var.n(i16);
                                                }
                                                if (eg1Var.e()) {
                                                    eg1Var.n(i16);
                                                }
                                                if (eg1Var.e()) {
                                                    if (eg1Var.e()) {
                                                        eg1Var.n(i16);
                                                    }
                                                    if (eg1Var.e()) {
                                                        eg1Var.n(i16);
                                                    }
                                                }
                                            }
                                            if (eg1Var.e()) {
                                                eg1Var.n(5);
                                                if (eg1Var.e()) {
                                                    eg1Var.n(7);
                                                    if (eg1Var.e()) {
                                                        eg1Var.n(8);
                                                    }
                                                }
                                            }
                                            i15 = 2;
                                            eg1Var.n((f6 + 2) << 3);
                                            eg1Var.c();
                                            if (f4 < i15) {
                                                if (eg1Var.e()) {
                                                    eg1Var.n(14);
                                                }
                                                if (f4 == 0 && eg1Var.e()) {
                                                    eg1Var.n(14);
                                                }
                                            }
                                            if (eg1Var.e()) {
                                                i9 = i7;
                                                if (i9 == 0) {
                                                    eg1Var.n(5);
                                                } else {
                                                    int i27 = 0;
                                                    while (i27 < i8) {
                                                        if (eg1Var.e()) {
                                                            i17 = i27;
                                                            eg1Var.n(5);
                                                        } else {
                                                            i17 = i27;
                                                        }
                                                        i27 = i17 + 1;
                                                    }
                                                }
                                                if (eg1Var.e()) {
                                                    i10 = 3;
                                                } else {
                                                    eg1Var.n(5);
                                                    if (f4 == 2) {
                                                        eg1Var.n(4);
                                                    }
                                                    if (f4 >= 6) {
                                                        eg1Var.n(2);
                                                    }
                                                    if (eg1Var.e()) {
                                                        i12 = 8;
                                                        eg1Var.n(8);
                                                    } else {
                                                        i12 = 8;
                                                    }
                                                    if (f4 == 0 && eg1Var.e()) {
                                                        eg1Var.n(i12);
                                                    }
                                                    i10 = 3;
                                                    if (f2 < 3) {
                                                        eg1Var.m();
                                                    }
                                                }
                                                if (i24 == 0 && i9 != i10) {
                                                    eg1Var.m();
                                                }
                                                if (i24 == 2 || !(i9 == i10 || eg1Var.e())) {
                                                    i11 = 6;
                                                } else {
                                                    i11 = 6;
                                                    eg1Var.n(6);
                                                }
                                                str = (!eg1Var.e() && eg1Var.f(i11) == 1 && eg1Var.f(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                                i5 = i26;
                                            }
                                        }
                                        i15 = 2;
                                        if (f4 < i15) {
                                        }
                                        if (eg1Var.e()) {
                                        }
                                    }
                                }
                                i9 = i7;
                                if (eg1Var.e()) {
                                }
                                if (i24 == 0) {
                                    eg1Var.m();
                                }
                                if (i24 == 2) {
                                }
                                i11 = 6;
                                if (!eg1Var.e()) {
                                }
                                i5 = i26;
                            } else {
                                eg1Var.n(32);
                                int f7 = eg1Var.f(2);
                                String str4 = f7 == 3 ? null : "audio/ac3";
                                int f8 = eg1Var.f(6);
                                int i28 = ej3.f[f8 / 2] * 1000;
                                int a = ej3.a(f7, f8);
                                eg1Var.n(8);
                                int f9 = eg1Var.f(3);
                                if ((f9 & 1) == 0 || f9 == 1) {
                                    i = 2;
                                } else {
                                    i = 2;
                                    eg1Var.n(2);
                                }
                                if ((f9 & 4) != 0) {
                                    eg1Var.n(i);
                                }
                                if (f9 == i) {
                                    eg1Var.n(i);
                                }
                                int i29 = f7 < 3 ? iArr2[f7] : -1;
                                i2 = iArr[f9] + (eg1Var.e() ? 1 : 0);
                                i3 = 1536;
                                i4 = a;
                                i5 = i28;
                                str = str4;
                                i6 = i29;
                            }
                            int i30 = i3;
                            ew4 ew4Var = this.m;
                            if (ew4Var == null || i2 != ew4Var.N || i6 != ew4Var.P || !Objects.equals(str, ew4Var.t)) {
                                dw4 dw4Var = new dw4();
                                dw4Var.a = this.g;
                                dw4Var.r = ns7.n(str3);
                                dw4Var.s = ns7.n(str);
                                dw4Var.M = i2;
                                dw4Var.O = i6;
                                dw4Var.d = str2;
                                dw4Var.f = i18;
                                dw4Var.j = i5;
                                if ("audio/ac3".equals(str)) {
                                    dw4Var.i = i5;
                                }
                                ew4 ew4Var2 = new ew4(dw4Var);
                                this.m = ew4Var2;
                                this.h.g(ew4Var2);
                            }
                            this.n = i4;
                            this.l = (i30 * 1000000) / this.m.P;
                            jd8Var3.N(0);
                            this.h.e(128, jd8Var3);
                            this.i = (byte) 2;
                            jd8Var2 = jd8Var;
                            i19 = 2;
                            b2 = 0;
                            b3 = 1;
                        } else {
                            jd8Var2 = jd8Var;
                        }
                    } else if (i21 == i19) {
                        int min2 = Math.min(jd8Var2.a(), this.n - this.j);
                        this.h.e(min2, jd8Var2);
                        int i31 = this.j + min2;
                        this.j = i31;
                        if (i31 == this.n) {
                            nif.q(this.o != -9223372036854775807L ? b3 : b2);
                            this.h.a(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.i = b2;
                        }
                    }
                    i20 = 16;
                }
                break;
            default:
                this.h.getClass();
                while (jd8Var2.a() > 0) {
                    byte b5 = this.i;
                    if (b5 == 0) {
                        j = j2;
                        while (jd8Var2.a() > 0) {
                            if (this.k) {
                                int A2 = jd8Var2.A();
                                this.k = A2 == 172;
                                if (A2 == 64 || A2 == 65) {
                                    Object[] objArr = A2 == 65;
                                    this.i = (byte) 1;
                                    byte[] bArr3 = jd8Var3.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr == true ? 65 : 64);
                                    this.j = 2;
                                }
                            } else {
                                this.k = jd8Var2.A() == 172;
                            }
                        }
                    } else if (b5 == 1) {
                        j = j2;
                        byte[] bArr4 = jd8Var3.a;
                        int min3 = Math.min(jd8Var2.a(), 16 - this.j);
                        jd8Var2.k(this.j, min3, bArr4);
                        int i32 = this.j + min3;
                        this.j = i32;
                        if (i32 == 16) {
                            eg1Var.l(0);
                            j4 e2 = ix7.e(eg1Var);
                            char c = e2.a;
                            ew4 ew4Var3 = this.m;
                            if (ew4Var3 == null || 2 != ew4Var3.N || c != ew4Var3.P || !"audio/ac4".equals(ew4Var3.t)) {
                                dw4 dw4Var2 = new dw4();
                                dw4Var2.a = this.g;
                                dw4Var2.r = ns7.n(str3);
                                dw4Var2.s = ns7.n("audio/ac4");
                                dw4Var2.M = 2;
                                dw4Var2.O = c;
                                dw4Var2.d = str2;
                                dw4Var2.f = i18;
                                ew4 ew4Var4 = new ew4(dw4Var2);
                                this.m = ew4Var4;
                                this.h.g(ew4Var4);
                            }
                            this.n = e2.b;
                            this.l = (e2.c * 1000000) / this.m.P;
                            jd8Var3.N(0);
                            this.h.e(16, jd8Var3);
                            this.i = (byte) 2;
                        }
                    } else if (b5 == 2) {
                        int min4 = Math.min(jd8Var2.a(), this.n - this.j);
                        this.h.e(min4, jd8Var2);
                        int i33 = this.j + min4;
                        this.j = i33;
                        if (i33 == this.n) {
                            nif.q(this.o != j2);
                            j = j2;
                            this.h.a(this.o, 1, this.n, 0, null);
                            this.o += this.l;
                            this.i = (byte) 0;
                        }
                    }
                    j2 = j;
                }
                break;
        }
    }

    @Override // x04
    public final void d() {
        switch (this.a) {
            case 0:
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                break;
            default:
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                break;
        }
    }

    @Override // x04
    public final void e() {
        byte b = this.a;
    }

    @Override // x04
    public final void f() {
        byte b = this.a;
    }

    @Override // x04
    public final void g(int i, long j) {
        switch (this.a) {
            case 0:
                this.o = j;
                break;
            default:
                this.o = j;
                break;
        }
    }

    @Override // x04
    public final void h(re4 re4Var, mpc mpcVar) {
        switch (this.a) {
            case 0:
                mpcVar.a();
                mpcVar.b();
                this.g = mpcVar.e;
                mpcVar.b();
                this.h = re4Var.I1(mpcVar.d, 1);
                break;
            default:
                mpcVar.a();
                mpcVar.b();
                this.g = mpcVar.e;
                mpcVar.b();
                this.h = re4Var.I1(mpcVar.d, 1);
                break;
        }
    }

    private final void a() {
    }

    private final void c() {
    }

    private final void i() {
    }

    private final void j() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g4(String str) {
        this(null, 0, str, (byte) 0);
        this.a = (byte) 0;
    }
}
