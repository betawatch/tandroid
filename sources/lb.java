// default package

import java.util.Arrays;
import java.util.Collections;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class lb implements jv3 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public o4c h;
    public o4c i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public o4c v;
    public long w;
    public final be1 b = new be1(7, new byte[7]);
    public final b08 c = new b08(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public byte j = 0;
    public int k = 0;
    public short l = 256;

    public lb(int i, String str, String str2, boolean z) {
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
    @Override // jv3
    public final void b(b08 b08Var) {
        int i;
        byte b;
        byte b2;
        ?? r4;
        byte b3;
        int i2;
        int i3;
        this.h.getClass();
        String str = xec.a;
        while (b08Var.a() > 0) {
            byte b4 = this.j;
            b08 b08Var2 = this.c;
            byte b5 = 3;
            be1 be1Var = this.b;
            int i4 = 0;
            int i5 = 4;
            int i6 = 1;
            if (b4 == 0) {
                byte[] bArr = b08Var.a;
                int i7 = b08Var.b;
                int i8 = b08Var.c;
                while (true) {
                    if (i7 >= i8) {
                        b08Var.N(i7);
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
                        b08Var.N(i7);
                        byte[] bArr2 = be1Var.b;
                        if (b08Var.a() >= i6) {
                            b08Var.k(i4, i6, bArr2);
                            be1Var.l(i5);
                            int f = be1Var.f(i6);
                            int i11 = this.o;
                            if (i11 == -1 || f == i11) {
                                if (this.p != -1) {
                                    byte[] bArr3 = be1Var.b;
                                    if (b08Var.a() < i6) {
                                        break;
                                    }
                                    b08Var.k(i4, i6, bArr3);
                                    be1Var.l(2);
                                    i3 = 4;
                                    if (be1Var.f(4) == this.p) {
                                        b08Var.N(i);
                                    }
                                } else {
                                    i3 = 4;
                                }
                                byte[] bArr4 = be1Var.b;
                                if (b08Var.a() < i3) {
                                    break;
                                }
                                b08Var.k(i4, i3, bArr4);
                                be1Var.l(14);
                                int f2 = be1Var.f(13);
                                if (f2 >= 7) {
                                    byte[] bArr5 = b08Var.a;
                                    int i12 = b08Var.c;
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
                            b08Var2.N(0);
                            b08Var.N(i);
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
                b08Var.N(i);
            } else if (b4 != 1) {
                if (b4 == 2) {
                    byte[] bArr6 = b08Var2.a;
                    int min = Math.min(b08Var.a(), 10 - this.k);
                    b08Var.k(this.k, min, bArr6);
                    int i18 = this.k + min;
                    this.k = i18;
                    if (i18 == 10) {
                        this.i.e(10, b08Var2);
                        b08Var2.N(6);
                        o4c o4cVar = this.i;
                        int z = b08Var2.z() + 10;
                        this.j = (byte) 4;
                        this.k = 10;
                        this.v = o4cVar;
                        this.w = 0L;
                        this.t = z;
                    }
                } else if (b4 == 3) {
                    int i19 = this.m ? 7 : 5;
                    byte[] bArr7 = be1Var.b;
                    int min2 = Math.min(b08Var.a(), i19 - this.k);
                    b08Var.k(this.k, min2, bArr7);
                    int i20 = this.k + min2;
                    this.k = i20;
                    if (i20 == i19) {
                        be1Var.l(0);
                        if (this.r) {
                            be1Var.n(10);
                        } else {
                            int f3 = be1Var.f(2) + 1;
                            if (f3 != 2) {
                                bid.f("AdtsReader", "Detected audio object type: " + f3 + ", but assuming AAC LC.");
                                f3 = 2;
                            }
                            be1Var.n(5);
                            int f4 = be1Var.f(3);
                            int i21 = this.p;
                            byte[] bArr8 = {(byte) (((f3 << 3) & ep7.W3) | ((i21 >> 1) & 7)), (byte) (((i21 << 7) & 128) | ((f4 << 3) & ep7.E1))};
                            h1 j = sn2.j(new be1(2, bArr8), false);
                            hp4 hp4Var = new hp4();
                            hp4Var.a = this.g;
                            hp4Var.r = lh7.n(this.f);
                            hp4Var.s = lh7.n("audio/mp4a-latm");
                            hp4Var.k = j.c;
                            hp4Var.M = j.b;
                            hp4Var.O = j.a;
                            hp4Var.v = Collections.singletonList(bArr8);
                            hp4Var.d = this.d;
                            hp4Var.f = this.e;
                            ip4 ip4Var = new ip4(hp4Var);
                            this.s = 1024000000 / ip4Var.P;
                            this.h.g(ip4Var);
                            this.r = true;
                        }
                        be1Var.n(4);
                        int f5 = be1Var.f(13);
                        int i22 = f5 - 7;
                        if (this.m) {
                            i22 = f5 - 9;
                        }
                        o4c o4cVar2 = this.h;
                        long j2 = this.s;
                        this.j = (byte) 4;
                        this.k = 0;
                        this.v = o4cVar2;
                        this.w = j2;
                        this.t = i22;
                    }
                } else {
                    if (b4 != 4) {
                        wtb.g();
                        return;
                    }
                    int min3 = Math.min(b08Var.a(), this.t - this.k);
                    this.v.e(min3, b08Var);
                    int i23 = this.k + min3;
                    this.k = i23;
                    if (i23 == this.t) {
                        yye.p(this.u != -9223372036854775807L);
                        this.v.a(this.u, 1, this.t, 0, null);
                        this.u += this.w;
                        this.j = (byte) 0;
                        this.k = 0;
                        this.l = (short) 256;
                    }
                }
            } else if (b08Var.a() != 0) {
                be1Var.b[0] = b08Var.a[b08Var.b];
                be1Var.l(2);
                int f6 = be1Var.f(4);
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

    @Override // jv3
    public final void d() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = (byte) 0;
        this.k = 0;
        this.l = (short) 256;
    }

    @Override // jv3
    public final void g(int i, long j) {
        this.u = j;
    }

    @Override // jv3
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.g = b9cVar.e;
        b9cVar.b();
        o4c e0 = p84Var.e0(b9cVar.d, 1);
        this.h = e0;
        this.v = e0;
        if (!this.a) {
            this.i = new zo3();
            return;
        }
        b9cVar.a();
        b9cVar.b();
        o4c e02 = p84Var.e0(b9cVar.d, 5);
        this.i = e02;
        hp4 hp4Var = new hp4();
        b9cVar.b();
        hp4Var.a = b9cVar.e;
        hp4Var.r = lh7.n(this.f);
        hp4Var.s = lh7.n("application/id3");
        mqb.v(hp4Var, e02);
    }

    @Override // jv3
    public final void e() {
    }

    @Override // jv3
    public final void f() {
    }
}
