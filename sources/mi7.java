// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mi7 implements e84 {
    public static final ig7 w = new ig7((byte) 1);
    public final int a;
    public final long b;
    public final r18 c;
    public final bj7 d;
    public final mv4 e;
    public final ya3 f;
    public final gp3 g;
    public g84 h;
    public p8f i;
    public p8f j;
    public int k;
    public tg7 l;
    public tg7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public vy9 s;
    public boolean t;
    public boolean u;
    public long v;

    public mi7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new r18(10);
        this.d = new bj7();
        this.e = new mv4();
        this.n = -9223372036854775807L;
        this.f = new ya3((byte) 15);
        gp3 gp3Var = new gp3();
        this.g = gp3Var;
        this.j = gp3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (dm8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((nse) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
        mv4 mv4Var;
        bj7 bj7Var;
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
        oi7 oi7Var;
        boolean z2;
        tg7 tg7Var;
        int i9;
        vy9 xs2Var;
        tg7 tg7Var2;
        vy9 vy9Var;
        boolean z3;
        vy9 vy9Var2;
        vy9 xs2Var2;
        tg7 tg7Var3;
        rg7 rg7Var;
        rg7 rg7Var2;
        char c;
        long X;
        mv4 mv4Var2;
        int A;
        this.i.getClass();
        String str = ojf.a;
        int i10 = this.k;
        mv4 mv4Var3 = this.e;
        bj7 bj7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((ab3) f84Var, false);
            } catch (EOFException unused) {
                mv4Var = mv4Var3;
                bj7Var = bj7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            r18 r18Var = new r18(bj7Var2.c);
            j2 = 1;
            ((ab3) f84Var).j(r18Var.a, 0, bj7Var2.c, false);
            int i11 = bj7Var2.a & 1;
            byte b = bj7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (r18Var.c >= i12 + 4) {
                r18Var.N(i12);
                i6 = r18Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        ab3 ab3Var = (ab3) f84Var;
                        long j6 = ab3Var.c;
                        long j7 = ab3Var.d;
                        r18Var.O(6);
                        long j8 = j7 + bj7Var2.c;
                        long m2 = j8 + r18Var.m();
                        int m3 = r18Var.m();
                        if (m3 <= 0) {
                            mv4Var2 = mv4Var3;
                            bj7Var = bj7Var2;
                        } else {
                            mv4 mv4Var4 = mv4Var3;
                            long e0 = ojf.e0(bj7Var2.d, (m3 * bj7Var2.g) - 1);
                            int H = r18Var.H();
                            int H2 = r18Var.H();
                            int H3 = r18Var.H();
                            r18Var.O(2);
                            bj7Var = bj7Var2;
                            long j9 = j7 + bj7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                mv4Var2 = mv4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * e0) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = r18Var.A();
                                    } else if (H3 == 2) {
                                        A = r18Var.H();
                                    } else if (H3 == 3) {
                                        A = r18Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = r18Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    mv4Var4 = mv4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = qm8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        dog.g("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = qm8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        dog.g("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    xs2Var = new mkf(jArr4, jArr3, e0, j8, m2);
                                }
                            }
                            ab3Var.h(bj7Var.c, false);
                            mv4Var = mv4Var2;
                            tg7Var2 = this.l;
                            ab3 ab3Var2 = (ab3) f84Var;
                            long j10 = ab3Var2.d;
                            if (tg7Var2 != null) {
                            }
                            vy9Var = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = vy9Var2;
                            this.i.d(vy9Var2.h());
                            this.h.I1(this.s);
                            tg7Var3 = this.l;
                            if (tg7Var3 == null) {
                            }
                            tg7Var3 = this.m;
                            vo4 vo4Var = new vo4();
                            vo4Var.r = ch7.n("audio/mpeg");
                            vo4Var.s = ch7.n(bj7Var.b);
                            vo4Var.t = TLObject.FLAG_12;
                            vo4Var.M = bj7Var.e;
                            vo4Var.O = bj7Var.d;
                            vo4Var.Q = mv4Var.a;
                            vo4Var.R = mv4Var.b;
                            vo4Var.l = tg7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            dja.s(vo4Var, this.j);
                            this.p = ab3Var2.d;
                        }
                        xs2Var = null;
                        ab3Var.h(bj7Var.c, false);
                        mv4Var = mv4Var2;
                        tg7Var2 = this.l;
                        ab3 ab3Var22 = (ab3) f84Var;
                        long j102 = ab3Var22.d;
                        if (tg7Var2 != null) {
                        }
                        vy9Var = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = vy9Var2;
                        this.i.d(vy9Var2.h());
                        this.h.I1(this.s);
                        tg7Var3 = this.l;
                        if (tg7Var3 == null) {
                        }
                        tg7Var3 = this.m;
                        vo4 vo4Var2 = new vo4();
                        vo4Var2.r = ch7.n("audio/mpeg");
                        vo4Var2.s = ch7.n(bj7Var.b);
                        vo4Var2.t = TLObject.FLAG_12;
                        vo4Var2.M = bj7Var.e;
                        vo4Var2.O = bj7Var.d;
                        vo4Var2.Q = mv4Var.a;
                        vo4Var2.R = mv4Var.b;
                        vo4Var2.l = tg7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        dja.s(vo4Var2, this.j);
                        this.p = ab3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((ab3) f84Var).f = 0;
                        mv4Var = mv4Var3;
                        bj7Var = bj7Var2;
                        xs2Var = null;
                        tg7Var2 = this.l;
                        ab3 ab3Var222 = (ab3) f84Var;
                        long j1022 = ab3Var222.d;
                        if (tg7Var2 != null) {
                            rg7[] rg7VarArr = tg7Var2.a;
                            int length = rg7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    rg7Var = null;
                                    break;
                                }
                                rg7 rg7Var3 = rg7VarArr[i15];
                                if (lh7.class.isAssignableFrom(rg7Var3.getClass())) {
                                    rg7Var = (rg7) lh7.class.cast(rg7Var3);
                                }
                                rg7Var = null;
                                if (rg7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            lh7 lh7Var = (lh7) rg7Var;
                            if (lh7Var != null) {
                                int[] iArr = lh7Var.e;
                                rg7[] rg7VarArr2 = tg7Var2.a;
                                int length2 = rg7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        rg7Var2 = null;
                                        break;
                                    }
                                    rg7 rg7Var4 = rg7VarArr2[i16];
                                    if (nse.class.isAssignableFrom(rg7Var4.getClass())) {
                                        rg7Var2 = (rg7) nse.class.cast(rg7Var4);
                                    }
                                    rg7Var2 = null;
                                    if (rg7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                nse nseVar = (nse) rg7Var2;
                                if (nseVar == null) {
                                    X = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    X = ojf.X(Long.parseLong((String) nseVar.c.get(0)));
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
                                    long j12 = j1022 + lh7Var.c + iArr[i19];
                                    j11 += lh7Var.d + lh7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                vy9Var = new mh7(X, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (vy9Var == null) {
                                        if (xs2Var == null) {
                                            xs2Var = g(ab3Var222);
                                        }
                                        vy9Var = xs2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !vy9Var.d()) {
                                        xs2Var2 = new wq5(vy9Var.h(), ab3Var222.d, vy9Var.a());
                                    } else if ((vy9Var instanceof xs2) || vy9Var.d() || (i1422 & 1) == 0) {
                                        vy9Var2 = vy9Var;
                                    } else {
                                        long h = vy9Var.h();
                                        long a = vy9Var.a() != -1 ? vy9Var.a() : ab3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            vy9Var2 = g(ab3Var222);
                                        } else {
                                            long b2 = vy9Var.b() != -1 ? vy9Var.b() : 0L;
                                            int a2 = r4i.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                vy9Var2 = g(ab3Var222);
                                            } else {
                                                xs2Var2 = new xs2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    vy9Var2 = xs2Var2;
                                } else {
                                    vy9Var2 = new uy9(-9223372036854775807L);
                                }
                                this.s = vy9Var2;
                                this.i.d(vy9Var2.h());
                                this.h.I1(this.s);
                                tg7Var3 = this.l;
                                if (tg7Var3 == null && (i1422 & 8) == 0) {
                                    tg7 tg7Var4 = this.m;
                                    if (tg7Var4 != null) {
                                        tg7Var3 = tg7Var3.b(tg7Var4);
                                    }
                                } else {
                                    tg7Var3 = this.m;
                                }
                                vo4 vo4Var22 = new vo4();
                                vo4Var22.r = ch7.n("audio/mpeg");
                                vo4Var22.s = ch7.n(bj7Var.b);
                                vo4Var22.t = TLObject.FLAG_12;
                                vo4Var22.M = bj7Var.e;
                                vo4Var22.O = bj7Var.d;
                                vo4Var22.Q = mv4Var.a;
                                vo4Var22.R = mv4Var.b;
                                vo4Var22.l = tg7Var3;
                                if (this.s.g() != -2147483647) {
                                    vo4Var22.i = this.s.g();
                                }
                                dja.s(vo4Var22, this.j);
                                this.p = ab3Var222.d;
                            }
                        }
                        vy9Var = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = vy9Var2;
                        this.i.d(vy9Var2.h());
                        this.h.I1(this.s);
                        tg7Var3 = this.l;
                        if (tg7Var3 == null) {
                        }
                        tg7Var3 = this.m;
                        vo4 vo4Var222 = new vo4();
                        vo4Var222.r = ch7.n("audio/mpeg");
                        vo4Var222.s = ch7.n(bj7Var.b);
                        vo4Var222.t = TLObject.FLAG_12;
                        vo4Var222.M = bj7Var.e;
                        vo4Var222.O = bj7Var.d;
                        vo4Var222.Q = mv4Var.a;
                        vo4Var222.R = mv4Var.b;
                        vo4Var222.l = tg7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        dja.s(vo4Var222, this.j);
                        this.p = ab3Var222.d;
                    }
                }
                bj7Var = bj7Var2;
                m = r18Var.m();
                int E = (m & 1) != 0 ? r18Var.E() : -1;
                long C = (m & 2) != 0 ? r18Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = r18Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    r18Var.O(4);
                }
                if (r18Var.a() >= 24) {
                    String y = r18Var.y(9, StandardCharsets.UTF_8);
                    r18Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(r18Var.m());
                    int H4 = r18Var.H();
                    int H5 = r18Var.H();
                    ni7 a3 = ni7.a(H4);
                    ni7 a4 = ni7.a(H5);
                    oi7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new oi7(intBitsToFloat, a3, a4);
                    r18Var.O(2);
                    int D = r18Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    oi7Var = null;
                }
                long j13 = E;
                pn6 pn6Var = new pn6();
                bj7 bj7Var3 = new bj7();
                bj7Var3.a = bj7Var.a;
                bj7Var3.b = bj7Var.b;
                bj7Var3.c = bj7Var.c;
                bj7Var3.d = bj7Var.d;
                bj7Var3.e = bj7Var.e;
                bj7Var3.f = bj7Var.f;
                bj7Var3.g = bj7Var.g;
                pn6Var.d = bj7Var3;
                pn6Var.a = j13;
                pn6Var.b = i8;
                pn6Var.c = i7;
                bj7 bj7Var4 = (bj7) pn6Var.d;
                mv4Var = mv4Var3;
                if ((mv4Var.a != -1 || mv4Var.b == -1) && i8 != -1 && i7 != -1) {
                    mv4Var.a = i8;
                    mv4Var.b = i7;
                }
                if (oi7Var != null) {
                    z2 = false;
                    tg7Var = new tg7(oi7Var);
                } else {
                    z2 = false;
                    tg7Var = null;
                }
                this.m = tg7Var;
                ab3 ab3Var3 = (ab3) f84Var;
                long j14 = ab3Var3.d;
                ab3Var3.h(bj7Var.c, z2);
                long j15 = ab3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = pn6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = qm8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            dog.f("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        xs2Var = new ncg(j14, bj7Var4.c, a5, C, jArr);
                        tg7Var2 = this.l;
                        ab3 ab3Var2222 = (ab3) f84Var;
                        long j10222 = ab3Var2222.d;
                        if (tg7Var2 != null) {
                        }
                        vy9Var = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = vy9Var2;
                        this.i.d(vy9Var2.h());
                        this.h.I1(this.s);
                        tg7Var3 = this.l;
                        if (tg7Var3 == null) {
                        }
                        tg7Var3 = this.m;
                        vo4 vo4Var2222 = new vo4();
                        vo4Var2222.r = ch7.n("audio/mpeg");
                        vo4Var2222.s = ch7.n(bj7Var.b);
                        vo4Var2222.t = TLObject.FLAG_12;
                        vo4Var2222.M = bj7Var.e;
                        vo4Var2222.O = bj7Var.d;
                        vo4Var2222.Q = mv4Var.a;
                        vo4Var2222.R = mv4Var.b;
                        vo4Var2222.l = tg7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        dja.s(vo4Var2222, this.j);
                        this.p = ab3Var2222.d;
                    }
                    xs2Var = null;
                    tg7Var2 = this.l;
                    ab3 ab3Var22222 = (ab3) f84Var;
                    long j102222 = ab3Var22222.d;
                    if (tg7Var2 != null) {
                    }
                    vy9Var = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = vy9Var2;
                    this.i.d(vy9Var2.h());
                    this.h.I1(this.s);
                    tg7Var3 = this.l;
                    if (tg7Var3 == null) {
                    }
                    tg7Var3 = this.m;
                    vo4 vo4Var22222 = new vo4();
                    vo4Var22222.r = ch7.n("audio/mpeg");
                    vo4Var22222.s = ch7.n(bj7Var.b);
                    vo4Var22222.t = TLObject.FLAG_12;
                    vo4Var22222.M = bj7Var.e;
                    vo4Var22222.O = bj7Var.d;
                    vo4Var22222.Q = mv4Var.a;
                    vo4Var22222.R = mv4Var.b;
                    vo4Var22222.l = tg7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    dja.s(vo4Var22222, this.j);
                    this.p = ab3Var22222.d;
                } else {
                    long a6 = pn6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = bj7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = bj7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = r4i.a(j17, a6);
                        if (a7 != -2147483647) {
                            xs2Var = new xs2(j18, j14 + bj7Var4.c, a7, k1i.b(f3i.a(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            tg7Var2 = this.l;
                            ab3 ab3Var222222 = (ab3) f84Var;
                            long j1022222 = ab3Var222222.d;
                            if (tg7Var2 != null) {
                            }
                            vy9Var = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = vy9Var2;
                            this.i.d(vy9Var2.h());
                            this.h.I1(this.s);
                            tg7Var3 = this.l;
                            if (tg7Var3 == null) {
                            }
                            tg7Var3 = this.m;
                            vo4 vo4Var222222 = new vo4();
                            vo4Var222222.r = ch7.n("audio/mpeg");
                            vo4Var222222.s = ch7.n(bj7Var.b);
                            vo4Var222222.t = TLObject.FLAG_12;
                            vo4Var222222.M = bj7Var.e;
                            vo4Var222222.O = bj7Var.d;
                            vo4Var222222.Q = mv4Var.a;
                            vo4Var222222.R = mv4Var.b;
                            vo4Var222222.l = tg7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            dja.s(vo4Var222222, this.j);
                            this.p = ab3Var222222.d;
                        }
                    }
                    xs2Var = null;
                    tg7Var2 = this.l;
                    ab3 ab3Var2222222 = (ab3) f84Var;
                    long j10222222 = ab3Var2222222.d;
                    if (tg7Var2 != null) {
                    }
                    vy9Var = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = vy9Var2;
                    this.i.d(vy9Var2.h());
                    this.h.I1(this.s);
                    tg7Var3 = this.l;
                    if (tg7Var3 == null) {
                    }
                    tg7Var3 = this.m;
                    vo4 vo4Var2222222 = new vo4();
                    vo4Var2222222.r = ch7.n("audio/mpeg");
                    vo4Var2222222.s = ch7.n(bj7Var.b);
                    vo4Var2222222.t = TLObject.FLAG_12;
                    vo4Var2222222.M = bj7Var.e;
                    vo4Var2222222.O = bj7Var.d;
                    vo4Var2222222.Q = mv4Var.a;
                    vo4Var2222222.R = mv4Var.b;
                    vo4Var2222222.l = tg7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    dja.s(vo4Var2222222, this.j);
                    this.p = ab3Var2222222.d;
                }
            }
            if (r18Var.c >= 40) {
                r18Var.N(36);
                if (r18Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    bj7Var = bj7Var2;
                    m = r18Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (r18Var.a() >= 24) {
                    }
                    long j132 = E;
                    pn6 pn6Var2 = new pn6();
                    bj7 bj7Var32 = new bj7();
                    bj7Var32.a = bj7Var.a;
                    bj7Var32.b = bj7Var.b;
                    bj7Var32.c = bj7Var.c;
                    bj7Var32.d = bj7Var.d;
                    bj7Var32.e = bj7Var.e;
                    bj7Var32.f = bj7Var.f;
                    bj7Var32.g = bj7Var.g;
                    pn6Var2.d = bj7Var32;
                    pn6Var2.a = j132;
                    pn6Var2.b = i8;
                    pn6Var2.c = i7;
                    bj7 bj7Var42 = (bj7) pn6Var2.d;
                    mv4Var = mv4Var3;
                    if (mv4Var.a != -1) {
                    }
                    mv4Var.a = i8;
                    mv4Var.b = i7;
                    if (oi7Var != null) {
                    }
                    this.m = tg7Var;
                    ab3 ab3Var32 = (ab3) f84Var;
                    long j142 = ab3Var32.d;
                    ab3Var32.h(bj7Var.c, z2);
                    long j152 = ab3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            bj7Var = bj7Var2;
            m = r18Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (r18Var.a() >= 24) {
            }
            long j1322 = E;
            pn6 pn6Var22 = new pn6();
            bj7 bj7Var322 = new bj7();
            bj7Var322.a = bj7Var.a;
            bj7Var322.b = bj7Var.b;
            bj7Var322.c = bj7Var.c;
            bj7Var322.d = bj7Var.d;
            bj7Var322.e = bj7Var.e;
            bj7Var322.f = bj7Var.f;
            bj7Var322.g = bj7Var.g;
            pn6Var22.d = bj7Var322;
            pn6Var22.a = j1322;
            pn6Var22.b = i8;
            pn6Var22.c = i7;
            bj7 bj7Var422 = (bj7) pn6Var22.d;
            mv4Var = mv4Var3;
            if (mv4Var.a != -1) {
            }
            mv4Var.a = i8;
            mv4Var.b = i7;
            if (oi7Var != null) {
            }
            this.m = tg7Var;
            ab3 ab3Var322 = (ab3) f84Var;
            long j1422 = ab3Var322.d;
            ab3Var322.h(bj7Var.c, z2);
            long j1522 = ab3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            mv4Var = mv4Var3;
            bj7Var = bj7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((ab3) f84Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((ab3) f84Var).h(i21, false);
                    if (this.r != 0) {
                        ((ab3) f84Var).f = i4;
                        ab3 ab3Var4 = (ab3) f84Var;
                        if (i(ab3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                vy9 vy9Var3 = this.s;
                                if (vy9Var3 instanceof wq5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = mv4Var.a;
                                        if (i22 != i && (i3 = mv4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / bj7Var.d) + this.n;
                                            if (vy9Var3.h() != j4) {
                                                vy9 vy9Var4 = this.s;
                                                ((wq5) vy9Var4).d.c = j4;
                                                this.h.I1(vy9Var4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (vy9Var3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        r18 r18Var2 = this.c;
                        r18Var2.N(i4);
                        int m4 = r18Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (mog.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            bj7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.c(ab3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.c(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = bj7Var.c;
                            this.r = i23;
                            long j24 = ab3Var4.d + i23;
                            this.q = j24;
                            vy9 vy9Var5 = this.s;
                            if (vy9Var5 instanceof wq5) {
                                vq5 vq5Var = ((wq5) vy9Var5).d;
                                long j25 = (((this.o + bj7Var.g) * j) / bj7Var.d) + j22;
                                pe peVar = vq5Var.b;
                                int i24 = peVar.b;
                                if (i24 == 0 || j25 - peVar.s0(i24 - 1) >= 100000) {
                                    vq5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    pe peVar2 = vq5Var.b;
                                    int i25 = peVar2.b;
                                    if (i25 != 0 && j26 - peVar2.s0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        ab3Var4.h(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(f84Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / bj7Var.d), 1, bj7Var.c, 0, null);
                            this.o += bj7Var.g;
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
        f = this.j.f(f84Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // e84
    public final boolean c(f84 f84Var) {
        return j((ab3) f84Var, true);
    }

    @Override // e84
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        vy9 vy9Var = this.s;
        if (vy9Var instanceof wq5) {
            pe peVar = ((wq5) vy9Var).d.b;
            int i = peVar.b;
            if (i == 0 || j2 - peVar.s0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        this.h = g84Var;
        p8f D1 = g84Var.D1(0, 1);
        this.i = D1;
        this.j = D1;
        this.h.J0();
    }

    public final xs2 g(ab3 ab3Var) {
        r18 r18Var = this.c;
        ab3Var.j(r18Var.a, 0, 4, false);
        r18Var.N(0);
        int m = r18Var.m();
        bj7 bj7Var = this.d;
        bj7Var.a(m);
        return new xs2(ab3Var.c, ab3Var.d, bj7Var.f, bj7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        qy9 qy9Var = this.s;
        if ((qy9Var instanceof xs2) && ((ws2) qy9Var).d()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            xs2 xs2Var = (xs2) this.s;
            this.s = new xs2(this.q, xs2Var.b, xs2Var.e, xs2Var.c, xs2Var.g, false, xs2Var.i);
            g84 g84Var = this.h;
            g84Var.getClass();
            g84Var.I1(this.s);
            p8f p8fVar = this.i;
            p8fVar.getClass();
            p8fVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.k() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(ab3 ab3Var) {
        vy9 vy9Var = this.s;
        if (vy9Var != null) {
            long a = vy9Var.a();
            if (a != -1) {
            }
        }
        try {
            return !ab3Var.j(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(ab3 ab3Var, boolean z) {
        int i;
        int i2;
        int a;
        ab3Var.f = 0;
        if (ab3Var.d == 0) {
            int i3 = this.a;
            tg7 T = this.f.T(ab3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? gn5.c : null, 131072);
            this.l = T;
            if (T != null) {
                this.e.b(T);
            }
            i = (int) ab3Var.k();
            if (!z) {
                ab3Var.h(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(ab3Var)) {
                r18 r18Var = this.c;
                r18Var.N(0);
                int m = r18Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = mog.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    ab3Var.a(a - 4, false);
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
                        ab3Var.f = 0;
                        ab3Var.a(i + i6, false);
                    } else {
                        ab3Var.h(1, false);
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
            ab3Var.h(i + i5, false);
        } else {
            ab3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }

    public mi7(int i) {
        this(i, -9223372036854775807L);
    }
}
