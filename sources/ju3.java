// default package

import j$.util.Objects;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ju3 implements nx3 {
    public final z58 a;
    public final String c;
    public final int d;
    public String e;
    public jac f;
    public int h;
    public int i;
    public int j;
    public long k;
    public ur4 l;
    public int m;
    public int n;
    public int o;
    public boolean r;
    public boolean u;
    public boolean v;
    public byte g = 0;
    public long s = -9223372036854775807L;
    public long t = -9223372036854775807L;
    public final AtomicInteger b = new AtomicInteger();
    public int p = -1;
    public int q = -1;

    public ju3(String str, int i, int i2) {
        this.a = new z58(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    public final boolean a(z58 z58Var, byte[] bArr, int i) {
        int min = Math.min(z58Var.a(), i - this.h);
        z58Var.k(this.h, min, bArr);
        int i2 = this.h + min;
        this.h = i2;
        return i2 == i;
    }

    @Override // nx3
    public final void b(z58 z58Var) {
        char c;
        char c2;
        int i;
        byte b;
        int i2;
        byte b2;
        long j;
        int i3;
        int i4;
        int i5;
        this.f.getClass();
        while (z58Var.a() > 0) {
            byte b3 = this.g;
            long j2 = -9223372036854775807L;
            z58 z58Var2 = this.a;
            switch (b3) {
                case 0:
                    while (true) {
                        if (z58Var.a() > 0) {
                            int i6 = this.j << 8;
                            this.j = i6;
                            int A = i6 | z58Var.A();
                            this.j = A;
                            int b4 = xcd.b(A);
                            this.o = b4;
                            if (b4 != 0) {
                                c(this.j);
                                this.j = 0;
                                if (!this.v || this.o != 2) {
                                    int i7 = this.o;
                                    if (i7 == 1) {
                                        this.v = false;
                                    }
                                    if (i7 != 3 && i7 != 4) {
                                        if (i7 == 1) {
                                            this.g = (byte) 1;
                                            break;
                                        } else {
                                            this.g = (byte) 2;
                                            break;
                                        }
                                    } else {
                                        this.g = (byte) 4;
                                        break;
                                    }
                                } else {
                                    this.h = 0;
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case 1:
                    if (!a(z58Var, z58Var2.a, 18)) {
                        break;
                    } else {
                        this.u = true;
                        byte[] bArr = z58Var2.a;
                        if (this.l == null) {
                            String str = this.e;
                            kf1 c3 = xcd.c(bArr);
                            c3.n(60);
                            int i8 = xcd.a[c3.f(6)];
                            int i9 = xcd.b[c3.f(4)];
                            c2 = 7;
                            int f = c3.f(5);
                            c = 5;
                            int i10 = f >= 29 ? -1 : (xcd.c[f] * 1000) / 2;
                            c3.n(10);
                            int i11 = i8 + (c3.f(2) > 0 ? 1 : 0);
                            tr4 tr4Var = new tr4();
                            tr4Var.a = str;
                            tr4Var.r = gm7.n("video/mp2t");
                            tr4Var.s = gm7.n("audio/vnd.dts");
                            tr4Var.i = i10;
                            tr4Var.M = i11;
                            tr4Var.O = i9;
                            tr4Var.w = null;
                            tr4Var.d = this.c;
                            tr4Var.f = this.d;
                            this.l = new ur4(tr4Var);
                            this.r = true;
                        } else {
                            c = 5;
                            c2 = 7;
                        }
                        this.m = xcd.a(bArr);
                        byte b5 = bArr[0];
                        if (b5 != -2) {
                            if (b5 == -1) {
                                i = (bArr[4] & 7) << 4;
                                b2 = bArr[c2];
                            } else if (b5 != 31) {
                                i = (bArr[4] & 1) << 6;
                                b = bArr[c];
                            } else {
                                i = (bArr[c] & 7) << 4;
                                b2 = bArr[6];
                            }
                            i2 = b2 & 60;
                            this.k = jze.b(wkc.Z(this.l.P, ((i | (i2 >> 2)) + 1) << 5));
                            z58Var2.N(0);
                            this.f.e(18, z58Var2);
                            this.g = (byte) 6;
                            break;
                        } else {
                            i = (bArr[c] & 1) << 6;
                            b = bArr[4];
                        }
                        i2 = b & 252;
                        this.k = jze.b(wkc.Z(this.l.P, ((i | (i2 >> 2)) + 1) << 5));
                        z58Var2.N(0);
                        this.f.e(18, z58Var2);
                        this.g = (byte) 6;
                    }
                case 2:
                    if (a(z58Var, z58Var2.a, 7)) {
                        kf1 c4 = xcd.c(z58Var2.a);
                        c4.n(42);
                        this.p = c4.f(c4.e() ? 12 : 8) + 1;
                        this.g = (byte) 3;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (a(z58Var, z58Var2.a, this.p)) {
                        ku3 f2 = xcd.f(z58Var2.a);
                        i(f2);
                        this.m = f2.d;
                        long j3 = f2.e;
                        if (j3 != -9223372036854775807L) {
                            this.k = j3;
                        }
                        z58Var2.N(0);
                        this.f.e(this.p, z58Var2);
                        this.g = (byte) 6;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (a(z58Var, z58Var2.a, 6)) {
                        kf1 c5 = xcd.c(z58Var2.a);
                        c5.n(32);
                        int g = xcd.g(c5, xcd.i) + 1;
                        this.q = g;
                        int i12 = this.h;
                        if (i12 > g) {
                            int i13 = i12 - g;
                            this.h = i12 - i13;
                            z58Var.N(z58Var.b - i13);
                        }
                        this.g = (byte) 5;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (a(z58Var, z58Var2.a, this.q)) {
                        byte[] bArr2 = z58Var2.a;
                        kf1 c6 = xcd.c(bArr2);
                        int i14 = c6.f(32) == 1078008818 ? 1 : 0;
                        int g2 = xcd.g(c6, xcd.e);
                        int i15 = g2 + 1;
                        if (i14 == 0) {
                            j = -9223372036854775807L;
                            i3 = -2147483647;
                        } else {
                            if (!c6.e()) {
                                throw c68.d("Only supports full channel mask-based audio presentation");
                            }
                            j = -9223372036854775807L;
                            int i16 = g2 - 1;
                            int i17 = ((bArr2[i16] << 8) & 65535) | (bArr2[g2] & 255);
                            String str2 = wkc.a;
                            int i18 = 65535;
                            for (int i19 = 0; i19 < i16; i19++) {
                                byte b6 = bArr2[i19];
                                int i20 = (((i18 >> 12) & dv7.d4) ^ ((b6 & 255) >> 4)) & dv7.d4;
                                int[] iArr = wkc.k;
                                int i21 = (((i18 << 4) & 65535) ^ iArr[i20]) & 65535;
                                i18 = (((i21 << 4) & 65535) ^ iArr[(((i21 >> 12) & dv7.d4) ^ (b6 & 15)) & dv7.d4]) & 65535;
                            }
                            if (i17 != i18) {
                                throw c68.a("CRC check failed", null);
                            }
                            int f3 = c6.f(2);
                            if (f3 == 0) {
                                i4 = 512;
                            } else if (f3 == 1) {
                                i4 = 480;
                            } else {
                                if (f3 != 2) {
                                    throw c68.a("Unsupported base duration index in DTS UHD header: " + f3, null);
                                }
                                i4 = 384;
                            }
                            int f4 = (c6.f(3) + 1) * i4;
                            int f5 = c6.f(2);
                            if (f5 == 0) {
                                i5 = 32000;
                            } else if (f5 == 1) {
                                i5 = 44100;
                            } else {
                                if (f5 != 2) {
                                    throw c68.a("Unsupported clock rate index in DTS UHD header: " + f5, null);
                                }
                                i5 = 48000;
                            }
                            if (c6.e()) {
                                c6.n(36);
                            }
                            i3 = (1 << c6.f(2)) * i5;
                            j2 = wkc.b0(f4, 1000000L, i5, RoundingMode.DOWN);
                        }
                        int i22 = i3;
                        int i23 = 0;
                        for (int i24 = 0; i24 < i14; i24++) {
                            i23 += xcd.g(c6, xcd.f);
                        }
                        AtomicInteger atomicInteger = this.b;
                        if (i14 != 0) {
                            atomicInteger.set(xcd.g(c6, xcd.g));
                        }
                        int g3 = i23 + (atomicInteger.get() != 0 ? xcd.g(c6, xcd.h) : 0) + i15;
                        ku3 ku3Var = new ku3("audio/vnd.dts.uhd;profile=p2", 2, i22, g3, j2);
                        if (this.o == 3) {
                            i(ku3Var);
                        }
                        this.m = g3;
                        if (j2 == j) {
                            j2 = 0;
                        }
                        this.k = j2;
                        z58Var2.N(0);
                        this.f.e(this.q, z58Var2);
                        this.g = (byte) 6;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    int min = Math.min(z58Var.a(), this.m - this.h);
                    this.f.e(min, z58Var);
                    int i25 = this.h + min;
                    this.h = i25;
                    int i26 = this.m;
                    if (i25 != i26) {
                        break;
                    } else if (this.o == 1) {
                        this.n = i26;
                        this.h = 0;
                        this.i = 0;
                        this.g = (byte) 7;
                        break;
                    } else {
                        p5f.p(this.s != -9223372036854775807L);
                        int i27 = this.m;
                        int i28 = this.o;
                        int i29 = i27 + (i28 == 2 ? this.n : 0);
                        long j4 = this.s;
                        this.f.a(j4, i28 == 4 ? 0 : 1, i29, 0, null);
                        this.s += this.k;
                        long j5 = this.t;
                        if (j5 != -9223372036854775807L) {
                            if (j5 != j4) {
                                this.s = j5;
                            }
                            this.t = -9223372036854775807L;
                        }
                        this.n = 0;
                        this.g = (byte) 0;
                        break;
                    }
                case 7:
                    while (z58Var.a() > 0 && this.h < 4) {
                        int i30 = this.i << 8;
                        this.i = i30;
                        this.i = i30 | z58Var.A();
                        this.h++;
                    }
                    if (this.h != 4) {
                        break;
                    } else if (xcd.b(this.i) == 2) {
                        c(this.i);
                        this.o = 2;
                        this.i = 0;
                        this.g = (byte) 2;
                        break;
                    } else {
                        if (this.r) {
                            jac jacVar = this.f;
                            ur4 ur4Var = this.l;
                            ur4Var.getClass();
                            jacVar.g(ur4Var);
                            this.r = false;
                        }
                        p5f.p(this.s != -9223372036854775807L);
                        long j6 = this.s;
                        this.f.a(j6, 1, this.n, 0, null);
                        this.s += this.k;
                        long j7 = this.t;
                        if (j7 != -9223372036854775807L) {
                            if (j7 != j6) {
                                this.s = j7;
                            }
                            this.t = -9223372036854775807L;
                        }
                        this.n = 0;
                        int i31 = this.i;
                        this.j = i31;
                        this.i = 0;
                        int b7 = xcd.b(i31);
                        this.o = b7;
                        if (b7 != 3 && b7 != 4) {
                            if (b7 == 1) {
                                c(this.j);
                                this.j = 0;
                                this.g = (byte) 1;
                                break;
                            } else {
                                this.h = 0;
                                this.g = (byte) 0;
                                break;
                            }
                        } else {
                            c(this.j);
                            this.j = 0;
                            this.g = (byte) 4;
                            break;
                        }
                    }
                default:
                    bqb.b();
                    return;
            }
        }
    }

    public final void c(int i) {
        byte[] bArr = this.a.a;
        bArr[0] = (byte) ((i >> 24) & dv7.d4);
        bArr[1] = (byte) ((i >> 16) & dv7.d4);
        bArr[2] = (byte) ((i >> 8) & dv7.d4);
        bArr[3] = (byte) (i & dv7.d4);
        this.h = 4;
    }

    @Override // nx3
    public final void d() {
        this.g = (byte) 0;
        this.h = 0;
        this.j = 0;
        this.i = 0;
        this.n = 0;
        this.s = -9223372036854775807L;
        this.t = -9223372036854775807L;
        this.b.set(0);
        this.r = false;
        this.v = this.u;
    }

    @Override // nx3
    public final void f() {
        if (this.g == 7) {
            this.f.getClass();
            if (this.r) {
                jac jacVar = this.f;
                ur4 ur4Var = this.l;
                ur4Var.getClass();
                jacVar.g(ur4Var);
                this.r = false;
            }
            long j = this.s;
            if (j != -9223372036854775807L) {
                this.f.a(j, 1, this.n, 0, null);
                this.s += this.k;
            }
            this.n = 0;
            this.h = 0;
            this.j = 0;
            this.i = 0;
            this.g = (byte) 0;
        }
    }

    @Override // nx3
    public final void g(int i, long j) {
        if (j != -9223372036854775807L) {
            if (this.g != 0) {
                this.t = j;
            } else {
                this.s = j;
                this.t = -9223372036854775807L;
            }
        }
    }

    @Override // nx3
    public final void h(oa4 oa4Var, yec yecVar) {
        yecVar.a();
        yecVar.b();
        this.e = yecVar.e;
        yecVar.b();
        this.f = oa4Var.m0(yecVar.d, 1);
    }

    public final void i(ku3 ku3Var) {
        int i = ku3Var.b;
        int i2 = ku3Var.c;
        if (i == -2147483647 || i2 == -1) {
            return;
        }
        String str = ku3Var.a;
        if (str == null) {
            ur4 ur4Var = this.l;
            str = ur4Var != null ? ur4Var.t : null;
        }
        ur4 ur4Var2 = this.l;
        if (ur4Var2 != null && !this.r && i2 == ur4Var2.N && i == ur4Var2.P && Objects.equals(str, ur4Var2.t)) {
            return;
        }
        ur4 ur4Var3 = this.l;
        tr4 tr4Var = ur4Var3 == null ? new tr4() : ur4Var3.a();
        tr4Var.a = this.e;
        tr4Var.r = gm7.n("video/mp2t");
        tr4Var.s = gm7.n(str);
        tr4Var.M = i2;
        tr4Var.O = i;
        tr4Var.d = this.c;
        tr4Var.f = this.d;
        ur4 ur4Var4 = new ur4(tr4Var);
        this.l = ur4Var4;
        this.f.g(ur4Var4);
        this.r = false;
    }

    @Override // nx3
    public final void e() {
    }
}
