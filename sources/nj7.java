// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class nj7 implements jv3 {
    public String e;
    public o4c f;
    public boolean i;
    public int k;
    public int l;
    public int n;
    public int o;
    public int s;
    public boolean u;
    public byte d = 0;
    public final b08 a = new b08(2, new byte[15]);
    public final be1 b = new be1();
    public final b08 c = new b08();
    public final rz0 p = new rz0();
    public int q = -2147483647;
    public int r = -1;
    public long t = -1;
    public boolean j = true;
    public boolean m = true;
    public double g = -9.223372036854776E18d;
    public double h = -9.223372036854776E18d;

    /* JADX WARN: Removed duplicated region for block: B:53:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x045e A[SYNTHETIC] */
    @Override // jv3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(b08 b08Var) {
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
        while (b08Var.a() > 0) {
            byte b2 = this.d;
            int i6 = 8;
            int i7 = 3;
            int i8 = 1;
            if (b2 != 0) {
                b08 b08Var2 = this.c;
                rz0 rz0Var = this.p;
                if (b2 == 1) {
                    int a = b08Var.a();
                    b08 b08Var3 = this.a;
                    int min = Math.min(a, b08Var3.a());
                    b08Var.k(b08Var3.b, min, b08Var3.a);
                    b08Var3.O(min);
                    if (b08Var3.a() == 0) {
                        int i9 = b08Var3.c;
                        byte[] bArr2 = b08Var3.a;
                        be1 be1Var = this.b;
                        be1Var.j(i9, bArr2);
                        be1Var.d();
                        int a2 = axe.a(be1Var, 3, 8, 8);
                        rz0Var.b = a2;
                        if (a2 != -1) {
                            nve.a(nve.a(3L, 255L), 4294967296L);
                            if (be1Var.b() >= 2) {
                                long h = be1Var.h(2);
                                if (h == 3) {
                                    if (be1Var.b() >= 8) {
                                        long h2 = be1Var.h(8);
                                        h += h2;
                                        if (h2 == 255) {
                                            if (be1Var.b() >= 32) {
                                                h = be1Var.h(32) + h;
                                            }
                                        }
                                    }
                                }
                                j = h;
                                rz0Var.c = j;
                                if (j != -1) {
                                    if (j > 16) {
                                        throw e08.d("Contains sub-stream with an invalid packet label " + rz0Var.c);
                                    }
                                    if (j == 0) {
                                        int i10 = rz0Var.b;
                                        if (i10 == 1) {
                                            throw e08.a("Mpegh3daConfig packet with invalid packet label 0", null);
                                        }
                                        if (i10 == 2) {
                                            throw e08.a("Mpegh3daFrame packet with invalid packet label 0", null);
                                        }
                                        if (i10 == 17) {
                                            throw e08.a("AudioTruncation packet with invalid packet label 0", null);
                                        }
                                    }
                                    int a3 = axe.a(be1Var, 11, 24, 24);
                                    rz0Var.d = a3;
                                    if (a3 != -1) {
                                        this.n = 0;
                                        this.o = a3 + i9 + this.o;
                                        b08Var3.N(0);
                                        this.f.e(b08Var3.c, b08Var3);
                                        b08Var3.K(2);
                                        b08Var2.K(rz0Var.d);
                                        this.m = true;
                                        this.d = (byte) 2;
                                    }
                                }
                            }
                            j = -1;
                            rz0Var.c = j;
                            if (j != -1) {
                            }
                        }
                        int i11 = b08Var3.c;
                        if (i11 < 15) {
                            b08Var3.M(i11 + 1);
                            this.m = false;
                        }
                    } else {
                        this.m = false;
                    }
                } else {
                    if (b2 != 2) {
                        wtb.g();
                        return;
                    }
                    int i12 = rz0Var.b;
                    if (i12 == 1 || i12 == 17) {
                        int i13 = b08Var.b;
                        int min2 = Math.min(b08Var.a(), b08Var2.a());
                        b08Var.k(b08Var2.b, min2, b08Var2.a);
                        b08Var2.O(min2);
                        b08Var.N(i13);
                    }
                    int min3 = Math.min(b08Var.a(), rz0Var.d - this.n);
                    this.f.e(min3, b08Var);
                    int i14 = this.n + min3;
                    this.n = i14;
                    if (i14 != rz0Var.d) {
                        continue;
                    } else {
                        int i15 = rz0Var.b;
                        if (i15 == 1) {
                            byte[] bArr3 = b08Var2.a;
                            be1 be1Var2 = new be1(bArr3.length, bArr3);
                            int f = be1Var2.f(8);
                            int f2 = be1Var2.f(5);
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
                                        i3 = qc1.AUDIO_CONTENT_SAMPLING_RATE;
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
                                        throw e08.d("Unsupported sampling rate index " + f2);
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
                                i3 = be1Var2.f(24);
                            }
                            int f3 = be1Var2.f(3);
                            if (f3 == 0) {
                                i4 = 768;
                            } else if (f3 == 1) {
                                i4 = 1024;
                            } else if (f3 == 2 || f3 == 3) {
                                i4 = 2048;
                            } else {
                                if (f3 != 4) {
                                    throw e08.d("Unsupported coreSbrFrameLengthIndex " + f3);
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
                                    throw e08.d("Unsupported coreSbrFrameLengthIndex " + f3);
                                }
                                c = 1;
                            }
                            be1Var2.n(2);
                            axe.c(be1Var2);
                            int f4 = be1Var2.f(5);
                            int i17 = 0;
                            int i18 = 0;
                            while (true) {
                                int i19 = i8;
                                int i20 = 16;
                                if (i17 < f4 + 1) {
                                    int f5 = be1Var2.f(3);
                                    i18 = axe.a(be1Var2, 5, 8, 16) + 1 + i18;
                                    if ((f5 == 0 || f5 == 2) && be1Var2.e()) {
                                        axe.c(be1Var2);
                                    }
                                    i17++;
                                    i8 = i19;
                                } else {
                                    int a4 = axe.a(be1Var2, 4, 8, 16) + 1;
                                    be1Var2.m();
                                    int i21 = 0;
                                    while (i21 < a4) {
                                        int f6 = be1Var2.f(2);
                                        if (f6 == 0) {
                                            be1Var2.n(i7);
                                            if (be1Var2.e()) {
                                                be1Var2.n(13);
                                            }
                                            if (c > 0) {
                                                axe.b(be1Var2);
                                            }
                                        } else if (f6 == i19) {
                                            be1Var2.n(i7);
                                            if (be1Var2.e()) {
                                                be1Var2.n(13);
                                                be1Var2.m();
                                            }
                                            if (c > 0) {
                                                axe.b(be1Var2);
                                                i5 = be1Var2.f(2);
                                            } else {
                                                i5 = 0;
                                            }
                                            if (i5 > 0) {
                                                be1Var2.n(6);
                                                int f7 = be1Var2.f(2);
                                                be1Var2.n(4);
                                                if (be1Var2.e()) {
                                                    be1Var2.n(5);
                                                }
                                                if (i5 == 2 || i5 == i7) {
                                                    be1Var2.n(6);
                                                }
                                                if (f7 == 2) {
                                                    be1Var2.m();
                                                }
                                            }
                                            int floor = ((int) Math.floor(Math.log(i18 - 1) / 0.6931471805599453d)) + 1;
                                            int f8 = be1Var2.f(2);
                                            if (f8 > 0 && be1Var2.e()) {
                                                be1Var2.n(floor);
                                            }
                                            if (be1Var2.e()) {
                                                be1Var2.n(floor);
                                            }
                                            if (c == 0 && f8 == 0) {
                                                be1Var2.m();
                                            }
                                        } else if (f6 == i7) {
                                            axe.a(be1Var2, 4, i6, i20);
                                            int a5 = axe.a(be1Var2, 4, i6, i20);
                                            if (be1Var2.e()) {
                                                axe.a(be1Var2, i6, i20, 0);
                                            }
                                            be1Var2.m();
                                            if (a5 > 0) {
                                                be1Var2.n(a5 << 3);
                                            }
                                        }
                                        i21++;
                                        i6 = 8;
                                        i7 = 3;
                                        i20 = 16;
                                        i19 = 1;
                                    }
                                    if (be1Var2.e()) {
                                        int i22 = 8;
                                        int a6 = axe.a(be1Var2, 2, 4, 8) + 1;
                                        int i23 = 0;
                                        bArr = null;
                                        while (i23 < a6) {
                                            int a7 = axe.a(be1Var2, 4, i22, 16);
                                            int a8 = axe.a(be1Var2, 4, i22, 16);
                                            if (a7 == 7) {
                                                int f9 = be1Var2.f(4) + 1;
                                                be1Var2.n(4);
                                                byte[] bArr4 = new byte[f9];
                                                int i24 = 0;
                                                while (i24 < f9) {
                                                    bArr4[i24] = (byte) be1Var2.f(i22);
                                                    i24++;
                                                    i22 = 8;
                                                }
                                                bArr = bArr4;
                                            } else {
                                                be1Var2.n(a8 << 3);
                                            }
                                            i23++;
                                            i22 = 8;
                                        }
                                    } else {
                                        bArr = null;
                                    }
                                    switch (i3) {
                                        case 14700:
                                        case qc1.AUDIO_CONTENT_SAMPLING_RATE /* 16000 */:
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
                                            throw e08.d("Unsupported sampling rate " + i3);
                                    }
                                    this.q = (int) (i3 * d);
                                    this.r = (int) (i16 * d);
                                    long j2 = this.t;
                                    long j3 = rz0Var.c;
                                    if (j2 != j3) {
                                        this.t = j3;
                                        String concat = f != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(f))) : "mhm1";
                                        rb9 v = (bArr == null || bArr.length <= 0) ? null : op5.v(xec.b, bArr);
                                        hp4 hp4Var = new hp4();
                                        hp4Var.a = this.e;
                                        hp4Var.r = lh7.n("video/mp2t");
                                        hp4Var.s = lh7.n("audio/mhm1");
                                        hp4Var.O = this.q;
                                        hp4Var.k = concat;
                                        hp4Var.v = v;
                                        this.f.g(new ip4(hp4Var));
                                    }
                                    b = 1;
                                    this.u = true;
                                }
                            }
                        } else {
                            if (i15 == 17) {
                                byte[] bArr5 = b08Var2.a;
                                be1 be1Var3 = new be1(bArr5.length, bArr5);
                                if (be1Var3.e()) {
                                    be1Var3.n(2);
                                    i2 = be1Var3.f(13);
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
                    b08Var.N(b08Var.c);
                } else {
                    if ((i25 & 4) == 0) {
                        while (b08Var.a() > 0) {
                            int i26 = this.l << 8;
                            this.l = i26;
                            int A = i26 | b08Var.A();
                            this.l = A;
                            if ((A & 16777215) == 12583333) {
                                b08Var.N(b08Var.b - 3);
                                this.l = 0;
                            }
                        }
                    }
                    this.d = (byte) 1;
                }
            }
        }
    }

    @Override // jv3
    public final void d() {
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

    @Override // jv3
    public final void g(int i, long j) {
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

    @Override // jv3
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.e = b9cVar.e;
        b9cVar.b();
        this.f = p84Var.e0(b9cVar.d, 1);
    }

    @Override // jv3
    public final void e() {
    }

    @Override // jv3
    public final void f() {
    }
}
