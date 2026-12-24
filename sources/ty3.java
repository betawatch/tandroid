// default package

import j$.util.Objects;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ty3 implements e24 {
    public final ye8 a;
    public final String c;
    public final int d;
    public String e;
    public vmc f;
    public int h;
    public int i;
    public int j;
    public long k;
    public ix4 l;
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

    public ty3(String str, int i, int i2) {
        this.a = new ye8(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    @Override // e24
    public final void a(ye8 ye8Var) {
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
        while (ye8Var.a() > 0) {
            byte b3 = this.g;
            long j2 = -9223372036854775807L;
            ye8 ye8Var2 = this.a;
            switch (b3) {
                case 0:
                    while (true) {
                        if (ye8Var.a() > 0) {
                            int i6 = this.j << 8;
                            this.j = i6;
                            int A = i6 | ye8Var.A();
                            this.j = A;
                            int c3 = wsc.c(A);
                            this.o = c3;
                            if (c3 != 0) {
                                h(this.j);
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
                    if (!b(ye8Var, ye8Var2.a, 18)) {
                        break;
                    } else {
                        this.u = true;
                        byte[] bArr = ye8Var2.a;
                        if (this.l == null) {
                            String str = this.e;
                            dh1 d = wsc.d(bArr);
                            d.n(60);
                            int i8 = wsc.a[d.f(6)];
                            int i9 = wsc.b[d.f(4)];
                            c2 = 7;
                            int f = d.f(5);
                            c = 5;
                            int i10 = f >= 29 ? -1 : (wsc.c[f] * 1000) / 2;
                            d.n(10);
                            int i11 = i8 + (d.f(2) > 0 ? 1 : 0);
                            hx4 hx4Var = new hx4();
                            hx4Var.a = str;
                            hx4Var.r = zt7.n("video/mp2t");
                            hx4Var.s = zt7.n("audio/vnd.dts");
                            hx4Var.i = i10;
                            hx4Var.M = i11;
                            hx4Var.O = i9;
                            hx4Var.w = null;
                            hx4Var.d = this.c;
                            hx4Var.f = this.d;
                            this.l = new ix4(hx4Var);
                            this.r = true;
                        } else {
                            c = 5;
                            c2 = 7;
                        }
                        this.m = wsc.b(bArr);
                        byte b4 = bArr[0];
                        if (b4 != -2) {
                            if (b4 == -1) {
                                i = (bArr[4] & 7) << 4;
                                b2 = bArr[c2];
                            } else if (b4 != 31) {
                                i = (bArr[4] & 1) << 6;
                                b = bArr[c];
                            } else {
                                i = (bArr[c] & 7) << 4;
                                b2 = bArr[6];
                            }
                            i2 = b2 & 60;
                            this.k = oef.b(ayc.e0(this.l.P, ((i | (i2 >> 2)) + 1) << 5));
                            ye8Var2.N(0);
                            this.f.e(18, ye8Var2);
                            this.g = (byte) 6;
                            break;
                        } else {
                            i = (bArr[c] & 1) << 6;
                            b = bArr[4];
                        }
                        i2 = b & 252;
                        this.k = oef.b(ayc.e0(this.l.P, ((i | (i2 >> 2)) + 1) << 5));
                        ye8Var2.N(0);
                        this.f.e(18, ye8Var2);
                        this.g = (byte) 6;
                    }
                case 2:
                    if (b(ye8Var, ye8Var2.a, 7)) {
                        dh1 d2 = wsc.d(ye8Var2.a);
                        d2.n(42);
                        this.p = d2.f(d2.e() ? 12 : 8) + 1;
                        this.g = (byte) 3;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (b(ye8Var, ye8Var2.a, this.p)) {
                        uy3 h = wsc.h(ye8Var2.a);
                        i(h);
                        this.m = h.d;
                        long j3 = h.e;
                        if (j3 != -9223372036854775807L) {
                            this.k = j3;
                        }
                        ye8Var2.N(0);
                        this.f.e(this.p, ye8Var2);
                        this.g = (byte) 6;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (b(ye8Var, ye8Var2.a, 6)) {
                        dh1 d3 = wsc.d(ye8Var2.a);
                        d3.n(32);
                        int i12 = wsc.i(d3, wsc.i) + 1;
                        this.q = i12;
                        int i13 = this.h;
                        if (i13 > i12) {
                            int i14 = i13 - i12;
                            this.h = i13 - i14;
                            ye8Var.N(ye8Var.b - i14);
                        }
                        this.g = (byte) 5;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (b(ye8Var, ye8Var2.a, this.q)) {
                        byte[] bArr2 = ye8Var2.a;
                        dh1 d4 = wsc.d(bArr2);
                        int i15 = d4.f(32) == 1078008818 ? 1 : 0;
                        int i16 = wsc.i(d4, wsc.e);
                        int i17 = i16 + 1;
                        if (i15 == 0) {
                            j = -9223372036854775807L;
                            i3 = -2147483647;
                        } else {
                            if (!d4.e()) {
                                throw bf8.d("Only supports full channel mask-based audio presentation");
                            }
                            j = -9223372036854775807L;
                            int i18 = i16 - 1;
                            int i19 = ((bArr2[i18] << 8) & 65535) | (bArr2[i16] & 255);
                            String str2 = ayc.a;
                            int i20 = 65535;
                            for (int i21 = 0; i21 < i18; i21++) {
                                byte b5 = bArr2[i21];
                                int i22 = (((i20 >> 12) & j38.d4) ^ ((b5 & 255) >> 4)) & j38.d4;
                                int[] iArr = ayc.k;
                                int i23 = (((i20 << 4) & 65535) ^ iArr[i22]) & 65535;
                                i20 = (((i23 << 4) & 65535) ^ iArr[(((i23 >> 12) & j38.d4) ^ (b5 & 15)) & j38.d4]) & 65535;
                            }
                            if (i19 != i20) {
                                throw bf8.a("CRC check failed", null);
                            }
                            int f2 = d4.f(2);
                            if (f2 == 0) {
                                i4 = 512;
                            } else if (f2 == 1) {
                                i4 = 480;
                            } else {
                                if (f2 != 2) {
                                    throw bf8.a("Unsupported base duration index in DTS UHD header: " + f2, null);
                                }
                                i4 = 384;
                            }
                            int f3 = (d4.f(3) + 1) * i4;
                            int f4 = d4.f(2);
                            if (f4 == 0) {
                                i5 = 32000;
                            } else if (f4 == 1) {
                                i5 = 44100;
                            } else {
                                if (f4 != 2) {
                                    throw bf8.a("Unsupported clock rate index in DTS UHD header: " + f4, null);
                                }
                                i5 = 48000;
                            }
                            if (d4.e()) {
                                d4.n(36);
                            }
                            i3 = (1 << d4.f(2)) * i5;
                            j2 = ayc.g0(f3, 1000000L, i5, RoundingMode.DOWN);
                        }
                        int i24 = i3;
                        int i25 = 0;
                        for (int i26 = 0; i26 < i15; i26++) {
                            i25 += wsc.i(d4, wsc.f);
                        }
                        AtomicInteger atomicInteger = this.b;
                        if (i15 != 0) {
                            atomicInteger.set(wsc.i(d4, wsc.g));
                        }
                        int i27 = i25 + (atomicInteger.get() != 0 ? wsc.i(d4, wsc.h) : 0) + i17;
                        uy3 uy3Var = new uy3("audio/vnd.dts.uhd;profile=p2", 2, i24, i27, j2);
                        if (this.o == 3) {
                            i(uy3Var);
                        }
                        this.m = i27;
                        if (j2 == j) {
                            j2 = 0;
                        }
                        this.k = j2;
                        ye8Var2.N(0);
                        this.f.e(this.q, ye8Var2);
                        this.g = (byte) 6;
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    int min = Math.min(ye8Var.a(), this.m - this.h);
                    this.f.e(min, ye8Var);
                    int i28 = this.h + min;
                    this.h = i28;
                    int i29 = this.m;
                    if (i28 != i29) {
                        break;
                    } else if (this.o == 1) {
                        this.n = i29;
                        this.h = 0;
                        this.i = 0;
                        this.g = (byte) 7;
                        break;
                    } else {
                        alf.q(this.s != -9223372036854775807L);
                        int i30 = this.m;
                        int i31 = this.o;
                        int i32 = i30 + (i31 == 2 ? this.n : 0);
                        long j4 = this.s;
                        this.f.a(j4, i31 == 4 ? 0 : 1, i32, 0, null);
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
                    while (ye8Var.a() > 0 && this.h < 4) {
                        int i33 = this.i << 8;
                        this.i = i33;
                        this.i = i33 | ye8Var.A();
                        this.h++;
                    }
                    if (this.h != 4) {
                        break;
                    } else if (wsc.c(this.i) == 2) {
                        h(this.i);
                        this.o = 2;
                        this.i = 0;
                        this.g = (byte) 2;
                        break;
                    } else {
                        if (this.r) {
                            vmc vmcVar = this.f;
                            ix4 ix4Var = this.l;
                            ix4Var.getClass();
                            vmcVar.g(ix4Var);
                            this.r = false;
                        }
                        alf.q(this.s != -9223372036854775807L);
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
                        int i34 = this.i;
                        this.j = i34;
                        this.i = 0;
                        int c4 = wsc.c(i34);
                        this.o = c4;
                        if (c4 != 3 && c4 != 4) {
                            if (c4 == 1) {
                                h(this.j);
                                this.j = 0;
                                this.g = (byte) 1;
                                break;
                            } else {
                                this.h = 0;
                                this.g = (byte) 0;
                                break;
                            }
                        } else {
                            h(this.j);
                            this.j = 0;
                            this.g = (byte) 4;
                            break;
                        }
                    }
                default:
                    w5c.e();
                    return;
            }
        }
    }

    public final boolean b(ye8 ye8Var, byte[] bArr, int i) {
        int min = Math.min(ye8Var.a(), i - this.h);
        ye8Var.k(this.h, min, bArr);
        int i2 = this.h + min;
        this.h = i2;
        return i2 == i;
    }

    @Override // e24
    public final void c() {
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

    @Override // e24
    public final void e() {
        if (this.g == 7) {
            this.f.getClass();
            if (this.r) {
                vmc vmcVar = this.f;
                ix4 ix4Var = this.l;
                ix4Var.getClass();
                vmcVar.g(ix4Var);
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

    @Override // e24
    public final void f(int i, long j) {
        if (j != -9223372036854775807L) {
            if (this.g != 0) {
                this.t = j;
            } else {
                this.s = j;
                this.t = -9223372036854775807L;
            }
        }
    }

    @Override // e24
    public final void g(vf4 vf4Var, rrc rrcVar) {
        rrcVar.a();
        rrcVar.b();
        this.e = rrcVar.e;
        rrcVar.b();
        this.f = vf4Var.n1(rrcVar.d, 1);
    }

    public final void h(int i) {
        byte[] bArr = this.a.a;
        bArr[0] = (byte) ((i >> 24) & j38.d4);
        bArr[1] = (byte) ((i >> 16) & j38.d4);
        bArr[2] = (byte) ((i >> 8) & j38.d4);
        bArr[3] = (byte) (i & j38.d4);
        this.h = 4;
    }

    public final void i(uy3 uy3Var) {
        int i = uy3Var.b;
        int i2 = uy3Var.c;
        if (i == -2147483647 || i2 == -1) {
            return;
        }
        String str = uy3Var.a;
        if (str == null) {
            ix4 ix4Var = this.l;
            str = ix4Var != null ? ix4Var.t : null;
        }
        ix4 ix4Var2 = this.l;
        if (ix4Var2 != null && !this.r && i2 == ix4Var2.N && i == ix4Var2.P && Objects.equals(str, ix4Var2.t)) {
            return;
        }
        ix4 ix4Var3 = this.l;
        hx4 hx4Var = ix4Var3 == null ? new hx4() : ix4Var3.a();
        hx4Var.a = this.e;
        hx4Var.r = zt7.n("video/mp2t");
        hx4Var.s = zt7.n(str);
        hx4Var.M = i2;
        hx4Var.O = i;
        hx4Var.d = this.c;
        hx4Var.f = this.d;
        ix4 ix4Var4 = new ix4(hx4Var);
        this.l = ix4Var4;
        this.f.g(ix4Var4);
        this.r = false;
    }

    @Override // e24
    public final void d() {
    }
}
