// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class tl7 implements fa4 {
    public static final b37 w = new b37((byte) 26);
    public final int a;
    public final long b;
    public final d38 c;
    public final fm7 d;
    public final mx4 e;
    public final zo3 f;
    public final qq3 g;
    public ha4 h;
    public v7c i;
    public v7c j;
    public int k;
    public ak7 l;
    public ak7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public p4a s;
    public boolean t;
    public boolean u;
    public long v;

    public tl7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new d38(10);
        this.d = new fm7();
        this.e = new mx4();
        this.n = -9223372036854775807L;
        this.f = new zo3((byte) 10);
        qq3 qq3Var = new qq3();
        this.g = qq3Var;
        this.j = qq3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (bp8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((hrb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, t21 t21Var) {
        mx4 mx4Var;
        fm7 fm7Var;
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
        vl7 vl7Var;
        boolean z2;
        ak7 ak7Var;
        int i9;
        p4a gv2Var;
        ak7 ak7Var2;
        p4a p4aVar;
        boolean z3;
        p4a p4aVar2;
        p4a gv2Var2;
        ak7 ak7Var3;
        yj7 yj7Var;
        yj7 yj7Var2;
        char c;
        long T;
        mx4 mx4Var2;
        int A;
        this.i.getClass();
        String str = hic.a;
        int i10 = this.k;
        mx4 mx4Var3 = this.e;
        fm7 fm7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((bd3) ga4Var, false);
            } catch (EOFException unused) {
                mx4Var = mx4Var3;
                fm7Var = fm7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            d38 d38Var = new d38(fm7Var2.c);
            j2 = 1;
            ((bd3) ga4Var).d(d38Var.a, 0, fm7Var2.c, false);
            int i11 = fm7Var2.a & 1;
            byte b = fm7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (d38Var.c >= i12 + 4) {
                d38Var.N(i12);
                i6 = d38Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        bd3 bd3Var = (bd3) ga4Var;
                        long j6 = bd3Var.c;
                        long j7 = bd3Var.d;
                        d38Var.O(6);
                        long j8 = j7 + fm7Var2.c;
                        long m2 = j8 + d38Var.m();
                        int m3 = d38Var.m();
                        if (m3 <= 0) {
                            mx4Var2 = mx4Var3;
                            fm7Var = fm7Var2;
                        } else {
                            mx4 mx4Var4 = mx4Var3;
                            long Z = hic.Z(fm7Var2.d, (m3 * fm7Var2.g) - 1);
                            int H = d38Var.H();
                            int H2 = d38Var.H();
                            int H3 = d38Var.H();
                            d38Var.O(2);
                            fm7Var = fm7Var2;
                            long j9 = j7 + fm7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                mx4Var2 = mx4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = d38Var.A();
                                    } else if (H3 == 2) {
                                        A = d38Var.H();
                                    } else if (H3 == 3) {
                                        A = d38Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = d38Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    mx4Var4 = mx4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = op8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        bmd.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = op8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        bmd.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    gv2Var = new fjc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            bd3Var.l(fm7Var.c, false);
                            mx4Var = mx4Var2;
                            ak7Var2 = this.l;
                            bd3 bd3Var2 = (bd3) ga4Var;
                            long j10 = bd3Var2.d;
                            if (ak7Var2 != null) {
                            }
                            p4aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = p4aVar2;
                            this.i.d(p4aVar2.h());
                            this.h.m0(this.s);
                            ak7Var3 = this.l;
                            if (ak7Var3 == null) {
                            }
                            ak7Var3 = this.m;
                            cr4 cr4Var = new cr4();
                            cr4Var.r = jk7.n("audio/mpeg");
                            cr4Var.s = jk7.n(fm7Var.b);
                            cr4Var.t = TLObject.FLAG_12;
                            cr4Var.M = fm7Var.e;
                            cr4Var.O = fm7Var.d;
                            cr4Var.Q = mx4Var.a;
                            cr4Var.R = mx4Var.b;
                            cr4Var.l = ak7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            utb.v(cr4Var, this.j);
                            this.p = bd3Var2.d;
                        }
                        gv2Var = null;
                        bd3Var.l(fm7Var.c, false);
                        mx4Var = mx4Var2;
                        ak7Var2 = this.l;
                        bd3 bd3Var22 = (bd3) ga4Var;
                        long j102 = bd3Var22.d;
                        if (ak7Var2 != null) {
                        }
                        p4aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = p4aVar2;
                        this.i.d(p4aVar2.h());
                        this.h.m0(this.s);
                        ak7Var3 = this.l;
                        if (ak7Var3 == null) {
                        }
                        ak7Var3 = this.m;
                        cr4 cr4Var2 = new cr4();
                        cr4Var2.r = jk7.n("audio/mpeg");
                        cr4Var2.s = jk7.n(fm7Var.b);
                        cr4Var2.t = TLObject.FLAG_12;
                        cr4Var2.M = fm7Var.e;
                        cr4Var2.O = fm7Var.d;
                        cr4Var2.Q = mx4Var.a;
                        cr4Var2.R = mx4Var.b;
                        cr4Var2.l = ak7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        utb.v(cr4Var2, this.j);
                        this.p = bd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((bd3) ga4Var).f = 0;
                        mx4Var = mx4Var3;
                        fm7Var = fm7Var2;
                        gv2Var = null;
                        ak7Var2 = this.l;
                        bd3 bd3Var222 = (bd3) ga4Var;
                        long j1022 = bd3Var222.d;
                        if (ak7Var2 != null) {
                            yj7[] yj7VarArr = ak7Var2.a;
                            int length = yj7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    yj7Var = null;
                                    break;
                                }
                                yj7 yj7Var3 = yj7VarArr[i15];
                                if (sk7.class.isAssignableFrom(yj7Var3.getClass())) {
                                    yj7Var = (yj7) sk7.class.cast(yj7Var3);
                                }
                                yj7Var = null;
                                if (yj7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            sk7 sk7Var = (sk7) yj7Var;
                            if (sk7Var != null) {
                                int[] iArr = sk7Var.e;
                                yj7[] yj7VarArr2 = ak7Var2.a;
                                int length2 = yj7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        yj7Var2 = null;
                                        break;
                                    }
                                    yj7 yj7Var4 = yj7VarArr2[i16];
                                    if (hrb.class.isAssignableFrom(yj7Var4.getClass())) {
                                        yj7Var2 = (yj7) hrb.class.cast(yj7Var4);
                                    }
                                    yj7Var2 = null;
                                    if (yj7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                hrb hrbVar = (hrb) yj7Var2;
                                if (hrbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = hic.T(Long.parseLong((String) hrbVar.c.get(0)));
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
                                    long j12 = j1022 + sk7Var.c + iArr[i19];
                                    j11 += sk7Var.d + sk7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                p4aVar = new tk7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (p4aVar == null) {
                                        if (gv2Var == null) {
                                            gv2Var = g(bd3Var222);
                                        }
                                        p4aVar = gv2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !p4aVar.c()) {
                                        gv2Var2 = new gt5(p4aVar.h(), bd3Var222.d, p4aVar.a());
                                    } else if ((p4aVar instanceof gv2) || p4aVar.c() || (i1422 & 1) == 0) {
                                        p4aVar2 = p4aVar;
                                    } else {
                                        long h = p4aVar.h();
                                        long a = p4aVar.a() != -1 ? p4aVar.a() : bd3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            p4aVar2 = g(bd3Var222);
                                        } else {
                                            long b2 = p4aVar.b() != -1 ? p4aVar.b() : 0L;
                                            int a2 = z0f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                p4aVar2 = g(bd3Var222);
                                            } else {
                                                gv2Var2 = new gv2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    p4aVar2 = gv2Var2;
                                } else {
                                    p4aVar2 = new o4a(-9223372036854775807L);
                                }
                                this.s = p4aVar2;
                                this.i.d(p4aVar2.h());
                                this.h.m0(this.s);
                                ak7Var3 = this.l;
                                if (ak7Var3 == null && (i1422 & 8) == 0) {
                                    ak7 ak7Var4 = this.m;
                                    if (ak7Var4 != null) {
                                        ak7Var3 = ak7Var3.b(ak7Var4);
                                    }
                                } else {
                                    ak7Var3 = this.m;
                                }
                                cr4 cr4Var22 = new cr4();
                                cr4Var22.r = jk7.n("audio/mpeg");
                                cr4Var22.s = jk7.n(fm7Var.b);
                                cr4Var22.t = TLObject.FLAG_12;
                                cr4Var22.M = fm7Var.e;
                                cr4Var22.O = fm7Var.d;
                                cr4Var22.Q = mx4Var.a;
                                cr4Var22.R = mx4Var.b;
                                cr4Var22.l = ak7Var3;
                                if (this.s.g() != -2147483647) {
                                    cr4Var22.i = this.s.g();
                                }
                                utb.v(cr4Var22, this.j);
                                this.p = bd3Var222.d;
                            }
                        }
                        p4aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = p4aVar2;
                        this.i.d(p4aVar2.h());
                        this.h.m0(this.s);
                        ak7Var3 = this.l;
                        if (ak7Var3 == null) {
                        }
                        ak7Var3 = this.m;
                        cr4 cr4Var222 = new cr4();
                        cr4Var222.r = jk7.n("audio/mpeg");
                        cr4Var222.s = jk7.n(fm7Var.b);
                        cr4Var222.t = TLObject.FLAG_12;
                        cr4Var222.M = fm7Var.e;
                        cr4Var222.O = fm7Var.d;
                        cr4Var222.Q = mx4Var.a;
                        cr4Var222.R = mx4Var.b;
                        cr4Var222.l = ak7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        utb.v(cr4Var222, this.j);
                        this.p = bd3Var222.d;
                    }
                }
                fm7Var = fm7Var2;
                m = d38Var.m();
                int E = (m & 1) != 0 ? d38Var.E() : -1;
                long C = (m & 2) != 0 ? d38Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = d38Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    d38Var.O(4);
                }
                if (d38Var.a() >= 24) {
                    String y = d38Var.y(9, StandardCharsets.UTF_8);
                    d38Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(d38Var.m());
                    int H4 = d38Var.H();
                    int H5 = d38Var.H();
                    ul7 a3 = ul7.a(H4);
                    ul7 a4 = ul7.a(H5);
                    vl7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new vl7(intBitsToFloat, a3, a4);
                    d38Var.O(2);
                    int D = d38Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    vl7Var = null;
                }
                long j13 = E;
                op6 op6Var = new op6();
                fm7 fm7Var3 = new fm7();
                fm7Var3.a = fm7Var.a;
                fm7Var3.b = fm7Var.b;
                fm7Var3.c = fm7Var.c;
                fm7Var3.d = fm7Var.d;
                fm7Var3.e = fm7Var.e;
                fm7Var3.f = fm7Var.f;
                fm7Var3.g = fm7Var.g;
                op6Var.d = fm7Var3;
                op6Var.a = j13;
                op6Var.b = i8;
                op6Var.c = i7;
                fm7 fm7Var4 = (fm7) op6Var.d;
                mx4Var = mx4Var3;
                if ((mx4Var.a != -1 || mx4Var.b == -1) && i8 != -1 && i7 != -1) {
                    mx4Var.a = i8;
                    mx4Var.b = i7;
                }
                if (vl7Var != null) {
                    z2 = false;
                    ak7Var = new ak7(vl7Var);
                } else {
                    z2 = false;
                    ak7Var = null;
                }
                this.m = ak7Var;
                bd3 bd3Var3 = (bd3) ga4Var;
                long j14 = bd3Var3.d;
                bd3Var3.l(fm7Var.c, z2);
                long j15 = bd3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = op6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = op8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            bmd.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        gv2Var = new gad(j14, fm7Var4.c, a5, C, jArr);
                        ak7Var2 = this.l;
                        bd3 bd3Var2222 = (bd3) ga4Var;
                        long j10222 = bd3Var2222.d;
                        if (ak7Var2 != null) {
                        }
                        p4aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = p4aVar2;
                        this.i.d(p4aVar2.h());
                        this.h.m0(this.s);
                        ak7Var3 = this.l;
                        if (ak7Var3 == null) {
                        }
                        ak7Var3 = this.m;
                        cr4 cr4Var2222 = new cr4();
                        cr4Var2222.r = jk7.n("audio/mpeg");
                        cr4Var2222.s = jk7.n(fm7Var.b);
                        cr4Var2222.t = TLObject.FLAG_12;
                        cr4Var2222.M = fm7Var.e;
                        cr4Var2222.O = fm7Var.d;
                        cr4Var2222.Q = mx4Var.a;
                        cr4Var2222.R = mx4Var.b;
                        cr4Var2222.l = ak7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        utb.v(cr4Var2222, this.j);
                        this.p = bd3Var2222.d;
                    }
                    gv2Var = null;
                    ak7Var2 = this.l;
                    bd3 bd3Var22222 = (bd3) ga4Var;
                    long j102222 = bd3Var22222.d;
                    if (ak7Var2 != null) {
                    }
                    p4aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = p4aVar2;
                    this.i.d(p4aVar2.h());
                    this.h.m0(this.s);
                    ak7Var3 = this.l;
                    if (ak7Var3 == null) {
                    }
                    ak7Var3 = this.m;
                    cr4 cr4Var22222 = new cr4();
                    cr4Var22222.r = jk7.n("audio/mpeg");
                    cr4Var22222.s = jk7.n(fm7Var.b);
                    cr4Var22222.t = TLObject.FLAG_12;
                    cr4Var22222.M = fm7Var.e;
                    cr4Var22222.O = fm7Var.d;
                    cr4Var22222.Q = mx4Var.a;
                    cr4Var22222.R = mx4Var.b;
                    cr4Var22222.l = ak7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    utb.v(cr4Var22222, this.j);
                    this.p = bd3Var22222.d;
                } else {
                    long a6 = op6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = fm7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = fm7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = z0f.a(j17, a6);
                        if (a7 != -2147483647) {
                            gv2Var = new gv2(j18, j14 + fm7Var4.c, a7, uwe.b(qze.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            ak7Var2 = this.l;
                            bd3 bd3Var222222 = (bd3) ga4Var;
                            long j1022222 = bd3Var222222.d;
                            if (ak7Var2 != null) {
                            }
                            p4aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = p4aVar2;
                            this.i.d(p4aVar2.h());
                            this.h.m0(this.s);
                            ak7Var3 = this.l;
                            if (ak7Var3 == null) {
                            }
                            ak7Var3 = this.m;
                            cr4 cr4Var222222 = new cr4();
                            cr4Var222222.r = jk7.n("audio/mpeg");
                            cr4Var222222.s = jk7.n(fm7Var.b);
                            cr4Var222222.t = TLObject.FLAG_12;
                            cr4Var222222.M = fm7Var.e;
                            cr4Var222222.O = fm7Var.d;
                            cr4Var222222.Q = mx4Var.a;
                            cr4Var222222.R = mx4Var.b;
                            cr4Var222222.l = ak7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            utb.v(cr4Var222222, this.j);
                            this.p = bd3Var222222.d;
                        }
                    }
                    gv2Var = null;
                    ak7Var2 = this.l;
                    bd3 bd3Var2222222 = (bd3) ga4Var;
                    long j10222222 = bd3Var2222222.d;
                    if (ak7Var2 != null) {
                    }
                    p4aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = p4aVar2;
                    this.i.d(p4aVar2.h());
                    this.h.m0(this.s);
                    ak7Var3 = this.l;
                    if (ak7Var3 == null) {
                    }
                    ak7Var3 = this.m;
                    cr4 cr4Var2222222 = new cr4();
                    cr4Var2222222.r = jk7.n("audio/mpeg");
                    cr4Var2222222.s = jk7.n(fm7Var.b);
                    cr4Var2222222.t = TLObject.FLAG_12;
                    cr4Var2222222.M = fm7Var.e;
                    cr4Var2222222.O = fm7Var.d;
                    cr4Var2222222.Q = mx4Var.a;
                    cr4Var2222222.R = mx4Var.b;
                    cr4Var2222222.l = ak7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    utb.v(cr4Var2222222, this.j);
                    this.p = bd3Var2222222.d;
                }
            }
            if (d38Var.c >= 40) {
                d38Var.N(36);
                if (d38Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    fm7Var = fm7Var2;
                    m = d38Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (d38Var.a() >= 24) {
                    }
                    long j132 = E;
                    op6 op6Var2 = new op6();
                    fm7 fm7Var32 = new fm7();
                    fm7Var32.a = fm7Var.a;
                    fm7Var32.b = fm7Var.b;
                    fm7Var32.c = fm7Var.c;
                    fm7Var32.d = fm7Var.d;
                    fm7Var32.e = fm7Var.e;
                    fm7Var32.f = fm7Var.f;
                    fm7Var32.g = fm7Var.g;
                    op6Var2.d = fm7Var32;
                    op6Var2.a = j132;
                    op6Var2.b = i8;
                    op6Var2.c = i7;
                    fm7 fm7Var42 = (fm7) op6Var2.d;
                    mx4Var = mx4Var3;
                    if (mx4Var.a != -1) {
                    }
                    mx4Var.a = i8;
                    mx4Var.b = i7;
                    if (vl7Var != null) {
                    }
                    this.m = ak7Var;
                    bd3 bd3Var32 = (bd3) ga4Var;
                    long j142 = bd3Var32.d;
                    bd3Var32.l(fm7Var.c, z2);
                    long j152 = bd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            fm7Var = fm7Var2;
            m = d38Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (d38Var.a() >= 24) {
            }
            long j1322 = E;
            op6 op6Var22 = new op6();
            fm7 fm7Var322 = new fm7();
            fm7Var322.a = fm7Var.a;
            fm7Var322.b = fm7Var.b;
            fm7Var322.c = fm7Var.c;
            fm7Var322.d = fm7Var.d;
            fm7Var322.e = fm7Var.e;
            fm7Var322.f = fm7Var.f;
            fm7Var322.g = fm7Var.g;
            op6Var22.d = fm7Var322;
            op6Var22.a = j1322;
            op6Var22.b = i8;
            op6Var22.c = i7;
            fm7 fm7Var422 = (fm7) op6Var22.d;
            mx4Var = mx4Var3;
            if (mx4Var.a != -1) {
            }
            mx4Var.a = i8;
            mx4Var.b = i7;
            if (vl7Var != null) {
            }
            this.m = ak7Var;
            bd3 bd3Var322 = (bd3) ga4Var;
            long j1422 = bd3Var322.d;
            bd3Var322.l(fm7Var.c, z2);
            long j1522 = bd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            mx4Var = mx4Var3;
            fm7Var = fm7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((bd3) ga4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((bd3) ga4Var).l(i21, false);
                    if (this.r != 0) {
                        ((bd3) ga4Var).f = i4;
                        bd3 bd3Var4 = (bd3) ga4Var;
                        if (i(bd3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                p4a p4aVar3 = this.s;
                                if (p4aVar3 instanceof gt5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = mx4Var.a;
                                        if (i22 != i && (i3 = mx4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / fm7Var.d) + this.n;
                                            if (p4aVar3.h() != j4) {
                                                p4a p4aVar4 = this.s;
                                                ((gt5) p4aVar4).d.c = j4;
                                                this.h.m0(p4aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (p4aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        d38 d38Var2 = this.c;
                        d38Var2.N(i4);
                        int m4 = d38Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (imd.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            fm7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.f(bd3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.f(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = fm7Var.c;
                            this.r = i23;
                            long j24 = bd3Var4.d + i23;
                            this.q = j24;
                            p4a p4aVar5 = this.s;
                            if (p4aVar5 instanceof gt5) {
                                ft5 ft5Var = ((gt5) p4aVar5).d;
                                long j25 = (((this.o + fm7Var.g) * j) / fm7Var.d) + j22;
                                ld ldVar = ft5Var.b;
                                int i24 = ldVar.b;
                                if (i24 == 0 || j25 - ldVar.i0(i24 - 1) >= 100000) {
                                    ft5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    ld ldVar2 = ft5Var.b;
                                    int i25 = ldVar2.b;
                                    if (i25 != 0 && j26 - ldVar2.i0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        bd3Var4.l(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(ga4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / fm7Var.d), 1, fm7Var.c, 0, null);
                            this.o += fm7Var.g;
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
        f = this.j.f(ga4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        return j((bd3) ga4Var, true);
    }

    @Override // fa4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        p4a p4aVar = this.s;
        if (p4aVar instanceof gt5) {
            ld ldVar = ((gt5) p4aVar).d.b;
            int i = ldVar.b;
            if (i == 0 || j2 - ldVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // fa4
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.h = ha4Var;
        v7c e0 = ha4Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.B();
    }

    public final gv2 g(bd3 bd3Var) {
        d38 d38Var = this.c;
        bd3Var.d(d38Var.a, 0, 4, false);
        d38Var.N(0);
        int m = d38Var.m();
        fm7 fm7Var = this.d;
        fm7Var.a(m);
        return new gv2(bd3Var.c, bd3Var.d, fm7Var.f, fm7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        k4a k4aVar = this.s;
        if ((k4aVar instanceof gv2) && ((fv2) k4aVar).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            gv2 gv2Var = (gv2) this.s;
            this.s = new gv2(this.q, gv2Var.b, gv2Var.e, gv2Var.c, gv2Var.g, false, gv2Var.i);
            ha4 ha4Var = this.h;
            ha4Var.getClass();
            ha4Var.m0(this.s);
            v7c v7cVar = this.i;
            v7cVar.getClass();
            v7cVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.e() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(bd3 bd3Var) {
        p4a p4aVar = this.s;
        if (p4aVar != null) {
            long a = p4aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !bd3Var.d(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(bd3 bd3Var, boolean z) {
        int i;
        int i2;
        int a;
        bd3Var.f = 0;
        if (bd3Var.d == 0) {
            int i3 = this.a;
            ak7 e0 = this.f.e0(bd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? qp5.c : null, 131072);
            this.l = e0;
            if (e0 != null) {
                this.e.b(e0);
            }
            i = (int) bd3Var.e();
            if (!z) {
                bd3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(bd3Var)) {
                d38 d38Var = this.c;
                d38Var.N(0);
                int m = d38Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = imd.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    bd3Var.a(a - 4, false);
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
                        bd3Var.f = 0;
                        bd3Var.a(i + i6, false);
                    } else {
                        bd3Var.l(1, false);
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
            bd3Var.l(i + i5, false);
        } else {
            bd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }

    public tl7(int i) {
        this(i, -9223372036854775807L);
    }
}
