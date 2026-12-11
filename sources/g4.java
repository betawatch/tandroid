// default package

import j$.util.Objects;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class g4 implements lx3 {
    public final /* synthetic */ byte a;
    public final jf1 b;
    public final o58 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public dac h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public sr4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                jf1 jf1Var = new jf1(16, new byte[16]);
                this.b = jf1Var;
                this.c = new o58(jf1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
            default:
                jf1 jf1Var2 = new jf1(128, new byte[128]);
                this.b = jf1Var2;
                this.c = new o58(jf1Var2.b);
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
    @Override // lx3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(o58 o58Var) {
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
        o58 o58Var2 = o58Var;
        byte b = this.a;
        int i18 = this.e;
        String str2 = this.d;
        String str3 = this.f;
        jf1 jf1Var = this.b;
        long j2 = -9223372036854775807L;
        byte b2 = 0;
        byte b3 = 1;
        int i19 = 2;
        o58 o58Var3 = this.c;
        int i20 = 16;
        switch (b) {
            case 0:
                this.h.getClass();
                while (o58Var2.a() > 0) {
                    int i21 = this.i;
                    if (i21 == 0) {
                        while (true) {
                            if (o58Var.a() <= 0) {
                                o58Var2 = o58Var;
                                b2 = 0;
                                b3 = 1;
                                i19 = 2;
                            } else if (this.k) {
                                int A = o58Var.A();
                                if (A == 119) {
                                    this.k = false;
                                    b3 = 1;
                                    this.i = (byte) 1;
                                    byte[] bArr = o58Var3.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.j = 2;
                                    o58Var2 = o58Var;
                                    i19 = 2;
                                    b2 = 0;
                                } else {
                                    this.k = A == 11;
                                }
                            } else {
                                this.k = o58Var.A() == 11;
                            }
                        }
                    } else if (i21 == b3) {
                        byte[] bArr2 = o58Var3.a;
                        int min = Math.min(o58Var2.a(), 128 - this.j);
                        o58Var2.k(this.j, min, bArr2);
                        int i22 = this.j + min;
                        this.j = i22;
                        if (i22 == 128) {
                            jf1Var.l(b2);
                            int[] iArr = dg3.e;
                            int[] iArr2 = dg3.c;
                            int i23 = (jf1Var.c << 3) + jf1Var.d;
                            jf1Var.n(40);
                            byte b4 = jf1Var.f(5) > 10 ? b3 : (byte) 0;
                            jf1Var.l(i23);
                            if (b4 != 0) {
                                jf1Var.n(i20);
                                int f = jf1Var.f(i19);
                                int i24 = f != 0 ? f != b3 ? f != i19 ? -1 : i19 : b3 : 0;
                                jf1Var.n(3);
                                i4 = (jf1Var.f(11) + b3) << b3;
                                int f2 = jf1Var.f(i19);
                                if (f2 == 3) {
                                    i6 = dg3.d[jf1Var.f(i19)];
                                    i7 = 3;
                                    i8 = 6;
                                } else {
                                    int f3 = jf1Var.f(i19);
                                    int i25 = dg3.b[f3];
                                    i6 = iArr2[f2];
                                    i7 = f3;
                                    i8 = i25;
                                }
                                i3 = i8 << 8;
                                int i26 = (i4 * i6) / (i8 << 5);
                                int f4 = jf1Var.f(3);
                                boolean e = jf1Var.e();
                                i2 = iArr[f4] + (e ? 1 : 0);
                                jf1Var.n(10);
                                if (jf1Var.e()) {
                                    jf1Var.n(8);
                                }
                                if (f4 == 0) {
                                    jf1Var.n(5);
                                    if (jf1Var.e()) {
                                        jf1Var.n(8);
                                    }
                                }
                                if (i24 == 1 && jf1Var.e()) {
                                    jf1Var.n(16);
                                }
                                if (jf1Var.e()) {
                                    if (f4 > 2) {
                                        jf1Var.n(2);
                                    }
                                    if ((f4 & 1) == 0 || f4 <= 2) {
                                        i13 = 6;
                                    } else {
                                        i13 = 6;
                                        jf1Var.n(6);
                                    }
                                    if ((f4 & 4) != 0) {
                                        jf1Var.n(i13);
                                    }
                                    if (e && jf1Var.e()) {
                                        jf1Var.n(5);
                                    }
                                    if (i24 == 0) {
                                        if (jf1Var.e()) {
                                            i14 = 6;
                                            jf1Var.n(6);
                                        } else {
                                            i14 = 6;
                                        }
                                        if (f4 == 0 && jf1Var.e()) {
                                            jf1Var.n(i14);
                                        }
                                        if (jf1Var.e()) {
                                            jf1Var.n(i14);
                                        }
                                        int f5 = jf1Var.f(2);
                                        if (f5 == 1) {
                                            jf1Var.n(5);
                                        } else if (f5 == 2) {
                                            jf1Var.n(12);
                                        } else if (f5 == 3) {
                                            int f6 = jf1Var.f(5);
                                            if (jf1Var.e()) {
                                                jf1Var.n(5);
                                                if (jf1Var.e()) {
                                                    i16 = 4;
                                                    jf1Var.n(4);
                                                } else {
                                                    i16 = 4;
                                                }
                                                if (jf1Var.e()) {
                                                    jf1Var.n(i16);
                                                }
                                                if (jf1Var.e()) {
                                                    jf1Var.n(i16);
                                                }
                                                if (jf1Var.e()) {
                                                    jf1Var.n(i16);
                                                }
                                                if (jf1Var.e()) {
                                                    jf1Var.n(i16);
                                                }
                                                if (jf1Var.e()) {
                                                    jf1Var.n(i16);
                                                }
                                                if (jf1Var.e()) {
                                                    jf1Var.n(i16);
                                                }
                                                if (jf1Var.e()) {
                                                    if (jf1Var.e()) {
                                                        jf1Var.n(i16);
                                                    }
                                                    if (jf1Var.e()) {
                                                        jf1Var.n(i16);
                                                    }
                                                }
                                            }
                                            if (jf1Var.e()) {
                                                jf1Var.n(5);
                                                if (jf1Var.e()) {
                                                    jf1Var.n(7);
                                                    if (jf1Var.e()) {
                                                        jf1Var.n(8);
                                                    }
                                                }
                                            }
                                            i15 = 2;
                                            jf1Var.n((f6 + 2) << 3);
                                            jf1Var.c();
                                            if (f4 < i15) {
                                                if (jf1Var.e()) {
                                                    jf1Var.n(14);
                                                }
                                                if (f4 == 0 && jf1Var.e()) {
                                                    jf1Var.n(14);
                                                }
                                            }
                                            if (jf1Var.e()) {
                                                i9 = i7;
                                                if (i9 == 0) {
                                                    jf1Var.n(5);
                                                } else {
                                                    int i27 = 0;
                                                    while (i27 < i8) {
                                                        if (jf1Var.e()) {
                                                            i17 = i27;
                                                            jf1Var.n(5);
                                                        } else {
                                                            i17 = i27;
                                                        }
                                                        i27 = i17 + 1;
                                                    }
                                                }
                                                if (jf1Var.e()) {
                                                    i10 = 3;
                                                } else {
                                                    jf1Var.n(5);
                                                    if (f4 == 2) {
                                                        jf1Var.n(4);
                                                    }
                                                    if (f4 >= 6) {
                                                        jf1Var.n(2);
                                                    }
                                                    if (jf1Var.e()) {
                                                        i12 = 8;
                                                        jf1Var.n(8);
                                                    } else {
                                                        i12 = 8;
                                                    }
                                                    if (f4 == 0 && jf1Var.e()) {
                                                        jf1Var.n(i12);
                                                    }
                                                    i10 = 3;
                                                    if (f2 < 3) {
                                                        jf1Var.m();
                                                    }
                                                }
                                                if (i24 == 0 && i9 != i10) {
                                                    jf1Var.m();
                                                }
                                                if (i24 == 2 || !(i9 == i10 || jf1Var.e())) {
                                                    i11 = 6;
                                                } else {
                                                    i11 = 6;
                                                    jf1Var.n(6);
                                                }
                                                str = (!jf1Var.e() && jf1Var.f(i11) == 1 && jf1Var.f(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                                i5 = i26;
                                            }
                                        }
                                        i15 = 2;
                                        if (f4 < i15) {
                                        }
                                        if (jf1Var.e()) {
                                        }
                                    }
                                }
                                i9 = i7;
                                if (jf1Var.e()) {
                                }
                                if (i24 == 0) {
                                    jf1Var.m();
                                }
                                if (i24 == 2) {
                                }
                                i11 = 6;
                                if (!jf1Var.e()) {
                                }
                                i5 = i26;
                            } else {
                                jf1Var.n(32);
                                int f7 = jf1Var.f(2);
                                String str4 = f7 == 3 ? null : "audio/ac3";
                                int f8 = jf1Var.f(6);
                                int i28 = dg3.f[f8 / 2] * 1000;
                                int a = dg3.a(f7, f8);
                                jf1Var.n(8);
                                int f9 = jf1Var.f(3);
                                if ((f9 & 1) == 0 || f9 == 1) {
                                    i = 2;
                                } else {
                                    i = 2;
                                    jf1Var.n(2);
                                }
                                if ((f9 & 4) != 0) {
                                    jf1Var.n(i);
                                }
                                if (f9 == i) {
                                    jf1Var.n(i);
                                }
                                int i29 = f7 < 3 ? iArr2[f7] : -1;
                                i2 = iArr[f9] + (jf1Var.e() ? 1 : 0);
                                i3 = 1536;
                                i4 = a;
                                i5 = i28;
                                str = str4;
                                i6 = i29;
                            }
                            int i30 = i3;
                            sr4 sr4Var = this.m;
                            if (sr4Var == null || i2 != sr4Var.N || i6 != sr4Var.P || !Objects.equals(str, sr4Var.t)) {
                                rr4 rr4Var = new rr4();
                                rr4Var.a = this.g;
                                rr4Var.r = tl7.n(str3);
                                rr4Var.s = tl7.n(str);
                                rr4Var.M = i2;
                                rr4Var.O = i6;
                                rr4Var.d = str2;
                                rr4Var.f = i18;
                                rr4Var.j = i5;
                                if ("audio/ac3".equals(str)) {
                                    rr4Var.i = i5;
                                }
                                sr4 sr4Var2 = new sr4(rr4Var);
                                this.m = sr4Var2;
                                this.h.g(sr4Var2);
                            }
                            this.n = i4;
                            this.l = (i30 * 1000000) / this.m.P;
                            o58Var3.N(0);
                            this.h.e(128, o58Var3);
                            this.i = (byte) 2;
                            o58Var2 = o58Var;
                            i19 = 2;
                            b2 = 0;
                            b3 = 1;
                        } else {
                            o58Var2 = o58Var;
                        }
                    } else if (i21 == i19) {
                        int min2 = Math.min(o58Var2.a(), this.n - this.j);
                        this.h.e(min2, o58Var2);
                        int i31 = this.j + min2;
                        this.j = i31;
                        if (i31 == this.n) {
                            g5f.p(this.o != -9223372036854775807L ? b3 : b2);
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
                while (o58Var2.a() > 0) {
                    byte b5 = this.i;
                    if (b5 == 0) {
                        j = j2;
                        while (o58Var2.a() > 0) {
                            if (this.k) {
                                int A2 = o58Var2.A();
                                this.k = A2 == 172;
                                if (A2 == 64 || A2 == 65) {
                                    Object[] objArr = A2 == 65;
                                    this.i = (byte) 1;
                                    byte[] bArr3 = o58Var3.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr == true ? 65 : 64);
                                    this.j = 2;
                                }
                            } else {
                                this.k = o58Var2.A() == 172;
                            }
                        }
                    } else if (b5 == 1) {
                        j = j2;
                        byte[] bArr4 = o58Var3.a;
                        int min3 = Math.min(o58Var2.a(), 16 - this.j);
                        o58Var2.k(this.j, min3, bArr4);
                        int i32 = this.j + min3;
                        this.j = i32;
                        if (i32 == 16) {
                            jf1Var.l(0);
                            j4 e2 = dq7.e(jf1Var);
                            char c = e2.a;
                            sr4 sr4Var3 = this.m;
                            if (sr4Var3 == null || 2 != sr4Var3.N || c != sr4Var3.P || !"audio/ac4".equals(sr4Var3.t)) {
                                rr4 rr4Var2 = new rr4();
                                rr4Var2.a = this.g;
                                rr4Var2.r = tl7.n(str3);
                                rr4Var2.s = tl7.n("audio/ac4");
                                rr4Var2.M = 2;
                                rr4Var2.O = c;
                                rr4Var2.d = str2;
                                rr4Var2.f = i18;
                                sr4 sr4Var4 = new sr4(rr4Var2);
                                this.m = sr4Var4;
                                this.h.g(sr4Var4);
                            }
                            this.n = e2.b;
                            this.l = (e2.c * 1000000) / this.m.P;
                            o58Var3.N(0);
                            this.h.e(16, o58Var3);
                            this.i = (byte) 2;
                        }
                    } else if (b5 == 2) {
                        int min4 = Math.min(o58Var2.a(), this.n - this.j);
                        this.h.e(min4, o58Var2);
                        int i33 = this.j + min4;
                        this.j = i33;
                        if (i33 == this.n) {
                            g5f.p(this.o != j2);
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

    @Override // lx3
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

    @Override // lx3
    public final void e() {
        byte b = this.a;
    }

    @Override // lx3
    public final void f() {
        byte b = this.a;
    }

    @Override // lx3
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

    @Override // lx3
    public final void h(na4 na4Var, tec tecVar) {
        switch (this.a) {
            case 0:
                tecVar.a();
                tecVar.b();
                this.g = tecVar.e;
                tecVar.b();
                this.h = na4Var.o0(tecVar.d, 1);
                break;
            default:
                tecVar.a();
                tecVar.b();
                this.g = tecVar.e;
                tecVar.b();
                this.h = na4Var.o0(tecVar.d, 1);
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
