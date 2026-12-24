// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jv7 implements tf4 {
    public static final ft7 w = new ft7((byte) 1);
    public final int a;
    public final long b;
    public final ye8 c;
    public final zv7 d;
    public final b45 e;
    public final ei3 f;
    public final lv3 g;
    public vf4 h;
    public vmc i;
    public vmc j;
    public int k;
    public qt7 l;
    public qt7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public nha s;
    public boolean t;
    public boolean u;
    public long v;

    public jv7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new ye8(10);
        this.d = new zv7();
        this.e = new b45();
        this.n = -9223372036854775807L;
        this.f = new ei3((byte) 14);
        lv3 lv3Var = new lv3();
        this.g = lv3Var;
        this.j = lv3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (w09.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((t5c) r10).a.equals("TLEN") == false) goto L152;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x062c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0663  */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v25 */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
        b45 b45Var;
        zv7 zv7Var;
        int i;
        int i2;
        long j;
        long j2;
        long j3;
        long j4;
        int i3;
        long j5;
        int i4;
        boolean z;
        int f;
        ?? r4;
        int i5;
        int i6;
        int m;
        long[] jArr;
        int i7;
        int i8;
        lv7 lv7Var;
        boolean z2;
        qt7 qt7Var;
        int i9;
        nha iy2Var;
        qt7 qt7Var2;
        nha nhaVar;
        boolean z3;
        nha nhaVar2;
        nha iy2Var2;
        qt7 qt7Var3;
        ot7 ot7Var;
        ot7 ot7Var2;
        char c;
        long X;
        b45 b45Var2;
        int A;
        this.i.getClass();
        String str = ayc.a;
        int i10 = this.k;
        b45 b45Var3 = this.e;
        zv7 zv7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((xg3) uf4Var, false);
            } catch (EOFException unused) {
                b45Var = b45Var3;
                zv7Var = zv7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            ye8 ye8Var = new ye8(zv7Var2.c);
            j2 = 1;
            ((xg3) uf4Var).h(ye8Var.a, 0, zv7Var2.c, false);
            int i11 = zv7Var2.a & 1;
            byte b = zv7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (ye8Var.c >= i12 + 4) {
                ye8Var.N(i12);
                i6 = ye8Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        xg3 xg3Var = (xg3) uf4Var;
                        long j6 = xg3Var.c;
                        long j7 = xg3Var.d;
                        ye8Var.O(6);
                        long j8 = j7 + zv7Var2.c;
                        long m2 = j8 + ye8Var.m();
                        int m3 = ye8Var.m();
                        if (m3 <= 0) {
                            b45Var2 = b45Var3;
                            zv7Var = zv7Var2;
                        } else {
                            b45 b45Var4 = b45Var3;
                            long e0 = ayc.e0(zv7Var2.d, (m3 * zv7Var2.g) - 1);
                            int H = ye8Var.H();
                            int H2 = ye8Var.H();
                            int H3 = ye8Var.H();
                            ye8Var.O(2);
                            zv7Var = zv7Var2;
                            long j9 = j7 + zv7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                b45Var2 = b45Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * e0) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = ye8Var.A();
                                    } else if (H3 == 2) {
                                        A = ye8Var.H();
                                    } else if (H3 == 3) {
                                        A = ye8Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = ye8Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    b45Var4 = b45Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = j19.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        j3e.g("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = j19.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        j3e.g("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    iy2Var = new zyc(jArr4, jArr3, e0, j8, m2);
                                }
                            }
                            xg3Var.i(zv7Var.c, false);
                            b45Var = b45Var2;
                            qt7Var2 = this.l;
                            xg3 xg3Var2 = (xg3) uf4Var;
                            long j10 = xg3Var2.d;
                            if (qt7Var2 != null) {
                            }
                            nhaVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = nhaVar2;
                            this.i.d(nhaVar2.h());
                            this.h.A1(this.s);
                            qt7Var3 = this.l;
                            if (qt7Var3 == null) {
                            }
                            qt7Var3 = this.m;
                            hx4 hx4Var = new hx4();
                            hx4Var.r = zt7.n("audio/mpeg");
                            hx4Var.s = zt7.n(zv7Var.b);
                            hx4Var.t = TLObject.FLAG_12;
                            hx4Var.M = zv7Var.e;
                            hx4Var.O = zv7Var.d;
                            hx4Var.Q = b45Var.a;
                            hx4Var.R = b45Var.b;
                            hx4Var.l = qt7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            xyb.t(hx4Var, this.j);
                            this.p = xg3Var2.d;
                        }
                        iy2Var = null;
                        xg3Var.i(zv7Var.c, false);
                        b45Var = b45Var2;
                        qt7Var2 = this.l;
                        xg3 xg3Var22 = (xg3) uf4Var;
                        long j102 = xg3Var22.d;
                        if (qt7Var2 != null) {
                        }
                        nhaVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = nhaVar2;
                        this.i.d(nhaVar2.h());
                        this.h.A1(this.s);
                        qt7Var3 = this.l;
                        if (qt7Var3 == null) {
                        }
                        qt7Var3 = this.m;
                        hx4 hx4Var2 = new hx4();
                        hx4Var2.r = zt7.n("audio/mpeg");
                        hx4Var2.s = zt7.n(zv7Var.b);
                        hx4Var2.t = TLObject.FLAG_12;
                        hx4Var2.M = zv7Var.e;
                        hx4Var2.O = zv7Var.d;
                        hx4Var2.Q = b45Var.a;
                        hx4Var2.R = b45Var.b;
                        hx4Var2.l = qt7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        xyb.t(hx4Var2, this.j);
                        this.p = xg3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((xg3) uf4Var).f = 0;
                        b45Var = b45Var3;
                        zv7Var = zv7Var2;
                        iy2Var = null;
                        qt7Var2 = this.l;
                        xg3 xg3Var222 = (xg3) uf4Var;
                        long j1022 = xg3Var222.d;
                        if (qt7Var2 != null) {
                            ot7[] ot7VarArr = qt7Var2.a;
                            int length = ot7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    ot7Var = null;
                                    break;
                                }
                                ot7 ot7Var3 = ot7VarArr[i15];
                                if (iu7.class.isAssignableFrom(ot7Var3.getClass())) {
                                    ot7Var = (ot7) iu7.class.cast(ot7Var3);
                                }
                                ot7Var = null;
                                if (ot7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            iu7 iu7Var = (iu7) ot7Var;
                            if (iu7Var != null) {
                                int[] iArr = iu7Var.e;
                                ot7[] ot7VarArr2 = qt7Var2.a;
                                int length2 = ot7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        ot7Var2 = null;
                                        break;
                                    }
                                    ot7 ot7Var4 = ot7VarArr2[i16];
                                    if (t5c.class.isAssignableFrom(ot7Var4.getClass())) {
                                        ot7Var2 = (ot7) t5c.class.cast(ot7Var4);
                                    }
                                    ot7Var2 = null;
                                    if (ot7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                t5c t5cVar = (t5c) ot7Var2;
                                if (t5cVar == null) {
                                    X = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    X = ayc.X(Long.parseLong((String) t5cVar.c.get(0)));
                                }
                                int length3 = iArr.length;
                                int i17 = length3 + 1;
                                long[] jArr5 = new long[i17];
                                long[] jArr6 = new long[i17];
                                jArr5[c] = j1022;
                                jArr6[c] = 0;
                                long j11 = 0;
                                int i18 = 1;
                                while (i18 <= length3) {
                                    int i19 = i18 - 1;
                                    long j12 = j1022 + iu7Var.c + iArr[i19];
                                    j11 += iu7Var.d + iu7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                nhaVar = new ju7(X, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (nhaVar == null) {
                                        if (iy2Var == null) {
                                            iy2Var = g(xg3Var222);
                                        }
                                        nhaVar = iy2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !nhaVar.c()) {
                                        iy2Var2 = new a26(nhaVar.h(), xg3Var222.d, nhaVar.a());
                                    } else if ((nhaVar instanceof iy2) || nhaVar.c() || (i1422 & 1) == 0) {
                                        nhaVar2 = nhaVar;
                                    } else {
                                        long h = nhaVar.h();
                                        long a = nhaVar.a() != -1 ? nhaVar.a() : xg3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            nhaVar2 = g(xg3Var222);
                                        } else {
                                            long b2 = nhaVar.b() != -1 ? nhaVar.b() : 0L;
                                            int a2 = qif.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                nhaVar2 = g(xg3Var222);
                                            } else {
                                                iy2Var2 = new iy2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    nhaVar2 = iy2Var2;
                                } else {
                                    nhaVar2 = new mha(-9223372036854775807L);
                                }
                                this.s = nhaVar2;
                                this.i.d(nhaVar2.h());
                                this.h.A1(this.s);
                                qt7Var3 = this.l;
                                if (qt7Var3 == null && (i1422 & 8) == 0) {
                                    qt7 qt7Var4 = this.m;
                                    if (qt7Var4 != null) {
                                        qt7Var3 = qt7Var3.b(qt7Var4);
                                    }
                                } else {
                                    qt7Var3 = this.m;
                                }
                                hx4 hx4Var22 = new hx4();
                                hx4Var22.r = zt7.n("audio/mpeg");
                                hx4Var22.s = zt7.n(zv7Var.b);
                                hx4Var22.t = TLObject.FLAG_12;
                                hx4Var22.M = zv7Var.e;
                                hx4Var22.O = zv7Var.d;
                                hx4Var22.Q = b45Var.a;
                                hx4Var22.R = b45Var.b;
                                hx4Var22.l = qt7Var3;
                                if (this.s.g() != -2147483647) {
                                    hx4Var22.i = this.s.g();
                                }
                                xyb.t(hx4Var22, this.j);
                                this.p = xg3Var222.d;
                            }
                        }
                        nhaVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = nhaVar2;
                        this.i.d(nhaVar2.h());
                        this.h.A1(this.s);
                        qt7Var3 = this.l;
                        if (qt7Var3 == null) {
                        }
                        qt7Var3 = this.m;
                        hx4 hx4Var222 = new hx4();
                        hx4Var222.r = zt7.n("audio/mpeg");
                        hx4Var222.s = zt7.n(zv7Var.b);
                        hx4Var222.t = TLObject.FLAG_12;
                        hx4Var222.M = zv7Var.e;
                        hx4Var222.O = zv7Var.d;
                        hx4Var222.Q = b45Var.a;
                        hx4Var222.R = b45Var.b;
                        hx4Var222.l = qt7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        xyb.t(hx4Var222, this.j);
                        this.p = xg3Var222.d;
                    }
                }
                zv7Var = zv7Var2;
                m = ye8Var.m();
                int E = (m & 1) != 0 ? ye8Var.E() : -1;
                long C = (m & 2) != 0 ? ye8Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = ye8Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    ye8Var.O(4);
                }
                if (ye8Var.a() >= 24) {
                    String y = ye8Var.y(9, StandardCharsets.UTF_8);
                    ye8Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(ye8Var.m());
                    int H4 = ye8Var.H();
                    int H5 = ye8Var.H();
                    kv7 a3 = kv7.a(H4);
                    kv7 a4 = kv7.a(H5);
                    lv7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new lv7(intBitsToFloat, a3, a4);
                    ye8Var.O(2);
                    int D = ye8Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    lv7Var = null;
                }
                long j13 = E;
                pz6 pz6Var = new pz6();
                zv7 zv7Var3 = new zv7();
                zv7Var3.a = zv7Var.a;
                zv7Var3.b = zv7Var.b;
                zv7Var3.c = zv7Var.c;
                zv7Var3.d = zv7Var.d;
                zv7Var3.e = zv7Var.e;
                zv7Var3.f = zv7Var.f;
                zv7Var3.g = zv7Var.g;
                pz6Var.d = zv7Var3;
                pz6Var.a = j13;
                pz6Var.b = i8;
                pz6Var.c = i7;
                zv7 zv7Var4 = (zv7) pz6Var.d;
                b45Var = b45Var3;
                if ((b45Var.a != -1 || b45Var.b == -1) && i8 != -1 && i7 != -1) {
                    b45Var.a = i8;
                    b45Var.b = i7;
                }
                if (lv7Var != null) {
                    z2 = false;
                    qt7Var = new qt7(lv7Var);
                } else {
                    z2 = false;
                    qt7Var = null;
                }
                this.m = qt7Var;
                xg3 xg3Var3 = (xg3) uf4Var;
                long j14 = xg3Var3.d;
                xg3Var3.i(zv7Var.c, z2);
                long j15 = xg3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = pz6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = j19.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            j3e.f("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        iy2Var = new rrd(j14, zv7Var4.c, a5, C, jArr);
                        qt7Var2 = this.l;
                        xg3 xg3Var2222 = (xg3) uf4Var;
                        long j10222 = xg3Var2222.d;
                        if (qt7Var2 != null) {
                        }
                        nhaVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = nhaVar2;
                        this.i.d(nhaVar2.h());
                        this.h.A1(this.s);
                        qt7Var3 = this.l;
                        if (qt7Var3 == null) {
                        }
                        qt7Var3 = this.m;
                        hx4 hx4Var2222 = new hx4();
                        hx4Var2222.r = zt7.n("audio/mpeg");
                        hx4Var2222.s = zt7.n(zv7Var.b);
                        hx4Var2222.t = TLObject.FLAG_12;
                        hx4Var2222.M = zv7Var.e;
                        hx4Var2222.O = zv7Var.d;
                        hx4Var2222.Q = b45Var.a;
                        hx4Var2222.R = b45Var.b;
                        hx4Var2222.l = qt7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        xyb.t(hx4Var2222, this.j);
                        this.p = xg3Var2222.d;
                    }
                    iy2Var = null;
                    qt7Var2 = this.l;
                    xg3 xg3Var22222 = (xg3) uf4Var;
                    long j102222 = xg3Var22222.d;
                    if (qt7Var2 != null) {
                    }
                    nhaVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = nhaVar2;
                    this.i.d(nhaVar2.h());
                    this.h.A1(this.s);
                    qt7Var3 = this.l;
                    if (qt7Var3 == null) {
                    }
                    qt7Var3 = this.m;
                    hx4 hx4Var22222 = new hx4();
                    hx4Var22222.r = zt7.n("audio/mpeg");
                    hx4Var22222.s = zt7.n(zv7Var.b);
                    hx4Var22222.t = TLObject.FLAG_12;
                    hx4Var22222.M = zv7Var.e;
                    hx4Var22222.O = zv7Var.d;
                    hx4Var22222.Q = b45Var.a;
                    hx4Var22222.R = b45Var.b;
                    hx4Var22222.l = qt7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    xyb.t(hx4Var22222, this.j);
                    this.p = xg3Var22222.d;
                } else {
                    long a6 = pz6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = zv7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = zv7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = qif.a(j17, a6);
                        if (a7 != -2147483647) {
                            iy2Var = new iy2(j18, j14 + zv7Var4.c, a7, oef.b(fhf.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            qt7Var2 = this.l;
                            xg3 xg3Var222222 = (xg3) uf4Var;
                            long j1022222 = xg3Var222222.d;
                            if (qt7Var2 != null) {
                            }
                            nhaVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = nhaVar2;
                            this.i.d(nhaVar2.h());
                            this.h.A1(this.s);
                            qt7Var3 = this.l;
                            if (qt7Var3 == null) {
                            }
                            qt7Var3 = this.m;
                            hx4 hx4Var222222 = new hx4();
                            hx4Var222222.r = zt7.n("audio/mpeg");
                            hx4Var222222.s = zt7.n(zv7Var.b);
                            hx4Var222222.t = TLObject.FLAG_12;
                            hx4Var222222.M = zv7Var.e;
                            hx4Var222222.O = zv7Var.d;
                            hx4Var222222.Q = b45Var.a;
                            hx4Var222222.R = b45Var.b;
                            hx4Var222222.l = qt7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            xyb.t(hx4Var222222, this.j);
                            this.p = xg3Var222222.d;
                        }
                    }
                    iy2Var = null;
                    qt7Var2 = this.l;
                    xg3 xg3Var2222222 = (xg3) uf4Var;
                    long j10222222 = xg3Var2222222.d;
                    if (qt7Var2 != null) {
                    }
                    nhaVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = nhaVar2;
                    this.i.d(nhaVar2.h());
                    this.h.A1(this.s);
                    qt7Var3 = this.l;
                    if (qt7Var3 == null) {
                    }
                    qt7Var3 = this.m;
                    hx4 hx4Var2222222 = new hx4();
                    hx4Var2222222.r = zt7.n("audio/mpeg");
                    hx4Var2222222.s = zt7.n(zv7Var.b);
                    hx4Var2222222.t = TLObject.FLAG_12;
                    hx4Var2222222.M = zv7Var.e;
                    hx4Var2222222.O = zv7Var.d;
                    hx4Var2222222.Q = b45Var.a;
                    hx4Var2222222.R = b45Var.b;
                    hx4Var2222222.l = qt7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    xyb.t(hx4Var2222222, this.j);
                    this.p = xg3Var2222222.d;
                }
            }
            if (ye8Var.c >= 40) {
                ye8Var.N(36);
                if (ye8Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    zv7Var = zv7Var2;
                    m = ye8Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (ye8Var.a() >= 24) {
                    }
                    long j132 = E;
                    pz6 pz6Var2 = new pz6();
                    zv7 zv7Var32 = new zv7();
                    zv7Var32.a = zv7Var.a;
                    zv7Var32.b = zv7Var.b;
                    zv7Var32.c = zv7Var.c;
                    zv7Var32.d = zv7Var.d;
                    zv7Var32.e = zv7Var.e;
                    zv7Var32.f = zv7Var.f;
                    zv7Var32.g = zv7Var.g;
                    pz6Var2.d = zv7Var32;
                    pz6Var2.a = j132;
                    pz6Var2.b = i8;
                    pz6Var2.c = i7;
                    zv7 zv7Var42 = (zv7) pz6Var2.d;
                    b45Var = b45Var3;
                    if (b45Var.a != -1) {
                    }
                    b45Var.a = i8;
                    b45Var.b = i7;
                    if (lv7Var != null) {
                    }
                    this.m = qt7Var;
                    xg3 xg3Var32 = (xg3) uf4Var;
                    long j142 = xg3Var32.d;
                    xg3Var32.i(zv7Var.c, z2);
                    long j152 = xg3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            zv7Var = zv7Var2;
            m = ye8Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (ye8Var.a() >= 24) {
            }
            long j1322 = E;
            pz6 pz6Var22 = new pz6();
            zv7 zv7Var322 = new zv7();
            zv7Var322.a = zv7Var.a;
            zv7Var322.b = zv7Var.b;
            zv7Var322.c = zv7Var.c;
            zv7Var322.d = zv7Var.d;
            zv7Var322.e = zv7Var.e;
            zv7Var322.f = zv7Var.f;
            zv7Var322.g = zv7Var.g;
            pz6Var22.d = zv7Var322;
            pz6Var22.a = j1322;
            pz6Var22.b = i8;
            pz6Var22.c = i7;
            zv7 zv7Var422 = (zv7) pz6Var22.d;
            b45Var = b45Var3;
            if (b45Var.a != -1) {
            }
            b45Var.a = i8;
            b45Var.b = i7;
            if (lv7Var != null) {
            }
            this.m = qt7Var;
            xg3 xg3Var322 = (xg3) uf4Var;
            long j1422 = xg3Var322.d;
            xg3Var322.i(zv7Var.c, z2);
            long j1522 = xg3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            b45Var = b45Var3;
            zv7Var = zv7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((xg3) uf4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((xg3) uf4Var).i(i21, false);
                    if (this.r != 0) {
                        ((xg3) uf4Var).f = i4;
                        xg3 xg3Var4 = (xg3) uf4Var;
                        if (i(xg3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                nha nhaVar3 = this.s;
                                if (nhaVar3 instanceof a26) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = b45Var.a;
                                        if (i22 != i && (i3 = b45Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / zv7Var.d) + this.n;
                                            if (nhaVar3.h() != j4) {
                                                nha nhaVar4 = this.s;
                                                ((a26) nhaVar4).d.c = j4;
                                                this.h.A1(nhaVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (nhaVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        ye8 ye8Var2 = this.c;
                        ye8Var2.N(i4);
                        int m4 = ye8Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (s3e.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            zv7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.d(xg3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.d(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = zv7Var.c;
                            this.r = i23;
                            long j24 = xg3Var4.d + i23;
                            this.q = j24;
                            nha nhaVar5 = this.s;
                            if (nhaVar5 instanceof a26) {
                                z16 z16Var = ((a26) nhaVar5).d;
                                long j25 = (((this.o + zv7Var.g) * j) / zv7Var.d) + j22;
                                re reVar = z16Var.b;
                                int i24 = reVar.b;
                                if (i24 == 0 || j25 - reVar.n0(i24 - 1) >= 100000) {
                                    z16Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    re reVar2 = z16Var.b;
                                    int i25 = reVar2.b;
                                    if (i25 != 0 && j26 - reVar2.n0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        xg3Var4.i(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(uf4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / zv7Var.d), 1, zv7Var.c, 0, null);
                            this.o += zv7Var.g;
                            this.r = 0;
                            i2 = 0;
                            i = -1;
                            if (i2 == i) {
                            }
                            return i2;
                        }
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    i = -1;
                    i2 = -1;
                    if (i2 == i) {
                    }
                    return i2;
                }
            }
        }
        i4 = 0;
        if (this.r != 0) {
        }
        f = this.j.f(uf4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        return j((xg3) uf4Var, true);
    }

    @Override // tf4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        nha nhaVar = this.s;
        if (nhaVar instanceof a26) {
            re reVar = ((a26) nhaVar).d.b;
            int i = reVar.b;
            if (i == 0 || j2 - reVar.n0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.h = vf4Var;
        vmc n1 = vf4Var.n1(0, 1);
        this.i = n1;
        this.j = n1;
        this.h.a0();
    }

    public final iy2 g(xg3 xg3Var) {
        ye8 ye8Var = this.c;
        xg3Var.h(ye8Var.a, 0, 4, false);
        ye8Var.N(0);
        int m = ye8Var.m();
        zv7 zv7Var = this.d;
        zv7Var.a(m);
        return new iy2(xg3Var.c, xg3Var.d, zv7Var.f, zv7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        iha ihaVar = this.s;
        if ((ihaVar instanceof iy2) && ((hy2) ihaVar).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            iy2 iy2Var = (iy2) this.s;
            this.s = new iy2(this.q, iy2Var.b, iy2Var.e, iy2Var.c, iy2Var.g, false, iy2Var.i);
            vf4 vf4Var = this.h;
            vf4Var.getClass();
            vf4Var.A1(this.s);
            vmc vmcVar = this.i;
            vmcVar.getClass();
            vmcVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.m() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(xg3 xg3Var) {
        nha nhaVar = this.s;
        if (nhaVar != null) {
            long a = nhaVar.a();
            if (a != -1) {
            }
        }
        try {
            return !xg3Var.h(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(xg3 xg3Var, boolean z) {
        int i;
        int i2;
        int a;
        xg3Var.f = 0;
        if (xg3Var.d == 0) {
            int i3 = this.a;
            qt7 P0 = this.f.P0(xg3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? hy5.c : null, 131072);
            this.l = P0;
            if (P0 != null) {
                this.e.b(P0);
            }
            i = (int) xg3Var.m();
            if (!z) {
                xg3Var.i(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(xg3Var)) {
                ye8 ye8Var = this.c;
                ye8Var.N(0);
                int m = ye8Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = s3e.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    xg3Var.a(a - 4, false);
                } else {
                    int i6 = i5 + 1;
                    if (i5 == 131072) {
                        if (z) {
                            return false;
                        }
                        h();
                        throw new EOFException();
                    }
                    if (z) {
                        xg3Var.f = 0;
                        xg3Var.a(i + i6, false);
                    } else {
                        xg3Var.i(1, false);
                    }
                    i4 = 0;
                    i5 = i6;
                    i2 = 0;
                }
            } else if (i4 <= 0) {
                h();
                throw new EOFException();
            }
        }
        if (z) {
            xg3Var.i(i + i5, false);
        } else {
            xg3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }

    public jv7(int i) {
        this(i, -9223372036854775807L);
    }
}
