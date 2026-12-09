// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qn7 implements ma4 {
    public static final w47 w = new w47((byte) 26);
    public final int a;
    public final long b;
    public final z58 c;
    public final co7 d;
    public final fy4 e;
    public final cv4 f;
    public final zq3 g;
    public oa4 h;
    public jac i;
    public jac j;
    public int k;
    public xl7 l;
    public xl7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public b7a s;
    public boolean t;
    public boolean u;
    public long v;

    public qn7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new z58(10);
        this.d = new co7();
        this.e = new fy4();
        this.n = -9223372036854775807L;
        this.f = new cv4((byte) 6);
        zq3 zq3Var = new zq3();
        this.g = zq3Var;
        this.j = zq3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (wr8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((xtb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(na4 na4Var, e31 e31Var) {
        fy4 fy4Var;
        co7 co7Var;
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
        sn7 sn7Var;
        boolean z2;
        xl7 xl7Var;
        int i9;
        b7a qv2Var;
        xl7 xl7Var2;
        b7a b7aVar;
        boolean z3;
        b7a b7aVar2;
        b7a qv2Var2;
        xl7 xl7Var3;
        vl7 vl7Var;
        vl7 vl7Var2;
        char c;
        long T;
        fy4 fy4Var2;
        int A;
        this.i.getClass();
        String str = wkc.a;
        int i10 = this.k;
        fy4 fy4Var3 = this.e;
        co7 co7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((md3) na4Var, false);
            } catch (EOFException unused) {
                fy4Var = fy4Var3;
                co7Var = co7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            z58 z58Var = new z58(co7Var2.c);
            j2 = 1;
            ((md3) na4Var).d(z58Var.a, 0, co7Var2.c, false);
            int i11 = co7Var2.a & 1;
            byte b = co7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (z58Var.c >= i12 + 4) {
                z58Var.N(i12);
                i6 = z58Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        md3 md3Var = (md3) na4Var;
                        long j6 = md3Var.c;
                        long j7 = md3Var.d;
                        z58Var.O(6);
                        long j8 = j7 + co7Var2.c;
                        long m2 = j8 + z58Var.m();
                        int m3 = z58Var.m();
                        if (m3 <= 0) {
                            fy4Var2 = fy4Var3;
                            co7Var = co7Var2;
                        } else {
                            fy4 fy4Var4 = fy4Var3;
                            long Z = wkc.Z(co7Var2.d, (m3 * co7Var2.g) - 1);
                            int H = z58Var.H();
                            int H2 = z58Var.H();
                            int H3 = z58Var.H();
                            z58Var.O(2);
                            co7Var = co7Var2;
                            long j9 = j7 + co7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                fy4Var2 = fy4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = z58Var.A();
                                    } else if (H3 == 2) {
                                        A = z58Var.H();
                                    } else if (H3 == 3) {
                                        A = z58Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = z58Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    fy4Var4 = fy4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = js8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        ood.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = js8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        ood.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    qv2Var = new vlc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            md3Var.l(co7Var.c, false);
                            fy4Var = fy4Var2;
                            xl7Var2 = this.l;
                            md3 md3Var2 = (md3) na4Var;
                            long j10 = md3Var2.d;
                            if (xl7Var2 != null) {
                            }
                            b7aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = b7aVar2;
                            this.i.d(b7aVar2.h());
                            this.h.x0(this.s);
                            xl7Var3 = this.l;
                            if (xl7Var3 == null) {
                            }
                            xl7Var3 = this.m;
                            tr4 tr4Var = new tr4();
                            tr4Var.r = gm7.n("audio/mpeg");
                            tr4Var.s = gm7.n(co7Var.b);
                            tr4Var.t = TLObject.FLAG_12;
                            tr4Var.M = co7Var.e;
                            tr4Var.O = co7Var.d;
                            tr4Var.Q = fy4Var.a;
                            tr4Var.R = fy4Var.b;
                            tr4Var.l = xl7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            kwb.v(tr4Var, this.j);
                            this.p = md3Var2.d;
                        }
                        qv2Var = null;
                        md3Var.l(co7Var.c, false);
                        fy4Var = fy4Var2;
                        xl7Var2 = this.l;
                        md3 md3Var22 = (md3) na4Var;
                        long j102 = md3Var22.d;
                        if (xl7Var2 != null) {
                        }
                        b7aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = b7aVar2;
                        this.i.d(b7aVar2.h());
                        this.h.x0(this.s);
                        xl7Var3 = this.l;
                        if (xl7Var3 == null) {
                        }
                        xl7Var3 = this.m;
                        tr4 tr4Var2 = new tr4();
                        tr4Var2.r = gm7.n("audio/mpeg");
                        tr4Var2.s = gm7.n(co7Var.b);
                        tr4Var2.t = TLObject.FLAG_12;
                        tr4Var2.M = co7Var.e;
                        tr4Var2.O = co7Var.d;
                        tr4Var2.Q = fy4Var.a;
                        tr4Var2.R = fy4Var.b;
                        tr4Var2.l = xl7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        kwb.v(tr4Var2, this.j);
                        this.p = md3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((md3) na4Var).f = 0;
                        fy4Var = fy4Var3;
                        co7Var = co7Var2;
                        qv2Var = null;
                        xl7Var2 = this.l;
                        md3 md3Var222 = (md3) na4Var;
                        long j1022 = md3Var222.d;
                        if (xl7Var2 != null) {
                            vl7[] vl7VarArr = xl7Var2.a;
                            int length = vl7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    vl7Var = null;
                                    break;
                                }
                                vl7 vl7Var3 = vl7VarArr[i15];
                                if (pm7.class.isAssignableFrom(vl7Var3.getClass())) {
                                    vl7Var = (vl7) pm7.class.cast(vl7Var3);
                                }
                                vl7Var = null;
                                if (vl7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            pm7 pm7Var = (pm7) vl7Var;
                            if (pm7Var != null) {
                                int[] iArr = pm7Var.e;
                                vl7[] vl7VarArr2 = xl7Var2.a;
                                int length2 = vl7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        vl7Var2 = null;
                                        break;
                                    }
                                    vl7 vl7Var4 = vl7VarArr2[i16];
                                    if (xtb.class.isAssignableFrom(vl7Var4.getClass())) {
                                        vl7Var2 = (vl7) xtb.class.cast(vl7Var4);
                                    }
                                    vl7Var2 = null;
                                    if (vl7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                xtb xtbVar = (xtb) vl7Var2;
                                if (xtbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = wkc.T(Long.parseLong((String) xtbVar.c.get(0)));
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
                                    long j12 = j1022 + pm7Var.c + iArr[i19];
                                    j11 += pm7Var.d + pm7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                b7aVar = new qm7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (b7aVar == null) {
                                        if (qv2Var == null) {
                                            qv2Var = g(md3Var222);
                                        }
                                        b7aVar = qv2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !b7aVar.c()) {
                                        qv2Var2 = new zu5(b7aVar.h(), md3Var222.d, b7aVar.a());
                                    } else if ((b7aVar instanceof qv2) || b7aVar.c() || (i1422 & 1) == 0) {
                                        b7aVar2 = b7aVar;
                                    } else {
                                        long h = b7aVar.h();
                                        long a = b7aVar.a() != -1 ? b7aVar.a() : md3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            b7aVar2 = g(md3Var222);
                                        } else {
                                            long b2 = b7aVar.b() != -1 ? b7aVar.b() : 0L;
                                            int a2 = o3f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                b7aVar2 = g(md3Var222);
                                            } else {
                                                qv2Var2 = new qv2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    b7aVar2 = qv2Var2;
                                } else {
                                    b7aVar2 = new a7a(-9223372036854775807L);
                                }
                                this.s = b7aVar2;
                                this.i.d(b7aVar2.h());
                                this.h.x0(this.s);
                                xl7Var3 = this.l;
                                if (xl7Var3 == null && (i1422 & 8) == 0) {
                                    xl7 xl7Var4 = this.m;
                                    if (xl7Var4 != null) {
                                        xl7Var3 = xl7Var3.b(xl7Var4);
                                    }
                                } else {
                                    xl7Var3 = this.m;
                                }
                                tr4 tr4Var22 = new tr4();
                                tr4Var22.r = gm7.n("audio/mpeg");
                                tr4Var22.s = gm7.n(co7Var.b);
                                tr4Var22.t = TLObject.FLAG_12;
                                tr4Var22.M = co7Var.e;
                                tr4Var22.O = co7Var.d;
                                tr4Var22.Q = fy4Var.a;
                                tr4Var22.R = fy4Var.b;
                                tr4Var22.l = xl7Var3;
                                if (this.s.g() != -2147483647) {
                                    tr4Var22.i = this.s.g();
                                }
                                kwb.v(tr4Var22, this.j);
                                this.p = md3Var222.d;
                            }
                        }
                        b7aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = b7aVar2;
                        this.i.d(b7aVar2.h());
                        this.h.x0(this.s);
                        xl7Var3 = this.l;
                        if (xl7Var3 == null) {
                        }
                        xl7Var3 = this.m;
                        tr4 tr4Var222 = new tr4();
                        tr4Var222.r = gm7.n("audio/mpeg");
                        tr4Var222.s = gm7.n(co7Var.b);
                        tr4Var222.t = TLObject.FLAG_12;
                        tr4Var222.M = co7Var.e;
                        tr4Var222.O = co7Var.d;
                        tr4Var222.Q = fy4Var.a;
                        tr4Var222.R = fy4Var.b;
                        tr4Var222.l = xl7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        kwb.v(tr4Var222, this.j);
                        this.p = md3Var222.d;
                    }
                }
                co7Var = co7Var2;
                m = z58Var.m();
                int E = (m & 1) != 0 ? z58Var.E() : -1;
                long C = (m & 2) != 0 ? z58Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = z58Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    z58Var.O(4);
                }
                if (z58Var.a() >= 24) {
                    String y = z58Var.y(9, StandardCharsets.UTF_8);
                    z58Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(z58Var.m());
                    int H4 = z58Var.H();
                    int H5 = z58Var.H();
                    rn7 a3 = rn7.a(H4);
                    rn7 a4 = rn7.a(H5);
                    sn7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new sn7(intBitsToFloat, a3, a4);
                    z58Var.O(2);
                    int D = z58Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    sn7Var = null;
                }
                long j13 = E;
                mr6 mr6Var = new mr6();
                co7 co7Var3 = new co7();
                co7Var3.a = co7Var.a;
                co7Var3.b = co7Var.b;
                co7Var3.c = co7Var.c;
                co7Var3.d = co7Var.d;
                co7Var3.e = co7Var.e;
                co7Var3.f = co7Var.f;
                co7Var3.g = co7Var.g;
                mr6Var.d = co7Var3;
                mr6Var.a = j13;
                mr6Var.b = i8;
                mr6Var.c = i7;
                co7 co7Var4 = (co7) mr6Var.d;
                fy4Var = fy4Var3;
                if ((fy4Var.a != -1 || fy4Var.b == -1) && i8 != -1 && i7 != -1) {
                    fy4Var.a = i8;
                    fy4Var.b = i7;
                }
                if (sn7Var != null) {
                    z2 = false;
                    xl7Var = new xl7(sn7Var);
                } else {
                    z2 = false;
                    xl7Var = null;
                }
                this.m = xl7Var;
                md3 md3Var3 = (md3) na4Var;
                long j14 = md3Var3.d;
                md3Var3.l(co7Var.c, z2);
                long j15 = md3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = mr6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = js8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            ood.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        qv2Var = new tcd(j14, co7Var4.c, a5, C, jArr);
                        xl7Var2 = this.l;
                        md3 md3Var2222 = (md3) na4Var;
                        long j10222 = md3Var2222.d;
                        if (xl7Var2 != null) {
                        }
                        b7aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = b7aVar2;
                        this.i.d(b7aVar2.h());
                        this.h.x0(this.s);
                        xl7Var3 = this.l;
                        if (xl7Var3 == null) {
                        }
                        xl7Var3 = this.m;
                        tr4 tr4Var2222 = new tr4();
                        tr4Var2222.r = gm7.n("audio/mpeg");
                        tr4Var2222.s = gm7.n(co7Var.b);
                        tr4Var2222.t = TLObject.FLAG_12;
                        tr4Var2222.M = co7Var.e;
                        tr4Var2222.O = co7Var.d;
                        tr4Var2222.Q = fy4Var.a;
                        tr4Var2222.R = fy4Var.b;
                        tr4Var2222.l = xl7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        kwb.v(tr4Var2222, this.j);
                        this.p = md3Var2222.d;
                    }
                    qv2Var = null;
                    xl7Var2 = this.l;
                    md3 md3Var22222 = (md3) na4Var;
                    long j102222 = md3Var22222.d;
                    if (xl7Var2 != null) {
                    }
                    b7aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = b7aVar2;
                    this.i.d(b7aVar2.h());
                    this.h.x0(this.s);
                    xl7Var3 = this.l;
                    if (xl7Var3 == null) {
                    }
                    xl7Var3 = this.m;
                    tr4 tr4Var22222 = new tr4();
                    tr4Var22222.r = gm7.n("audio/mpeg");
                    tr4Var22222.s = gm7.n(co7Var.b);
                    tr4Var22222.t = TLObject.FLAG_12;
                    tr4Var22222.M = co7Var.e;
                    tr4Var22222.O = co7Var.d;
                    tr4Var22222.Q = fy4Var.a;
                    tr4Var22222.R = fy4Var.b;
                    tr4Var22222.l = xl7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    kwb.v(tr4Var22222, this.j);
                    this.p = md3Var22222.d;
                } else {
                    long a6 = mr6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = co7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = co7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = o3f.a(j17, a6);
                        if (a7 != -2147483647) {
                            qv2Var = new qv2(j18, j14 + co7Var4.c, a7, jze.b(f2f.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            xl7Var2 = this.l;
                            md3 md3Var222222 = (md3) na4Var;
                            long j1022222 = md3Var222222.d;
                            if (xl7Var2 != null) {
                            }
                            b7aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = b7aVar2;
                            this.i.d(b7aVar2.h());
                            this.h.x0(this.s);
                            xl7Var3 = this.l;
                            if (xl7Var3 == null) {
                            }
                            xl7Var3 = this.m;
                            tr4 tr4Var222222 = new tr4();
                            tr4Var222222.r = gm7.n("audio/mpeg");
                            tr4Var222222.s = gm7.n(co7Var.b);
                            tr4Var222222.t = TLObject.FLAG_12;
                            tr4Var222222.M = co7Var.e;
                            tr4Var222222.O = co7Var.d;
                            tr4Var222222.Q = fy4Var.a;
                            tr4Var222222.R = fy4Var.b;
                            tr4Var222222.l = xl7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            kwb.v(tr4Var222222, this.j);
                            this.p = md3Var222222.d;
                        }
                    }
                    qv2Var = null;
                    xl7Var2 = this.l;
                    md3 md3Var2222222 = (md3) na4Var;
                    long j10222222 = md3Var2222222.d;
                    if (xl7Var2 != null) {
                    }
                    b7aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = b7aVar2;
                    this.i.d(b7aVar2.h());
                    this.h.x0(this.s);
                    xl7Var3 = this.l;
                    if (xl7Var3 == null) {
                    }
                    xl7Var3 = this.m;
                    tr4 tr4Var2222222 = new tr4();
                    tr4Var2222222.r = gm7.n("audio/mpeg");
                    tr4Var2222222.s = gm7.n(co7Var.b);
                    tr4Var2222222.t = TLObject.FLAG_12;
                    tr4Var2222222.M = co7Var.e;
                    tr4Var2222222.O = co7Var.d;
                    tr4Var2222222.Q = fy4Var.a;
                    tr4Var2222222.R = fy4Var.b;
                    tr4Var2222222.l = xl7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    kwb.v(tr4Var2222222, this.j);
                    this.p = md3Var2222222.d;
                }
            }
            if (z58Var.c >= 40) {
                z58Var.N(36);
                if (z58Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    co7Var = co7Var2;
                    m = z58Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (z58Var.a() >= 24) {
                    }
                    long j132 = E;
                    mr6 mr6Var2 = new mr6();
                    co7 co7Var32 = new co7();
                    co7Var32.a = co7Var.a;
                    co7Var32.b = co7Var.b;
                    co7Var32.c = co7Var.c;
                    co7Var32.d = co7Var.d;
                    co7Var32.e = co7Var.e;
                    co7Var32.f = co7Var.f;
                    co7Var32.g = co7Var.g;
                    mr6Var2.d = co7Var32;
                    mr6Var2.a = j132;
                    mr6Var2.b = i8;
                    mr6Var2.c = i7;
                    co7 co7Var42 = (co7) mr6Var2.d;
                    fy4Var = fy4Var3;
                    if (fy4Var.a != -1) {
                    }
                    fy4Var.a = i8;
                    fy4Var.b = i7;
                    if (sn7Var != null) {
                    }
                    this.m = xl7Var;
                    md3 md3Var32 = (md3) na4Var;
                    long j142 = md3Var32.d;
                    md3Var32.l(co7Var.c, z2);
                    long j152 = md3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            co7Var = co7Var2;
            m = z58Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (z58Var.a() >= 24) {
            }
            long j1322 = E;
            mr6 mr6Var22 = new mr6();
            co7 co7Var322 = new co7();
            co7Var322.a = co7Var.a;
            co7Var322.b = co7Var.b;
            co7Var322.c = co7Var.c;
            co7Var322.d = co7Var.d;
            co7Var322.e = co7Var.e;
            co7Var322.f = co7Var.f;
            co7Var322.g = co7Var.g;
            mr6Var22.d = co7Var322;
            mr6Var22.a = j1322;
            mr6Var22.b = i8;
            mr6Var22.c = i7;
            co7 co7Var422 = (co7) mr6Var22.d;
            fy4Var = fy4Var3;
            if (fy4Var.a != -1) {
            }
            fy4Var.a = i8;
            fy4Var.b = i7;
            if (sn7Var != null) {
            }
            this.m = xl7Var;
            md3 md3Var322 = (md3) na4Var;
            long j1422 = md3Var322.d;
            md3Var322.l(co7Var.c, z2);
            long j1522 = md3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            fy4Var = fy4Var3;
            co7Var = co7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((md3) na4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((md3) na4Var).l(i21, false);
                    if (this.r != 0) {
                        ((md3) na4Var).f = i4;
                        md3 md3Var4 = (md3) na4Var;
                        if (i(md3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                b7a b7aVar3 = this.s;
                                if (b7aVar3 instanceof zu5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = fy4Var.a;
                                        if (i22 != i && (i3 = fy4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / co7Var.d) + this.n;
                                            if (b7aVar3.h() != j4) {
                                                b7a b7aVar4 = this.s;
                                                ((zu5) b7aVar4).d.c = j4;
                                                this.h.x0(b7aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (b7aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        z58 z58Var2 = this.c;
                        z58Var2.N(i4);
                        int m4 = z58Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (vod.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            co7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.e(md3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.e(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = co7Var.c;
                            this.r = i23;
                            long j24 = md3Var4.d + i23;
                            this.q = j24;
                            b7a b7aVar5 = this.s;
                            if (b7aVar5 instanceof zu5) {
                                yu5 yu5Var = ((zu5) b7aVar5).d;
                                long j25 = (((this.o + co7Var.g) * j) / co7Var.d) + j22;
                                qd qdVar = yu5Var.b;
                                int i24 = qdVar.b;
                                if (i24 == 0 || j25 - qdVar.i0(i24 - 1) >= 100000) {
                                    yu5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    qd qdVar2 = yu5Var.b;
                                    int i25 = qdVar2.b;
                                    if (i25 != 0 && j26 - qdVar2.i0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        md3Var4.l(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(na4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / co7Var.d), 1, co7Var.c, 0, null);
                            this.o += co7Var.g;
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
        f = this.j.f(na4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        return j((md3) na4Var, true);
    }

    @Override // ma4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        b7a b7aVar = this.s;
        if (b7aVar instanceof zu5) {
            qd qdVar = ((zu5) b7aVar).d.b;
            int i = qdVar.b;
            if (i == 0 || j2 - qdVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.h = oa4Var;
        jac m0 = oa4Var.m0(0, 1);
        this.i = m0;
        this.j = m0;
        this.h.A();
    }

    public final qv2 g(md3 md3Var) {
        z58 z58Var = this.c;
        md3Var.d(z58Var.a, 0, 4, false);
        z58Var.N(0);
        int m = z58Var.m();
        co7 co7Var = this.d;
        co7Var.a(m);
        return new qv2(md3Var.c, md3Var.d, co7Var.f, co7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        w6a w6aVar = this.s;
        if ((w6aVar instanceof qv2) && ((pv2) w6aVar).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            qv2 qv2Var = (qv2) this.s;
            this.s = new qv2(this.q, qv2Var.b, qv2Var.e, qv2Var.c, qv2Var.g, false, qv2Var.i);
            oa4 oa4Var = this.h;
            oa4Var.getClass();
            oa4Var.x0(this.s);
            jac jacVar = this.i;
            jacVar.getClass();
            jacVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.f() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(md3 md3Var) {
        b7a b7aVar = this.s;
        if (b7aVar != null) {
            long a = b7aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !md3Var.d(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(md3 md3Var, boolean z) {
        int i;
        int i2;
        int a;
        md3Var.f = 0;
        if (md3Var.d == 0) {
            int i3 = this.a;
            xl7 e0 = this.f.e0(md3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? jr5.c : null, 131072);
            this.l = e0;
            if (e0 != null) {
                this.e.b(e0);
            }
            i = (int) md3Var.f();
            if (!z) {
                md3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(md3Var)) {
                z58 z58Var = this.c;
                z58Var.N(0);
                int m = z58Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = vod.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    md3Var.a(a - 4, false);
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
                        md3Var.f = 0;
                        md3Var.a(i + i6, false);
                    } else {
                        md3Var.l(1, false);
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
            md3Var.l(i + i5, false);
        } else {
            md3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }

    public qn7(int i) {
        this(i, -9223372036854775807L);
    }
}
