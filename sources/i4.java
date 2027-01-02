// default package

import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i4 implements wv3 {
    public final /* synthetic */ byte a;
    public final ue1 b;
    public final r18 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public p8f h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public wo4 m;
    public int n;
    public long o;

    public i4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                ue1 ue1Var = new ue1(16, new byte[16]);
                this.b = ue1Var;
                this.c = new r18(ue1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
            default:
                ue1 ue1Var2 = new ue1(128, new byte[128]);
                this.b = ue1Var2;
                this.c = new r18(ue1Var2.b);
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
    @Override // wv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(r18 r18Var) {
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
        r18 r18Var2 = r18Var;
        byte b = this.a;
        int i18 = this.e;
        String str2 = this.d;
        String str3 = this.f;
        ue1 ue1Var = this.b;
        long j2 = -9223372036854775807L;
        byte b2 = 0;
        byte b3 = 1;
        int i19 = 2;
        r18 r18Var3 = this.c;
        int i20 = 16;
        switch (b) {
            case 0:
                this.h.getClass();
                while (r18Var2.a() > 0) {
                    int i21 = this.i;
                    if (i21 == 0) {
                        while (true) {
                            if (r18Var.a() <= 0) {
                                r18Var2 = r18Var;
                                b2 = 0;
                                b3 = 1;
                                i19 = 2;
                            } else if (this.k) {
                                int A = r18Var.A();
                                if (A == 119) {
                                    this.k = false;
                                    b3 = 1;
                                    this.i = (byte) 1;
                                    byte[] bArr = r18Var3.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.j = 2;
                                    r18Var2 = r18Var;
                                    i19 = 2;
                                    b2 = 0;
                                } else {
                                    this.k = A == 11;
                                }
                            } else {
                                this.k = r18Var.A() == 11;
                            }
                        }
                    } else if (i21 == b3) {
                        byte[] bArr2 = r18Var3.a;
                        int min = Math.min(r18Var2.a(), 128 - this.j);
                        r18Var2.k(this.j, min, bArr2);
                        int i22 = this.j + min;
                        this.j = i22;
                        if (i22 == 128) {
                            ue1Var.l(b2);
                            int[] iArr = le3.e;
                            int[] iArr2 = le3.c;
                            int i23 = (ue1Var.c << 3) + ue1Var.d;
                            ue1Var.n(40);
                            byte b4 = ue1Var.f(5) > 10 ? b3 : (byte) 0;
                            ue1Var.l(i23);
                            if (b4 != 0) {
                                ue1Var.n(i20);
                                int f = ue1Var.f(i19);
                                int i24 = f != 0 ? f != b3 ? f != i19 ? -1 : i19 : b3 : 0;
                                ue1Var.n(3);
                                i4 = (ue1Var.f(11) + b3) << b3;
                                int f2 = ue1Var.f(i19);
                                if (f2 == 3) {
                                    i6 = le3.d[ue1Var.f(i19)];
                                    i7 = 3;
                                    i8 = 6;
                                } else {
                                    int f3 = ue1Var.f(i19);
                                    int i25 = le3.b[f3];
                                    i6 = iArr2[f2];
                                    i7 = f3;
                                    i8 = i25;
                                }
                                i3 = i8 << 8;
                                int i26 = (i4 * i6) / (i8 << 5);
                                int f4 = ue1Var.f(3);
                                boolean e = ue1Var.e();
                                i2 = iArr[f4] + (e ? 1 : 0);
                                ue1Var.n(10);
                                if (ue1Var.e()) {
                                    ue1Var.n(8);
                                }
                                if (f4 == 0) {
                                    ue1Var.n(5);
                                    if (ue1Var.e()) {
                                        ue1Var.n(8);
                                    }
                                }
                                if (i24 == 1 && ue1Var.e()) {
                                    ue1Var.n(16);
                                }
                                if (ue1Var.e()) {
                                    if (f4 > 2) {
                                        ue1Var.n(2);
                                    }
                                    if ((f4 & 1) == 0 || f4 <= 2) {
                                        i13 = 6;
                                    } else {
                                        i13 = 6;
                                        ue1Var.n(6);
                                    }
                                    if ((f4 & 4) != 0) {
                                        ue1Var.n(i13);
                                    }
                                    if (e && ue1Var.e()) {
                                        ue1Var.n(5);
                                    }
                                    if (i24 == 0) {
                                        if (ue1Var.e()) {
                                            i14 = 6;
                                            ue1Var.n(6);
                                        } else {
                                            i14 = 6;
                                        }
                                        if (f4 == 0 && ue1Var.e()) {
                                            ue1Var.n(i14);
                                        }
                                        if (ue1Var.e()) {
                                            ue1Var.n(i14);
                                        }
                                        int f5 = ue1Var.f(2);
                                        if (f5 == 1) {
                                            ue1Var.n(5);
                                        } else if (f5 == 2) {
                                            ue1Var.n(12);
                                        } else if (f5 == 3) {
                                            int f6 = ue1Var.f(5);
                                            if (ue1Var.e()) {
                                                ue1Var.n(5);
                                                if (ue1Var.e()) {
                                                    i16 = 4;
                                                    ue1Var.n(4);
                                                } else {
                                                    i16 = 4;
                                                }
                                                if (ue1Var.e()) {
                                                    ue1Var.n(i16);
                                                }
                                                if (ue1Var.e()) {
                                                    ue1Var.n(i16);
                                                }
                                                if (ue1Var.e()) {
                                                    ue1Var.n(i16);
                                                }
                                                if (ue1Var.e()) {
                                                    ue1Var.n(i16);
                                                }
                                                if (ue1Var.e()) {
                                                    ue1Var.n(i16);
                                                }
                                                if (ue1Var.e()) {
                                                    ue1Var.n(i16);
                                                }
                                                if (ue1Var.e()) {
                                                    if (ue1Var.e()) {
                                                        ue1Var.n(i16);
                                                    }
                                                    if (ue1Var.e()) {
                                                        ue1Var.n(i16);
                                                    }
                                                }
                                            }
                                            if (ue1Var.e()) {
                                                ue1Var.n(5);
                                                if (ue1Var.e()) {
                                                    ue1Var.n(7);
                                                    if (ue1Var.e()) {
                                                        ue1Var.n(8);
                                                    }
                                                }
                                            }
                                            i15 = 2;
                                            ue1Var.n((f6 + 2) << 3);
                                            ue1Var.c();
                                            if (f4 < i15) {
                                                if (ue1Var.e()) {
                                                    ue1Var.n(14);
                                                }
                                                if (f4 == 0 && ue1Var.e()) {
                                                    ue1Var.n(14);
                                                }
                                            }
                                            if (ue1Var.e()) {
                                                i9 = i7;
                                                if (i9 == 0) {
                                                    ue1Var.n(5);
                                                } else {
                                                    int i27 = 0;
                                                    while (i27 < i8) {
                                                        if (ue1Var.e()) {
                                                            i17 = i27;
                                                            ue1Var.n(5);
                                                        } else {
                                                            i17 = i27;
                                                        }
                                                        i27 = i17 + 1;
                                                    }
                                                }
                                                if (ue1Var.e()) {
                                                    i10 = 3;
                                                } else {
                                                    ue1Var.n(5);
                                                    if (f4 == 2) {
                                                        ue1Var.n(4);
                                                    }
                                                    if (f4 >= 6) {
                                                        ue1Var.n(2);
                                                    }
                                                    if (ue1Var.e()) {
                                                        i12 = 8;
                                                        ue1Var.n(8);
                                                    } else {
                                                        i12 = 8;
                                                    }
                                                    if (f4 == 0 && ue1Var.e()) {
                                                        ue1Var.n(i12);
                                                    }
                                                    i10 = 3;
                                                    if (f2 < 3) {
                                                        ue1Var.m();
                                                    }
                                                }
                                                if (i24 == 0 && i9 != i10) {
                                                    ue1Var.m();
                                                }
                                                if (i24 == 2 || !(i9 == i10 || ue1Var.e())) {
                                                    i11 = 6;
                                                } else {
                                                    i11 = 6;
                                                    ue1Var.n(6);
                                                }
                                                str = (!ue1Var.e() && ue1Var.f(i11) == 1 && ue1Var.f(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                                i5 = i26;
                                            }
                                        }
                                        i15 = 2;
                                        if (f4 < i15) {
                                        }
                                        if (ue1Var.e()) {
                                        }
                                    }
                                }
                                i9 = i7;
                                if (ue1Var.e()) {
                                }
                                if (i24 == 0) {
                                    ue1Var.m();
                                }
                                if (i24 == 2) {
                                }
                                i11 = 6;
                                if (!ue1Var.e()) {
                                }
                                i5 = i26;
                            } else {
                                ue1Var.n(32);
                                int f7 = ue1Var.f(2);
                                String str4 = f7 == 3 ? null : "audio/ac3";
                                int f8 = ue1Var.f(6);
                                int i28 = le3.f[f8 / 2] * 1000;
                                int a = le3.a(f7, f8);
                                ue1Var.n(8);
                                int f9 = ue1Var.f(3);
                                if ((f9 & 1) == 0 || f9 == 1) {
                                    i = 2;
                                } else {
                                    i = 2;
                                    ue1Var.n(2);
                                }
                                if ((f9 & 4) != 0) {
                                    ue1Var.n(i);
                                }
                                if (f9 == i) {
                                    ue1Var.n(i);
                                }
                                int i29 = f7 < 3 ? iArr2[f7] : -1;
                                i2 = iArr[f9] + (ue1Var.e() ? 1 : 0);
                                i3 = 1536;
                                i4 = a;
                                i5 = i28;
                                str = str4;
                                i6 = i29;
                            }
                            int i30 = i3;
                            wo4 wo4Var = this.m;
                            if (wo4Var == null || i2 != wo4Var.N || i6 != wo4Var.P || !Objects.equals(str, wo4Var.t)) {
                                vo4 vo4Var = new vo4();
                                vo4Var.a = this.g;
                                vo4Var.r = ch7.n(str3);
                                vo4Var.s = ch7.n(str);
                                vo4Var.M = i2;
                                vo4Var.O = i6;
                                vo4Var.d = str2;
                                vo4Var.f = i18;
                                vo4Var.j = i5;
                                if ("audio/ac3".equals(str)) {
                                    vo4Var.i = i5;
                                }
                                wo4 wo4Var2 = new wo4(vo4Var);
                                this.m = wo4Var2;
                                this.h.g(wo4Var2);
                            }
                            this.n = i4;
                            this.l = (i30 * 1000000) / this.m.P;
                            r18Var3.N(0);
                            this.h.e(128, r18Var3);
                            this.i = (byte) 2;
                            r18Var2 = r18Var;
                            i19 = 2;
                            b2 = 0;
                            b3 = 1;
                        } else {
                            r18Var2 = r18Var;
                        }
                    } else if (i21 == i19) {
                        int min2 = Math.min(r18Var2.a(), this.n - this.j);
                        this.h.e(min2, r18Var2);
                        int i31 = this.j + min2;
                        this.j = i31;
                        if (i31 == this.n) {
                            d7i.q(this.o != -9223372036854775807L ? b3 : b2);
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
                while (r18Var2.a() > 0) {
                    byte b5 = this.i;
                    if (b5 == 0) {
                        j = j2;
                        while (r18Var2.a() > 0) {
                            if (this.k) {
                                int A2 = r18Var2.A();
                                this.k = A2 == 172;
                                if (A2 == 64 || A2 == 65) {
                                    Object[] objArr = A2 == 65;
                                    this.i = (byte) 1;
                                    byte[] bArr3 = r18Var3.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr == true ? 65 : 64);
                                    this.j = 2;
                                }
                            } else {
                                this.k = r18Var2.A() == 172;
                            }
                        }
                    } else if (b5 == 1) {
                        j = j2;
                        byte[] bArr4 = r18Var3.a;
                        int min3 = Math.min(r18Var2.a(), 16 - this.j);
                        r18Var2.k(this.j, min3, bArr4);
                        int i32 = this.j + min3;
                        this.j = i32;
                        if (i32 == 16) {
                            ue1Var.l(0);
                            l4 e2 = vl7.e(ue1Var);
                            char c = e2.a;
                            wo4 wo4Var3 = this.m;
                            if (wo4Var3 == null || 2 != wo4Var3.N || c != wo4Var3.P || !"audio/ac4".equals(wo4Var3.t)) {
                                vo4 vo4Var2 = new vo4();
                                vo4Var2.a = this.g;
                                vo4Var2.r = ch7.n(str3);
                                vo4Var2.s = ch7.n("audio/ac4");
                                vo4Var2.M = 2;
                                vo4Var2.O = c;
                                vo4Var2.d = str2;
                                vo4Var2.f = i18;
                                wo4 wo4Var4 = new wo4(vo4Var2);
                                this.m = wo4Var4;
                                this.h.g(wo4Var4);
                            }
                            this.n = e2.b;
                            this.l = (e2.c * 1000000) / this.m.P;
                            r18Var3.N(0);
                            this.h.e(16, r18Var3);
                            this.i = (byte) 2;
                        }
                    } else if (b5 == 2) {
                        int min4 = Math.min(r18Var2.a(), this.n - this.j);
                        this.h.e(min4, r18Var2);
                        int i33 = this.j + min4;
                        this.j = i33;
                        if (i33 == this.n) {
                            d7i.q(this.o != j2);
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

    @Override // wv3
    public final void b() {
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

    @Override // wv3
    public final void c() {
        byte b = this.a;
    }

    @Override // wv3
    public final void d() {
        byte b = this.a;
    }

    @Override // wv3
    public final void e(int i, long j) {
        switch (this.a) {
            case 0:
                this.o = j;
                break;
            default:
                this.o = j;
                break;
        }
    }

    @Override // wv3
    public final void f(g84 g84Var, ldf ldfVar) {
        switch (this.a) {
            case 0:
                ldfVar.a();
                ldfVar.b();
                this.g = ldfVar.e;
                ldfVar.b();
                this.h = g84Var.D1(ldfVar.d, 1);
                break;
            default:
                ldfVar.a();
                ldfVar.b();
                this.g = ldfVar.e;
                ldfVar.b();
                this.h = g84Var.D1(ldfVar.d, 1);
                break;
        }
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i() {
    }

    private final void j() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i4(String str) {
        this(null, 0, str, (byte) 0);
        this.a = (byte) 0;
    }
}
