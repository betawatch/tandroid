// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ru7 implements lf4 {
    public static final ns7 w = new ns7((byte) 1);
    public final int a;
    public final long b;
    public final td8 c;
    public final hv7 d;
    public final v35 e;
    public final al3 f;
    public final ev3 g;
    public nf4 h;
    public m4e i;
    public m4e j;
    public int k;
    public ys7 l;
    public ys7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public gga s;
    public boolean t;
    public boolean u;
    public long v;

    public ru7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new td8(10);
        this.d = new hv7();
        this.e = new v35();
        this.n = -9223372036854775807L;
        this.f = new al3((byte) 12);
        ev3 ev3Var = new ev3();
        this.g = ev3Var;
        this.j = ev3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (tz8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((pnd) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(mf4 mf4Var, p41 p41Var) {
        v35 v35Var;
        hv7 hv7Var;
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
        tu7 tu7Var;
        boolean z2;
        ys7 ys7Var;
        int i9;
        gga zx2Var;
        ys7 ys7Var2;
        gga ggaVar;
        boolean z3;
        gga ggaVar2;
        gga zx2Var2;
        ys7 ys7Var3;
        ws7 ws7Var;
        ws7 ws7Var2;
        char c;
        long X;
        v35 v35Var2;
        int A;
        this.i.getClass();
        String str = ufe.a;
        int i10 = this.k;
        v35 v35Var3 = this.e;
        hv7 hv7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((og3) mf4Var, false);
            } catch (EOFException unused) {
                v35Var = v35Var3;
                hv7Var = hv7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            td8 td8Var = new td8(hv7Var2.c);
            j2 = 1;
            ((og3) mf4Var).e(td8Var.a, 0, hv7Var2.c, false);
            int i11 = hv7Var2.a & 1;
            byte b = hv7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (td8Var.c >= i12 + 4) {
                td8Var.N(i12);
                i6 = td8Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        og3 og3Var = (og3) mf4Var;
                        long j6 = og3Var.c;
                        long j7 = og3Var.d;
                        td8Var.O(6);
                        long j8 = j7 + hv7Var2.c;
                        long m2 = j8 + td8Var.m();
                        int m3 = td8Var.m();
                        if (m3 <= 0) {
                            v35Var2 = v35Var3;
                            hv7Var = hv7Var2;
                        } else {
                            v35 v35Var4 = v35Var3;
                            long e0 = ufe.e0(hv7Var2.d, (m3 * hv7Var2.g) - 1);
                            int H = td8Var.H();
                            int H2 = td8Var.H();
                            int H3 = td8Var.H();
                            td8Var.O(2);
                            hv7Var = hv7Var2;
                            long j9 = j7 + hv7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                v35Var2 = v35Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * e0) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = td8Var.A();
                                    } else if (H3 == 2) {
                                        A = td8Var.H();
                                    } else if (H3 == 3) {
                                        A = td8Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = td8Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    v35Var4 = v35Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = g09.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        flf.g("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = g09.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        flf.g("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    zx2Var = new tge(jArr4, jArr3, e0, j8, m2);
                                }
                            }
                            og3Var.j(hv7Var.c, false);
                            v35Var = v35Var2;
                            ys7Var2 = this.l;
                            og3 og3Var2 = (og3) mf4Var;
                            long j10 = og3Var2.d;
                            if (ys7Var2 != null) {
                            }
                            ggaVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = ggaVar2;
                            this.i.d(ggaVar2.h());
                            this.h.E0(this.s);
                            ys7Var3 = this.l;
                            if (ys7Var3 == null) {
                            }
                            ys7Var3 = this.m;
                            ax4 ax4Var = new ax4();
                            ax4Var.r = ht7.n("audio/mpeg");
                            ax4Var.s = ht7.n(hv7Var.b);
                            ax4Var.t = TLObject.FLAG_12;
                            ax4Var.M = hv7Var.e;
                            ax4Var.O = hv7Var.d;
                            ax4Var.Q = v35Var.a;
                            ax4Var.R = v35Var.b;
                            ax4Var.l = ys7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            uwb.t(ax4Var, this.j);
                            this.p = og3Var2.d;
                        }
                        zx2Var = null;
                        og3Var.j(hv7Var.c, false);
                        v35Var = v35Var2;
                        ys7Var2 = this.l;
                        og3 og3Var22 = (og3) mf4Var;
                        long j102 = og3Var22.d;
                        if (ys7Var2 != null) {
                        }
                        ggaVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = ggaVar2;
                        this.i.d(ggaVar2.h());
                        this.h.E0(this.s);
                        ys7Var3 = this.l;
                        if (ys7Var3 == null) {
                        }
                        ys7Var3 = this.m;
                        ax4 ax4Var2 = new ax4();
                        ax4Var2.r = ht7.n("audio/mpeg");
                        ax4Var2.s = ht7.n(hv7Var.b);
                        ax4Var2.t = TLObject.FLAG_12;
                        ax4Var2.M = hv7Var.e;
                        ax4Var2.O = hv7Var.d;
                        ax4Var2.Q = v35Var.a;
                        ax4Var2.R = v35Var.b;
                        ax4Var2.l = ys7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        uwb.t(ax4Var2, this.j);
                        this.p = og3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((og3) mf4Var).f = 0;
                        v35Var = v35Var3;
                        hv7Var = hv7Var2;
                        zx2Var = null;
                        ys7Var2 = this.l;
                        og3 og3Var222 = (og3) mf4Var;
                        long j1022 = og3Var222.d;
                        if (ys7Var2 != null) {
                            ws7[] ws7VarArr = ys7Var2.a;
                            int length = ws7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    ws7Var = null;
                                    break;
                                }
                                ws7 ws7Var3 = ws7VarArr[i15];
                                if (qt7.class.isAssignableFrom(ws7Var3.getClass())) {
                                    ws7Var = (ws7) qt7.class.cast(ws7Var3);
                                }
                                ws7Var = null;
                                if (ws7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            qt7 qt7Var = (qt7) ws7Var;
                            if (qt7Var != null) {
                                int[] iArr = qt7Var.e;
                                ws7[] ws7VarArr2 = ys7Var2.a;
                                int length2 = ws7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        ws7Var2 = null;
                                        break;
                                    }
                                    ws7 ws7Var4 = ws7VarArr2[i16];
                                    if (pnd.class.isAssignableFrom(ws7Var4.getClass())) {
                                        ws7Var2 = (ws7) pnd.class.cast(ws7Var4);
                                    }
                                    ws7Var2 = null;
                                    if (ws7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                pnd pndVar = (pnd) ws7Var2;
                                if (pndVar == null) {
                                    X = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    X = ufe.X(Long.parseLong((String) pndVar.c.get(0)));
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
                                    long j12 = j1022 + qt7Var.c + iArr[i19];
                                    j11 += qt7Var.d + qt7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                ggaVar = new rt7(X, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (ggaVar == null) {
                                        if (zx2Var == null) {
                                            zx2Var = g(og3Var222);
                                        }
                                        ggaVar = zx2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !ggaVar.c()) {
                                        zx2Var2 = new q16(ggaVar.h(), og3Var222.d, ggaVar.a());
                                    } else if ((ggaVar instanceof zx2) || ggaVar.c() || (i1422 & 1) == 0) {
                                        ggaVar2 = ggaVar;
                                    } else {
                                        long h = ggaVar.h();
                                        long a = ggaVar.a() != -1 ? ggaVar.a() : og3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            ggaVar2 = g(og3Var222);
                                        } else {
                                            long b2 = ggaVar.b() != -1 ? ggaVar.b() : 0L;
                                            int a2 = k0h.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                ggaVar2 = g(og3Var222);
                                            } else {
                                                zx2Var2 = new zx2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    ggaVar2 = zx2Var2;
                                } else {
                                    ggaVar2 = new fga(-9223372036854775807L);
                                }
                                this.s = ggaVar2;
                                this.i.d(ggaVar2.h());
                                this.h.E0(this.s);
                                ys7Var3 = this.l;
                                if (ys7Var3 == null && (i1422 & 8) == 0) {
                                    ys7 ys7Var4 = this.m;
                                    if (ys7Var4 != null) {
                                        ys7Var3 = ys7Var3.b(ys7Var4);
                                    }
                                } else {
                                    ys7Var3 = this.m;
                                }
                                ax4 ax4Var22 = new ax4();
                                ax4Var22.r = ht7.n("audio/mpeg");
                                ax4Var22.s = ht7.n(hv7Var.b);
                                ax4Var22.t = TLObject.FLAG_12;
                                ax4Var22.M = hv7Var.e;
                                ax4Var22.O = hv7Var.d;
                                ax4Var22.Q = v35Var.a;
                                ax4Var22.R = v35Var.b;
                                ax4Var22.l = ys7Var3;
                                if (this.s.g() != -2147483647) {
                                    ax4Var22.i = this.s.g();
                                }
                                uwb.t(ax4Var22, this.j);
                                this.p = og3Var222.d;
                            }
                        }
                        ggaVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = ggaVar2;
                        this.i.d(ggaVar2.h());
                        this.h.E0(this.s);
                        ys7Var3 = this.l;
                        if (ys7Var3 == null) {
                        }
                        ys7Var3 = this.m;
                        ax4 ax4Var222 = new ax4();
                        ax4Var222.r = ht7.n("audio/mpeg");
                        ax4Var222.s = ht7.n(hv7Var.b);
                        ax4Var222.t = TLObject.FLAG_12;
                        ax4Var222.M = hv7Var.e;
                        ax4Var222.O = hv7Var.d;
                        ax4Var222.Q = v35Var.a;
                        ax4Var222.R = v35Var.b;
                        ax4Var222.l = ys7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        uwb.t(ax4Var222, this.j);
                        this.p = og3Var222.d;
                    }
                }
                hv7Var = hv7Var2;
                m = td8Var.m();
                int E = (m & 1) != 0 ? td8Var.E() : -1;
                long C = (m & 2) != 0 ? td8Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = td8Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    td8Var.O(4);
                }
                if (td8Var.a() >= 24) {
                    String y = td8Var.y(9, StandardCharsets.UTF_8);
                    td8Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(td8Var.m());
                    int H4 = td8Var.H();
                    int H5 = td8Var.H();
                    su7 a3 = su7.a(H4);
                    su7 a4 = su7.a(H5);
                    tu7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new tu7(intBitsToFloat, a3, a4);
                    td8Var.O(2);
                    int D = td8Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    tu7Var = null;
                }
                long j13 = E;
                ty6 ty6Var = new ty6();
                hv7 hv7Var3 = new hv7();
                hv7Var3.a = hv7Var.a;
                hv7Var3.b = hv7Var.b;
                hv7Var3.c = hv7Var.c;
                hv7Var3.d = hv7Var.d;
                hv7Var3.e = hv7Var.e;
                hv7Var3.f = hv7Var.f;
                hv7Var3.g = hv7Var.g;
                ty6Var.d = hv7Var3;
                ty6Var.a = j13;
                ty6Var.b = i8;
                ty6Var.c = i7;
                hv7 hv7Var4 = (hv7) ty6Var.d;
                v35Var = v35Var3;
                if ((v35Var.a != -1 || v35Var.b == -1) && i8 != -1 && i7 != -1) {
                    v35Var.a = i8;
                    v35Var.b = i7;
                }
                if (tu7Var != null) {
                    z2 = false;
                    ys7Var = new ys7(tu7Var);
                } else {
                    z2 = false;
                    ys7Var = null;
                }
                this.m = ys7Var;
                og3 og3Var3 = (og3) mf4Var;
                long j14 = og3Var3.d;
                og3Var3.j(hv7Var.c, z2);
                long j15 = og3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = ty6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = g09.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            flf.f("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        zx2Var = new h9f(j14, hv7Var4.c, a5, C, jArr);
                        ys7Var2 = this.l;
                        og3 og3Var2222 = (og3) mf4Var;
                        long j10222 = og3Var2222.d;
                        if (ys7Var2 != null) {
                        }
                        ggaVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = ggaVar2;
                        this.i.d(ggaVar2.h());
                        this.h.E0(this.s);
                        ys7Var3 = this.l;
                        if (ys7Var3 == null) {
                        }
                        ys7Var3 = this.m;
                        ax4 ax4Var2222 = new ax4();
                        ax4Var2222.r = ht7.n("audio/mpeg");
                        ax4Var2222.s = ht7.n(hv7Var.b);
                        ax4Var2222.t = TLObject.FLAG_12;
                        ax4Var2222.M = hv7Var.e;
                        ax4Var2222.O = hv7Var.d;
                        ax4Var2222.Q = v35Var.a;
                        ax4Var2222.R = v35Var.b;
                        ax4Var2222.l = ys7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        uwb.t(ax4Var2222, this.j);
                        this.p = og3Var2222.d;
                    }
                    zx2Var = null;
                    ys7Var2 = this.l;
                    og3 og3Var22222 = (og3) mf4Var;
                    long j102222 = og3Var22222.d;
                    if (ys7Var2 != null) {
                    }
                    ggaVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = ggaVar2;
                    this.i.d(ggaVar2.h());
                    this.h.E0(this.s);
                    ys7Var3 = this.l;
                    if (ys7Var3 == null) {
                    }
                    ys7Var3 = this.m;
                    ax4 ax4Var22222 = new ax4();
                    ax4Var22222.r = ht7.n("audio/mpeg");
                    ax4Var22222.s = ht7.n(hv7Var.b);
                    ax4Var22222.t = TLObject.FLAG_12;
                    ax4Var22222.M = hv7Var.e;
                    ax4Var22222.O = hv7Var.d;
                    ax4Var22222.Q = v35Var.a;
                    ax4Var22222.R = v35Var.b;
                    ax4Var22222.l = ys7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    uwb.t(ax4Var22222, this.j);
                    this.p = og3Var22222.d;
                } else {
                    long a6 = ty6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = hv7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = hv7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = k0h.a(j17, a6);
                        if (a7 != -2147483647) {
                            zx2Var = new zx2(j18, j14 + hv7Var4.c, a7, lwg.b(bzg.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            ys7Var2 = this.l;
                            og3 og3Var222222 = (og3) mf4Var;
                            long j1022222 = og3Var222222.d;
                            if (ys7Var2 != null) {
                            }
                            ggaVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = ggaVar2;
                            this.i.d(ggaVar2.h());
                            this.h.E0(this.s);
                            ys7Var3 = this.l;
                            if (ys7Var3 == null) {
                            }
                            ys7Var3 = this.m;
                            ax4 ax4Var222222 = new ax4();
                            ax4Var222222.r = ht7.n("audio/mpeg");
                            ax4Var222222.s = ht7.n(hv7Var.b);
                            ax4Var222222.t = TLObject.FLAG_12;
                            ax4Var222222.M = hv7Var.e;
                            ax4Var222222.O = hv7Var.d;
                            ax4Var222222.Q = v35Var.a;
                            ax4Var222222.R = v35Var.b;
                            ax4Var222222.l = ys7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            uwb.t(ax4Var222222, this.j);
                            this.p = og3Var222222.d;
                        }
                    }
                    zx2Var = null;
                    ys7Var2 = this.l;
                    og3 og3Var2222222 = (og3) mf4Var;
                    long j10222222 = og3Var2222222.d;
                    if (ys7Var2 != null) {
                    }
                    ggaVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = ggaVar2;
                    this.i.d(ggaVar2.h());
                    this.h.E0(this.s);
                    ys7Var3 = this.l;
                    if (ys7Var3 == null) {
                    }
                    ys7Var3 = this.m;
                    ax4 ax4Var2222222 = new ax4();
                    ax4Var2222222.r = ht7.n("audio/mpeg");
                    ax4Var2222222.s = ht7.n(hv7Var.b);
                    ax4Var2222222.t = TLObject.FLAG_12;
                    ax4Var2222222.M = hv7Var.e;
                    ax4Var2222222.O = hv7Var.d;
                    ax4Var2222222.Q = v35Var.a;
                    ax4Var2222222.R = v35Var.b;
                    ax4Var2222222.l = ys7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    uwb.t(ax4Var2222222, this.j);
                    this.p = og3Var2222222.d;
                }
            }
            if (td8Var.c >= 40) {
                td8Var.N(36);
                if (td8Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    hv7Var = hv7Var2;
                    m = td8Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (td8Var.a() >= 24) {
                    }
                    long j132 = E;
                    ty6 ty6Var2 = new ty6();
                    hv7 hv7Var32 = new hv7();
                    hv7Var32.a = hv7Var.a;
                    hv7Var32.b = hv7Var.b;
                    hv7Var32.c = hv7Var.c;
                    hv7Var32.d = hv7Var.d;
                    hv7Var32.e = hv7Var.e;
                    hv7Var32.f = hv7Var.f;
                    hv7Var32.g = hv7Var.g;
                    ty6Var2.d = hv7Var32;
                    ty6Var2.a = j132;
                    ty6Var2.b = i8;
                    ty6Var2.c = i7;
                    hv7 hv7Var42 = (hv7) ty6Var2.d;
                    v35Var = v35Var3;
                    if (v35Var.a != -1) {
                    }
                    v35Var.a = i8;
                    v35Var.b = i7;
                    if (tu7Var != null) {
                    }
                    this.m = ys7Var;
                    og3 og3Var32 = (og3) mf4Var;
                    long j142 = og3Var32.d;
                    og3Var32.j(hv7Var.c, z2);
                    long j152 = og3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            hv7Var = hv7Var2;
            m = td8Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (td8Var.a() >= 24) {
            }
            long j1322 = E;
            ty6 ty6Var22 = new ty6();
            hv7 hv7Var322 = new hv7();
            hv7Var322.a = hv7Var.a;
            hv7Var322.b = hv7Var.b;
            hv7Var322.c = hv7Var.c;
            hv7Var322.d = hv7Var.d;
            hv7Var322.e = hv7Var.e;
            hv7Var322.f = hv7Var.f;
            hv7Var322.g = hv7Var.g;
            ty6Var22.d = hv7Var322;
            ty6Var22.a = j1322;
            ty6Var22.b = i8;
            ty6Var22.c = i7;
            hv7 hv7Var422 = (hv7) ty6Var22.d;
            v35Var = v35Var3;
            if (v35Var.a != -1) {
            }
            v35Var.a = i8;
            v35Var.b = i7;
            if (tu7Var != null) {
            }
            this.m = ys7Var;
            og3 og3Var322 = (og3) mf4Var;
            long j1422 = og3Var322.d;
            og3Var322.j(hv7Var.c, z2);
            long j1522 = og3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            v35Var = v35Var3;
            hv7Var = hv7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((og3) mf4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((og3) mf4Var).j(i21, false);
                    if (this.r != 0) {
                        ((og3) mf4Var).f = i4;
                        og3 og3Var4 = (og3) mf4Var;
                        if (i(og3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                gga ggaVar3 = this.s;
                                if (ggaVar3 instanceof q16) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = v35Var.a;
                                        if (i22 != i && (i3 = v35Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / hv7Var.d) + this.n;
                                            if (ggaVar3.h() != j4) {
                                                gga ggaVar4 = this.s;
                                                ((q16) ggaVar4).d.c = j4;
                                                this.h.E0(ggaVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (ggaVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        td8 td8Var2 = this.c;
                        td8Var2.N(i4);
                        int m4 = td8Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (nlf.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            hv7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.f(og3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.f(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = hv7Var.c;
                            this.r = i23;
                            long j24 = og3Var4.d + i23;
                            this.q = j24;
                            gga ggaVar5 = this.s;
                            if (ggaVar5 instanceof q16) {
                                p16 p16Var = ((q16) ggaVar5).d;
                                long j25 = (((this.o + hv7Var.g) * j) / hv7Var.d) + j22;
                                re reVar = p16Var.b;
                                int i24 = reVar.b;
                                if (i24 == 0 || j25 - reVar.n0(i24 - 1) >= 100000) {
                                    p16Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    re reVar2 = p16Var.b;
                                    int i25 = reVar2.b;
                                    if (i25 != 0 && j26 - reVar2.n0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        og3Var4.j(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(mf4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / hv7Var.d), 1, hv7Var.c, 0, null);
                            this.o += hv7Var.g;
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
        f = this.j.f(mf4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        return j((og3) mf4Var, true);
    }

    @Override // lf4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        gga ggaVar = this.s;
        if (ggaVar instanceof q16) {
            re reVar = ((q16) ggaVar).d.b;
            int i = reVar.b;
            if (i == 0 || j2 - reVar.n0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.h = nf4Var;
        m4e D0 = nf4Var.D0(0, 1);
        this.i = D0;
        this.j = D0;
        this.h.S();
    }

    public final zx2 g(og3 og3Var) {
        td8 td8Var = this.c;
        og3Var.e(td8Var.a, 0, 4, false);
        td8Var.N(0);
        int m = td8Var.m();
        hv7 hv7Var = this.d;
        hv7Var.a(m);
        return new zx2(og3Var.c, og3Var.d, hv7Var.f, hv7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof zx2) && ((yx2) obj).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            zx2 zx2Var = (zx2) this.s;
            this.s = new zx2(this.q, zx2Var.b, zx2Var.e, zx2Var.c, zx2Var.g, false, zx2Var.i);
            nf4 nf4Var = this.h;
            nf4Var.getClass();
            nf4Var.E0(this.s);
            m4e m4eVar = this.i;
            m4eVar.getClass();
            m4eVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.h() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(og3 og3Var) {
        gga ggaVar = this.s;
        if (ggaVar != null) {
            long a = ggaVar.a();
            if (a != -1) {
            }
        }
        try {
            return !og3Var.e(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(og3 og3Var, boolean z) {
        int i;
        int i2;
        int a;
        og3Var.f = 0;
        if (og3Var.d == 0) {
            int i3 = this.a;
            ys7 T = this.f.T(og3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? wx5.c : null, 131072);
            this.l = T;
            if (T != null) {
                this.e.b(T);
            }
            i = (int) og3Var.h();
            if (!z) {
                og3Var.j(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(og3Var)) {
                td8 td8Var = this.c;
                td8Var.N(0);
                int m = td8Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = nlf.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    og3Var.a(a - 4, false);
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
                        og3Var.f = 0;
                        og3Var.a(i + i6, false);
                    } else {
                        og3Var.j(1, false);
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
            og3Var.j(i + i5, false);
        } else {
            og3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }

    public ru7(int i) {
        this(i, -9223372036854775807L);
    }
}
