// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mb implements mv3 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public v5c h;
    public v5c i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public v5c v;
    public long w;
    public final ae1 b = new ae1(7, new byte[7]);
    public final i18 c = new i18(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public byte j = 0;
    public int k = 0;
    public short l = 256;

    public mb(int i, String str, String str2, boolean z) {
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r8v16 */
    @Override // mv3
    public final void b(i18 i18Var) {
        int i;
        byte b;
        byte b2;
        ?? r4;
        byte b3;
        int i2;
        int i3;
        this.h.getClass();
        String str = egc.a;
        while (i18Var.a() > 0) {
            byte b4 = this.j;
            i18 i18Var2 = this.c;
            byte b5 = 3;
            ae1 ae1Var = this.b;
            int i4 = 0;
            int i5 = 4;
            int i6 = 1;
            if (b4 == 0) {
                byte[] bArr = i18Var.a;
                int i7 = i18Var.b;
                int i8 = i18Var.c;
                while (true) {
                    if (i7 >= i8) {
                        i18Var.N(i7);
                        break;
                    }
                    i = i7 + 1;
                    b = b5;
                    b2 = bArr[i7];
                    int i9 = b2 & 255;
                    if (this.l != 512 || (((65280 | ((((byte) i9) & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) != 65520) {
                        r4 = i6;
                    } else {
                        if (this.n) {
                            break;
                        }
                        int i10 = i7 - 1;
                        i18Var.N(i7);
                        byte[] bArr2 = ae1Var.b;
                        if (i18Var.a() >= i6) {
                            i18Var.k(i4, i6, bArr2);
                            ae1Var.l(i5);
                            int f = ae1Var.f(i6);
                            int i11 = this.o;
                            if (i11 == -1 || f == i11) {
                                if (this.p != -1) {
                                    byte[] bArr3 = ae1Var.b;
                                    if (i18Var.a() < i6) {
                                        break;
                                    }
                                    i18Var.k(i4, i6, bArr3);
                                    ae1Var.l(2);
                                    i3 = 4;
                                    if (ae1Var.f(4) == this.p) {
                                        i18Var.N(i);
                                    }
                                } else {
                                    i3 = 4;
                                }
                                byte[] bArr4 = ae1Var.b;
                                if (i18Var.a() < i3) {
                                    break;
                                }
                                i18Var.k(i4, i3, bArr4);
                                ae1Var.l(14);
                                int f2 = ae1Var.f(13);
                                if (f2 >= 7) {
                                    byte[] bArr5 = i18Var.a;
                                    int i12 = i18Var.c;
                                    int i13 = i10 + f2;
                                    if (i13 < i12) {
                                        byte b6 = bArr5[i13];
                                        if (b6 != -1) {
                                            if (b6 == 73) {
                                                int i14 = i13 + 1;
                                                if (i14 == i12) {
                                                    break;
                                                }
                                                if (bArr5[i14] == 68) {
                                                    int i15 = i13 + 2;
                                                    if (i15 == i12) {
                                                        break;
                                                    } else if (bArr5[i15] == 51) {
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            int i16 = i13 + 1;
                                            if (i16 == i12) {
                                                break;
                                            }
                                            byte b7 = bArr5[i16];
                                            if ((((65280 | ((b7 & 255) == true ? 1 : 0)) == true ? 1 : 0) & 65526) == 65520 && ((b7 & 8) >> 3) == f) {
                                                break;
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                }
                            }
                        }
                        r4 = true;
                    }
                    short s = this.l;
                    int i17 = i9 | s;
                    if (i17 == 329) {
                        b3 = 3;
                        i2 = 0;
                        this.l = (short) 768;
                    } else if (i17 == 511) {
                        b3 = 3;
                        i2 = 0;
                        this.l = (short) 512;
                    } else if (i17 == 836) {
                        b3 = 3;
                        i2 = 0;
                        this.l = (short) 1024;
                    } else {
                        if (i17 == 1075) {
                            this.j = (byte) 2;
                            this.k = 3;
                            this.t = 0;
                            i18Var2.N(0);
                            i18Var.N(i);
                            break;
                        }
                        if (s != 256) {
                            this.l = (short) 256;
                            b3 = 3;
                            i2 = 0;
                            i6 = r4;
                            i5 = 4;
                            i4 = i2;
                            b5 = b3;
                        } else {
                            b3 = 3;
                            i2 = 0;
                        }
                    }
                    i7 = i;
                    i6 = r4;
                    i5 = 4;
                    i4 = i2;
                    b5 = b3;
                }
                this.q = (b2 & 8) >> 3;
                this.m = (b2 & 1) == 0;
                if (this.n) {
                    this.j = b;
                    this.k = 0;
                } else {
                    this.j = (byte) 1;
                    this.k = 0;
                }
                i18Var.N(i);
            } else if (b4 != 1) {
                if (b4 == 2) {
                    byte[] bArr6 = i18Var2.a;
                    int min = Math.min(i18Var.a(), 10 - this.k);
                    i18Var.k(this.k, min, bArr6);
                    int i18 = this.k + min;
                    this.k = i18;
                    if (i18 == 10) {
                        this.i.e(10, i18Var2);
                        i18Var2.N(6);
                        v5c v5cVar = this.i;
                        int z = i18Var2.z() + 10;
                        this.j = (byte) 4;
                        this.k = 10;
                        this.v = v5cVar;
                        this.w = 0L;
                        this.t = z;
                    }
                } else if (b4 == 3) {
                    int i19 = this.m ? 7 : 5;
                    byte[] bArr7 = ae1Var.b;
                    int min2 = Math.min(i18Var.a(), i19 - this.k);
                    i18Var.k(this.k, min2, bArr7);
                    int i20 = this.k + min2;
                    this.k = i20;
                    if (i20 == i19) {
                        ae1Var.l(0);
                        if (this.r) {
                            ae1Var.n(10);
                        } else {
                            int f3 = ae1Var.f(2) + 1;
                            if (f3 != 2) {
                                xjd.f("AdtsReader", "Detected audio object type: " + f3 + ", but assuming AAC LC.");
                                f3 = 2;
                            }
                            ae1Var.n(5);
                            int f4 = ae1Var.f(3);
                            int i21 = this.p;
                            byte[] bArr8 = {(byte) (((f3 << 3) & lq7.W3) | ((i21 >> 1) & 7)), (byte) (((i21 << 7) & 128) | ((f4 << 3) & lq7.E1))};
                            h1 j = tn2.j(new ae1(2, bArr8), false);
                            mp4 mp4Var = new mp4();
                            mp4Var.a = this.g;
                            mp4Var.r = oi7.n(this.f);
                            mp4Var.s = oi7.n("audio/mp4a-latm");
                            mp4Var.k = j.c;
                            mp4Var.M = j.b;
                            mp4Var.O = j.a;
                            mp4Var.v = Collections.singletonList(bArr8);
                            mp4Var.d = this.d;
                            mp4Var.f = this.e;
                            np4 np4Var = new np4(mp4Var);
                            this.s = 1024000000 / np4Var.P;
                            this.h.g(np4Var);
                            this.r = true;
                        }
                        ae1Var.n(4);
                        int f5 = ae1Var.f(13);
                        int i22 = f5 - 7;
                        if (this.m) {
                            i22 = f5 - 9;
                        }
                        v5c v5cVar2 = this.h;
                        long j2 = this.s;
                        this.j = (byte) 4;
                        this.k = 0;
                        this.v = v5cVar2;
                        this.w = j2;
                        this.t = i22;
                    }
                } else {
                    if (b4 != 4) {
                        llb.c();
                        return;
                    }
                    int min3 = Math.min(i18Var.a(), this.t - this.k);
                    this.v.e(min3, i18Var);
                    int i23 = this.k + min3;
                    this.k = i23;
                    if (i23 == this.t) {
                        u0f.p(this.u != -9223372036854775807L);
                        this.v.a(this.u, 1, this.t, 0, null);
                        this.u += this.w;
                        this.j = (byte) 0;
                        this.k = 0;
                        this.l = (short) 256;
                    }
                }
            } else if (i18Var.a() != 0) {
                ae1Var.b[0] = i18Var.a[i18Var.b];
                ae1Var.l(2);
                int f6 = ae1Var.f(4);
                int i24 = this.p;
                if (i24 == -1 || f6 == i24) {
                    if (!this.n) {
                        this.n = true;
                        this.o = this.q;
                        this.p = f6;
                    }
                    this.j = (byte) 3;
                    this.k = 0;
                } else {
                    this.n = false;
                    this.j = (byte) 0;
                    this.k = 0;
                    this.l = (short) 256;
                }
            }
        }
    }

    @Override // mv3
    public final void d() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = (byte) 0;
        this.k = 0;
        this.l = (short) 256;
    }

    @Override // mv3
    public final void g(int i, long j) {
        this.u = j;
    }

    @Override // mv3
    public final void h(r84 r84Var, iac iacVar) {
        iacVar.a();
        iacVar.b();
        this.g = iacVar.e;
        iacVar.b();
        v5c e0 = r84Var.e0(iacVar.d, 1);
        this.h = e0;
        this.v = e0;
        if (!this.a) {
            this.i = new cp3();
            return;
        }
        iacVar.a();
        iacVar.b();
        v5c e02 = r84Var.e0(iacVar.d, 5);
        this.i = e02;
        mp4 mp4Var = new mp4();
        iacVar.b();
        mp4Var.a = iacVar.e;
        mp4Var.r = oi7.n(this.f);
        mp4Var.s = oi7.n("application/id3");
        irb.w(mp4Var, e02);
    }

    @Override // mv3
    public final void e() {
    }

    @Override // mv3
    public final void f() {
    }
}
