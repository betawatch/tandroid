// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dn7 implements la4 {
    public static final k47 w = new k47((byte) 26);
    public final int a;
    public final long b;
    public final o58 c;
    public final pn7 d;
    public final dy4 e;
    public final av4 f;
    public final yq3 g;
    public na4 h;
    public dac i;
    public dac j;
    public int k;
    public kl7 l;
    public kl7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public v6a s;
    public boolean t;
    public boolean u;
    public long v;

    public dn7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new o58(10);
        this.d = new pn7();
        this.e = new dy4();
        this.n = -9223372036854775807L;
        this.f = new av4((byte) 6);
        yq3 yq3Var = new yq3();
        this.g = yq3Var;
        this.j = yq3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (mr8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((stb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ma4 ma4Var, e31 e31Var) {
        dy4 dy4Var;
        pn7 pn7Var;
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
        fn7 fn7Var;
        boolean z2;
        kl7 kl7Var;
        int i9;
        v6a ov2Var;
        kl7 kl7Var2;
        v6a v6aVar;
        boolean z3;
        v6a v6aVar2;
        v6a ov2Var2;
        kl7 kl7Var3;
        il7 il7Var;
        il7 il7Var2;
        char c;
        long T;
        dy4 dy4Var2;
        int A;
        this.i.getClass();
        String str = nkc.a;
        int i10 = this.k;
        dy4 dy4Var3 = this.e;
        pn7 pn7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((kd3) ma4Var, false);
            } catch (EOFException unused) {
                dy4Var = dy4Var3;
                pn7Var = pn7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            o58 o58Var = new o58(pn7Var2.c);
            j2 = 1;
            ((kd3) ma4Var).d(o58Var.a, 0, pn7Var2.c, false);
            int i11 = pn7Var2.a & 1;
            byte b = pn7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (o58Var.c >= i12 + 4) {
                o58Var.N(i12);
                i6 = o58Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        kd3 kd3Var = (kd3) ma4Var;
                        long j6 = kd3Var.c;
                        long j7 = kd3Var.d;
                        o58Var.O(6);
                        long j8 = j7 + pn7Var2.c;
                        long m2 = j8 + o58Var.m();
                        int m3 = o58Var.m();
                        if (m3 <= 0) {
                            dy4Var2 = dy4Var3;
                            pn7Var = pn7Var2;
                        } else {
                            dy4 dy4Var4 = dy4Var3;
                            long Z = nkc.Z(pn7Var2.d, (m3 * pn7Var2.g) - 1);
                            int H = o58Var.H();
                            int H2 = o58Var.H();
                            int H3 = o58Var.H();
                            o58Var.O(2);
                            pn7Var = pn7Var2;
                            long j9 = j7 + pn7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                dy4Var2 = dy4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = o58Var.A();
                                    } else if (H3 == 2) {
                                        A = o58Var.H();
                                    } else if (H3 == 3) {
                                        A = o58Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = o58Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    dy4Var4 = dy4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = zr8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        hod.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = zr8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        hod.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    ov2Var = new mlc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            kd3Var.l(pn7Var.c, false);
                            dy4Var = dy4Var2;
                            kl7Var2 = this.l;
                            kd3 kd3Var2 = (kd3) ma4Var;
                            long j10 = kd3Var2.d;
                            if (kl7Var2 != null) {
                            }
                            v6aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = v6aVar2;
                            this.i.d(v6aVar2.h());
                            this.h.Q0(this.s);
                            kl7Var3 = this.l;
                            if (kl7Var3 == null) {
                            }
                            kl7Var3 = this.m;
                            rr4 rr4Var = new rr4();
                            rr4Var.r = tl7.n("audio/mpeg");
                            rr4Var.s = tl7.n(pn7Var.b);
                            rr4Var.t = TLObject.FLAG_12;
                            rr4Var.M = pn7Var.e;
                            rr4Var.O = pn7Var.d;
                            rr4Var.Q = dy4Var.a;
                            rr4Var.R = dy4Var.b;
                            rr4Var.l = kl7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            gwb.v(rr4Var, this.j);
                            this.p = kd3Var2.d;
                        }
                        ov2Var = null;
                        kd3Var.l(pn7Var.c, false);
                        dy4Var = dy4Var2;
                        kl7Var2 = this.l;
                        kd3 kd3Var22 = (kd3) ma4Var;
                        long j102 = kd3Var22.d;
                        if (kl7Var2 != null) {
                        }
                        v6aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = v6aVar2;
                        this.i.d(v6aVar2.h());
                        this.h.Q0(this.s);
                        kl7Var3 = this.l;
                        if (kl7Var3 == null) {
                        }
                        kl7Var3 = this.m;
                        rr4 rr4Var2 = new rr4();
                        rr4Var2.r = tl7.n("audio/mpeg");
                        rr4Var2.s = tl7.n(pn7Var.b);
                        rr4Var2.t = TLObject.FLAG_12;
                        rr4Var2.M = pn7Var.e;
                        rr4Var2.O = pn7Var.d;
                        rr4Var2.Q = dy4Var.a;
                        rr4Var2.R = dy4Var.b;
                        rr4Var2.l = kl7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        gwb.v(rr4Var2, this.j);
                        this.p = kd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((kd3) ma4Var).f = 0;
                        dy4Var = dy4Var3;
                        pn7Var = pn7Var2;
                        ov2Var = null;
                        kl7Var2 = this.l;
                        kd3 kd3Var222 = (kd3) ma4Var;
                        long j1022 = kd3Var222.d;
                        if (kl7Var2 != null) {
                            il7[] il7VarArr = kl7Var2.a;
                            int length = il7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    il7Var = null;
                                    break;
                                }
                                il7 il7Var3 = il7VarArr[i15];
                                if (cm7.class.isAssignableFrom(il7Var3.getClass())) {
                                    il7Var = (il7) cm7.class.cast(il7Var3);
                                }
                                il7Var = null;
                                if (il7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            cm7 cm7Var = (cm7) il7Var;
                            if (cm7Var != null) {
                                int[] iArr = cm7Var.e;
                                il7[] il7VarArr2 = kl7Var2.a;
                                int length2 = il7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        il7Var2 = null;
                                        break;
                                    }
                                    il7 il7Var4 = il7VarArr2[i16];
                                    if (stb.class.isAssignableFrom(il7Var4.getClass())) {
                                        il7Var2 = (il7) stb.class.cast(il7Var4);
                                    }
                                    il7Var2 = null;
                                    if (il7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                stb stbVar = (stb) il7Var2;
                                if (stbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = nkc.T(Long.parseLong((String) stbVar.c.get(0)));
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
                                    long j12 = j1022 + cm7Var.c + iArr[i19];
                                    j11 += cm7Var.d + cm7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                v6aVar = new dm7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (v6aVar == null) {
                                        if (ov2Var == null) {
                                            ov2Var = g(kd3Var222);
                                        }
                                        v6aVar = ov2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !v6aVar.c()) {
                                        ov2Var2 = new yu5(v6aVar.h(), kd3Var222.d, v6aVar.a());
                                    } else if ((v6aVar instanceof ov2) || v6aVar.c() || (i1422 & 1) == 0) {
                                        v6aVar2 = v6aVar;
                                    } else {
                                        long h = v6aVar.h();
                                        long a = v6aVar.a() != -1 ? v6aVar.a() : kd3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            v6aVar2 = g(kd3Var222);
                                        } else {
                                            long b2 = v6aVar.b() != -1 ? v6aVar.b() : 0L;
                                            int a2 = f3f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                v6aVar2 = g(kd3Var222);
                                            } else {
                                                ov2Var2 = new ov2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    v6aVar2 = ov2Var2;
                                } else {
                                    v6aVar2 = new u6a(-9223372036854775807L);
                                }
                                this.s = v6aVar2;
                                this.i.d(v6aVar2.h());
                                this.h.Q0(this.s);
                                kl7Var3 = this.l;
                                if (kl7Var3 == null && (i1422 & 8) == 0) {
                                    kl7 kl7Var4 = this.m;
                                    if (kl7Var4 != null) {
                                        kl7Var3 = kl7Var3.b(kl7Var4);
                                    }
                                } else {
                                    kl7Var3 = this.m;
                                }
                                rr4 rr4Var22 = new rr4();
                                rr4Var22.r = tl7.n("audio/mpeg");
                                rr4Var22.s = tl7.n(pn7Var.b);
                                rr4Var22.t = TLObject.FLAG_12;
                                rr4Var22.M = pn7Var.e;
                                rr4Var22.O = pn7Var.d;
                                rr4Var22.Q = dy4Var.a;
                                rr4Var22.R = dy4Var.b;
                                rr4Var22.l = kl7Var3;
                                if (this.s.g() != -2147483647) {
                                    rr4Var22.i = this.s.g();
                                }
                                gwb.v(rr4Var22, this.j);
                                this.p = kd3Var222.d;
                            }
                        }
                        v6aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = v6aVar2;
                        this.i.d(v6aVar2.h());
                        this.h.Q0(this.s);
                        kl7Var3 = this.l;
                        if (kl7Var3 == null) {
                        }
                        kl7Var3 = this.m;
                        rr4 rr4Var222 = new rr4();
                        rr4Var222.r = tl7.n("audio/mpeg");
                        rr4Var222.s = tl7.n(pn7Var.b);
                        rr4Var222.t = TLObject.FLAG_12;
                        rr4Var222.M = pn7Var.e;
                        rr4Var222.O = pn7Var.d;
                        rr4Var222.Q = dy4Var.a;
                        rr4Var222.R = dy4Var.b;
                        rr4Var222.l = kl7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        gwb.v(rr4Var222, this.j);
                        this.p = kd3Var222.d;
                    }
                }
                pn7Var = pn7Var2;
                m = o58Var.m();
                int E = (m & 1) != 0 ? o58Var.E() : -1;
                long C = (m & 2) != 0 ? o58Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = o58Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    o58Var.O(4);
                }
                if (o58Var.a() >= 24) {
                    String y = o58Var.y(9, StandardCharsets.UTF_8);
                    o58Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(o58Var.m());
                    int H4 = o58Var.H();
                    int H5 = o58Var.H();
                    en7 a3 = en7.a(H4);
                    en7 a4 = en7.a(H5);
                    fn7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new fn7(intBitsToFloat, a3, a4);
                    o58Var.O(2);
                    int D = o58Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    fn7Var = null;
                }
                long j13 = E;
                lr6 lr6Var = new lr6();
                pn7 pn7Var3 = new pn7();
                pn7Var3.a = pn7Var.a;
                pn7Var3.b = pn7Var.b;
                pn7Var3.c = pn7Var.c;
                pn7Var3.d = pn7Var.d;
                pn7Var3.e = pn7Var.e;
                pn7Var3.f = pn7Var.f;
                pn7Var3.g = pn7Var.g;
                lr6Var.d = pn7Var3;
                lr6Var.a = j13;
                lr6Var.b = i8;
                lr6Var.c = i7;
                pn7 pn7Var4 = (pn7) lr6Var.d;
                dy4Var = dy4Var3;
                if ((dy4Var.a != -1 || dy4Var.b == -1) && i8 != -1 && i7 != -1) {
                    dy4Var.a = i8;
                    dy4Var.b = i7;
                }
                if (fn7Var != null) {
                    z2 = false;
                    kl7Var = new kl7(fn7Var);
                } else {
                    z2 = false;
                    kl7Var = null;
                }
                this.m = kl7Var;
                kd3 kd3Var3 = (kd3) ma4Var;
                long j14 = kd3Var3.d;
                kd3Var3.l(pn7Var.c, z2);
                long j15 = kd3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = lr6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = zr8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            hod.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        ov2Var = new lcd(j14, pn7Var4.c, a5, C, jArr);
                        kl7Var2 = this.l;
                        kd3 kd3Var2222 = (kd3) ma4Var;
                        long j10222 = kd3Var2222.d;
                        if (kl7Var2 != null) {
                        }
                        v6aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = v6aVar2;
                        this.i.d(v6aVar2.h());
                        this.h.Q0(this.s);
                        kl7Var3 = this.l;
                        if (kl7Var3 == null) {
                        }
                        kl7Var3 = this.m;
                        rr4 rr4Var2222 = new rr4();
                        rr4Var2222.r = tl7.n("audio/mpeg");
                        rr4Var2222.s = tl7.n(pn7Var.b);
                        rr4Var2222.t = TLObject.FLAG_12;
                        rr4Var2222.M = pn7Var.e;
                        rr4Var2222.O = pn7Var.d;
                        rr4Var2222.Q = dy4Var.a;
                        rr4Var2222.R = dy4Var.b;
                        rr4Var2222.l = kl7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        gwb.v(rr4Var2222, this.j);
                        this.p = kd3Var2222.d;
                    }
                    ov2Var = null;
                    kl7Var2 = this.l;
                    kd3 kd3Var22222 = (kd3) ma4Var;
                    long j102222 = kd3Var22222.d;
                    if (kl7Var2 != null) {
                    }
                    v6aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = v6aVar2;
                    this.i.d(v6aVar2.h());
                    this.h.Q0(this.s);
                    kl7Var3 = this.l;
                    if (kl7Var3 == null) {
                    }
                    kl7Var3 = this.m;
                    rr4 rr4Var22222 = new rr4();
                    rr4Var22222.r = tl7.n("audio/mpeg");
                    rr4Var22222.s = tl7.n(pn7Var.b);
                    rr4Var22222.t = TLObject.FLAG_12;
                    rr4Var22222.M = pn7Var.e;
                    rr4Var22222.O = pn7Var.d;
                    rr4Var22222.Q = dy4Var.a;
                    rr4Var22222.R = dy4Var.b;
                    rr4Var22222.l = kl7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    gwb.v(rr4Var22222, this.j);
                    this.p = kd3Var22222.d;
                } else {
                    long a6 = lr6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = pn7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = pn7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = f3f.a(j17, a6);
                        if (a7 != -2147483647) {
                            ov2Var = new ov2(j18, j14 + pn7Var4.c, a7, aze.b(w1f.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            kl7Var2 = this.l;
                            kd3 kd3Var222222 = (kd3) ma4Var;
                            long j1022222 = kd3Var222222.d;
                            if (kl7Var2 != null) {
                            }
                            v6aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = v6aVar2;
                            this.i.d(v6aVar2.h());
                            this.h.Q0(this.s);
                            kl7Var3 = this.l;
                            if (kl7Var3 == null) {
                            }
                            kl7Var3 = this.m;
                            rr4 rr4Var222222 = new rr4();
                            rr4Var222222.r = tl7.n("audio/mpeg");
                            rr4Var222222.s = tl7.n(pn7Var.b);
                            rr4Var222222.t = TLObject.FLAG_12;
                            rr4Var222222.M = pn7Var.e;
                            rr4Var222222.O = pn7Var.d;
                            rr4Var222222.Q = dy4Var.a;
                            rr4Var222222.R = dy4Var.b;
                            rr4Var222222.l = kl7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            gwb.v(rr4Var222222, this.j);
                            this.p = kd3Var222222.d;
                        }
                    }
                    ov2Var = null;
                    kl7Var2 = this.l;
                    kd3 kd3Var2222222 = (kd3) ma4Var;
                    long j10222222 = kd3Var2222222.d;
                    if (kl7Var2 != null) {
                    }
                    v6aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = v6aVar2;
                    this.i.d(v6aVar2.h());
                    this.h.Q0(this.s);
                    kl7Var3 = this.l;
                    if (kl7Var3 == null) {
                    }
                    kl7Var3 = this.m;
                    rr4 rr4Var2222222 = new rr4();
                    rr4Var2222222.r = tl7.n("audio/mpeg");
                    rr4Var2222222.s = tl7.n(pn7Var.b);
                    rr4Var2222222.t = TLObject.FLAG_12;
                    rr4Var2222222.M = pn7Var.e;
                    rr4Var2222222.O = pn7Var.d;
                    rr4Var2222222.Q = dy4Var.a;
                    rr4Var2222222.R = dy4Var.b;
                    rr4Var2222222.l = kl7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    gwb.v(rr4Var2222222, this.j);
                    this.p = kd3Var2222222.d;
                }
            }
            if (o58Var.c >= 40) {
                o58Var.N(36);
                if (o58Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    pn7Var = pn7Var2;
                    m = o58Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (o58Var.a() >= 24) {
                    }
                    long j132 = E;
                    lr6 lr6Var2 = new lr6();
                    pn7 pn7Var32 = new pn7();
                    pn7Var32.a = pn7Var.a;
                    pn7Var32.b = pn7Var.b;
                    pn7Var32.c = pn7Var.c;
                    pn7Var32.d = pn7Var.d;
                    pn7Var32.e = pn7Var.e;
                    pn7Var32.f = pn7Var.f;
                    pn7Var32.g = pn7Var.g;
                    lr6Var2.d = pn7Var32;
                    lr6Var2.a = j132;
                    lr6Var2.b = i8;
                    lr6Var2.c = i7;
                    pn7 pn7Var42 = (pn7) lr6Var2.d;
                    dy4Var = dy4Var3;
                    if (dy4Var.a != -1) {
                    }
                    dy4Var.a = i8;
                    dy4Var.b = i7;
                    if (fn7Var != null) {
                    }
                    this.m = kl7Var;
                    kd3 kd3Var32 = (kd3) ma4Var;
                    long j142 = kd3Var32.d;
                    kd3Var32.l(pn7Var.c, z2);
                    long j152 = kd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            pn7Var = pn7Var2;
            m = o58Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (o58Var.a() >= 24) {
            }
            long j1322 = E;
            lr6 lr6Var22 = new lr6();
            pn7 pn7Var322 = new pn7();
            pn7Var322.a = pn7Var.a;
            pn7Var322.b = pn7Var.b;
            pn7Var322.c = pn7Var.c;
            pn7Var322.d = pn7Var.d;
            pn7Var322.e = pn7Var.e;
            pn7Var322.f = pn7Var.f;
            pn7Var322.g = pn7Var.g;
            lr6Var22.d = pn7Var322;
            lr6Var22.a = j1322;
            lr6Var22.b = i8;
            lr6Var22.c = i7;
            pn7 pn7Var422 = (pn7) lr6Var22.d;
            dy4Var = dy4Var3;
            if (dy4Var.a != -1) {
            }
            dy4Var.a = i8;
            dy4Var.b = i7;
            if (fn7Var != null) {
            }
            this.m = kl7Var;
            kd3 kd3Var322 = (kd3) ma4Var;
            long j1422 = kd3Var322.d;
            kd3Var322.l(pn7Var.c, z2);
            long j1522 = kd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            dy4Var = dy4Var3;
            pn7Var = pn7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((kd3) ma4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((kd3) ma4Var).l(i21, false);
                    if (this.r != 0) {
                        ((kd3) ma4Var).f = i4;
                        kd3 kd3Var4 = (kd3) ma4Var;
                        if (i(kd3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                v6a v6aVar3 = this.s;
                                if (v6aVar3 instanceof yu5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = dy4Var.a;
                                        if (i22 != i && (i3 = dy4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / pn7Var.d) + this.n;
                                            if (v6aVar3.h() != j4) {
                                                v6a v6aVar4 = this.s;
                                                ((yu5) v6aVar4).d.c = j4;
                                                this.h.Q0(v6aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (v6aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        o58 o58Var2 = this.c;
                        o58Var2.N(i4);
                        int m4 = o58Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (ood.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            pn7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.e(kd3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.e(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = pn7Var.c;
                            this.r = i23;
                            long j24 = kd3Var4.d + i23;
                            this.q = j24;
                            v6a v6aVar5 = this.s;
                            if (v6aVar5 instanceof yu5) {
                                xu5 xu5Var = ((yu5) v6aVar5).d;
                                long j25 = (((this.o + pn7Var.g) * j) / pn7Var.d) + j22;
                                pd pdVar = xu5Var.b;
                                int i24 = pdVar.b;
                                if (i24 == 0 || j25 - pdVar.i0(i24 - 1) >= 100000) {
                                    xu5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    pd pdVar2 = xu5Var.b;
                                    int i25 = pdVar2.b;
                                    if (i25 != 0 && j26 - pdVar2.i0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        kd3Var4.l(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(ma4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / pn7Var.d), 1, pn7Var.c, 0, null);
                            this.o += pn7Var.g;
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
        f = this.j.f(ma4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        return j((kd3) ma4Var, true);
    }

    @Override // la4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        v6a v6aVar = this.s;
        if (v6aVar instanceof yu5) {
            pd pdVar = ((yu5) v6aVar).d.b;
            int i = pdVar.b;
            if (i == 0 || j2 - pdVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.h = na4Var;
        dac o0 = na4Var.o0(0, 1);
        this.i = o0;
        this.j = o0;
        this.h.B();
    }

    public final ov2 g(kd3 kd3Var) {
        o58 o58Var = this.c;
        kd3Var.d(o58Var.a, 0, 4, false);
        o58Var.N(0);
        int m = o58Var.m();
        pn7 pn7Var = this.d;
        pn7Var.a(m);
        return new ov2(kd3Var.c, kd3Var.d, pn7Var.f, pn7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof ov2) && ((nv2) obj).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            ov2 ov2Var = (ov2) this.s;
            this.s = new ov2(this.q, ov2Var.b, ov2Var.e, ov2Var.c, ov2Var.g, false, ov2Var.i);
            na4 na4Var = this.h;
            na4Var.getClass();
            na4Var.Q0(this.s);
            dac dacVar = this.i;
            dacVar.getClass();
            dacVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.f() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(kd3 kd3Var) {
        v6a v6aVar = this.s;
        if (v6aVar != null) {
            long a = v6aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !kd3Var.d(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(kd3 kd3Var, boolean z) {
        int i;
        int i2;
        int a;
        kd3Var.f = 0;
        if (kd3Var.d == 0) {
            int i3 = this.a;
            kl7 Y = this.f.Y(kd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? ir5.c : null, 131072);
            this.l = Y;
            if (Y != null) {
                this.e.b(Y);
            }
            i = (int) kd3Var.f();
            if (!z) {
                kd3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(kd3Var)) {
                o58 o58Var = this.c;
                o58Var.N(0);
                int m = o58Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = ood.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    kd3Var.a(a - 4, false);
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
                        kd3Var.f = 0;
                        kd3Var.a(i + i6, false);
                    } else {
                        kd3Var.l(1, false);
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
            kd3Var.l(i + i5, false);
        } else {
            kd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }

    public dn7(int i) {
        this(i, -9223372036854775807L);
    }
}
