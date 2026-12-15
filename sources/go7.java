// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class go7 implements cb4 {
    public static final l57 w = new l57((byte) 27);
    public final int a;
    public final long b;
    public final v68 c;
    public final so7 d;
    public final wy4 e;
    public final w64 f;
    public final pr3 g;
    public eb4 h;
    public hcc i;
    public hcc j;
    public int k;
    public nm7 l;
    public nm7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public f8a s;
    public boolean t;
    public boolean u;
    public long v;

    public go7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new v68(10);
        this.d = new so7();
        this.e = new wy4();
        this.n = -9223372036854775807L;
        this.f = new w64((byte) 10);
        pr3 pr3Var = new pr3();
        this.g = pr3Var;
        this.j = pr3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (ss8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((rvb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
        wy4 wy4Var;
        so7 so7Var;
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
        io7 io7Var;
        boolean z2;
        nm7 nm7Var;
        int i9;
        f8a aw2Var;
        nm7 nm7Var2;
        f8a f8aVar;
        boolean z3;
        f8a f8aVar2;
        f8a aw2Var2;
        nm7 nm7Var3;
        lm7 lm7Var;
        lm7 lm7Var2;
        char c;
        long T;
        wy4 wy4Var2;
        int A;
        this.i.getClass();
        String str = smc.a;
        int i10 = this.k;
        wy4 wy4Var3 = this.e;
        so7 so7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((yd3) db4Var, false);
            } catch (EOFException unused) {
                wy4Var = wy4Var3;
                so7Var = so7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            v68 v68Var = new v68(so7Var2.c);
            j2 = 1;
            ((yd3) db4Var).f(v68Var.a, 0, so7Var2.c, false);
            int i11 = so7Var2.a & 1;
            byte b = so7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (v68Var.c >= i12 + 4) {
                v68Var.N(i12);
                i6 = v68Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        yd3 yd3Var = (yd3) db4Var;
                        long j6 = yd3Var.c;
                        long j7 = yd3Var.d;
                        v68Var.O(6);
                        long j8 = j7 + so7Var2.c;
                        long m2 = j8 + v68Var.m();
                        int m3 = v68Var.m();
                        if (m3 <= 0) {
                            wy4Var2 = wy4Var3;
                            so7Var = so7Var2;
                        } else {
                            wy4 wy4Var4 = wy4Var3;
                            long Z = smc.Z(so7Var2.d, (m3 * so7Var2.g) - 1);
                            int H = v68Var.H();
                            int H2 = v68Var.H();
                            int H3 = v68Var.H();
                            v68Var.O(2);
                            so7Var = so7Var2;
                            long j9 = j7 + so7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                wy4Var2 = wy4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = v68Var.A();
                                    } else if (H3 == 2) {
                                        A = v68Var.H();
                                    } else if (H3 == 3) {
                                        A = v68Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = v68Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    wy4Var4 = wy4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = ft8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        nqd.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = ft8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        nqd.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    aw2Var = new rnc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            yd3Var.l(so7Var.c, false);
                            wy4Var = wy4Var2;
                            nm7Var2 = this.l;
                            yd3 yd3Var2 = (yd3) db4Var;
                            long j10 = yd3Var2.d;
                            if (nm7Var2 != null) {
                            }
                            f8aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = f8aVar2;
                            this.i.d(f8aVar2.h());
                            this.h.w0(this.s);
                            nm7Var3 = this.l;
                            if (nm7Var3 == null) {
                            }
                            nm7Var3 = this.m;
                            hs4 hs4Var = new hs4();
                            hs4Var.r = wm7.n("audio/mpeg");
                            hs4Var.s = wm7.n(so7Var.b);
                            hs4Var.t = TLObject.FLAG_12;
                            hs4Var.M = so7Var.e;
                            hs4Var.O = so7Var.d;
                            hs4Var.Q = wy4Var.a;
                            hs4Var.R = wy4Var.b;
                            hs4Var.l = nm7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            n4c.v(hs4Var, this.j);
                            this.p = yd3Var2.d;
                        }
                        aw2Var = null;
                        yd3Var.l(so7Var.c, false);
                        wy4Var = wy4Var2;
                        nm7Var2 = this.l;
                        yd3 yd3Var22 = (yd3) db4Var;
                        long j102 = yd3Var22.d;
                        if (nm7Var2 != null) {
                        }
                        f8aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = f8aVar2;
                        this.i.d(f8aVar2.h());
                        this.h.w0(this.s);
                        nm7Var3 = this.l;
                        if (nm7Var3 == null) {
                        }
                        nm7Var3 = this.m;
                        hs4 hs4Var2 = new hs4();
                        hs4Var2.r = wm7.n("audio/mpeg");
                        hs4Var2.s = wm7.n(so7Var.b);
                        hs4Var2.t = TLObject.FLAG_12;
                        hs4Var2.M = so7Var.e;
                        hs4Var2.O = so7Var.d;
                        hs4Var2.Q = wy4Var.a;
                        hs4Var2.R = wy4Var.b;
                        hs4Var2.l = nm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        n4c.v(hs4Var2, this.j);
                        this.p = yd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((yd3) db4Var).f = 0;
                        wy4Var = wy4Var3;
                        so7Var = so7Var2;
                        aw2Var = null;
                        nm7Var2 = this.l;
                        yd3 yd3Var222 = (yd3) db4Var;
                        long j1022 = yd3Var222.d;
                        if (nm7Var2 != null) {
                            lm7[] lm7VarArr = nm7Var2.a;
                            int length = lm7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    lm7Var = null;
                                    break;
                                }
                                lm7 lm7Var3 = lm7VarArr[i15];
                                if (fn7.class.isAssignableFrom(lm7Var3.getClass())) {
                                    lm7Var = (lm7) fn7.class.cast(lm7Var3);
                                }
                                lm7Var = null;
                                if (lm7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            fn7 fn7Var = (fn7) lm7Var;
                            if (fn7Var != null) {
                                int[] iArr = fn7Var.e;
                                lm7[] lm7VarArr2 = nm7Var2.a;
                                int length2 = lm7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        lm7Var2 = null;
                                        break;
                                    }
                                    lm7 lm7Var4 = lm7VarArr2[i16];
                                    if (rvb.class.isAssignableFrom(lm7Var4.getClass())) {
                                        lm7Var2 = (lm7) rvb.class.cast(lm7Var4);
                                    }
                                    lm7Var2 = null;
                                    if (lm7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                rvb rvbVar = (rvb) lm7Var2;
                                if (rvbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = smc.T(Long.parseLong((String) rvbVar.c.get(0)));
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
                                    long j12 = j1022 + fn7Var.c + iArr[i19];
                                    j11 += fn7Var.d + fn7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                f8aVar = new gn7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (f8aVar == null) {
                                        if (aw2Var == null) {
                                            aw2Var = g(yd3Var222);
                                        }
                                        f8aVar = aw2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !f8aVar.d()) {
                                        aw2Var2 = new yv5(f8aVar.h(), yd3Var222.d, f8aVar.a());
                                    } else if ((f8aVar instanceof aw2) || f8aVar.d() || (i1422 & 1) == 0) {
                                        f8aVar2 = f8aVar;
                                    } else {
                                        long h = f8aVar.h();
                                        long a = f8aVar.a() != -1 ? f8aVar.a() : yd3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            f8aVar2 = g(yd3Var222);
                                        } else {
                                            long b2 = f8aVar.b() != -1 ? f8aVar.b() : 0L;
                                            int a2 = q5f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                f8aVar2 = g(yd3Var222);
                                            } else {
                                                aw2Var2 = new aw2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    f8aVar2 = aw2Var2;
                                } else {
                                    f8aVar2 = new e8a(-9223372036854775807L);
                                }
                                this.s = f8aVar2;
                                this.i.d(f8aVar2.h());
                                this.h.w0(this.s);
                                nm7Var3 = this.l;
                                if (nm7Var3 == null && (i1422 & 8) == 0) {
                                    nm7 nm7Var4 = this.m;
                                    if (nm7Var4 != null) {
                                        nm7Var3 = nm7Var3.b(nm7Var4);
                                    }
                                } else {
                                    nm7Var3 = this.m;
                                }
                                hs4 hs4Var22 = new hs4();
                                hs4Var22.r = wm7.n("audio/mpeg");
                                hs4Var22.s = wm7.n(so7Var.b);
                                hs4Var22.t = TLObject.FLAG_12;
                                hs4Var22.M = so7Var.e;
                                hs4Var22.O = so7Var.d;
                                hs4Var22.Q = wy4Var.a;
                                hs4Var22.R = wy4Var.b;
                                hs4Var22.l = nm7Var3;
                                if (this.s.g() != -2147483647) {
                                    hs4Var22.i = this.s.g();
                                }
                                n4c.v(hs4Var22, this.j);
                                this.p = yd3Var222.d;
                            }
                        }
                        f8aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = f8aVar2;
                        this.i.d(f8aVar2.h());
                        this.h.w0(this.s);
                        nm7Var3 = this.l;
                        if (nm7Var3 == null) {
                        }
                        nm7Var3 = this.m;
                        hs4 hs4Var222 = new hs4();
                        hs4Var222.r = wm7.n("audio/mpeg");
                        hs4Var222.s = wm7.n(so7Var.b);
                        hs4Var222.t = TLObject.FLAG_12;
                        hs4Var222.M = so7Var.e;
                        hs4Var222.O = so7Var.d;
                        hs4Var222.Q = wy4Var.a;
                        hs4Var222.R = wy4Var.b;
                        hs4Var222.l = nm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        n4c.v(hs4Var222, this.j);
                        this.p = yd3Var222.d;
                    }
                }
                so7Var = so7Var2;
                m = v68Var.m();
                int E = (m & 1) != 0 ? v68Var.E() : -1;
                long C = (m & 2) != 0 ? v68Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = v68Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    v68Var.O(4);
                }
                if (v68Var.a() >= 24) {
                    String y = v68Var.y(9, StandardCharsets.UTF_8);
                    v68Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(v68Var.m());
                    int H4 = v68Var.H();
                    int H5 = v68Var.H();
                    ho7 a3 = ho7.a(H4);
                    ho7 a4 = ho7.a(H5);
                    io7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new io7(intBitsToFloat, a3, a4);
                    v68Var.O(2);
                    int D = v68Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    io7Var = null;
                }
                long j13 = E;
                ks6 ks6Var = new ks6();
                so7 so7Var3 = new so7();
                so7Var3.a = so7Var.a;
                so7Var3.b = so7Var.b;
                so7Var3.c = so7Var.c;
                so7Var3.d = so7Var.d;
                so7Var3.e = so7Var.e;
                so7Var3.f = so7Var.f;
                so7Var3.g = so7Var.g;
                ks6Var.d = so7Var3;
                ks6Var.a = j13;
                ks6Var.b = i8;
                ks6Var.c = i7;
                so7 so7Var4 = (so7) ks6Var.d;
                wy4Var = wy4Var3;
                if ((wy4Var.a != -1 || wy4Var.b == -1) && i8 != -1 && i7 != -1) {
                    wy4Var.a = i8;
                    wy4Var.b = i7;
                }
                if (io7Var != null) {
                    z2 = false;
                    nm7Var = new nm7(io7Var);
                } else {
                    z2 = false;
                    nm7Var = null;
                }
                this.m = nm7Var;
                yd3 yd3Var3 = (yd3) db4Var;
                long j14 = yd3Var3.d;
                yd3Var3.l(so7Var.c, z2);
                long j15 = yd3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = ks6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = ft8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            nqd.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        aw2Var = new red(j14, so7Var4.c, a5, C, jArr);
                        nm7Var2 = this.l;
                        yd3 yd3Var2222 = (yd3) db4Var;
                        long j10222 = yd3Var2222.d;
                        if (nm7Var2 != null) {
                        }
                        f8aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = f8aVar2;
                        this.i.d(f8aVar2.h());
                        this.h.w0(this.s);
                        nm7Var3 = this.l;
                        if (nm7Var3 == null) {
                        }
                        nm7Var3 = this.m;
                        hs4 hs4Var2222 = new hs4();
                        hs4Var2222.r = wm7.n("audio/mpeg");
                        hs4Var2222.s = wm7.n(so7Var.b);
                        hs4Var2222.t = TLObject.FLAG_12;
                        hs4Var2222.M = so7Var.e;
                        hs4Var2222.O = so7Var.d;
                        hs4Var2222.Q = wy4Var.a;
                        hs4Var2222.R = wy4Var.b;
                        hs4Var2222.l = nm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        n4c.v(hs4Var2222, this.j);
                        this.p = yd3Var2222.d;
                    }
                    aw2Var = null;
                    nm7Var2 = this.l;
                    yd3 yd3Var22222 = (yd3) db4Var;
                    long j102222 = yd3Var22222.d;
                    if (nm7Var2 != null) {
                    }
                    f8aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = f8aVar2;
                    this.i.d(f8aVar2.h());
                    this.h.w0(this.s);
                    nm7Var3 = this.l;
                    if (nm7Var3 == null) {
                    }
                    nm7Var3 = this.m;
                    hs4 hs4Var22222 = new hs4();
                    hs4Var22222.r = wm7.n("audio/mpeg");
                    hs4Var22222.s = wm7.n(so7Var.b);
                    hs4Var22222.t = TLObject.FLAG_12;
                    hs4Var22222.M = so7Var.e;
                    hs4Var22222.O = so7Var.d;
                    hs4Var22222.Q = wy4Var.a;
                    hs4Var22222.R = wy4Var.b;
                    hs4Var22222.l = nm7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    n4c.v(hs4Var22222, this.j);
                    this.p = yd3Var22222.d;
                } else {
                    long a6 = ks6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = so7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = so7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = q5f.a(j17, a6);
                        if (a7 != -2147483647) {
                            aw2Var = new aw2(j18, j14 + so7Var4.c, a7, j1f.b(g4f.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            nm7Var2 = this.l;
                            yd3 yd3Var222222 = (yd3) db4Var;
                            long j1022222 = yd3Var222222.d;
                            if (nm7Var2 != null) {
                            }
                            f8aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = f8aVar2;
                            this.i.d(f8aVar2.h());
                            this.h.w0(this.s);
                            nm7Var3 = this.l;
                            if (nm7Var3 == null) {
                            }
                            nm7Var3 = this.m;
                            hs4 hs4Var222222 = new hs4();
                            hs4Var222222.r = wm7.n("audio/mpeg");
                            hs4Var222222.s = wm7.n(so7Var.b);
                            hs4Var222222.t = TLObject.FLAG_12;
                            hs4Var222222.M = so7Var.e;
                            hs4Var222222.O = so7Var.d;
                            hs4Var222222.Q = wy4Var.a;
                            hs4Var222222.R = wy4Var.b;
                            hs4Var222222.l = nm7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            n4c.v(hs4Var222222, this.j);
                            this.p = yd3Var222222.d;
                        }
                    }
                    aw2Var = null;
                    nm7Var2 = this.l;
                    yd3 yd3Var2222222 = (yd3) db4Var;
                    long j10222222 = yd3Var2222222.d;
                    if (nm7Var2 != null) {
                    }
                    f8aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = f8aVar2;
                    this.i.d(f8aVar2.h());
                    this.h.w0(this.s);
                    nm7Var3 = this.l;
                    if (nm7Var3 == null) {
                    }
                    nm7Var3 = this.m;
                    hs4 hs4Var2222222 = new hs4();
                    hs4Var2222222.r = wm7.n("audio/mpeg");
                    hs4Var2222222.s = wm7.n(so7Var.b);
                    hs4Var2222222.t = TLObject.FLAG_12;
                    hs4Var2222222.M = so7Var.e;
                    hs4Var2222222.O = so7Var.d;
                    hs4Var2222222.Q = wy4Var.a;
                    hs4Var2222222.R = wy4Var.b;
                    hs4Var2222222.l = nm7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    n4c.v(hs4Var2222222, this.j);
                    this.p = yd3Var2222222.d;
                }
            }
            if (v68Var.c >= 40) {
                v68Var.N(36);
                if (v68Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    so7Var = so7Var2;
                    m = v68Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (v68Var.a() >= 24) {
                    }
                    long j132 = E;
                    ks6 ks6Var2 = new ks6();
                    so7 so7Var32 = new so7();
                    so7Var32.a = so7Var.a;
                    so7Var32.b = so7Var.b;
                    so7Var32.c = so7Var.c;
                    so7Var32.d = so7Var.d;
                    so7Var32.e = so7Var.e;
                    so7Var32.f = so7Var.f;
                    so7Var32.g = so7Var.g;
                    ks6Var2.d = so7Var32;
                    ks6Var2.a = j132;
                    ks6Var2.b = i8;
                    ks6Var2.c = i7;
                    so7 so7Var42 = (so7) ks6Var2.d;
                    wy4Var = wy4Var3;
                    if (wy4Var.a != -1) {
                    }
                    wy4Var.a = i8;
                    wy4Var.b = i7;
                    if (io7Var != null) {
                    }
                    this.m = nm7Var;
                    yd3 yd3Var32 = (yd3) db4Var;
                    long j142 = yd3Var32.d;
                    yd3Var32.l(so7Var.c, z2);
                    long j152 = yd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            so7Var = so7Var2;
            m = v68Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (v68Var.a() >= 24) {
            }
            long j1322 = E;
            ks6 ks6Var22 = new ks6();
            so7 so7Var322 = new so7();
            so7Var322.a = so7Var.a;
            so7Var322.b = so7Var.b;
            so7Var322.c = so7Var.c;
            so7Var322.d = so7Var.d;
            so7Var322.e = so7Var.e;
            so7Var322.f = so7Var.f;
            so7Var322.g = so7Var.g;
            ks6Var22.d = so7Var322;
            ks6Var22.a = j1322;
            ks6Var22.b = i8;
            ks6Var22.c = i7;
            so7 so7Var422 = (so7) ks6Var22.d;
            wy4Var = wy4Var3;
            if (wy4Var.a != -1) {
            }
            wy4Var.a = i8;
            wy4Var.b = i7;
            if (io7Var != null) {
            }
            this.m = nm7Var;
            yd3 yd3Var322 = (yd3) db4Var;
            long j1422 = yd3Var322.d;
            yd3Var322.l(so7Var.c, z2);
            long j1522 = yd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            wy4Var = wy4Var3;
            so7Var = so7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((yd3) db4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((yd3) db4Var).l(i21, false);
                    if (this.r != 0) {
                        ((yd3) db4Var).f = i4;
                        yd3 yd3Var4 = (yd3) db4Var;
                        if (i(yd3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                f8a f8aVar3 = this.s;
                                if (f8aVar3 instanceof yv5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = wy4Var.a;
                                        if (i22 != i && (i3 = wy4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / so7Var.d) + this.n;
                                            if (f8aVar3.h() != j4) {
                                                f8a f8aVar4 = this.s;
                                                ((yv5) f8aVar4).d.c = j4;
                                                this.h.w0(f8aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (f8aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        v68 v68Var2 = this.c;
                        v68Var2.N(i4);
                        int m4 = v68Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (uqd.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            so7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.c(yd3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.c(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = so7Var.c;
                            this.r = i23;
                            long j24 = yd3Var4.d + i23;
                            this.q = j24;
                            f8a f8aVar5 = this.s;
                            if (f8aVar5 instanceof yv5) {
                                xv5 xv5Var = ((yv5) f8aVar5).d;
                                long j25 = (((this.o + so7Var.g) * j) / so7Var.d) + j22;
                                qd qdVar = xv5Var.b;
                                int i24 = qdVar.b;
                                if (i24 == 0 || j25 - qdVar.g0(i24 - 1) >= 100000) {
                                    xv5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    qd qdVar2 = xv5Var.b;
                                    int i25 = qdVar2.b;
                                    if (i25 != 0 && j26 - qdVar2.g0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        yd3Var4.l(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(db4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / so7Var.d), 1, so7Var.c, 0, null);
                            this.o += so7Var.g;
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
        f = this.j.f(db4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        return j((yd3) db4Var, true);
    }

    @Override // cb4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        f8a f8aVar = this.s;
        if (f8aVar instanceof yv5) {
            qd qdVar = ((yv5) f8aVar).d.b;
            int i = qdVar.b;
            if (i == 0 || j2 - qdVar.g0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // cb4
    public final List e() {
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.h = eb4Var;
        hcc m0 = eb4Var.m0(0, 1);
        this.i = m0;
        this.j = m0;
        this.h.C();
    }

    public final aw2 g(yd3 yd3Var) {
        v68 v68Var = this.c;
        yd3Var.f(v68Var.a, 0, 4, false);
        v68Var.N(0);
        int m = v68Var.m();
        so7 so7Var = this.d;
        so7Var.a(m);
        return new aw2(yd3Var.c, yd3Var.d, so7Var.f, so7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof aw2) && ((zv2) obj).d()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            aw2 aw2Var = (aw2) this.s;
            this.s = new aw2(this.q, aw2Var.b, aw2Var.e, aw2Var.c, aw2Var.g, false, aw2Var.i);
            eb4 eb4Var = this.h;
            eb4Var.getClass();
            eb4Var.w0(this.s);
            hcc hccVar = this.i;
            hccVar.getClass();
            hccVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.g() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(yd3 yd3Var) {
        f8a f8aVar = this.s;
        if (f8aVar != null) {
            long a = f8aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !yd3Var.f(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(yd3 yd3Var, boolean z) {
        int i;
        int i2;
        int a;
        yd3Var.f = 0;
        if (yd3Var.d == 0) {
            int i3 = this.a;
            nm7 p0 = this.f.p0(yd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? is5.c : null, 131072);
            this.l = p0;
            if (p0 != null) {
                this.e.b(p0);
            }
            i = (int) yd3Var.g();
            if (!z) {
                yd3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(yd3Var)) {
                v68 v68Var = this.c;
                v68Var.N(0);
                int m = v68Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = uqd.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    yd3Var.a(a - 4, false);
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
                        yd3Var.f = 0;
                        yd3Var.a(i + i6, false);
                    } else {
                        yd3Var.l(1, false);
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
            yd3Var.l(i + i5, false);
        } else {
            yd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }

    public go7(int i) {
        this(i, -9223372036854775807L);
    }
}
