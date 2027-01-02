// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cj7 implements wv3 {
    public String e;
    public p8f f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public byte d = 0;
    public final r18 a = new r18(2, new byte[15]);
    public final ue1 b = new ue1();
    public final r18 c = new r18();
    public final s01 p = new s01();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x045e A[SYNTHETIC] */
    @Override // wv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(r18 r18Var) {
        int i;
        byte b;
        int i2;
        int i3;
        int i4;
        char c;
        byte[] bArr;
        double d;
        int i5;
        long j;
        this.f.getClass();
        while (r18Var.a() > 0) {
            byte b2 = this.d;
            int i6 = 8;
            int i7 = 3;
            int i8 = 1;
            if (b2 != 0) {
                r18 r18Var2 = this.c;
                s01 s01Var = this.p;
                if (b2 == 1) {
                    int a = r18Var.a();
                    r18 r18Var3 = this.a;
                    int min = Math.min(a, r18Var3.a());
                    r18Var.k(r18Var3.b, min, r18Var3.a);
                    r18Var3.O(min);
                    if (r18Var3.a() == 0) {
                        int i9 = r18Var3.c;
                        byte[] bArr2 = r18Var3.a;
                        ue1 ue1Var = this.b;
                        ue1Var.j(i9, bArr2);
                        ue1Var.d();
                        int a2 = v4i.a(ue1Var, 3, 8, 8);
                        s01Var.b = a2;
                        if (a2 != -1) {
                            vd4.k(vd4.k(3L, 255L), 4294967296L);
                            if (ue1Var.b() >= 2) {
                                long h = ue1Var.h(2);
                                if (h == 3) {
                                    if (ue1Var.b() >= 8) {
                                        long h2 = ue1Var.h(8);
                                        h += h2;
                                        if (h2 == 255) {
                                            if (ue1Var.b() >= 32) {
                                                h = ue1Var.h(32) + h;
                                            }
                                        }
                                    }
                                }
                                j = h;
                                s01Var.c = j;
                                if (j != -1) {
                                    if (j > 16) {
                                        throw u18.d("Contains sub-stream with an invalid packet label " + s01Var.c);
                                    }
                                    if (j == 0) {
                                        int i10 = s01Var.b;
                                        if (i10 == 1) {
                                            throw u18.a("Mpegh3daConfig packet with invalid packet label 0", null);
                                        }
                                        if (i10 == 2) {
                                            throw u18.a("Mpegh3daFrame packet with invalid packet label 0", null);
                                        }
                                        if (i10 == 17) {
                                            throw u18.a("AudioTruncation packet with invalid packet label 0", null);
                                        }
                                    }
                                    int a3 = v4i.a(ue1Var, 11, 24, 24);
                                    s01Var.d = a3;
                                    if (a3 != -1) {
                                        this.n = 0;
                                        this.o = a3 + i9 + this.o;
                                        r18Var3.N(0);
                                        this.f.e(r18Var3.c, r18Var3);
                                        r18Var3.K(2);
                                        r18Var2.K(s01Var.d);
                                        this.m = true;
                                        this.d = (byte) 2;
                                    }
                                }
                            }
                            j = -1;
                            s01Var.c = j;
                            if (j != -1) {
                            }
                        }
                        int i11 = r18Var3.c;
                        if (i11 < 15) {
                            r18Var3.M(i11 + 1);
                            this.m = false;
                        }
                    } else {
                        this.m = false;
                    }
                } else {
                    if (b2 != 2) {
                        fce.a();
                        return;
                    }
                    int i12 = s01Var.b;
                    if (i12 == 1 || i12 == 17) {
                        int i13 = r18Var.b;
                        int min2 = Math.min(r18Var.a(), r18Var2.a());
                        r18Var.k(r18Var2.b, min2, r18Var2.a);
                        r18Var2.O(min2);
                        r18Var.N(i13);
                    }
                    int min3 = Math.min(r18Var.a(), s01Var.d - this.n);
                    this.f.e(min3, r18Var);
                    int i14 = this.n + min3;
                    this.n = i14;
                    if (i14 != s01Var.d) {
                        continue;
                    } else {
                        int i15 = s01Var.b;
                        if (i15 == 1) {
                            byte[] bArr3 = r18Var2.a;
                            ue1 ue1Var2 = new ue1(bArr3.length, bArr3);
                            int f = ue1Var2.f(8);
                            int f2 = ue1Var2.f(5);
                            if (f2 != 31) {
                                switch (f2) {
                                    case 0:
                                        i3 = 96000;
                                        break;
                                    case 1:
                                        i3 = 88200;
                                        break;
                                    case 2:
                                        i3 = 64000;
                                        break;
                                    case 3:
                                        i3 = 48000;
                                        break;
                                    case 4:
                                        i3 = 44100;
                                        break;
                                    case 5:
                                        i3 = 32000;
                                        break;
                                    case 6:
                                        i3 = 24000;
                                        break;
                                    case 7:
                                        i3 = 22050;
                                        break;
                                    case 8:
                                        i3 = kd1.AUDIO_CONTENT_SAMPLING_RATE;
                                        break;
                                    case 9:
                                        i3 = 12000;
                                        break;
                                    case 10:
                                        i3 = 11025;
                                        break;
                                    case 11:
                                        i3 = 8000;
                                        break;
                                    case 12:
                                        i3 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw u18.d("Unsupported sampling rate index " + f2);
                                    case 15:
                                        i3 = 57600;
                                        break;
                                    case 16:
                                        i3 = 51200;
                                        break;
                                    case 17:
                                        i3 = 40000;
                                        break;
                                    case 18:
                                        i3 = 38400;
                                        break;
                                    case 19:
                                        i3 = 34150;
                                        break;
                                    case 20:
                                        i3 = 28800;
                                        break;
                                    case 21:
                                        i3 = 25600;
                                        break;
                                    case 22:
                                        i3 = 20000;
                                        break;
                                    case 23:
                                        i3 = 19200;
                                        break;
                                    case 24:
                                        i3 = 17075;
                                        break;
                                    case 25:
                                        i3 = 14400;
                                        break;
                                    case 26:
                                        i3 = 12800;
                                        break;
                                    case 27:
                                        i3 = 9600;
                                        break;
                                }
                            } else {
                                i3 = ue1Var2.f(24);
                            }
                            int f3 = ue1Var2.f(3);
                            if (f3 == 0) {
                                i4 = 768;
                            } else if (f3 == 1) {
                                i4 = 1024;
                            } else if (f3 == 2 || f3 == 3) {
                                i4 = 2048;
                            } else {
                                if (f3 != 4) {
                                    throw u18.d("Unsupported coreSbrFrameLengthIndex " + f3);
                                }
                                i4 = TLObject.FLAG_12;
                            }
                            int i16 = i4;
                            if (f3 == 0 || f3 == 1) {
                                c = 0;
                            } else if (f3 == 2) {
                                c = 2;
                            } else if (f3 == 3) {
                                c = 3;
                            } else {
                                if (f3 != 4) {
                                    throw u18.d("Unsupported coreSbrFrameLengthIndex " + f3);
                                }
                                c = 1;
                            }
                            ue1Var2.n(2);
                            v4i.c(ue1Var2);
                            int f4 = ue1Var2.f(5);
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                int i19 = i8;
                                int i20 = 16;
                                if (i17 < f4 + 1) {
                                    int f5 = ue1Var2.f(3);
                                    i18 = v4i.a(ue1Var2, 5, 8, 16) + 1 + i18;
                                    if ((f5 == 0 || f5 == 2) && ue1Var2.e()) {
                                        v4i.c(ue1Var2);
                                    }
                                    i17++;
                                    i8 = i19;
                                } else {
                                    int a4 = v4i.a(ue1Var2, 4, 8, 16) + 1;
                                    ue1Var2.m();
                                    int i21 = 0;
                                    while (i21 < a4) {
                                        int f6 = ue1Var2.f(2);
                                        if (f6 == 0) {
                                            ue1Var2.n(i7);
                                            if (ue1Var2.e()) {
                                                ue1Var2.n(13);
                                            }
                                            if (c > 0) {
                                                v4i.b(ue1Var2);
                                            }
                                        } else if (f6 == i19) {
                                            ue1Var2.n(i7);
                                            if (ue1Var2.e()) {
                                                ue1Var2.n(13);
                                                ue1Var2.m();
                                            }
                                            if (c > 0) {
                                                v4i.b(ue1Var2);
                                                i5 = ue1Var2.f(2);
                                            } else {
                                                i5 = 0;
                                            }
                                            if (i5 > 0) {
                                                ue1Var2.n(6);
                                                int f7 = ue1Var2.f(2);
                                                ue1Var2.n(4);
                                                if (ue1Var2.e()) {
                                                    ue1Var2.n(5);
                                                }
                                                if (i5 == 2 || i5 == i7) {
                                                    ue1Var2.n(6);
                                                }
                                                if (f7 == 2) {
                                                    ue1Var2.m();
                                                }
                                            }
                                            int floor = ((int) Math.floor(Math.log(i18 - 1) / 0.6931471805599453d)) + 1;
                                            int f8 = ue1Var2.f(2);
                                            if (f8 > 0 && ue1Var2.e()) {
                                                ue1Var2.n(floor);
                                            }
                                            if (ue1Var2.e()) {
                                                ue1Var2.n(floor);
                                            }
                                            if (c == 0 && f8 == 0) {
                                                ue1Var2.m();
                                            }
                                        } else if (f6 == i7) {
                                            v4i.a(ue1Var2, 4, i6, i20);
                                            int a5 = v4i.a(ue1Var2, 4, i6, i20);
                                            if (ue1Var2.e()) {
                                                v4i.a(ue1Var2, i6, i20, 0);
                                            }
                                            ue1Var2.m();
                                            if (a5 > 0) {
                                                ue1Var2.n(a5 << 3);
                                            }
                                        }
                                        i21++;
                                        i6 = 8;
                                        i7 = 3;
                                        i20 = 16;
                                        i19 = 1;
                                    }
                                    if (ue1Var2.e()) {
                                        int i22 = 8;
                                        int a6 = v4i.a(ue1Var2, 2, 4, 8) + 1;
                                        int i23 = 0;
                                        bArr = null;
                                        while (i23 < a6) {
                                            int a7 = v4i.a(ue1Var2, 4, i22, 16);
                                            int a8 = v4i.a(ue1Var2, 4, i22, 16);
                                            if (a7 == 7) {
                                                int f9 = ue1Var2.f(4) + 1;
                                                ue1Var2.n(4);
                                                byte[] bArr4 = new byte[f9];
                                                int i24 = 0;
                                                while (i24 < f9) {
                                                    bArr4[i24] = (byte) ue1Var2.f(i22);
                                                    i24++;
                                                    i22 = 8;
                                                }
                                                bArr = bArr4;
                                            } else {
                                                ue1Var2.n(a8 << 3);
                                            }
                                            i23++;
                                            i22 = 8;
                                        }
                                    } else {
                                        bArr = null;
                                    }
                                    switch (i3) {
                                        case 14700:
                                        case kd1.AUDIO_CONTENT_SAMPLING_RATE /* 16000 */:
                                            d = 3.0d;
                                            break;
                                        case 22050:
                                        case 24000:
                                            d = 2.0d;
                                            break;
                                        case 29400:
                                        case 32000:
                                        case 58800:
                                        case 64000:
                                            d = 1.5d;
                                            break;
                                        case 44100:
                                        case 48000:
                                        case 88200:
                                        case 96000:
                                            d = 1.0d;
                                            break;
                                        default:
                                            throw u18.d("Unsupported sampling rate " + i3);
                                    }
                                    this.q = (int) (i3 * d);
                                    this.r = (int) (i16 * d);
                                    long j2 = this.t;
                                    long j3 = s01Var.c;
                                    if (j2 != j3) {
                                        this.t = j3;
                                        String concat = f != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(f))) : "mhm1";
                                        da9 v = (bArr == null || bArr.length <= 0) ? null : xp5.v(ojf.b, bArr);
                                        vo4 vo4Var = new vo4();
                                        vo4Var.a = this.e;
                                        vo4Var.r = ch7.n("video/mp2t");
                                        vo4Var.s = ch7.n("audio/mhm1");
                                        vo4Var.O = this.q;
                                        vo4Var.k = concat;
                                        vo4Var.v = v;
                                        this.f.g(new wo4(vo4Var));
                                    }
                                    b = 1;
                                    this.u = true;
                                }
                            }
                        } else {
                            if (i15 == 17) {
                                byte[] bArr5 = r18Var2.a;
                                ue1 ue1Var3 = new ue1(bArr5.length, bArr5);
                                if (ue1Var3.e()) {
                                    ue1Var3.n(2);
                                    i2 = ue1Var3.f(13);
                                } else {
                                    i2 = 0;
                                }
                                this.s = i2;
                            } else if (i15 == 2) {
                                if (this.u) {
                                    this.j = false;
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                double d2 = ((this.r - this.s) * 1000000.0d) / this.q;
                                long round = Math.round(this.g);
                                if (this.i) {
                                    this.i = false;
                                    this.g = this.h;
                                } else {
                                    this.g += d2;
                                }
                                this.f.a(round, i, this.o, 0, null);
                                this.u = false;
                                this.s = 0;
                                this.o = 0;
                            }
                            b = 1;
                        }
                        this.d = b;
                    }
                }
            } else {
                int i25 = this.k;
                if ((i25 & 2) == 0) {
                    r18Var.N(r18Var.c);
                } else {
                    if ((i25 & 4) == 0) {
                        while (r18Var.a() > 0) {
                            int i26 = this.l << 8;
                            this.l = i26;
                            int A = i26 | r18Var.A();
                            this.l = A;
                            if ((A & 16777215) == 12583333) {
                                r18Var.N(r18Var.b - 3);
                                this.l = 0;
                            }
                        }
                    }
                    this.d = (byte) 1;
                }
            }
        }
    }

    @Override // wv3
    public final void b() {
        this.d = (byte) 0;
        this.l = 0;
        this.a.K(2);
        this.n = 0;
        this.o = 0;
        this.q = -2147483647;
        this.r = -1;
        this.s = 0;
        this.t = -1L;
        this.u = false;
        this.i = false;
        this.m = true;
        this.j = true;
        this.g = -9.223372036854776E18d;
        this.h = -9.223372036854776E18d;
    }

    @Override // wv3
    public final void e(int i, long j) {
        this.k = i;
        if (!this.j && (this.o != 0 || !this.m)) {
            this.i = true;
        }
        if (j != -9223372036854775807L) {
            if (this.i) {
                this.h = j;
            } else {
                this.g = j;
            }
        }
    }

    @Override // wv3
    public final void f(g84 g84Var, ldf ldfVar) {
        ldfVar.a();
        ldfVar.b();
        this.e = ldfVar.e;
        ldfVar.b();
        this.f = g84Var.D1(ldfVar.d, 1);
    }

    @Override // wv3
    public final void c() {
    }

    @Override // wv3
    public final void d() {
    }
}
