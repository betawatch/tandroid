// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fv7 implements mf4 {
    public static final bt7 w = new bt7((byte) 1);
    public final int a;
    public final long b;
    public final te8 c;
    public final vv7 d;
    public final w35 e;
    public final bl3 f;
    public final fv3 g;
    public of4 h;
    public z5e i;
    public z5e j;
    public int k;
    public mt7 l;
    public mt7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public fha s;
    public boolean t;
    public boolean u;
    public long v;

    public fv7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new te8(10);
        this.d = new vv7();
        this.e = new w35();
        this.n = -9223372036854775807L;
        this.f = new bl3((byte) 12);
        fv3 fv3Var = new fv3();
        this.g = fv3Var;
        this.j = fv3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (t09.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((yod) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
        w35 w35Var;
        vv7 vv7Var;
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
        hv7 hv7Var;
        boolean z2;
        mt7 mt7Var;
        int i9;
        fha ay2Var;
        mt7 mt7Var2;
        fha fhaVar;
        boolean z3;
        fha fhaVar2;
        fha ay2Var2;
        mt7 mt7Var3;
        kt7 kt7Var;
        kt7 kt7Var2;
        char c;
        long X;
        w35 w35Var2;
        int A;
        this.i.getClass();
        String str = ghe.a;
        int i10 = this.k;
        w35 w35Var3 = this.e;
        vv7 vv7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((pg3) nf4Var, false);
            } catch (EOFException unused) {
                w35Var = w35Var3;
                vv7Var = vv7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            te8 te8Var = new te8(vv7Var2.c);
            j2 = 1;
            ((pg3) nf4Var).e(te8Var.a, 0, vv7Var2.c, false);
            int i11 = vv7Var2.a & 1;
            byte b = vv7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (te8Var.c >= i12 + 4) {
                te8Var.N(i12);
                i6 = te8Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        pg3 pg3Var = (pg3) nf4Var;
                        long j6 = pg3Var.c;
                        long j7 = pg3Var.d;
                        te8Var.O(6);
                        long j8 = j7 + vv7Var2.c;
                        long m2 = j8 + te8Var.m();
                        int m3 = te8Var.m();
                        if (m3 <= 0) {
                            w35Var2 = w35Var3;
                            vv7Var = vv7Var2;
                        } else {
                            w35 w35Var4 = w35Var3;
                            long e0 = ghe.e0(vv7Var2.d, (m3 * vv7Var2.g) - 1);
                            int H = te8Var.H();
                            int H2 = te8Var.H();
                            int H3 = te8Var.H();
                            te8Var.O(2);
                            vv7Var = vv7Var2;
                            long j9 = j7 + vv7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                w35Var2 = w35Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * e0) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = te8Var.A();
                                    } else if (H3 == 2) {
                                        A = te8Var.H();
                                    } else if (H3 == 3) {
                                        A = te8Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = te8Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    w35Var4 = w35Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = g19.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        rmf.g("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = g19.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        rmf.g("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    ay2Var = new fie(jArr4, jArr3, e0, j8, m2);
                                }
                            }
                            pg3Var.j(vv7Var.c, false);
                            w35Var = w35Var2;
                            mt7Var2 = this.l;
                            pg3 pg3Var2 = (pg3) nf4Var;
                            long j10 = pg3Var2.d;
                            if (mt7Var2 != null) {
                            }
                            fhaVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = fhaVar2;
                            this.i.d(fhaVar2.h());
                            this.h.F0(this.s);
                            mt7Var3 = this.l;
                            if (mt7Var3 == null) {
                            }
                            mt7Var3 = this.m;
                            bx4 bx4Var = new bx4();
                            bx4Var.r = vt7.n("audio/mpeg");
                            bx4Var.s = vt7.n(vv7Var.b);
                            bx4Var.t = TLObject.FLAG_12;
                            bx4Var.M = vv7Var.e;
                            bx4Var.O = vv7Var.d;
                            bx4Var.Q = w35Var.a;
                            bx4Var.R = w35Var.b;
                            bx4Var.l = mt7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            ayb.t(bx4Var, this.j);
                            this.p = pg3Var2.d;
                        }
                        ay2Var = null;
                        pg3Var.j(vv7Var.c, false);
                        w35Var = w35Var2;
                        mt7Var2 = this.l;
                        pg3 pg3Var22 = (pg3) nf4Var;
                        long j102 = pg3Var22.d;
                        if (mt7Var2 != null) {
                        }
                        fhaVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = fhaVar2;
                        this.i.d(fhaVar2.h());
                        this.h.F0(this.s);
                        mt7Var3 = this.l;
                        if (mt7Var3 == null) {
                        }
                        mt7Var3 = this.m;
                        bx4 bx4Var2 = new bx4();
                        bx4Var2.r = vt7.n("audio/mpeg");
                        bx4Var2.s = vt7.n(vv7Var.b);
                        bx4Var2.t = TLObject.FLAG_12;
                        bx4Var2.M = vv7Var.e;
                        bx4Var2.O = vv7Var.d;
                        bx4Var2.Q = w35Var.a;
                        bx4Var2.R = w35Var.b;
                        bx4Var2.l = mt7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        ayb.t(bx4Var2, this.j);
                        this.p = pg3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((pg3) nf4Var).f = 0;
                        w35Var = w35Var3;
                        vv7Var = vv7Var2;
                        ay2Var = null;
                        mt7Var2 = this.l;
                        pg3 pg3Var222 = (pg3) nf4Var;
                        long j1022 = pg3Var222.d;
                        if (mt7Var2 != null) {
                            kt7[] kt7VarArr = mt7Var2.a;
                            int length = kt7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    kt7Var = null;
                                    break;
                                }
                                kt7 kt7Var3 = kt7VarArr[i15];
                                if (eu7.class.isAssignableFrom(kt7Var3.getClass())) {
                                    kt7Var = (kt7) eu7.class.cast(kt7Var3);
                                }
                                kt7Var = null;
                                if (kt7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            eu7 eu7Var = (eu7) kt7Var;
                            if (eu7Var != null) {
                                int[] iArr = eu7Var.e;
                                kt7[] kt7VarArr2 = mt7Var2.a;
                                int length2 = kt7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        kt7Var2 = null;
                                        break;
                                    }
                                    kt7 kt7Var4 = kt7VarArr2[i16];
                                    if (yod.class.isAssignableFrom(kt7Var4.getClass())) {
                                        kt7Var2 = (kt7) yod.class.cast(kt7Var4);
                                    }
                                    kt7Var2 = null;
                                    if (kt7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                yod yodVar = (yod) kt7Var2;
                                if (yodVar == null) {
                                    X = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    X = ghe.X(Long.parseLong((String) yodVar.c.get(0)));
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
                                    long j12 = j1022 + eu7Var.c + iArr[i19];
                                    j11 += eu7Var.d + eu7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                fhaVar = new fu7(X, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (fhaVar == null) {
                                        if (ay2Var == null) {
                                            ay2Var = g(pg3Var222);
                                        }
                                        fhaVar = ay2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !fhaVar.c()) {
                                        ay2Var2 = new s16(fhaVar.h(), pg3Var222.d, fhaVar.a());
                                    } else if ((fhaVar instanceof ay2) || fhaVar.c() || (i1422 & 1) == 0) {
                                        fhaVar2 = fhaVar;
                                    } else {
                                        long h = fhaVar.h();
                                        long a = fhaVar.a() != -1 ? fhaVar.a() : pg3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            fhaVar2 = g(pg3Var222);
                                        } else {
                                            long b2 = fhaVar.b() != -1 ? fhaVar.b() : 0L;
                                            int a2 = y1h.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                fhaVar2 = g(pg3Var222);
                                            } else {
                                                ay2Var2 = new ay2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    fhaVar2 = ay2Var2;
                                } else {
                                    fhaVar2 = new eha(-9223372036854775807L);
                                }
                                this.s = fhaVar2;
                                this.i.d(fhaVar2.h());
                                this.h.F0(this.s);
                                mt7Var3 = this.l;
                                if (mt7Var3 == null && (i1422 & 8) == 0) {
                                    mt7 mt7Var4 = this.m;
                                    if (mt7Var4 != null) {
                                        mt7Var3 = mt7Var3.b(mt7Var4);
                                    }
                                } else {
                                    mt7Var3 = this.m;
                                }
                                bx4 bx4Var22 = new bx4();
                                bx4Var22.r = vt7.n("audio/mpeg");
                                bx4Var22.s = vt7.n(vv7Var.b);
                                bx4Var22.t = TLObject.FLAG_12;
                                bx4Var22.M = vv7Var.e;
                                bx4Var22.O = vv7Var.d;
                                bx4Var22.Q = w35Var.a;
                                bx4Var22.R = w35Var.b;
                                bx4Var22.l = mt7Var3;
                                if (this.s.g() != -2147483647) {
                                    bx4Var22.i = this.s.g();
                                }
                                ayb.t(bx4Var22, this.j);
                                this.p = pg3Var222.d;
                            }
                        }
                        fhaVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = fhaVar2;
                        this.i.d(fhaVar2.h());
                        this.h.F0(this.s);
                        mt7Var3 = this.l;
                        if (mt7Var3 == null) {
                        }
                        mt7Var3 = this.m;
                        bx4 bx4Var222 = new bx4();
                        bx4Var222.r = vt7.n("audio/mpeg");
                        bx4Var222.s = vt7.n(vv7Var.b);
                        bx4Var222.t = TLObject.FLAG_12;
                        bx4Var222.M = vv7Var.e;
                        bx4Var222.O = vv7Var.d;
                        bx4Var222.Q = w35Var.a;
                        bx4Var222.R = w35Var.b;
                        bx4Var222.l = mt7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        ayb.t(bx4Var222, this.j);
                        this.p = pg3Var222.d;
                    }
                }
                vv7Var = vv7Var2;
                m = te8Var.m();
                int E = (m & 1) != 0 ? te8Var.E() : -1;
                long C = (m & 2) != 0 ? te8Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = te8Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    te8Var.O(4);
                }
                if (te8Var.a() >= 24) {
                    String y = te8Var.y(9, StandardCharsets.UTF_8);
                    te8Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(te8Var.m());
                    int H4 = te8Var.H();
                    int H5 = te8Var.H();
                    gv7 a3 = gv7.a(H4);
                    gv7 a4 = gv7.a(H5);
                    hv7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new hv7(intBitsToFloat, a3, a4);
                    te8Var.O(2);
                    int D = te8Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    hv7Var = null;
                }
                long j13 = E;
                hz6 hz6Var = new hz6();
                vv7 vv7Var3 = new vv7();
                vv7Var3.a = vv7Var.a;
                vv7Var3.b = vv7Var.b;
                vv7Var3.c = vv7Var.c;
                vv7Var3.d = vv7Var.d;
                vv7Var3.e = vv7Var.e;
                vv7Var3.f = vv7Var.f;
                vv7Var3.g = vv7Var.g;
                hz6Var.d = vv7Var3;
                hz6Var.a = j13;
                hz6Var.b = i8;
                hz6Var.c = i7;
                vv7 vv7Var4 = (vv7) hz6Var.d;
                w35Var = w35Var3;
                if ((w35Var.a != -1 || w35Var.b == -1) && i8 != -1 && i7 != -1) {
                    w35Var.a = i8;
                    w35Var.b = i7;
                }
                if (hv7Var != null) {
                    z2 = false;
                    mt7Var = new mt7(hv7Var);
                } else {
                    z2 = false;
                    mt7Var = null;
                }
                this.m = mt7Var;
                pg3 pg3Var3 = (pg3) nf4Var;
                long j14 = pg3Var3.d;
                pg3Var3.j(vv7Var.c, z2);
                long j15 = pg3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = hz6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = g19.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            rmf.f("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        ay2Var = new waf(j14, vv7Var4.c, a5, C, jArr);
                        mt7Var2 = this.l;
                        pg3 pg3Var2222 = (pg3) nf4Var;
                        long j10222 = pg3Var2222.d;
                        if (mt7Var2 != null) {
                        }
                        fhaVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = fhaVar2;
                        this.i.d(fhaVar2.h());
                        this.h.F0(this.s);
                        mt7Var3 = this.l;
                        if (mt7Var3 == null) {
                        }
                        mt7Var3 = this.m;
                        bx4 bx4Var2222 = new bx4();
                        bx4Var2222.r = vt7.n("audio/mpeg");
                        bx4Var2222.s = vt7.n(vv7Var.b);
                        bx4Var2222.t = TLObject.FLAG_12;
                        bx4Var2222.M = vv7Var.e;
                        bx4Var2222.O = vv7Var.d;
                        bx4Var2222.Q = w35Var.a;
                        bx4Var2222.R = w35Var.b;
                        bx4Var2222.l = mt7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        ayb.t(bx4Var2222, this.j);
                        this.p = pg3Var2222.d;
                    }
                    ay2Var = null;
                    mt7Var2 = this.l;
                    pg3 pg3Var22222 = (pg3) nf4Var;
                    long j102222 = pg3Var22222.d;
                    if (mt7Var2 != null) {
                    }
                    fhaVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = fhaVar2;
                    this.i.d(fhaVar2.h());
                    this.h.F0(this.s);
                    mt7Var3 = this.l;
                    if (mt7Var3 == null) {
                    }
                    mt7Var3 = this.m;
                    bx4 bx4Var22222 = new bx4();
                    bx4Var22222.r = vt7.n("audio/mpeg");
                    bx4Var22222.s = vt7.n(vv7Var.b);
                    bx4Var22222.t = TLObject.FLAG_12;
                    bx4Var22222.M = vv7Var.e;
                    bx4Var22222.O = vv7Var.d;
                    bx4Var22222.Q = w35Var.a;
                    bx4Var22222.R = w35Var.b;
                    bx4Var22222.l = mt7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    ayb.t(bx4Var22222, this.j);
                    this.p = pg3Var22222.d;
                } else {
                    long a6 = hz6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = vv7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = vv7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = y1h.a(j17, a6);
                        if (a7 != -2147483647) {
                            ay2Var = new ay2(j18, j14 + vv7Var4.c, a7, wxg.b(m0h.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            mt7Var2 = this.l;
                            pg3 pg3Var222222 = (pg3) nf4Var;
                            long j1022222 = pg3Var222222.d;
                            if (mt7Var2 != null) {
                            }
                            fhaVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = fhaVar2;
                            this.i.d(fhaVar2.h());
                            this.h.F0(this.s);
                            mt7Var3 = this.l;
                            if (mt7Var3 == null) {
                            }
                            mt7Var3 = this.m;
                            bx4 bx4Var222222 = new bx4();
                            bx4Var222222.r = vt7.n("audio/mpeg");
                            bx4Var222222.s = vt7.n(vv7Var.b);
                            bx4Var222222.t = TLObject.FLAG_12;
                            bx4Var222222.M = vv7Var.e;
                            bx4Var222222.O = vv7Var.d;
                            bx4Var222222.Q = w35Var.a;
                            bx4Var222222.R = w35Var.b;
                            bx4Var222222.l = mt7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            ayb.t(bx4Var222222, this.j);
                            this.p = pg3Var222222.d;
                        }
                    }
                    ay2Var = null;
                    mt7Var2 = this.l;
                    pg3 pg3Var2222222 = (pg3) nf4Var;
                    long j10222222 = pg3Var2222222.d;
                    if (mt7Var2 != null) {
                    }
                    fhaVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = fhaVar2;
                    this.i.d(fhaVar2.h());
                    this.h.F0(this.s);
                    mt7Var3 = this.l;
                    if (mt7Var3 == null) {
                    }
                    mt7Var3 = this.m;
                    bx4 bx4Var2222222 = new bx4();
                    bx4Var2222222.r = vt7.n("audio/mpeg");
                    bx4Var2222222.s = vt7.n(vv7Var.b);
                    bx4Var2222222.t = TLObject.FLAG_12;
                    bx4Var2222222.M = vv7Var.e;
                    bx4Var2222222.O = vv7Var.d;
                    bx4Var2222222.Q = w35Var.a;
                    bx4Var2222222.R = w35Var.b;
                    bx4Var2222222.l = mt7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    ayb.t(bx4Var2222222, this.j);
                    this.p = pg3Var2222222.d;
                }
            }
            if (te8Var.c >= 40) {
                te8Var.N(36);
                if (te8Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    vv7Var = vv7Var2;
                    m = te8Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (te8Var.a() >= 24) {
                    }
                    long j132 = E;
                    hz6 hz6Var2 = new hz6();
                    vv7 vv7Var32 = new vv7();
                    vv7Var32.a = vv7Var.a;
                    vv7Var32.b = vv7Var.b;
                    vv7Var32.c = vv7Var.c;
                    vv7Var32.d = vv7Var.d;
                    vv7Var32.e = vv7Var.e;
                    vv7Var32.f = vv7Var.f;
                    vv7Var32.g = vv7Var.g;
                    hz6Var2.d = vv7Var32;
                    hz6Var2.a = j132;
                    hz6Var2.b = i8;
                    hz6Var2.c = i7;
                    vv7 vv7Var42 = (vv7) hz6Var2.d;
                    w35Var = w35Var3;
                    if (w35Var.a != -1) {
                    }
                    w35Var.a = i8;
                    w35Var.b = i7;
                    if (hv7Var != null) {
                    }
                    this.m = mt7Var;
                    pg3 pg3Var32 = (pg3) nf4Var;
                    long j142 = pg3Var32.d;
                    pg3Var32.j(vv7Var.c, z2);
                    long j152 = pg3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            vv7Var = vv7Var2;
            m = te8Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (te8Var.a() >= 24) {
            }
            long j1322 = E;
            hz6 hz6Var22 = new hz6();
            vv7 vv7Var322 = new vv7();
            vv7Var322.a = vv7Var.a;
            vv7Var322.b = vv7Var.b;
            vv7Var322.c = vv7Var.c;
            vv7Var322.d = vv7Var.d;
            vv7Var322.e = vv7Var.e;
            vv7Var322.f = vv7Var.f;
            vv7Var322.g = vv7Var.g;
            hz6Var22.d = vv7Var322;
            hz6Var22.a = j1322;
            hz6Var22.b = i8;
            hz6Var22.c = i7;
            vv7 vv7Var422 = (vv7) hz6Var22.d;
            w35Var = w35Var3;
            if (w35Var.a != -1) {
            }
            w35Var.a = i8;
            w35Var.b = i7;
            if (hv7Var != null) {
            }
            this.m = mt7Var;
            pg3 pg3Var322 = (pg3) nf4Var;
            long j1422 = pg3Var322.d;
            pg3Var322.j(vv7Var.c, z2);
            long j1522 = pg3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            w35Var = w35Var3;
            vv7Var = vv7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((pg3) nf4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((pg3) nf4Var).j(i21, false);
                    if (this.r != 0) {
                        ((pg3) nf4Var).f = i4;
                        pg3 pg3Var4 = (pg3) nf4Var;
                        if (i(pg3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                fha fhaVar3 = this.s;
                                if (fhaVar3 instanceof s16) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = w35Var.a;
                                        if (i22 != i && (i3 = w35Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / vv7Var.d) + this.n;
                                            if (fhaVar3.h() != j4) {
                                                fha fhaVar4 = this.s;
                                                ((s16) fhaVar4).d.c = j4;
                                                this.h.F0(fhaVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (fhaVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        te8 te8Var2 = this.c;
                        te8Var2.N(i4);
                        int m4 = te8Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (anf.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            vv7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.f(pg3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.f(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = vv7Var.c;
                            this.r = i23;
                            long j24 = pg3Var4.d + i23;
                            this.q = j24;
                            fha fhaVar5 = this.s;
                            if (fhaVar5 instanceof s16) {
                                r16 r16Var = ((s16) fhaVar5).d;
                                long j25 = (((this.o + vv7Var.g) * j) / vv7Var.d) + j22;
                                re reVar = r16Var.b;
                                int i24 = reVar.b;
                                if (i24 == 0 || j25 - reVar.n0(i24 - 1) >= 100000) {
                                    r16Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    re reVar2 = r16Var.b;
                                    int i25 = reVar2.b;
                                    if (i25 != 0 && j26 - reVar2.n0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        pg3Var4.j(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(nf4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / vv7Var.d), 1, vv7Var.c, 0, null);
                            this.o += vv7Var.g;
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
        f = this.j.f(nf4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        return j((pg3) nf4Var, true);
    }

    @Override // mf4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        fha fhaVar = this.s;
        if (fhaVar instanceof s16) {
            re reVar = ((s16) fhaVar).d.b;
            int i = reVar.b;
            if (i == 0 || j2 - reVar.n0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        this.h = of4Var;
        z5e E0 = of4Var.E0(0, 1);
        this.i = E0;
        this.j = E0;
        this.h.S();
    }

    public final ay2 g(pg3 pg3Var) {
        te8 te8Var = this.c;
        pg3Var.e(te8Var.a, 0, 4, false);
        te8Var.N(0);
        int m = te8Var.m();
        vv7 vv7Var = this.d;
        vv7Var.a(m);
        return new ay2(pg3Var.c, pg3Var.d, vv7Var.f, vv7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof ay2) && ((zx2) obj).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            ay2 ay2Var = (ay2) this.s;
            this.s = new ay2(this.q, ay2Var.b, ay2Var.e, ay2Var.c, ay2Var.g, false, ay2Var.i);
            of4 of4Var = this.h;
            of4Var.getClass();
            of4Var.F0(this.s);
            z5e z5eVar = this.i;
            z5eVar.getClass();
            z5eVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.h() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(pg3 pg3Var) {
        fha fhaVar = this.s;
        if (fhaVar != null) {
            long a = fhaVar.a();
            if (a != -1) {
            }
        }
        try {
            return !pg3Var.e(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(pg3 pg3Var, boolean z) {
        int i;
        int i2;
        int a;
        pg3Var.f = 0;
        if (pg3Var.d == 0) {
            int i3 = this.a;
            mt7 T = this.f.T(pg3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? yx5.c : null, 131072);
            this.l = T;
            if (T != null) {
                this.e.b(T);
            }
            i = (int) pg3Var.h();
            if (!z) {
                pg3Var.j(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(pg3Var)) {
                te8 te8Var = this.c;
                te8Var.N(0);
                int m = te8Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = anf.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    pg3Var.a(a - 4, false);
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
                        pg3Var.f = 0;
                        pg3Var.a(i + i6, false);
                    } else {
                        pg3Var.j(1, false);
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
            pg3Var.j(i + i5, false);
        } else {
            pg3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }

    public fv7(int i) {
        this(i, -9223372036854775807L);
    }
}
