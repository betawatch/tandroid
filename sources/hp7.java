// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hp7 implements xb4 {
    public static final dn7 w = new dn7((byte) 1);
    public final int a;
    public final long b;
    public final r88 c;
    public final wp7 d;
    public final wz4 e;
    public final cf3 f;
    public final fs3 g;
    public zb4 h;
    public e0f i;
    public e0f j;
    public int k;
    public on7 l;
    public on7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public g9a s;
    public boolean t;
    public boolean u;
    public long v;

    public hp7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new r88(10);
        this.d = new wp7();
        this.e = new wz4();
        this.n = -9223372036854775807L;
        this.f = new cf3((byte) 13);
        fs3 fs3Var = new fs3();
        this.g = fs3Var;
        this.j = fs3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (au8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((gje) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
        wz4 wz4Var;
        wp7 wp7Var;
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
        jp7 jp7Var;
        boolean z2;
        on7 on7Var;
        int i9;
        g9a jv2Var;
        on7 on7Var2;
        g9a g9aVar;
        boolean z3;
        g9a g9aVar2;
        g9a jv2Var2;
        on7 on7Var3;
        mn7 mn7Var;
        mn7 mn7Var2;
        char c;
        long X;
        wz4 wz4Var2;
        int A;
        this.i.getClass();
        String str = lbf.a;
        int i10 = this.k;
        wz4 wz4Var3 = this.e;
        wp7 wp7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((td3) yb4Var, false);
            } catch (EOFException unused) {
                wz4Var = wz4Var3;
                wp7Var = wp7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            r88 r88Var = new r88(wp7Var2.c);
            j2 = 1;
            ((td3) yb4Var).i(r88Var.a, 0, wp7Var2.c, false);
            int i11 = wp7Var2.a & 1;
            byte b = wp7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (r88Var.c >= i12 + 4) {
                r88Var.N(i12);
                i6 = r88Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        td3 td3Var = (td3) yb4Var;
                        long j6 = td3Var.c;
                        long j7 = td3Var.d;
                        r88Var.O(6);
                        long j8 = j7 + wp7Var2.c;
                        long m2 = j8 + r88Var.m();
                        int m3 = r88Var.m();
                        if (m3 <= 0) {
                            wz4Var2 = wz4Var3;
                            wp7Var = wp7Var2;
                        } else {
                            wz4 wz4Var4 = wz4Var3;
                            long e0 = lbf.e0(wp7Var2.d, (m3 * wp7Var2.g) - 1);
                            int H = r88Var.H();
                            int H2 = r88Var.H();
                            int H3 = r88Var.H();
                            r88Var.O(2);
                            wp7Var = wp7Var2;
                            long j9 = j7 + wp7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                wz4Var2 = wz4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * e0) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = r88Var.A();
                                    } else if (H3 == 2) {
                                        A = r88Var.H();
                                    } else if (H3 == 3) {
                                        A = r88Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = r88Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    wz4Var4 = wz4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = nu8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        tgg.g("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = nu8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        tgg.g("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    jv2Var = new jcf(jArr4, jArr3, e0, j8, m2);
                                }
                            }
                            td3Var.h(wp7Var.c, false);
                            wz4Var = wz4Var2;
                            on7Var2 = this.l;
                            td3 td3Var2 = (td3) yb4Var;
                            long j10 = td3Var2.d;
                            if (on7Var2 != null) {
                            }
                            g9aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = g9aVar2;
                            this.i.d(g9aVar2.h());
                            this.h.h1(this.s);
                            on7Var3 = this.l;
                            if (on7Var3 == null) {
                            }
                            on7Var3 = this.m;
                            dt4 dt4Var = new dt4();
                            dt4Var.r = xn7.n("audio/mpeg");
                            dt4Var.s = xn7.n(wp7Var.b);
                            dt4Var.t = TLObject.FLAG_12;
                            dt4Var.M = wp7Var.e;
                            dt4Var.O = wp7Var.d;
                            dt4Var.Q = wz4Var.a;
                            dt4Var.R = wz4Var.b;
                            dt4Var.l = on7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            mob.u(dt4Var, this.j);
                            this.p = td3Var2.d;
                        }
                        jv2Var = null;
                        td3Var.h(wp7Var.c, false);
                        wz4Var = wz4Var2;
                        on7Var2 = this.l;
                        td3 td3Var22 = (td3) yb4Var;
                        long j102 = td3Var22.d;
                        if (on7Var2 != null) {
                        }
                        g9aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = g9aVar2;
                        this.i.d(g9aVar2.h());
                        this.h.h1(this.s);
                        on7Var3 = this.l;
                        if (on7Var3 == null) {
                        }
                        on7Var3 = this.m;
                        dt4 dt4Var2 = new dt4();
                        dt4Var2.r = xn7.n("audio/mpeg");
                        dt4Var2.s = xn7.n(wp7Var.b);
                        dt4Var2.t = TLObject.FLAG_12;
                        dt4Var2.M = wp7Var.e;
                        dt4Var2.O = wp7Var.d;
                        dt4Var2.Q = wz4Var.a;
                        dt4Var2.R = wz4Var.b;
                        dt4Var2.l = on7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        mob.u(dt4Var2, this.j);
                        this.p = td3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((td3) yb4Var).f = 0;
                        wz4Var = wz4Var3;
                        wp7Var = wp7Var2;
                        jv2Var = null;
                        on7Var2 = this.l;
                        td3 td3Var222 = (td3) yb4Var;
                        long j1022 = td3Var222.d;
                        if (on7Var2 != null) {
                            mn7[] mn7VarArr = on7Var2.a;
                            int length = mn7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    mn7Var = null;
                                    break;
                                }
                                mn7 mn7Var3 = mn7VarArr[i15];
                                if (go7.class.isAssignableFrom(mn7Var3.getClass())) {
                                    mn7Var = (mn7) go7.class.cast(mn7Var3);
                                }
                                mn7Var = null;
                                if (mn7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            go7 go7Var = (go7) mn7Var;
                            if (go7Var != null) {
                                int[] iArr = go7Var.e;
                                mn7[] mn7VarArr2 = on7Var2.a;
                                int length2 = mn7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        mn7Var2 = null;
                                        break;
                                    }
                                    mn7 mn7Var4 = mn7VarArr2[i16];
                                    if (gje.class.isAssignableFrom(mn7Var4.getClass())) {
                                        mn7Var2 = (mn7) gje.class.cast(mn7Var4);
                                    }
                                    mn7Var2 = null;
                                    if (mn7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                gje gjeVar = (gje) mn7Var2;
                                if (gjeVar == null) {
                                    X = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    X = lbf.X(Long.parseLong((String) gjeVar.c.get(0)));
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
                                    long j12 = j1022 + go7Var.c + iArr[i19];
                                    j11 += go7Var.d + go7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                g9aVar = new ho7(X, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (g9aVar == null) {
                                        if (jv2Var == null) {
                                            jv2Var = g(td3Var222);
                                        }
                                        g9aVar = jv2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !g9aVar.d()) {
                                        jv2Var2 = new ew5(g9aVar.h(), td3Var222.d, g9aVar.a());
                                    } else if ((g9aVar instanceof jv2) || g9aVar.d() || (i1422 & 1) == 0) {
                                        g9aVar2 = g9aVar;
                                    } else {
                                        long h = g9aVar.h();
                                        long a = g9aVar.a() != -1 ? g9aVar.a() : td3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            g9aVar2 = g(td3Var222);
                                        } else {
                                            long c2 = g9aVar.c() != -1 ? g9aVar.c() : 0L;
                                            int a2 = hwh.a(a - c2, h);
                                            if (a2 == -2147483647) {
                                                g9aVar2 = g(td3Var222);
                                            } else {
                                                jv2Var2 = new jv2(a, c2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    g9aVar2 = jv2Var2;
                                } else {
                                    g9aVar2 = new f9a(-9223372036854775807L);
                                }
                                this.s = g9aVar2;
                                this.i.d(g9aVar2.h());
                                this.h.h1(this.s);
                                on7Var3 = this.l;
                                if (on7Var3 == null && (i1422 & 8) == 0) {
                                    on7 on7Var4 = this.m;
                                    if (on7Var4 != null) {
                                        on7Var3 = on7Var3.b(on7Var4);
                                    }
                                } else {
                                    on7Var3 = this.m;
                                }
                                dt4 dt4Var22 = new dt4();
                                dt4Var22.r = xn7.n("audio/mpeg");
                                dt4Var22.s = xn7.n(wp7Var.b);
                                dt4Var22.t = TLObject.FLAG_12;
                                dt4Var22.M = wp7Var.e;
                                dt4Var22.O = wp7Var.d;
                                dt4Var22.Q = wz4Var.a;
                                dt4Var22.R = wz4Var.b;
                                dt4Var22.l = on7Var3;
                                if (this.s.g() != -2147483647) {
                                    dt4Var22.i = this.s.g();
                                }
                                mob.u(dt4Var22, this.j);
                                this.p = td3Var222.d;
                            }
                        }
                        g9aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = g9aVar2;
                        this.i.d(g9aVar2.h());
                        this.h.h1(this.s);
                        on7Var3 = this.l;
                        if (on7Var3 == null) {
                        }
                        on7Var3 = this.m;
                        dt4 dt4Var222 = new dt4();
                        dt4Var222.r = xn7.n("audio/mpeg");
                        dt4Var222.s = xn7.n(wp7Var.b);
                        dt4Var222.t = TLObject.FLAG_12;
                        dt4Var222.M = wp7Var.e;
                        dt4Var222.O = wp7Var.d;
                        dt4Var222.Q = wz4Var.a;
                        dt4Var222.R = wz4Var.b;
                        dt4Var222.l = on7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        mob.u(dt4Var222, this.j);
                        this.p = td3Var222.d;
                    }
                }
                wp7Var = wp7Var2;
                m = r88Var.m();
                int E = (m & 1) != 0 ? r88Var.E() : -1;
                long C = (m & 2) != 0 ? r88Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = r88Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    r88Var.O(4);
                }
                if (r88Var.a() >= 24) {
                    String y = r88Var.y(9, StandardCharsets.UTF_8);
                    r88Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(r88Var.m());
                    int H4 = r88Var.H();
                    int H5 = r88Var.H();
                    ip7 a3 = ip7.a(H4);
                    ip7 a4 = ip7.a(H5);
                    jp7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new jp7(intBitsToFloat, a3, a4);
                    r88Var.O(2);
                    int D = r88Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    jp7Var = null;
                }
                long j13 = E;
                qt6 qt6Var = new qt6();
                wp7 wp7Var3 = new wp7();
                wp7Var3.a = wp7Var.a;
                wp7Var3.b = wp7Var.b;
                wp7Var3.c = wp7Var.c;
                wp7Var3.d = wp7Var.d;
                wp7Var3.e = wp7Var.e;
                wp7Var3.f = wp7Var.f;
                wp7Var3.g = wp7Var.g;
                qt6Var.d = wp7Var3;
                qt6Var.a = j13;
                qt6Var.b = i8;
                qt6Var.c = i7;
                wp7 wp7Var4 = (wp7) qt6Var.d;
                wz4Var = wz4Var3;
                if ((wz4Var.a != -1 || wz4Var.b == -1) && i8 != -1 && i7 != -1) {
                    wz4Var.a = i8;
                    wz4Var.b = i7;
                }
                if (jp7Var != null) {
                    z2 = false;
                    on7Var = new on7(jp7Var);
                } else {
                    z2 = false;
                    on7Var = null;
                }
                this.m = on7Var;
                td3 td3Var3 = (td3) yb4Var;
                long j14 = td3Var3.d;
                td3Var3.h(wp7Var.c, z2);
                long j15 = td3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = qt6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = nu8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            tgg.f("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        jv2Var = new b5g(j14, wp7Var4.c, a5, C, jArr);
                        on7Var2 = this.l;
                        td3 td3Var2222 = (td3) yb4Var;
                        long j10222 = td3Var2222.d;
                        if (on7Var2 != null) {
                        }
                        g9aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = g9aVar2;
                        this.i.d(g9aVar2.h());
                        this.h.h1(this.s);
                        on7Var3 = this.l;
                        if (on7Var3 == null) {
                        }
                        on7Var3 = this.m;
                        dt4 dt4Var2222 = new dt4();
                        dt4Var2222.r = xn7.n("audio/mpeg");
                        dt4Var2222.s = xn7.n(wp7Var.b);
                        dt4Var2222.t = TLObject.FLAG_12;
                        dt4Var2222.M = wp7Var.e;
                        dt4Var2222.O = wp7Var.d;
                        dt4Var2222.Q = wz4Var.a;
                        dt4Var2222.R = wz4Var.b;
                        dt4Var2222.l = on7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        mob.u(dt4Var2222, this.j);
                        this.p = td3Var2222.d;
                    }
                    jv2Var = null;
                    on7Var2 = this.l;
                    td3 td3Var22222 = (td3) yb4Var;
                    long j102222 = td3Var22222.d;
                    if (on7Var2 != null) {
                    }
                    g9aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = g9aVar2;
                    this.i.d(g9aVar2.h());
                    this.h.h1(this.s);
                    on7Var3 = this.l;
                    if (on7Var3 == null) {
                    }
                    on7Var3 = this.m;
                    dt4 dt4Var22222 = new dt4();
                    dt4Var22222.r = xn7.n("audio/mpeg");
                    dt4Var22222.s = xn7.n(wp7Var.b);
                    dt4Var22222.t = TLObject.FLAG_12;
                    dt4Var22222.M = wp7Var.e;
                    dt4Var22222.O = wp7Var.d;
                    dt4Var22222.Q = wz4Var.a;
                    dt4Var22222.R = wz4Var.b;
                    dt4Var22222.l = on7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    mob.u(dt4Var22222, this.j);
                    this.p = td3Var22222.d;
                } else {
                    long a6 = qt6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = wp7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = wp7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = hwh.a(j17, a6);
                        if (a7 != -2147483647) {
                            jv2Var = new jv2(j18, j14 + wp7Var4.c, a7, xsh.b(xuh.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            on7Var2 = this.l;
                            td3 td3Var222222 = (td3) yb4Var;
                            long j1022222 = td3Var222222.d;
                            if (on7Var2 != null) {
                            }
                            g9aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = g9aVar2;
                            this.i.d(g9aVar2.h());
                            this.h.h1(this.s);
                            on7Var3 = this.l;
                            if (on7Var3 == null) {
                            }
                            on7Var3 = this.m;
                            dt4 dt4Var222222 = new dt4();
                            dt4Var222222.r = xn7.n("audio/mpeg");
                            dt4Var222222.s = xn7.n(wp7Var.b);
                            dt4Var222222.t = TLObject.FLAG_12;
                            dt4Var222222.M = wp7Var.e;
                            dt4Var222222.O = wp7Var.d;
                            dt4Var222222.Q = wz4Var.a;
                            dt4Var222222.R = wz4Var.b;
                            dt4Var222222.l = on7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            mob.u(dt4Var222222, this.j);
                            this.p = td3Var222222.d;
                        }
                    }
                    jv2Var = null;
                    on7Var2 = this.l;
                    td3 td3Var2222222 = (td3) yb4Var;
                    long j10222222 = td3Var2222222.d;
                    if (on7Var2 != null) {
                    }
                    g9aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = g9aVar2;
                    this.i.d(g9aVar2.h());
                    this.h.h1(this.s);
                    on7Var3 = this.l;
                    if (on7Var3 == null) {
                    }
                    on7Var3 = this.m;
                    dt4 dt4Var2222222 = new dt4();
                    dt4Var2222222.r = xn7.n("audio/mpeg");
                    dt4Var2222222.s = xn7.n(wp7Var.b);
                    dt4Var2222222.t = TLObject.FLAG_12;
                    dt4Var2222222.M = wp7Var.e;
                    dt4Var2222222.O = wp7Var.d;
                    dt4Var2222222.Q = wz4Var.a;
                    dt4Var2222222.R = wz4Var.b;
                    dt4Var2222222.l = on7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    mob.u(dt4Var2222222, this.j);
                    this.p = td3Var2222222.d;
                }
            }
            if (r88Var.c >= 40) {
                r88Var.N(36);
                if (r88Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    wp7Var = wp7Var2;
                    m = r88Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (r88Var.a() >= 24) {
                    }
                    long j132 = E;
                    qt6 qt6Var2 = new qt6();
                    wp7 wp7Var32 = new wp7();
                    wp7Var32.a = wp7Var.a;
                    wp7Var32.b = wp7Var.b;
                    wp7Var32.c = wp7Var.c;
                    wp7Var32.d = wp7Var.d;
                    wp7Var32.e = wp7Var.e;
                    wp7Var32.f = wp7Var.f;
                    wp7Var32.g = wp7Var.g;
                    qt6Var2.d = wp7Var32;
                    qt6Var2.a = j132;
                    qt6Var2.b = i8;
                    qt6Var2.c = i7;
                    wp7 wp7Var42 = (wp7) qt6Var2.d;
                    wz4Var = wz4Var3;
                    if (wz4Var.a != -1) {
                    }
                    wz4Var.a = i8;
                    wz4Var.b = i7;
                    if (jp7Var != null) {
                    }
                    this.m = on7Var;
                    td3 td3Var32 = (td3) yb4Var;
                    long j142 = td3Var32.d;
                    td3Var32.h(wp7Var.c, z2);
                    long j152 = td3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            wp7Var = wp7Var2;
            m = r88Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (r88Var.a() >= 24) {
            }
            long j1322 = E;
            qt6 qt6Var22 = new qt6();
            wp7 wp7Var322 = new wp7();
            wp7Var322.a = wp7Var.a;
            wp7Var322.b = wp7Var.b;
            wp7Var322.c = wp7Var.c;
            wp7Var322.d = wp7Var.d;
            wp7Var322.e = wp7Var.e;
            wp7Var322.f = wp7Var.f;
            wp7Var322.g = wp7Var.g;
            qt6Var22.d = wp7Var322;
            qt6Var22.a = j1322;
            qt6Var22.b = i8;
            qt6Var22.c = i7;
            wp7 wp7Var422 = (wp7) qt6Var22.d;
            wz4Var = wz4Var3;
            if (wz4Var.a != -1) {
            }
            wz4Var.a = i8;
            wz4Var.b = i7;
            if (jp7Var != null) {
            }
            this.m = on7Var;
            td3 td3Var322 = (td3) yb4Var;
            long j1422 = td3Var322.d;
            td3Var322.h(wp7Var.c, z2);
            long j1522 = td3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            wz4Var = wz4Var3;
            wp7Var = wp7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((td3) yb4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((td3) yb4Var).h(i21, false);
                    if (this.r != 0) {
                        ((td3) yb4Var).f = i4;
                        td3 td3Var4 = (td3) yb4Var;
                        if (i(td3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                g9a g9aVar3 = this.s;
                                if (g9aVar3 instanceof ew5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = wz4Var.a;
                                        if (i22 != i && (i3 = wz4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / wp7Var.d) + this.n;
                                            if (g9aVar3.h() != j4) {
                                                g9a g9aVar4 = this.s;
                                                ((ew5) g9aVar4).d.c = j4;
                                                this.h.h1(g9aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (g9aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        r88 r88Var2 = this.c;
                        r88Var2.N(i4);
                        int m4 = r88Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (chg.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            wp7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.b(td3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.b(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = wp7Var.c;
                            this.r = i23;
                            long j24 = td3Var4.d + i23;
                            this.q = j24;
                            g9a g9aVar5 = this.s;
                            if (g9aVar5 instanceof ew5) {
                                dw5 dw5Var = ((ew5) g9aVar5).d;
                                long j25 = (((this.o + wp7Var.g) * j) / wp7Var.d) + j22;
                                ne neVar = dw5Var.b;
                                int i24 = neVar.b;
                                if (i24 == 0 || j25 - neVar.H(i24 - 1) >= 100000) {
                                    dw5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    ne neVar2 = dw5Var.b;
                                    int i25 = neVar2.b;
                                    if (i25 != 0 && j26 - neVar2.H(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        td3Var4.h(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(yb4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / wp7Var.d), 1, wp7Var.c, 0, null);
                            this.o += wp7Var.g;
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
        f = this.j.f(yb4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        return j((td3) yb4Var, true);
    }

    @Override // xb4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        g9a g9aVar = this.s;
        if (g9aVar instanceof ew5) {
            ne neVar = ((ew5) g9aVar).d.b;
            int i = neVar.b;
            if (i == 0 || j2 - neVar.H(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.h = zb4Var;
        e0f Z0 = zb4Var.Z0(0, 1);
        this.i = Z0;
        this.j = Z0;
        this.h.z0();
    }

    public final jv2 g(td3 td3Var) {
        r88 r88Var = this.c;
        td3Var.i(r88Var.a, 0, 4, false);
        r88Var.N(0);
        int m = r88Var.m();
        wp7 wp7Var = this.d;
        wp7Var.a(m);
        return new jv2(td3Var.c, td3Var.d, wp7Var.f, wp7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof jv2) && ((iv2) obj).d()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            jv2 jv2Var = (jv2) this.s;
            this.s = new jv2(this.q, jv2Var.b, jv2Var.e, jv2Var.c, jv2Var.g, false, jv2Var.i);
            zb4 zb4Var = this.h;
            zb4Var.getClass();
            zb4Var.h1(this.s);
            e0f e0fVar = this.i;
            e0fVar.getClass();
            e0fVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.l() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(td3 td3Var) {
        g9a g9aVar = this.s;
        if (g9aVar != null) {
            long a = g9aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !td3Var.i(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(td3 td3Var, boolean z) {
        int i;
        int i2;
        int a;
        td3Var.f = 0;
        if (td3Var.d == 0) {
            int i3 = this.a;
            on7 u = this.f.u(td3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? ls5.c : null, 131072);
            this.l = u;
            if (u != null) {
                this.e.b(u);
            }
            i = (int) td3Var.l();
            if (!z) {
                td3Var.h(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(td3Var)) {
                r88 r88Var = this.c;
                r88Var.N(0);
                int m = r88Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = chg.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    td3Var.a(a - 4, false);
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
                        td3Var.f = 0;
                        td3Var.a(i + i6, false);
                    } else {
                        td3Var.h(1, false);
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
            td3Var.h(i + i5, false);
        } else {
            td3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }

    public hp7(int i) {
        this(i, -9223372036854775807L);
    }
}
