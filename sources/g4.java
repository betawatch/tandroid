// default package

import j$.util.Objects;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class g4 implements mv3 {
    public final /* synthetic */ byte a;
    public final ae1 b;
    public final i18 c;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public v5c h;
    public byte i;
    public int j;
    public boolean k;
    public long l;
    public np4 m;
    public int n;
    public long o;

    public g4(String str, int i, String str2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                ae1 ae1Var = new ae1(16, new byte[16]);
                this.b = ae1Var;
                this.c = new i18(ae1Var.b);
                this.i = (byte) 0;
                this.j = 0;
                this.k = false;
                this.o = -9223372036854775807L;
                this.d = str;
                this.e = i;
                this.f = str2;
                break;
            default:
                ae1 ae1Var2 = new ae1(128, new byte[128]);
                this.b = ae1Var2;
                this.c = new i18(ae1Var2.b);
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
    @Override // mv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i18 i18Var) {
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
        i18 i18Var2 = i18Var;
        byte b = this.a;
        int i18 = this.e;
        String str2 = this.d;
        String str3 = this.f;
        ae1 ae1Var = this.b;
        long j2 = -9223372036854775807L;
        byte b2 = 0;
        byte b3 = 1;
        int i19 = 2;
        i18 i18Var3 = this.c;
        int i20 = 16;
        switch (b) {
            case 0:
                this.h.getClass();
                while (i18Var2.a() > 0) {
                    int i21 = this.i;
                    if (i21 == 0) {
                        while (true) {
                            if (i18Var.a() <= 0) {
                                i18Var2 = i18Var;
                                b2 = 0;
                                b3 = 1;
                                i19 = 2;
                            } else if (this.k) {
                                int A = i18Var.A();
                                if (A == 119) {
                                    this.k = false;
                                    b3 = 1;
                                    this.i = (byte) 1;
                                    byte[] bArr = i18Var3.a;
                                    bArr[0] = 11;
                                    bArr[1] = 119;
                                    this.j = 2;
                                    i18Var2 = i18Var;
                                    i19 = 2;
                                    b2 = 0;
                                } else {
                                    this.k = A == 11;
                                }
                            } else {
                                this.k = i18Var.A() == 11;
                            }
                        }
                    } else if (i21 == b3) {
                        byte[] bArr2 = i18Var3.a;
                        int min = Math.min(i18Var2.a(), 128 - this.j);
                        i18Var2.k(this.j, min, bArr2);
                        int i22 = this.j + min;
                        this.j = i22;
                        if (i22 == 128) {
                            ae1Var.l(b2);
                            int[] iArr = ge3.e;
                            int[] iArr2 = ge3.c;
                            int i23 = (ae1Var.c << 3) + ae1Var.d;
                            ae1Var.n(40);
                            byte b4 = ae1Var.f(5) > 10 ? b3 : (byte) 0;
                            ae1Var.l(i23);
                            if (b4 != 0) {
                                ae1Var.n(i20);
                                int f = ae1Var.f(i19);
                                int i24 = f != 0 ? f != b3 ? f != i19 ? -1 : i19 : b3 : 0;
                                ae1Var.n(3);
                                i4 = (ae1Var.f(11) + b3) << b3;
                                int f2 = ae1Var.f(i19);
                                if (f2 == 3) {
                                    i6 = ge3.d[ae1Var.f(i19)];
                                    i7 = 3;
                                    i8 = 6;
                                } else {
                                    int f3 = ae1Var.f(i19);
                                    int i25 = ge3.b[f3];
                                    i6 = iArr2[f2];
                                    i7 = f3;
                                    i8 = i25;
                                }
                                i3 = i8 << 8;
                                int i26 = (i4 * i6) / (i8 << 5);
                                int f4 = ae1Var.f(3);
                                boolean e = ae1Var.e();
                                i2 = iArr[f4] + (e ? 1 : 0);
                                ae1Var.n(10);
                                if (ae1Var.e()) {
                                    ae1Var.n(8);
                                }
                                if (f4 == 0) {
                                    ae1Var.n(5);
                                    if (ae1Var.e()) {
                                        ae1Var.n(8);
                                    }
                                }
                                if (i24 == 1 && ae1Var.e()) {
                                    ae1Var.n(16);
                                }
                                if (ae1Var.e()) {
                                    if (f4 > 2) {
                                        ae1Var.n(2);
                                    }
                                    if ((f4 & 1) == 0 || f4 <= 2) {
                                        i13 = 6;
                                    } else {
                                        i13 = 6;
                                        ae1Var.n(6);
                                    }
                                    if ((f4 & 4) != 0) {
                                        ae1Var.n(i13);
                                    }
                                    if (e && ae1Var.e()) {
                                        ae1Var.n(5);
                                    }
                                    if (i24 == 0) {
                                        if (ae1Var.e()) {
                                            i14 = 6;
                                            ae1Var.n(6);
                                        } else {
                                            i14 = 6;
                                        }
                                        if (f4 == 0 && ae1Var.e()) {
                                            ae1Var.n(i14);
                                        }
                                        if (ae1Var.e()) {
                                            ae1Var.n(i14);
                                        }
                                        int f5 = ae1Var.f(2);
                                        if (f5 == 1) {
                                            ae1Var.n(5);
                                        } else if (f5 == 2) {
                                            ae1Var.n(12);
                                        } else if (f5 == 3) {
                                            int f6 = ae1Var.f(5);
                                            if (ae1Var.e()) {
                                                ae1Var.n(5);
                                                if (ae1Var.e()) {
                                                    i16 = 4;
                                                    ae1Var.n(4);
                                                } else {
                                                    i16 = 4;
                                                }
                                                if (ae1Var.e()) {
                                                    ae1Var.n(i16);
                                                }
                                                if (ae1Var.e()) {
                                                    ae1Var.n(i16);
                                                }
                                                if (ae1Var.e()) {
                                                    ae1Var.n(i16);
                                                }
                                                if (ae1Var.e()) {
                                                    ae1Var.n(i16);
                                                }
                                                if (ae1Var.e()) {
                                                    ae1Var.n(i16);
                                                }
                                                if (ae1Var.e()) {
                                                    ae1Var.n(i16);
                                                }
                                                if (ae1Var.e()) {
                                                    if (ae1Var.e()) {
                                                        ae1Var.n(i16);
                                                    }
                                                    if (ae1Var.e()) {
                                                        ae1Var.n(i16);
                                                    }
                                                }
                                            }
                                            if (ae1Var.e()) {
                                                ae1Var.n(5);
                                                if (ae1Var.e()) {
                                                    ae1Var.n(7);
                                                    if (ae1Var.e()) {
                                                        ae1Var.n(8);
                                                    }
                                                }
                                            }
                                            i15 = 2;
                                            ae1Var.n((f6 + 2) << 3);
                                            ae1Var.c();
                                            if (f4 < i15) {
                                                if (ae1Var.e()) {
                                                    ae1Var.n(14);
                                                }
                                                if (f4 == 0 && ae1Var.e()) {
                                                    ae1Var.n(14);
                                                }
                                            }
                                            if (ae1Var.e()) {
                                                i9 = i7;
                                                if (i9 == 0) {
                                                    ae1Var.n(5);
                                                } else {
                                                    int i27 = 0;
                                                    while (i27 < i8) {
                                                        if (ae1Var.e()) {
                                                            i17 = i27;
                                                            ae1Var.n(5);
                                                        } else {
                                                            i17 = i27;
                                                        }
                                                        i27 = i17 + 1;
                                                    }
                                                }
                                                if (ae1Var.e()) {
                                                    i10 = 3;
                                                } else {
                                                    ae1Var.n(5);
                                                    if (f4 == 2) {
                                                        ae1Var.n(4);
                                                    }
                                                    if (f4 >= 6) {
                                                        ae1Var.n(2);
                                                    }
                                                    if (ae1Var.e()) {
                                                        i12 = 8;
                                                        ae1Var.n(8);
                                                    } else {
                                                        i12 = 8;
                                                    }
                                                    if (f4 == 0 && ae1Var.e()) {
                                                        ae1Var.n(i12);
                                                    }
                                                    i10 = 3;
                                                    if (f2 < 3) {
                                                        ae1Var.m();
                                                    }
                                                }
                                                if (i24 == 0 && i9 != i10) {
                                                    ae1Var.m();
                                                }
                                                if (i24 == 2 || !(i9 == i10 || ae1Var.e())) {
                                                    i11 = 6;
                                                } else {
                                                    i11 = 6;
                                                    ae1Var.n(6);
                                                }
                                                str = (!ae1Var.e() && ae1Var.f(i11) == 1 && ae1Var.f(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                                                i5 = i26;
                                            }
                                        }
                                        i15 = 2;
                                        if (f4 < i15) {
                                        }
                                        if (ae1Var.e()) {
                                        }
                                    }
                                }
                                i9 = i7;
                                if (ae1Var.e()) {
                                }
                                if (i24 == 0) {
                                    ae1Var.m();
                                }
                                if (i24 == 2) {
                                }
                                i11 = 6;
                                if (!ae1Var.e()) {
                                }
                                i5 = i26;
                            } else {
                                ae1Var.n(32);
                                int f7 = ae1Var.f(2);
                                String str4 = f7 == 3 ? null : "audio/ac3";
                                int f8 = ae1Var.f(6);
                                int i28 = ge3.f[f8 / 2] * 1000;
                                int a = ge3.a(f7, f8);
                                ae1Var.n(8);
                                int f9 = ae1Var.f(3);
                                if ((f9 & 1) == 0 || f9 == 1) {
                                    i = 2;
                                } else {
                                    i = 2;
                                    ae1Var.n(2);
                                }
                                if ((f9 & 4) != 0) {
                                    ae1Var.n(i);
                                }
                                if (f9 == i) {
                                    ae1Var.n(i);
                                }
                                int i29 = f7 < 3 ? iArr2[f7] : -1;
                                i2 = iArr[f9] + (ae1Var.e() ? 1 : 0);
                                i3 = 1536;
                                i4 = a;
                                i5 = i28;
                                str = str4;
                                i6 = i29;
                            }
                            int i30 = i3;
                            np4 np4Var = this.m;
                            if (np4Var == null || i2 != np4Var.N || i6 != np4Var.P || !Objects.equals(str, np4Var.t)) {
                                mp4 mp4Var = new mp4();
                                mp4Var.a = this.g;
                                mp4Var.r = oi7.n(str3);
                                mp4Var.s = oi7.n(str);
                                mp4Var.M = i2;
                                mp4Var.O = i6;
                                mp4Var.d = str2;
                                mp4Var.f = i18;
                                mp4Var.j = i5;
                                if ("audio/ac3".equals(str)) {
                                    mp4Var.i = i5;
                                }
                                np4 np4Var2 = new np4(mp4Var);
                                this.m = np4Var2;
                                this.h.g(np4Var2);
                            }
                            this.n = i4;
                            this.l = (i30 * 1000000) / this.m.P;
                            i18Var3.N(0);
                            this.h.e(128, i18Var3);
                            this.i = (byte) 2;
                            i18Var2 = i18Var;
                            i19 = 2;
                            b2 = 0;
                            b3 = 1;
                        } else {
                            i18Var2 = i18Var;
                        }
                    } else if (i21 == i19) {
                        int min2 = Math.min(i18Var2.a(), this.n - this.j);
                        this.h.e(min2, i18Var2);
                        int i31 = this.j + min2;
                        this.j = i31;
                        if (i31 == this.n) {
                            u0f.p(this.o != -9223372036854775807L ? b3 : b2);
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
                while (i18Var2.a() > 0) {
                    byte b5 = this.i;
                    if (b5 == 0) {
                        j = j2;
                        while (i18Var2.a() > 0) {
                            if (this.k) {
                                int A2 = i18Var2.A();
                                this.k = A2 == 172;
                                if (A2 == 64 || A2 == 65) {
                                    Object[] objArr = A2 == 65;
                                    this.i = (byte) 1;
                                    byte[] bArr3 = i18Var3.a;
                                    bArr3[0] = -84;
                                    bArr3[1] = (byte) (objArr == true ? 65 : 64);
                                    this.j = 2;
                                }
                            } else {
                                this.k = i18Var2.A() == 172;
                            }
                        }
                    } else if (b5 == 1) {
                        j = j2;
                        byte[] bArr4 = i18Var3.a;
                        int min3 = Math.min(i18Var2.a(), 16 - this.j);
                        i18Var2.k(this.j, min3, bArr4);
                        int i32 = this.j + min3;
                        this.j = i32;
                        if (i32 == 16) {
                            ae1Var.l(0);
                            j4 e2 = bn7.e(ae1Var);
                            char c = e2.a;
                            np4 np4Var3 = this.m;
                            if (np4Var3 == null || 2 != np4Var3.N || c != np4Var3.P || !"audio/ac4".equals(np4Var3.t)) {
                                mp4 mp4Var2 = new mp4();
                                mp4Var2.a = this.g;
                                mp4Var2.r = oi7.n(str3);
                                mp4Var2.s = oi7.n("audio/ac4");
                                mp4Var2.M = 2;
                                mp4Var2.O = c;
                                mp4Var2.d = str2;
                                mp4Var2.f = i18;
                                np4 np4Var4 = new np4(mp4Var2);
                                this.m = np4Var4;
                                this.h.g(np4Var4);
                            }
                            this.n = e2.b;
                            this.l = (e2.c * 1000000) / this.m.P;
                            i18Var3.N(0);
                            this.h.e(16, i18Var3);
                            this.i = (byte) 2;
                        }
                    } else if (b5 == 2) {
                        int min4 = Math.min(i18Var2.a(), this.n - this.j);
                        this.h.e(min4, i18Var2);
                        int i33 = this.j + min4;
                        this.j = i33;
                        if (i33 == this.n) {
                            u0f.p(this.o != j2);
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

    @Override // mv3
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

    @Override // mv3
    public final void e() {
        byte b = this.a;
    }

    @Override // mv3
    public final void f() {
        byte b = this.a;
    }

    @Override // mv3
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

    @Override // mv3
    public final void h(r84 r84Var, iac iacVar) {
        switch (this.a) {
            case 0:
                iacVar.a();
                iacVar.b();
                this.g = iacVar.e;
                iacVar.b();
                this.h = r84Var.e0(iacVar.d, 1);
                break;
            default:
                iacVar.a();
                iacVar.b();
                this.g = iacVar.e;
                iacVar.b();
                this.h = r84Var.e0(iacVar.d, 1);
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
