// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class so7 implements yy3 {
    public String e;
    public axe f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public byte d = 0;
    public final z68 a = new z68(2, new byte[15]);
    public final of1 b = new of1();
    public final z68 c = new z68();
    public final h11 p = new h11();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x045e A[SYNTHETIC] */
    @Override // yy3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(z68 z68Var) {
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
        while (z68Var.a() > 0) {
            byte b2 = this.d;
            int i6 = 8;
            int i7 = 3;
            int i8 = 1;
            if (b2 != 0) {
                z68 z68Var2 = this.c;
                h11 h11Var = this.p;
                if (b2 == 1) {
                    int a = z68Var.a();
                    z68 z68Var3 = this.a;
                    int min = Math.min(a, z68Var3.a());
                    z68Var.k(z68Var3.b, min, z68Var3.a);
                    z68Var3.O(min);
                    if (z68Var3.a() == 0) {
                        int i9 = z68Var3.c;
                        byte[] bArr2 = z68Var3.a;
                        of1 of1Var = this.b;
                        of1Var.j(i9, bArr2);
                        of1Var.d();
                        int a2 = tsh.a(of1Var, 3, 8, 8);
                        h11Var.b = a2;
                        if (a2 != -1) {
                            erh.a(erh.a(3L, 255L), 4294967296L);
                            if (of1Var.b() >= 2) {
                                long h = of1Var.h(2);
                                if (h == 3) {
                                    if (of1Var.b() >= 8) {
                                        long h2 = of1Var.h(8);
                                        h += h2;
                                        if (h2 == 255) {
                                            if (of1Var.b() >= 32) {
                                                h = of1Var.h(32) + h;
                                            }
                                        }
                                    }
                                }
                                j = h;
                                h11Var.c = j;
                                if (j != -1) {
                                    if (j > 16) {
                                        throw c78.d("Contains sub-stream with an invalid packet label " + h11Var.c);
                                    }
                                    if (j == 0) {
                                        int i10 = h11Var.b;
                                        if (i10 == 1) {
                                            throw c78.a("Mpegh3daConfig packet with invalid packet label 0", null);
                                        }
                                        if (i10 == 2) {
                                            throw c78.a("Mpegh3daFrame packet with invalid packet label 0", null);
                                        }
                                        if (i10 == 17) {
                                            throw c78.a("AudioTruncation packet with invalid packet label 0", null);
                                        }
                                    }
                                    int a3 = tsh.a(of1Var, 11, 24, 24);
                                    h11Var.d = a3;
                                    if (a3 != -1) {
                                        this.n = 0;
                                        this.o = a3 + i9 + this.o;
                                        z68Var3.N(0);
                                        this.f.e(z68Var3.c, z68Var3);
                                        z68Var3.K(2);
                                        z68Var2.K(h11Var.d);
                                        this.m = true;
                                        this.d = (byte) 2;
                                    }
                                }
                            }
                            j = -1;
                            h11Var.c = j;
                            if (j != -1) {
                            }
                        }
                        int i11 = z68Var3.c;
                        if (i11 < 15) {
                            z68Var3.M(i11 + 1);
                            this.m = false;
                        }
                    } else {
                        this.m = false;
                    }
                } else {
                    if (b2 != 2) {
                        vce.a();
                        return;
                    }
                    int i12 = h11Var.b;
                    if (i12 == 1 || i12 == 17) {
                        int i13 = z68Var.b;
                        int min2 = Math.min(z68Var.a(), z68Var2.a());
                        z68Var.k(z68Var2.b, min2, z68Var2.a);
                        z68Var2.O(min2);
                        z68Var.N(i13);
                    }
                    int min3 = Math.min(z68Var.a(), h11Var.d - this.n);
                    this.f.e(min3, z68Var);
                    int i14 = this.n + min3;
                    this.n = i14;
                    if (i14 != h11Var.d) {
                        continue;
                    } else {
                        int i15 = h11Var.b;
                        if (i15 == 1) {
                            byte[] bArr3 = z68Var2.a;
                            of1 of1Var2 = new of1(bArr3.length, bArr3);
                            int f = of1Var2.f(8);
                            int f2 = of1Var2.f(5);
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
                                        i3 = ee1.AUDIO_CONTENT_SAMPLING_RATE;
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
                                        throw c78.d("Unsupported sampling rate index " + f2);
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
                                i3 = of1Var2.f(24);
                            }
                            int f3 = of1Var2.f(3);
                            if (f3 == 0) {
                                i4 = 768;
                            } else if (f3 == 1) {
                                i4 = 1024;
                            } else if (f3 == 2 || f3 == 3) {
                                i4 = 2048;
                            } else {
                                if (f3 != 4) {
                                    throw c78.d("Unsupported coreSbrFrameLengthIndex " + f3);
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
                                    throw c78.d("Unsupported coreSbrFrameLengthIndex " + f3);
                                }
                                c = 1;
                            }
                            of1Var2.n(2);
                            tsh.c(of1Var2);
                            int f4 = of1Var2.f(5);
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                int i19 = i8;
                                int i20 = 16;
                                if (i17 < f4 + 1) {
                                    int f5 = of1Var2.f(3);
                                    i18 = tsh.a(of1Var2, 5, 8, 16) + 1 + i18;
                                    if ((f5 == 0 || f5 == 2) && of1Var2.e()) {
                                        tsh.c(of1Var2);
                                    }
                                    i17++;
                                    i8 = i19;
                                } else {
                                    int a4 = tsh.a(of1Var2, 4, 8, 16) + 1;
                                    of1Var2.m();
                                    int i21 = 0;
                                    while (i21 < a4) {
                                        int f6 = of1Var2.f(2);
                                        if (f6 == 0) {
                                            of1Var2.n(i7);
                                            if (of1Var2.e()) {
                                                of1Var2.n(13);
                                            }
                                            if (c > 0) {
                                                tsh.b(of1Var2);
                                            }
                                        } else if (f6 == i19) {
                                            of1Var2.n(i7);
                                            if (of1Var2.e()) {
                                                of1Var2.n(13);
                                                of1Var2.m();
                                            }
                                            if (c > 0) {
                                                tsh.b(of1Var2);
                                                i5 = of1Var2.f(2);
                                            } else {
                                                i5 = 0;
                                            }
                                            if (i5 > 0) {
                                                of1Var2.n(6);
                                                int f7 = of1Var2.f(2);
                                                of1Var2.n(4);
                                                if (of1Var2.e()) {
                                                    of1Var2.n(5);
                                                }
                                                if (i5 == 2 || i5 == i7) {
                                                    of1Var2.n(6);
                                                }
                                                if (f7 == 2) {
                                                    of1Var2.m();
                                                }
                                            }
                                            int floor = ((int) Math.floor(Math.log(i18 - 1) / 0.6931471805599453d)) + 1;
                                            int f8 = of1Var2.f(2);
                                            if (f8 > 0 && of1Var2.e()) {
                                                of1Var2.n(floor);
                                            }
                                            if (of1Var2.e()) {
                                                of1Var2.n(floor);
                                            }
                                            if (c == 0 && f8 == 0) {
                                                of1Var2.m();
                                            }
                                        } else if (f6 == i7) {
                                            tsh.a(of1Var2, 4, i6, i20);
                                            int a5 = tsh.a(of1Var2, 4, i6, i20);
                                            if (of1Var2.e()) {
                                                tsh.a(of1Var2, i6, i20, 0);
                                            }
                                            of1Var2.m();
                                            if (a5 > 0) {
                                                of1Var2.n(a5 << 3);
                                            }
                                        }
                                        i21++;
                                        i6 = 8;
                                        i7 = 3;
                                        i20 = 16;
                                        i19 = 1;
                                    }
                                    if (of1Var2.e()) {
                                        int i22 = 8;
                                        int a6 = tsh.a(of1Var2, 2, 4, 8) + 1;
                                        int i23 = 0;
                                        bArr = null;
                                        while (i23 < a6) {
                                            int a7 = tsh.a(of1Var2, 4, i22, 16);
                                            int a8 = tsh.a(of1Var2, 4, i22, 16);
                                            if (a7 == 7) {
                                                int f9 = of1Var2.f(4) + 1;
                                                of1Var2.n(4);
                                                byte[] bArr4 = new byte[f9];
                                                int i24 = 0;
                                                while (i24 < f9) {
                                                    bArr4[i24] = (byte) of1Var2.f(i22);
                                                    i24++;
                                                    i22 = 8;
                                                }
                                                bArr = bArr4;
                                            } else {
                                                of1Var2.n(a8 << 3);
                                            }
                                            i23++;
                                            i22 = 8;
                                        }
                                    } else {
                                        bArr = null;
                                    }
                                    switch (i3) {
                                        case 14700:
                                        case ee1.AUDIO_CONTENT_SAMPLING_RATE /* 16000 */:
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
                                            throw c78.d("Unsupported sampling rate " + i3);
                                    }
                                    this.q = (int) (i3 * d);
                                    this.r = (int) (i16 * d);
                                    long j2 = this.t;
                                    long j3 = h11Var.c;
                                    if (j2 != j3) {
                                        this.t = j3;
                                        String concat = f != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(f))) : "mhm1";
                                        oh9 v = (bArr == null || bArr.length <= 0) ? null : dv5.v(t7f.b, bArr);
                                        ct4 ct4Var = new ct4();
                                        ct4Var.a = this.e;
                                        ct4Var.r = sm7.n("video/mp2t");
                                        ct4Var.s = sm7.n("audio/mhm1");
                                        ct4Var.O = this.q;
                                        ct4Var.k = concat;
                                        ct4Var.v = v;
                                        this.f.g(new dt4(ct4Var));
                                    }
                                    b = 1;
                                    this.u = true;
                                }
                            }
                        } else {
                            if (i15 == 17) {
                                byte[] bArr5 = z68Var2.a;
                                of1 of1Var3 = new of1(bArr5.length, bArr5);
                                if (of1Var3.e()) {
                                    of1Var3.n(2);
                                    i2 = of1Var3.f(13);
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
                    z68Var.N(z68Var.c);
                } else {
                    if ((i25 & 4) == 0) {
                        while (z68Var.a() > 0) {
                            int i26 = this.l << 8;
                            this.l = i26;
                            int A = i26 | z68Var.A();
                            this.l = A;
                            if ((A & 16777215) == 12583333) {
                                z68Var.N(z68Var.b - 3);
                                this.l = 0;
                            }
                        }
                    }
                    this.d = (byte) 1;
                }
            }
        }
    }

    @Override // yy3
    public final void g() {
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

    @Override // yy3
    public final void j(int i, long j) {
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

    @Override // yy3
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.e = o1fVar.e;
        o1fVar.b();
        this.f = yb4Var.X0(o1fVar.d, 1);
    }

    @Override // yy3
    public final void h() {
    }

    @Override // yy3
    public final void i() {
    }
}
