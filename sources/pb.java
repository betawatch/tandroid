// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class pb implements dy3 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public wec h;
    public wec i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public wec v;
    public long w;
    public final jf1 b = new jf1(7, new byte[7]);
    public final m88 c = new m88(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public byte j = 0;
    public int k = 0;
    public short l = 256;

    public pb(int i, String str, String str2, boolean z) {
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
    @Override // dy3
    public final void b(m88 m88Var) {
        int i;
        byte b;
        byte b2;
        ?? r4;
        byte b3;
        int i2;
        int i3;
        this.h.getClass();
        String str = spc.a;
        while (m88Var.a() > 0) {
            byte b4 = this.j;
            m88 m88Var2 = this.c;
            byte b5 = 3;
            jf1 jf1Var = this.b;
            int i4 = 0;
            int i5 = 4;
            int i6 = 1;
            if (b4 == 0) {
                byte[] bArr = m88Var.a;
                int i7 = m88Var.b;
                int i8 = m88Var.c;
                while (true) {
                    if (i7 >= i8) {
                        m88Var.N(i7);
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
                        m88Var.N(i7);
                        byte[] bArr2 = jf1Var.b;
                        if (m88Var.a() >= i6) {
                            m88Var.k(i4, i6, bArr2);
                            jf1Var.l(i5);
                            int f = jf1Var.f(i6);
                            int i11 = this.o;
                            if (i11 == -1 || f == i11) {
                                if (this.p != -1) {
                                    byte[] bArr3 = jf1Var.b;
                                    if (m88Var.a() < i6) {
                                        break;
                                    }
                                    m88Var.k(i4, i6, bArr3);
                                    jf1Var.l(2);
                                    i3 = 4;
                                    if (jf1Var.f(4) == this.p) {
                                        m88Var.N(i);
                                    }
                                } else {
                                    i3 = 4;
                                }
                                byte[] bArr4 = jf1Var.b;
                                if (m88Var.a() < i3) {
                                    break;
                                }
                                m88Var.k(i4, i3, bArr4);
                                jf1Var.l(14);
                                int f2 = jf1Var.f(13);
                                if (f2 >= 7) {
                                    byte[] bArr5 = m88Var.a;
                                    int i12 = m88Var.c;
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
                            m88Var2.N(0);
                            m88Var.N(i);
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
                m88Var.N(i);
            } else if (b4 != 1) {
                if (b4 == 2) {
                    byte[] bArr6 = m88Var2.a;
                    int min = Math.min(m88Var.a(), 10 - this.k);
                    m88Var.k(this.k, min, bArr6);
                    int i18 = this.k + min;
                    this.k = i18;
                    if (i18 == 10) {
                        this.i.e(10, m88Var2);
                        m88Var2.N(6);
                        wec wecVar = this.i;
                        int z = m88Var2.z() + 10;
                        this.j = (byte) 4;
                        this.k = 10;
                        this.v = wecVar;
                        this.w = 0L;
                        this.t = z;
                    }
                } else if (b4 == 3) {
                    int i19 = this.m ? 7 : 5;
                    byte[] bArr7 = jf1Var.b;
                    int min2 = Math.min(m88Var.a(), i19 - this.k);
                    m88Var.k(this.k, min2, bArr7);
                    int i20 = this.k + min2;
                    this.k = i20;
                    if (i20 == i19) {
                        jf1Var.l(0);
                        if (this.r) {
                            jf1Var.n(10);
                        } else {
                            int f3 = jf1Var.f(2) + 1;
                            if (f3 != 2) {
                                rtd.f("AdtsReader", "Detected audio object type: " + f3 + ", but assuming AAC LC.");
                                f3 = 2;
                            }
                            jf1Var.n(5);
                            int f4 = jf1Var.f(3);
                            int i21 = this.p;
                            byte[] bArr8 = {(byte) (((f3 << 3) & xw7.W3) | ((i21 >> 1) & 7)), (byte) (((i21 << 7) & 128) | ((f4 << 3) & xw7.E1))};
                            h1 j = sp2.j(new jf1(2, bArr8), false);
                            hs4 hs4Var = new hs4();
                            hs4Var.a = this.g;
                            hs4Var.r = yn7.n(this.f);
                            hs4Var.s = yn7.n("audio/mp4a-latm");
                            hs4Var.k = j.c;
                            hs4Var.M = j.b;
                            hs4Var.O = j.a;
                            hs4Var.v = Collections.singletonList(bArr8);
                            hs4Var.d = this.d;
                            hs4Var.f = this.e;
                            is4 is4Var = new is4(hs4Var);
                            this.s = 1024000000 / is4Var.P;
                            this.h.g(is4Var);
                            this.r = true;
                        }
                        jf1Var.n(4);
                        int f5 = jf1Var.f(13);
                        int i22 = f5 - 7;
                        if (this.m) {
                            i22 = f5 - 9;
                        }
                        wec wecVar2 = this.h;
                        long j2 = this.s;
                        this.j = (byte) 4;
                        this.k = 0;
                        this.v = wecVar2;
                        this.w = j2;
                        this.t = i22;
                    }
                } else {
                    if (b4 != 4) {
                        cub.a();
                        return;
                    }
                    int min3 = Math.min(m88Var.a(), this.t - this.k);
                    this.v.e(min3, m88Var);
                    int i23 = this.k + min3;
                    this.k = i23;
                    if (i23 == this.t) {
                        uaf.p(this.u != -9223372036854775807L);
                        this.v.a(this.u, 1, this.t, 0, null);
                        this.u += this.w;
                        this.j = (byte) 0;
                        this.k = 0;
                        this.l = (short) 256;
                    }
                }
            } else if (m88Var.a() != 0) {
                jf1Var.b[0] = m88Var.a[m88Var.b];
                jf1Var.l(2);
                int f6 = jf1Var.f(4);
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

    @Override // dy3
    public final void d() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = (byte) 0;
        this.k = 0;
        this.l = (short) 256;
    }

    @Override // dy3
    public final void g(int i, long j) {
        this.u = j;
    }

    @Override // dy3
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.g = ljcVar.e;
        ljcVar.b();
        wec r0 = bb4Var.r0(ljcVar.d, 1);
        this.h = r0;
        this.v = r0;
        if (!this.a) {
            this.i = new sr3();
            return;
        }
        ljcVar.a();
        ljcVar.b();
        wec r02 = bb4Var.r0(ljcVar.d, 5);
        this.i = r02;
        hs4 hs4Var = new hs4();
        ljcVar.b();
        hs4Var.a = ljcVar.e;
        hs4Var.r = yn7.n(this.f);
        hs4Var.s = yn7.n("application/id3");
        m0c.v(hs4Var, r02);
    }

    @Override // dy3
    public final void e() {
    }

    @Override // dy3
    public final void f() {
    }
}
