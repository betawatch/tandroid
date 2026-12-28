// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nb implements yy3 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public axe h;
    public axe i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public axe v;
    public long w;
    public final of1 b = new of1(7, new byte[7]);
    public final z68 c = new z68(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public byte j = 0;
    public int k = 0;
    public short l = 256;

    public nb(int i, String str, String str2, boolean z) {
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
    @Override // yy3
    public final void e(z68 z68Var) {
        int i;
        byte b;
        byte b2;
        ?? r4;
        byte b3;
        int i2;
        int i3;
        this.h.getClass();
        String str = t7f.a;
        while (z68Var.a() > 0) {
            byte b4 = this.j;
            z68 z68Var2 = this.c;
            byte b5 = 3;
            of1 of1Var = this.b;
            int i4 = 0;
            int i5 = 4;
            int i6 = 1;
            if (b4 == 0) {
                byte[] bArr = z68Var.a;
                int i7 = z68Var.b;
                int i8 = z68Var.c;
                while (true) {
                    if (i7 >= i8) {
                        z68Var.N(i7);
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
                        z68Var.N(i7);
                        byte[] bArr2 = of1Var.b;
                        if (z68Var.a() >= i6) {
                            z68Var.k(i4, i6, bArr2);
                            of1Var.l(i5);
                            int f = of1Var.f(i6);
                            int i11 = this.o;
                            if (i11 == -1 || f == i11) {
                                if (this.p != -1) {
                                    byte[] bArr3 = of1Var.b;
                                    if (z68Var.a() < i6) {
                                        break;
                                    }
                                    z68Var.k(i4, i6, bArr3);
                                    of1Var.l(2);
                                    i3 = 4;
                                    if (of1Var.f(4) == this.p) {
                                        z68Var.N(i);
                                    }
                                } else {
                                    i3 = 4;
                                }
                                byte[] bArr4 = of1Var.b;
                                if (z68Var.a() < i3) {
                                    break;
                                }
                                z68Var.k(i4, i3, bArr4);
                                of1Var.l(14);
                                int f2 = of1Var.f(13);
                                if (f2 >= 7) {
                                    byte[] bArr5 = z68Var.a;
                                    int i12 = z68Var.c;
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
                            z68Var2.N(0);
                            z68Var.N(i);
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
                z68Var.N(i);
            } else if (b4 != 1) {
                if (b4 == 2) {
                    byte[] bArr6 = z68Var2.a;
                    int min = Math.min(z68Var.a(), 10 - this.k);
                    z68Var.k(this.k, min, bArr6);
                    int i18 = this.k + min;
                    this.k = i18;
                    if (i18 == 10) {
                        this.i.e(10, z68Var2);
                        z68Var2.N(6);
                        axe axeVar = this.i;
                        int z = z68Var2.z() + 10;
                        this.j = (byte) 4;
                        this.k = 10;
                        this.v = axeVar;
                        this.w = 0L;
                        this.t = z;
                    }
                } else if (b4 == 3) {
                    int i19 = this.m ? 7 : 5;
                    byte[] bArr7 = of1Var.b;
                    int min2 = Math.min(z68Var.a(), i19 - this.k);
                    z68Var.k(this.k, min2, bArr7);
                    int i20 = this.k + min2;
                    this.k = i20;
                    if (i20 == i19) {
                        of1Var.l(0);
                        if (this.r) {
                            of1Var.n(10);
                        } else {
                            int f3 = of1Var.f(2) + 1;
                            if (f3 != 2) {
                                cdg.g("AdtsReader", "Detected audio object type: " + f3 + ", but assuming AAC LC.");
                                f3 = 2;
                            }
                            of1Var.n(5);
                            int f4 = of1Var.f(3);
                            int i21 = this.p;
                            byte[] bArr8 = {(byte) (((f3 << 3) & yv7.W3) | ((i21 >> 1) & 7)), (byte) (((i21 << 7) & 128) | ((f4 << 3) & yv7.E1))};
                            g1 j = ep2.j(new of1(2, bArr8), false);
                            ct4 ct4Var = new ct4();
                            ct4Var.a = this.g;
                            ct4Var.r = sm7.n(this.f);
                            ct4Var.s = sm7.n("audio/mp4a-latm");
                            ct4Var.k = j.c;
                            ct4Var.M = j.b;
                            ct4Var.O = j.a;
                            ct4Var.v = Collections.singletonList(bArr8);
                            ct4Var.d = this.d;
                            ct4Var.f = this.e;
                            dt4 dt4Var = new dt4(ct4Var);
                            this.s = 1024000000 / dt4Var.P;
                            this.h.g(dt4Var);
                            this.r = true;
                        }
                        of1Var.n(4);
                        int f5 = of1Var.f(13);
                        int i22 = f5 - 7;
                        if (this.m) {
                            i22 = f5 - 9;
                        }
                        axe axeVar2 = this.h;
                        long j2 = this.s;
                        this.j = (byte) 4;
                        this.k = 0;
                        this.v = axeVar2;
                        this.w = j2;
                        this.t = i22;
                    }
                } else {
                    if (b4 != 4) {
                        vce.a();
                        return;
                    }
                    int min3 = Math.min(z68Var.a(), this.t - this.k);
                    this.v.e(min3, z68Var);
                    int i23 = this.k + min3;
                    this.k = i23;
                    if (i23 == this.t) {
                        evh.q(this.u != -9223372036854775807L);
                        this.v.a(this.u, 1, this.t, 0, null);
                        this.u += this.w;
                        this.j = (byte) 0;
                        this.k = 0;
                        this.l = (short) 256;
                    }
                }
            } else if (z68Var.a() != 0) {
                of1Var.b[0] = z68Var.a[z68Var.b];
                of1Var.l(2);
                int f6 = of1Var.f(4);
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

    @Override // yy3
    public final void g() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = (byte) 0;
        this.k = 0;
        this.l = (short) 256;
    }

    @Override // yy3
    public final void j(int i, long j) {
        this.u = j;
    }

    @Override // yy3
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.g = o1fVar.e;
        o1fVar.b();
        axe X0 = yb4Var.X0(o1fVar.d, 1);
        this.h = X0;
        this.v = X0;
        if (!this.a) {
            this.i = new es3();
            return;
        }
        o1fVar.a();
        o1fVar.b();
        axe X02 = yb4Var.X0(o1fVar.d, 5);
        this.i = X02;
        ct4 ct4Var = new ct4();
        o1fVar.b();
        ct4Var.a = o1fVar.e;
        ct4Var.r = sm7.n(this.f);
        ct4Var.s = sm7.n("application/id3");
        emb.u(ct4Var, X02);
    }

    @Override // yy3
    public final void h() {
    }

    @Override // yy3
    public final void i() {
    }
}
