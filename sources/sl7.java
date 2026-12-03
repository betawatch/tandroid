// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sl7 implements ea4 {
    public static final a37 w = new a37((byte) 26);
    public final int a;
    public final long b;
    public final c38 c;
    public final em7 d;
    public final lx4 e;
    public final zo3 f;
    public final qq3 g;
    public ga4 h;
    public u7c i;
    public u7c j;
    public int k;
    public zj7 l;
    public zj7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public o4a s;
    public boolean t;
    public boolean u;
    public long v;

    public sl7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new c38(10);
        this.d = new em7();
        this.e = new lx4();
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
    
        if (ap8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((grb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, t21 t21Var) {
        lx4 lx4Var;
        em7 em7Var;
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
        ul7 ul7Var;
        boolean z2;
        zj7 zj7Var;
        int i9;
        o4a gv2Var;
        zj7 zj7Var2;
        o4a o4aVar;
        boolean z3;
        o4a o4aVar2;
        o4a gv2Var2;
        zj7 zj7Var3;
        xj7 xj7Var;
        xj7 xj7Var2;
        char c;
        long T;
        lx4 lx4Var2;
        int A;
        this.i.getClass();
        String str = gic.a;
        int i10 = this.k;
        lx4 lx4Var3 = this.e;
        em7 em7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((bd3) fa4Var, false);
            } catch (EOFException unused) {
                lx4Var = lx4Var3;
                em7Var = em7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            c38 c38Var = new c38(em7Var2.c);
            j2 = 1;
            ((bd3) fa4Var).d(c38Var.a, 0, em7Var2.c, false);
            int i11 = em7Var2.a & 1;
            byte b = em7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (c38Var.c >= i12 + 4) {
                c38Var.N(i12);
                i6 = c38Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        bd3 bd3Var = (bd3) fa4Var;
                        long j6 = bd3Var.c;
                        long j7 = bd3Var.d;
                        c38Var.O(6);
                        long j8 = j7 + em7Var2.c;
                        long m2 = j8 + c38Var.m();
                        int m3 = c38Var.m();
                        if (m3 <= 0) {
                            lx4Var2 = lx4Var3;
                            em7Var = em7Var2;
                        } else {
                            lx4 lx4Var4 = lx4Var3;
                            long Z = gic.Z(em7Var2.d, (m3 * em7Var2.g) - 1);
                            int H = c38Var.H();
                            int H2 = c38Var.H();
                            int H3 = c38Var.H();
                            c38Var.O(2);
                            em7Var = em7Var2;
                            long j9 = j7 + em7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                lx4Var2 = lx4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = c38Var.A();
                                    } else if (H3 == 2) {
                                        A = c38Var.H();
                                    } else if (H3 == 3) {
                                        A = c38Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = c38Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    lx4Var4 = lx4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = np8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        amd.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = np8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        amd.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    gv2Var = new ejc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            bd3Var.l(em7Var.c, false);
                            lx4Var = lx4Var2;
                            zj7Var2 = this.l;
                            bd3 bd3Var2 = (bd3) fa4Var;
                            long j10 = bd3Var2.d;
                            if (zj7Var2 != null) {
                            }
                            o4aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = o4aVar2;
                            this.i.d(o4aVar2.h());
                            this.h.m0(this.s);
                            zj7Var3 = this.l;
                            if (zj7Var3 == null) {
                            }
                            zj7Var3 = this.m;
                            br4 br4Var = new br4();
                            br4Var.r = ik7.n("audio/mpeg");
                            br4Var.s = ik7.n(em7Var.b);
                            br4Var.t = TLObject.FLAG_12;
                            br4Var.M = em7Var.e;
                            br4Var.O = em7Var.d;
                            br4Var.Q = lx4Var.a;
                            br4Var.R = lx4Var.b;
                            br4Var.l = zj7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            ttb.v(br4Var, this.j);
                            this.p = bd3Var2.d;
                        }
                        gv2Var = null;
                        bd3Var.l(em7Var.c, false);
                        lx4Var = lx4Var2;
                        zj7Var2 = this.l;
                        bd3 bd3Var22 = (bd3) fa4Var;
                        long j102 = bd3Var22.d;
                        if (zj7Var2 != null) {
                        }
                        o4aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = o4aVar2;
                        this.i.d(o4aVar2.h());
                        this.h.m0(this.s);
                        zj7Var3 = this.l;
                        if (zj7Var3 == null) {
                        }
                        zj7Var3 = this.m;
                        br4 br4Var2 = new br4();
                        br4Var2.r = ik7.n("audio/mpeg");
                        br4Var2.s = ik7.n(em7Var.b);
                        br4Var2.t = TLObject.FLAG_12;
                        br4Var2.M = em7Var.e;
                        br4Var2.O = em7Var.d;
                        br4Var2.Q = lx4Var.a;
                        br4Var2.R = lx4Var.b;
                        br4Var2.l = zj7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        ttb.v(br4Var2, this.j);
                        this.p = bd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((bd3) fa4Var).f = 0;
                        lx4Var = lx4Var3;
                        em7Var = em7Var2;
                        gv2Var = null;
                        zj7Var2 = this.l;
                        bd3 bd3Var222 = (bd3) fa4Var;
                        long j1022 = bd3Var222.d;
                        if (zj7Var2 != null) {
                            xj7[] xj7VarArr = zj7Var2.a;
                            int length = xj7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    xj7Var = null;
                                    break;
                                }
                                xj7 xj7Var3 = xj7VarArr[i15];
                                if (rk7.class.isAssignableFrom(xj7Var3.getClass())) {
                                    xj7Var = (xj7) rk7.class.cast(xj7Var3);
                                }
                                xj7Var = null;
                                if (xj7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            rk7 rk7Var = (rk7) xj7Var;
                            if (rk7Var != null) {
                                int[] iArr = rk7Var.e;
                                xj7[] xj7VarArr2 = zj7Var2.a;
                                int length2 = xj7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        xj7Var2 = null;
                                        break;
                                    }
                                    xj7 xj7Var4 = xj7VarArr2[i16];
                                    if (grb.class.isAssignableFrom(xj7Var4.getClass())) {
                                        xj7Var2 = (xj7) grb.class.cast(xj7Var4);
                                    }
                                    xj7Var2 = null;
                                    if (xj7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                grb grbVar = (grb) xj7Var2;
                                if (grbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = gic.T(Long.parseLong((String) grbVar.c.get(0)));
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
                                    long j12 = j1022 + rk7Var.c + iArr[i19];
                                    j11 += rk7Var.d + rk7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                o4aVar = new sk7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (o4aVar == null) {
                                        if (gv2Var == null) {
                                            gv2Var = g(bd3Var222);
                                        }
                                        o4aVar = gv2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !o4aVar.c()) {
                                        gv2Var2 = new ft5(o4aVar.h(), bd3Var222.d, o4aVar.a());
                                    } else if ((o4aVar instanceof gv2) || o4aVar.c() || (i1422 & 1) == 0) {
                                        o4aVar2 = o4aVar;
                                    } else {
                                        long h = o4aVar.h();
                                        long a = o4aVar.a() != -1 ? o4aVar.a() : bd3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            o4aVar2 = g(bd3Var222);
                                        } else {
                                            long b2 = o4aVar.b() != -1 ? o4aVar.b() : 0L;
                                            int a2 = y0f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                o4aVar2 = g(bd3Var222);
                                            } else {
                                                gv2Var2 = new gv2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    o4aVar2 = gv2Var2;
                                } else {
                                    o4aVar2 = new n4a(-9223372036854775807L);
                                }
                                this.s = o4aVar2;
                                this.i.d(o4aVar2.h());
                                this.h.m0(this.s);
                                zj7Var3 = this.l;
                                if (zj7Var3 == null && (i1422 & 8) == 0) {
                                    zj7 zj7Var4 = this.m;
                                    if (zj7Var4 != null) {
                                        zj7Var3 = zj7Var3.b(zj7Var4);
                                    }
                                } else {
                                    zj7Var3 = this.m;
                                }
                                br4 br4Var22 = new br4();
                                br4Var22.r = ik7.n("audio/mpeg");
                                br4Var22.s = ik7.n(em7Var.b);
                                br4Var22.t = TLObject.FLAG_12;
                                br4Var22.M = em7Var.e;
                                br4Var22.O = em7Var.d;
                                br4Var22.Q = lx4Var.a;
                                br4Var22.R = lx4Var.b;
                                br4Var22.l = zj7Var3;
                                if (this.s.g() != -2147483647) {
                                    br4Var22.i = this.s.g();
                                }
                                ttb.v(br4Var22, this.j);
                                this.p = bd3Var222.d;
                            }
                        }
                        o4aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = o4aVar2;
                        this.i.d(o4aVar2.h());
                        this.h.m0(this.s);
                        zj7Var3 = this.l;
                        if (zj7Var3 == null) {
                        }
                        zj7Var3 = this.m;
                        br4 br4Var222 = new br4();
                        br4Var222.r = ik7.n("audio/mpeg");
                        br4Var222.s = ik7.n(em7Var.b);
                        br4Var222.t = TLObject.FLAG_12;
                        br4Var222.M = em7Var.e;
                        br4Var222.O = em7Var.d;
                        br4Var222.Q = lx4Var.a;
                        br4Var222.R = lx4Var.b;
                        br4Var222.l = zj7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        ttb.v(br4Var222, this.j);
                        this.p = bd3Var222.d;
                    }
                }
                em7Var = em7Var2;
                m = c38Var.m();
                int E = (m & 1) != 0 ? c38Var.E() : -1;
                long C = (m & 2) != 0 ? c38Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = c38Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    c38Var.O(4);
                }
                if (c38Var.a() >= 24) {
                    String y = c38Var.y(9, StandardCharsets.UTF_8);
                    c38Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(c38Var.m());
                    int H4 = c38Var.H();
                    int H5 = c38Var.H();
                    tl7 a3 = tl7.a(H4);
                    tl7 a4 = tl7.a(H5);
                    ul7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new ul7(intBitsToFloat, a3, a4);
                    c38Var.O(2);
                    int D = c38Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    ul7Var = null;
                }
                long j13 = E;
                np6 np6Var = new np6();
                em7 em7Var3 = new em7();
                em7Var3.a = em7Var.a;
                em7Var3.b = em7Var.b;
                em7Var3.c = em7Var.c;
                em7Var3.d = em7Var.d;
                em7Var3.e = em7Var.e;
                em7Var3.f = em7Var.f;
                em7Var3.g = em7Var.g;
                np6Var.d = em7Var3;
                np6Var.a = j13;
                np6Var.b = i8;
                np6Var.c = i7;
                em7 em7Var4 = (em7) np6Var.d;
                lx4Var = lx4Var3;
                if ((lx4Var.a != -1 || lx4Var.b == -1) && i8 != -1 && i7 != -1) {
                    lx4Var.a = i8;
                    lx4Var.b = i7;
                }
                if (ul7Var != null) {
                    z2 = false;
                    zj7Var = new zj7(ul7Var);
                } else {
                    z2 = false;
                    zj7Var = null;
                }
                this.m = zj7Var;
                bd3 bd3Var3 = (bd3) fa4Var;
                long j14 = bd3Var3.d;
                bd3Var3.l(em7Var.c, z2);
                long j15 = bd3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = np6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = np8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            amd.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        gv2Var = new fad(j14, em7Var4.c, a5, C, jArr);
                        zj7Var2 = this.l;
                        bd3 bd3Var2222 = (bd3) fa4Var;
                        long j10222 = bd3Var2222.d;
                        if (zj7Var2 != null) {
                        }
                        o4aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = o4aVar2;
                        this.i.d(o4aVar2.h());
                        this.h.m0(this.s);
                        zj7Var3 = this.l;
                        if (zj7Var3 == null) {
                        }
                        zj7Var3 = this.m;
                        br4 br4Var2222 = new br4();
                        br4Var2222.r = ik7.n("audio/mpeg");
                        br4Var2222.s = ik7.n(em7Var.b);
                        br4Var2222.t = TLObject.FLAG_12;
                        br4Var2222.M = em7Var.e;
                        br4Var2222.O = em7Var.d;
                        br4Var2222.Q = lx4Var.a;
                        br4Var2222.R = lx4Var.b;
                        br4Var2222.l = zj7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        ttb.v(br4Var2222, this.j);
                        this.p = bd3Var2222.d;
                    }
                    gv2Var = null;
                    zj7Var2 = this.l;
                    bd3 bd3Var22222 = (bd3) fa4Var;
                    long j102222 = bd3Var22222.d;
                    if (zj7Var2 != null) {
                    }
                    o4aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = o4aVar2;
                    this.i.d(o4aVar2.h());
                    this.h.m0(this.s);
                    zj7Var3 = this.l;
                    if (zj7Var3 == null) {
                    }
                    zj7Var3 = this.m;
                    br4 br4Var22222 = new br4();
                    br4Var22222.r = ik7.n("audio/mpeg");
                    br4Var22222.s = ik7.n(em7Var.b);
                    br4Var22222.t = TLObject.FLAG_12;
                    br4Var22222.M = em7Var.e;
                    br4Var22222.O = em7Var.d;
                    br4Var22222.Q = lx4Var.a;
                    br4Var22222.R = lx4Var.b;
                    br4Var22222.l = zj7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    ttb.v(br4Var22222, this.j);
                    this.p = bd3Var22222.d;
                } else {
                    long a6 = np6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = em7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = em7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = y0f.a(j17, a6);
                        if (a7 != -2147483647) {
                            gv2Var = new gv2(j18, j14 + em7Var4.c, a7, twe.b(pze.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            zj7Var2 = this.l;
                            bd3 bd3Var222222 = (bd3) fa4Var;
                            long j1022222 = bd3Var222222.d;
                            if (zj7Var2 != null) {
                            }
                            o4aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = o4aVar2;
                            this.i.d(o4aVar2.h());
                            this.h.m0(this.s);
                            zj7Var3 = this.l;
                            if (zj7Var3 == null) {
                            }
                            zj7Var3 = this.m;
                            br4 br4Var222222 = new br4();
                            br4Var222222.r = ik7.n("audio/mpeg");
                            br4Var222222.s = ik7.n(em7Var.b);
                            br4Var222222.t = TLObject.FLAG_12;
                            br4Var222222.M = em7Var.e;
                            br4Var222222.O = em7Var.d;
                            br4Var222222.Q = lx4Var.a;
                            br4Var222222.R = lx4Var.b;
                            br4Var222222.l = zj7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            ttb.v(br4Var222222, this.j);
                            this.p = bd3Var222222.d;
                        }
                    }
                    gv2Var = null;
                    zj7Var2 = this.l;
                    bd3 bd3Var2222222 = (bd3) fa4Var;
                    long j10222222 = bd3Var2222222.d;
                    if (zj7Var2 != null) {
                    }
                    o4aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = o4aVar2;
                    this.i.d(o4aVar2.h());
                    this.h.m0(this.s);
                    zj7Var3 = this.l;
                    if (zj7Var3 == null) {
                    }
                    zj7Var3 = this.m;
                    br4 br4Var2222222 = new br4();
                    br4Var2222222.r = ik7.n("audio/mpeg");
                    br4Var2222222.s = ik7.n(em7Var.b);
                    br4Var2222222.t = TLObject.FLAG_12;
                    br4Var2222222.M = em7Var.e;
                    br4Var2222222.O = em7Var.d;
                    br4Var2222222.Q = lx4Var.a;
                    br4Var2222222.R = lx4Var.b;
                    br4Var2222222.l = zj7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    ttb.v(br4Var2222222, this.j);
                    this.p = bd3Var2222222.d;
                }
            }
            if (c38Var.c >= 40) {
                c38Var.N(36);
                if (c38Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    em7Var = em7Var2;
                    m = c38Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (c38Var.a() >= 24) {
                    }
                    long j132 = E;
                    np6 np6Var2 = new np6();
                    em7 em7Var32 = new em7();
                    em7Var32.a = em7Var.a;
                    em7Var32.b = em7Var.b;
                    em7Var32.c = em7Var.c;
                    em7Var32.d = em7Var.d;
                    em7Var32.e = em7Var.e;
                    em7Var32.f = em7Var.f;
                    em7Var32.g = em7Var.g;
                    np6Var2.d = em7Var32;
                    np6Var2.a = j132;
                    np6Var2.b = i8;
                    np6Var2.c = i7;
                    em7 em7Var42 = (em7) np6Var2.d;
                    lx4Var = lx4Var3;
                    if (lx4Var.a != -1) {
                    }
                    lx4Var.a = i8;
                    lx4Var.b = i7;
                    if (ul7Var != null) {
                    }
                    this.m = zj7Var;
                    bd3 bd3Var32 = (bd3) fa4Var;
                    long j142 = bd3Var32.d;
                    bd3Var32.l(em7Var.c, z2);
                    long j152 = bd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            em7Var = em7Var2;
            m = c38Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (c38Var.a() >= 24) {
            }
            long j1322 = E;
            np6 np6Var22 = new np6();
            em7 em7Var322 = new em7();
            em7Var322.a = em7Var.a;
            em7Var322.b = em7Var.b;
            em7Var322.c = em7Var.c;
            em7Var322.d = em7Var.d;
            em7Var322.e = em7Var.e;
            em7Var322.f = em7Var.f;
            em7Var322.g = em7Var.g;
            np6Var22.d = em7Var322;
            np6Var22.a = j1322;
            np6Var22.b = i8;
            np6Var22.c = i7;
            em7 em7Var422 = (em7) np6Var22.d;
            lx4Var = lx4Var3;
            if (lx4Var.a != -1) {
            }
            lx4Var.a = i8;
            lx4Var.b = i7;
            if (ul7Var != null) {
            }
            this.m = zj7Var;
            bd3 bd3Var322 = (bd3) fa4Var;
            long j1422 = bd3Var322.d;
            bd3Var322.l(em7Var.c, z2);
            long j1522 = bd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            lx4Var = lx4Var3;
            em7Var = em7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((bd3) fa4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((bd3) fa4Var).l(i21, false);
                    if (this.r != 0) {
                        ((bd3) fa4Var).f = i4;
                        bd3 bd3Var4 = (bd3) fa4Var;
                        if (i(bd3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                o4a o4aVar3 = this.s;
                                if (o4aVar3 instanceof ft5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = lx4Var.a;
                                        if (i22 != i && (i3 = lx4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / em7Var.d) + this.n;
                                            if (o4aVar3.h() != j4) {
                                                o4a o4aVar4 = this.s;
                                                ((ft5) o4aVar4).d.c = j4;
                                                this.h.m0(o4aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (o4aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        c38 c38Var2 = this.c;
                        c38Var2.N(i4);
                        int m4 = c38Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (hmd.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            em7Var.a(m4);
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
                            int i23 = em7Var.c;
                            this.r = i23;
                            long j24 = bd3Var4.d + i23;
                            this.q = j24;
                            o4a o4aVar5 = this.s;
                            if (o4aVar5 instanceof ft5) {
                                et5 et5Var = ((ft5) o4aVar5).d;
                                long j25 = (((this.o + em7Var.g) * j) / em7Var.d) + j22;
                                ld ldVar = et5Var.b;
                                int i24 = ldVar.b;
                                if (i24 == 0 || j25 - ldVar.i0(i24 - 1) >= 100000) {
                                    et5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    ld ldVar2 = et5Var.b;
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
                    f = this.j.f(fa4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / em7Var.d), 1, em7Var.c, 0, null);
                            this.o += em7Var.g;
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
        f = this.j.f(fa4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        return j((bd3) fa4Var, true);
    }

    @Override // ea4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        o4a o4aVar = this.s;
        if (o4aVar instanceof ft5) {
            ld ldVar = ((ft5) o4aVar).d.b;
            int i = ldVar.b;
            if (i == 0 || j2 - ldVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.h = ga4Var;
        u7c e0 = ga4Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.B();
    }

    public final gv2 g(bd3 bd3Var) {
        c38 c38Var = this.c;
        bd3Var.d(c38Var.a, 0, 4, false);
        c38Var.N(0);
        int m = c38Var.m();
        em7 em7Var = this.d;
        em7Var.a(m);
        return new gv2(bd3Var.c, bd3Var.d, em7Var.f, em7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        j4a j4aVar = this.s;
        if ((j4aVar instanceof gv2) && ((fv2) j4aVar).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            gv2 gv2Var = (gv2) this.s;
            this.s = new gv2(this.q, gv2Var.b, gv2Var.e, gv2Var.c, gv2Var.g, false, gv2Var.i);
            ga4 ga4Var = this.h;
            ga4Var.getClass();
            ga4Var.m0(this.s);
            u7c u7cVar = this.i;
            u7cVar.getClass();
            u7cVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.e() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(bd3 bd3Var) {
        o4a o4aVar = this.s;
        if (o4aVar != null) {
            long a = o4aVar.a();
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
            zj7 e0 = this.f.e0(bd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? pp5.c : null, 131072);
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
                c38 c38Var = this.c;
                c38Var.N(0);
                int m = c38Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = hmd.a(m)) != -1) {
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

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }

    public sl7(int i) {
        this(i, -9223372036854775807L);
    }
}
