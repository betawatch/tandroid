// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class mb implements fw3 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public y4c h;
    public y4c i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public y4c v;
    public long w;
    public final ze1 b = new ze1(7, new byte[7]);
    public final n08 c = new n08(Arrays.copyOf(x, 10));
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
    @Override // fw3
    public final void b(n08 n08Var) {
        int i;
        byte b;
        byte b2;
        ?? r4;
        byte b3;
        int i2;
        int i3;
        this.h.getClass();
        String str = ifc.a;
        while (n08Var.a() > 0) {
            byte b4 = this.j;
            n08 n08Var2 = this.c;
            byte b5 = 3;
            ze1 ze1Var = this.b;
            int i4 = 0;
            int i5 = 4;
            int i6 = 1;
            if (b4 == 0) {
                byte[] bArr = n08Var.a;
                int i7 = n08Var.b;
                int i8 = n08Var.c;
                while (true) {
                    if (i7 >= i8) {
                        n08Var.N(i7);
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
                        n08Var.N(i7);
                        byte[] bArr2 = ze1Var.b;
                        if (n08Var.a() >= i6) {
                            n08Var.k(i4, i6, bArr2);
                            ze1Var.l(i5);
                            int f = ze1Var.f(i6);
                            int i11 = this.o;
                            if (i11 == -1 || f == i11) {
                                if (this.p != -1) {
                                    byte[] bArr3 = ze1Var.b;
                                    if (n08Var.a() < i6) {
                                        break;
                                    }
                                    n08Var.k(i4, i6, bArr3);
                                    ze1Var.l(2);
                                    i3 = 4;
                                    if (ze1Var.f(4) == this.p) {
                                        n08Var.N(i);
                                    }
                                } else {
                                    i3 = 4;
                                }
                                byte[] bArr4 = ze1Var.b;
                                if (n08Var.a() < i3) {
                                    break;
                                }
                                n08Var.k(i4, i3, bArr4);
                                ze1Var.l(14);
                                int f2 = ze1Var.f(13);
                                if (f2 >= 7) {
                                    byte[] bArr5 = n08Var.a;
                                    int i12 = n08Var.c;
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
                            n08Var2.N(0);
                            n08Var.N(i);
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
                n08Var.N(i);
            } else if (b4 != 1) {
                if (b4 == 2) {
                    byte[] bArr6 = n08Var2.a;
                    int min = Math.min(n08Var.a(), 10 - this.k);
                    n08Var.k(this.k, min, bArr6);
                    int i18 = this.k + min;
                    this.k = i18;
                    if (i18 == 10) {
                        this.i.e(10, n08Var2);
                        n08Var2.N(6);
                        y4c y4cVar = this.i;
                        int z = n08Var2.z() + 10;
                        this.j = (byte) 4;
                        this.k = 10;
                        this.v = y4cVar;
                        this.w = 0L;
                        this.t = z;
                    }
                } else if (b4 == 3) {
                    int i19 = this.m ? 7 : 5;
                    byte[] bArr7 = ze1Var.b;
                    int min2 = Math.min(n08Var.a(), i19 - this.k);
                    n08Var.k(this.k, min2, bArr7);
                    int i20 = this.k + min2;
                    this.k = i20;
                    if (i20 == i19) {
                        ze1Var.l(0);
                        if (this.r) {
                            ze1Var.n(10);
                        } else {
                            int f3 = ze1Var.f(2) + 1;
                            if (f3 != 2) {
                                rid.f("AdtsReader", "Detected audio object type: " + f3 + ", but assuming AAC LC.");
                                f3 = 2;
                            }
                            ze1Var.n(5);
                            int f4 = ze1Var.f(3);
                            int i21 = this.p;
                            byte[] bArr8 = {(byte) (((f3 << 3) & op7.W3) | ((i21 >> 1) & 7)), (byte) (((i21 << 7) & 128) | ((f4 << 3) & op7.E1))};
                            h1 j = po2.j(new ze1(2, bArr8), false);
                            mp4 mp4Var = new mp4();
                            mp4Var.a = this.g;
                            mp4Var.r = hi7.n(this.f);
                            mp4Var.s = hi7.n("audio/mp4a-latm");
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
                        ze1Var.n(4);
                        int f5 = ze1Var.f(13);
                        int i22 = f5 - 7;
                        if (this.m) {
                            i22 = f5 - 9;
                        }
                        y4c y4cVar2 = this.h;
                        long j2 = this.s;
                        this.j = (byte) 4;
                        this.k = 0;
                        this.v = y4cVar2;
                        this.w = j2;
                        this.t = i22;
                    }
                } else {
                    if (b4 != 4) {
                        okb.c();
                        return;
                    }
                    int min3 = Math.min(n08Var.a(), this.t - this.k);
                    this.v.e(min3, n08Var);
                    int i23 = this.k + min3;
                    this.k = i23;
                    if (i23 == this.t) {
                        kze.p(this.u != -9223372036854775807L);
                        this.v.a(this.u, 1, this.t, 0, null);
                        this.u += this.w;
                        this.j = (byte) 0;
                        this.k = 0;
                        this.l = (short) 256;
                    }
                }
            } else if (n08Var.a() != 0) {
                ze1Var.b[0] = n08Var.a[n08Var.b];
                ze1Var.l(2);
                int f6 = ze1Var.f(4);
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

    @Override // fw3
    public final void d() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = (byte) 0;
        this.k = 0;
        this.l = (short) 256;
    }

    @Override // fw3
    public final void g(int i, long j) {
        this.u = j;
    }

    @Override // fw3
    public final void h(j94 j94Var, m9c m9cVar) {
        m9cVar.a();
        m9cVar.b();
        this.g = m9cVar.e;
        m9cVar.b();
        y4c e0 = j94Var.e0(m9cVar.d, 1);
        this.h = e0;
        this.v = e0;
        if (!this.a) {
            this.i = new wp3();
            return;
        }
        m9cVar.a();
        m9cVar.b();
        y4c e02 = j94Var.e0(m9cVar.d, 5);
        this.i = e02;
        mp4 mp4Var = new mp4();
        m9cVar.b();
        mp4Var.a = m9cVar.e;
        mp4Var.r = hi7.n(this.f);
        mp4Var.s = hi7.n("application/id3");
        yqb.v(mp4Var, e02);
    }

    @Override // fw3
    public final void e() {
    }

    @Override // fw3
    public final void f() {
    }
}
