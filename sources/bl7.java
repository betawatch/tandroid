// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bl7 implements w94 {
    public static final xi7 w = new xi7((byte) 1);
    public final int a;
    public final long b;
    public final h48 c;
    public final ql7 d;
    public final gx4 e;
    public final lh3 f;
    public final pq3 g;
    public y94 h;
    public m8f i;
    public m8f j;
    public int k;
    public ij7 l;
    public ij7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public f3a s;
    public boolean t;
    public boolean u;
    public long v;

    public bl7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new h48(10);
        this.d = new ql7();
        this.e = new gx4();
        this.n = -9223372036854775807L;
        this.f = new lh3((byte) 12);
        pq3 pq3Var = new pq3();
        this.g = pq3Var;
        this.j = pq3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (dp8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((ise) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
        gx4 gx4Var;
        ql7 ql7Var;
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
        dl7 dl7Var;
        boolean z2;
        ij7 ij7Var;
        int i9;
        f3a ut2Var;
        ij7 ij7Var2;
        f3a f3aVar;
        boolean z3;
        f3a f3aVar2;
        f3a ut2Var2;
        ij7 ij7Var3;
        gj7 gj7Var;
        gj7 gj7Var2;
        char c;
        long X;
        gx4 gx4Var2;
        int A;
        this.i.getClass();
        String str = pjf.a;
        int i10 = this.k;
        gx4 gx4Var3 = this.e;
        ql7 ql7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((ec3) x94Var, false);
            } catch (EOFException unused) {
                gx4Var = gx4Var3;
                ql7Var = ql7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            h48 h48Var = new h48(ql7Var2.c);
            j2 = 1;
            ((ec3) x94Var).f(h48Var.a, 0, ql7Var2.c, false);
            int i11 = ql7Var2.a & 1;
            byte b = ql7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (h48Var.c >= i12 + 4) {
                h48Var.N(i12);
                i6 = h48Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        ec3 ec3Var = (ec3) x94Var;
                        long j6 = ec3Var.c;
                        long j7 = ec3Var.d;
                        h48Var.O(6);
                        long j8 = j7 + ql7Var2.c;
                        long m2 = j8 + h48Var.m();
                        int m3 = h48Var.m();
                        if (m3 <= 0) {
                            gx4Var2 = gx4Var3;
                            ql7Var = ql7Var2;
                        } else {
                            gx4 gx4Var4 = gx4Var3;
                            long e0 = pjf.e0(ql7Var2.d, (m3 * ql7Var2.g) - 1);
                            int H = h48Var.H();
                            int H2 = h48Var.H();
                            int H3 = h48Var.H();
                            h48Var.O(2);
                            ql7Var = ql7Var2;
                            long j9 = j7 + ql7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                gx4Var2 = gx4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * e0) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = h48Var.A();
                                    } else if (H3 == 2) {
                                        A = h48Var.H();
                                    } else if (H3 == 3) {
                                        A = h48Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = h48Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    gx4Var4 = gx4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = qp8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        log.g("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = qp8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        log.g("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    ut2Var = new nkf(jArr4, jArr3, e0, j8, m2);
                                }
                            }
                            ec3Var.j(ql7Var.c, false);
                            gx4Var = gx4Var2;
                            ij7Var2 = this.l;
                            ec3 ec3Var2 = (ec3) x94Var;
                            long j10 = ec3Var2.d;
                            if (ij7Var2 != null) {
                            }
                            f3aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = f3aVar2;
                            this.i.d(f3aVar2.h());
                            this.h.S1(this.s);
                            ij7Var3 = this.l;
                            if (ij7Var3 == null) {
                            }
                            ij7Var3 = this.m;
                            pq4 pq4Var = new pq4();
                            pq4Var.r = rj7.n("audio/mpeg");
                            pq4Var.s = rj7.n(ql7Var.b);
                            pq4Var.t = TLObject.FLAG_12;
                            pq4Var.M = ql7Var.e;
                            pq4Var.O = ql7Var.d;
                            pq4Var.Q = gx4Var.a;
                            pq4Var.R = gx4Var.b;
                            pq4Var.l = ij7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            loa.t(pq4Var, this.j);
                            this.p = ec3Var2.d;
                        }
                        ut2Var = null;
                        ec3Var.j(ql7Var.c, false);
                        gx4Var = gx4Var2;
                        ij7Var2 = this.l;
                        ec3 ec3Var22 = (ec3) x94Var;
                        long j102 = ec3Var22.d;
                        if (ij7Var2 != null) {
                        }
                        f3aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = f3aVar2;
                        this.i.d(f3aVar2.h());
                        this.h.S1(this.s);
                        ij7Var3 = this.l;
                        if (ij7Var3 == null) {
                        }
                        ij7Var3 = this.m;
                        pq4 pq4Var2 = new pq4();
                        pq4Var2.r = rj7.n("audio/mpeg");
                        pq4Var2.s = rj7.n(ql7Var.b);
                        pq4Var2.t = TLObject.FLAG_12;
                        pq4Var2.M = ql7Var.e;
                        pq4Var2.O = ql7Var.d;
                        pq4Var2.Q = gx4Var.a;
                        pq4Var2.R = gx4Var.b;
                        pq4Var2.l = ij7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        loa.t(pq4Var2, this.j);
                        this.p = ec3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((ec3) x94Var).f = 0;
                        gx4Var = gx4Var3;
                        ql7Var = ql7Var2;
                        ut2Var = null;
                        ij7Var2 = this.l;
                        ec3 ec3Var222 = (ec3) x94Var;
                        long j1022 = ec3Var222.d;
                        if (ij7Var2 != null) {
                            gj7[] gj7VarArr = ij7Var2.a;
                            int length = gj7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    gj7Var = null;
                                    break;
                                }
                                gj7 gj7Var3 = gj7VarArr[i15];
                                if (ak7.class.isAssignableFrom(gj7Var3.getClass())) {
                                    gj7Var = (gj7) ak7.class.cast(gj7Var3);
                                }
                                gj7Var = null;
                                if (gj7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            ak7 ak7Var = (ak7) gj7Var;
                            if (ak7Var != null) {
                                int[] iArr = ak7Var.e;
                                gj7[] gj7VarArr2 = ij7Var2.a;
                                int length2 = gj7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        gj7Var2 = null;
                                        break;
                                    }
                                    gj7 gj7Var4 = gj7VarArr2[i16];
                                    if (ise.class.isAssignableFrom(gj7Var4.getClass())) {
                                        gj7Var2 = (gj7) ise.class.cast(gj7Var4);
                                    }
                                    gj7Var2 = null;
                                    if (gj7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                ise iseVar = (ise) gj7Var2;
                                if (iseVar == null) {
                                    X = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    X = pjf.X(Long.parseLong((String) iseVar.c.get(0)));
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
                                    long j12 = j1022 + ak7Var.c + iArr[i19];
                                    j11 += ak7Var.d + ak7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                f3aVar = new bk7(X, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (f3aVar == null) {
                                        if (ut2Var == null) {
                                            ut2Var = g(ec3Var222);
                                        }
                                        f3aVar = ut2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !f3aVar.d()) {
                                        ut2Var2 = new us5(f3aVar.h(), ec3Var222.d, f3aVar.b());
                                    } else if ((f3aVar instanceof ut2) || f3aVar.d() || (i1422 & 1) == 0) {
                                        f3aVar2 = f3aVar;
                                    } else {
                                        long h = f3aVar.h();
                                        long b2 = f3aVar.b() != -1 ? f3aVar.b() : ec3Var222.c;
                                        if (h == -9223372036854775807L || b2 == -1) {
                                            f3aVar2 = g(ec3Var222);
                                        } else {
                                            long c2 = f3aVar.c() != -1 ? f3aVar.c() : 0L;
                                            int a = o4i.a(b2 - c2, h);
                                            if (a == -2147483647) {
                                                f3aVar2 = g(ec3Var222);
                                            } else {
                                                ut2Var2 = new ut2(b2, c2, a, -1, false, true, h);
                                            }
                                        }
                                    }
                                    f3aVar2 = ut2Var2;
                                } else {
                                    f3aVar2 = new e3a(-9223372036854775807L);
                                }
                                this.s = f3aVar2;
                                this.i.d(f3aVar2.h());
                                this.h.S1(this.s);
                                ij7Var3 = this.l;
                                if (ij7Var3 == null && (i1422 & 8) == 0) {
                                    ij7 ij7Var4 = this.m;
                                    if (ij7Var4 != null) {
                                        ij7Var3 = ij7Var3.b(ij7Var4);
                                    }
                                } else {
                                    ij7Var3 = this.m;
                                }
                                pq4 pq4Var22 = new pq4();
                                pq4Var22.r = rj7.n("audio/mpeg");
                                pq4Var22.s = rj7.n(ql7Var.b);
                                pq4Var22.t = TLObject.FLAG_12;
                                pq4Var22.M = ql7Var.e;
                                pq4Var22.O = ql7Var.d;
                                pq4Var22.Q = gx4Var.a;
                                pq4Var22.R = gx4Var.b;
                                pq4Var22.l = ij7Var3;
                                if (this.s.g() != -2147483647) {
                                    pq4Var22.i = this.s.g();
                                }
                                loa.t(pq4Var22, this.j);
                                this.p = ec3Var222.d;
                            }
                        }
                        f3aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = f3aVar2;
                        this.i.d(f3aVar2.h());
                        this.h.S1(this.s);
                        ij7Var3 = this.l;
                        if (ij7Var3 == null) {
                        }
                        ij7Var3 = this.m;
                        pq4 pq4Var222 = new pq4();
                        pq4Var222.r = rj7.n("audio/mpeg");
                        pq4Var222.s = rj7.n(ql7Var.b);
                        pq4Var222.t = TLObject.FLAG_12;
                        pq4Var222.M = ql7Var.e;
                        pq4Var222.O = ql7Var.d;
                        pq4Var222.Q = gx4Var.a;
                        pq4Var222.R = gx4Var.b;
                        pq4Var222.l = ij7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        loa.t(pq4Var222, this.j);
                        this.p = ec3Var222.d;
                    }
                }
                ql7Var = ql7Var2;
                m = h48Var.m();
                int E = (m & 1) != 0 ? h48Var.E() : -1;
                long C = (m & 2) != 0 ? h48Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = h48Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    h48Var.O(4);
                }
                if (h48Var.a() >= 24) {
                    String y = h48Var.y(9, StandardCharsets.UTF_8);
                    h48Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(h48Var.m());
                    int H4 = h48Var.H();
                    int H5 = h48Var.H();
                    cl7 a2 = cl7.a(H4);
                    cl7 a3 = cl7.a(H5);
                    dl7Var = (intBitsToFloat <= 0.0f && a2 == null && a3 == null) ? null : new dl7(intBitsToFloat, a2, a3);
                    h48Var.O(2);
                    int D = h48Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    dl7Var = null;
                }
                long j13 = E;
                vp6 vp6Var = new vp6();
                ql7 ql7Var3 = new ql7();
                ql7Var3.a = ql7Var.a;
                ql7Var3.b = ql7Var.b;
                ql7Var3.c = ql7Var.c;
                ql7Var3.d = ql7Var.d;
                ql7Var3.e = ql7Var.e;
                ql7Var3.f = ql7Var.f;
                ql7Var3.g = ql7Var.g;
                vp6Var.d = ql7Var3;
                vp6Var.a = j13;
                vp6Var.b = i8;
                vp6Var.c = i7;
                ql7 ql7Var4 = (ql7) vp6Var.d;
                gx4Var = gx4Var3;
                if ((gx4Var.a != -1 || gx4Var.b == -1) && i8 != -1 && i7 != -1) {
                    gx4Var.a = i8;
                    gx4Var.b = i7;
                }
                if (dl7Var != null) {
                    z2 = false;
                    ij7Var = new ij7(dl7Var);
                } else {
                    z2 = false;
                    ij7Var = null;
                }
                this.m = ij7Var;
                ec3 ec3Var3 = (ec3) x94Var;
                long j14 = ec3Var3.d;
                ec3Var3.j(ql7Var.c, z2);
                long j15 = ec3Var3.c;
                if (i6 == 1483304551) {
                    long a4 = vp6Var.a();
                    if (a4 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = qp8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            log.f("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        ut2Var = new qcg(j14, ql7Var4.c, a4, C, jArr);
                        ij7Var2 = this.l;
                        ec3 ec3Var2222 = (ec3) x94Var;
                        long j10222 = ec3Var2222.d;
                        if (ij7Var2 != null) {
                        }
                        f3aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = f3aVar2;
                        this.i.d(f3aVar2.h());
                        this.h.S1(this.s);
                        ij7Var3 = this.l;
                        if (ij7Var3 == null) {
                        }
                        ij7Var3 = this.m;
                        pq4 pq4Var2222 = new pq4();
                        pq4Var2222.r = rj7.n("audio/mpeg");
                        pq4Var2222.s = rj7.n(ql7Var.b);
                        pq4Var2222.t = TLObject.FLAG_12;
                        pq4Var2222.M = ql7Var.e;
                        pq4Var2222.O = ql7Var.d;
                        pq4Var2222.Q = gx4Var.a;
                        pq4Var2222.R = gx4Var.b;
                        pq4Var2222.l = ij7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        loa.t(pq4Var2222, this.j);
                        this.p = ec3Var2222.d;
                    }
                    ut2Var = null;
                    ij7Var2 = this.l;
                    ec3 ec3Var22222 = (ec3) x94Var;
                    long j102222 = ec3Var22222.d;
                    if (ij7Var2 != null) {
                    }
                    f3aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = f3aVar2;
                    this.i.d(f3aVar2.h());
                    this.h.S1(this.s);
                    ij7Var3 = this.l;
                    if (ij7Var3 == null) {
                    }
                    ij7Var3 = this.m;
                    pq4 pq4Var22222 = new pq4();
                    pq4Var22222.r = rj7.n("audio/mpeg");
                    pq4Var22222.s = rj7.n(ql7Var.b);
                    pq4Var22222.t = TLObject.FLAG_12;
                    pq4Var22222.M = ql7Var.e;
                    pq4Var22222.O = ql7Var.d;
                    pq4Var22222.Q = gx4Var.a;
                    pq4Var22222.R = gx4Var.b;
                    pq4Var22222.l = ij7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    loa.t(pq4Var22222, this.j);
                    this.p = ec3Var22222.d;
                } else {
                    long a5 = vp6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = ql7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = ql7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a6 = o4i.a(j17, a5);
                        if (a6 != -2147483647) {
                            ut2Var = new ut2(j18, j14 + ql7Var4.c, a6, h1i.b(c3i.a(j17, j13, RoundingMode.HALF_UP)), false, true, a5);
                            ij7Var2 = this.l;
                            ec3 ec3Var222222 = (ec3) x94Var;
                            long j1022222 = ec3Var222222.d;
                            if (ij7Var2 != null) {
                            }
                            f3aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = f3aVar2;
                            this.i.d(f3aVar2.h());
                            this.h.S1(this.s);
                            ij7Var3 = this.l;
                            if (ij7Var3 == null) {
                            }
                            ij7Var3 = this.m;
                            pq4 pq4Var222222 = new pq4();
                            pq4Var222222.r = rj7.n("audio/mpeg");
                            pq4Var222222.s = rj7.n(ql7Var.b);
                            pq4Var222222.t = TLObject.FLAG_12;
                            pq4Var222222.M = ql7Var.e;
                            pq4Var222222.O = ql7Var.d;
                            pq4Var222222.Q = gx4Var.a;
                            pq4Var222222.R = gx4Var.b;
                            pq4Var222222.l = ij7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            loa.t(pq4Var222222, this.j);
                            this.p = ec3Var222222.d;
                        }
                    }
                    ut2Var = null;
                    ij7Var2 = this.l;
                    ec3 ec3Var2222222 = (ec3) x94Var;
                    long j10222222 = ec3Var2222222.d;
                    if (ij7Var2 != null) {
                    }
                    f3aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = f3aVar2;
                    this.i.d(f3aVar2.h());
                    this.h.S1(this.s);
                    ij7Var3 = this.l;
                    if (ij7Var3 == null) {
                    }
                    ij7Var3 = this.m;
                    pq4 pq4Var2222222 = new pq4();
                    pq4Var2222222.r = rj7.n("audio/mpeg");
                    pq4Var2222222.s = rj7.n(ql7Var.b);
                    pq4Var2222222.t = TLObject.FLAG_12;
                    pq4Var2222222.M = ql7Var.e;
                    pq4Var2222222.O = ql7Var.d;
                    pq4Var2222222.Q = gx4Var.a;
                    pq4Var2222222.R = gx4Var.b;
                    pq4Var2222222.l = ij7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    loa.t(pq4Var2222222, this.j);
                    this.p = ec3Var2222222.d;
                }
            }
            if (h48Var.c >= 40) {
                h48Var.N(36);
                if (h48Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    ql7Var = ql7Var2;
                    m = h48Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (h48Var.a() >= 24) {
                    }
                    long j132 = E;
                    vp6 vp6Var2 = new vp6();
                    ql7 ql7Var32 = new ql7();
                    ql7Var32.a = ql7Var.a;
                    ql7Var32.b = ql7Var.b;
                    ql7Var32.c = ql7Var.c;
                    ql7Var32.d = ql7Var.d;
                    ql7Var32.e = ql7Var.e;
                    ql7Var32.f = ql7Var.f;
                    ql7Var32.g = ql7Var.g;
                    vp6Var2.d = ql7Var32;
                    vp6Var2.a = j132;
                    vp6Var2.b = i8;
                    vp6Var2.c = i7;
                    ql7 ql7Var42 = (ql7) vp6Var2.d;
                    gx4Var = gx4Var3;
                    if (gx4Var.a != -1) {
                    }
                    gx4Var.a = i8;
                    gx4Var.b = i7;
                    if (dl7Var != null) {
                    }
                    this.m = ij7Var;
                    ec3 ec3Var32 = (ec3) x94Var;
                    long j142 = ec3Var32.d;
                    ec3Var32.j(ql7Var.c, z2);
                    long j152 = ec3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            ql7Var = ql7Var2;
            m = h48Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (h48Var.a() >= 24) {
            }
            long j1322 = E;
            vp6 vp6Var22 = new vp6();
            ql7 ql7Var322 = new ql7();
            ql7Var322.a = ql7Var.a;
            ql7Var322.b = ql7Var.b;
            ql7Var322.c = ql7Var.c;
            ql7Var322.d = ql7Var.d;
            ql7Var322.e = ql7Var.e;
            ql7Var322.f = ql7Var.f;
            ql7Var322.g = ql7Var.g;
            vp6Var22.d = ql7Var322;
            vp6Var22.a = j1322;
            vp6Var22.b = i8;
            vp6Var22.c = i7;
            ql7 ql7Var422 = (ql7) vp6Var22.d;
            gx4Var = gx4Var3;
            if (gx4Var.a != -1) {
            }
            gx4Var.a = i8;
            gx4Var.b = i7;
            if (dl7Var != null) {
            }
            this.m = ij7Var;
            ec3 ec3Var322 = (ec3) x94Var;
            long j1422 = ec3Var322.d;
            ec3Var322.j(ql7Var.c, z2);
            long j1522 = ec3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            gx4Var = gx4Var3;
            ql7Var = ql7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((ec3) x94Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((ec3) x94Var).j(i21, false);
                    if (this.r != 0) {
                        ((ec3) x94Var).f = i4;
                        ec3 ec3Var4 = (ec3) x94Var;
                        if (i(ec3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                f3a f3aVar3 = this.s;
                                if (f3aVar3 instanceof us5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = gx4Var.a;
                                        if (i22 != i && (i3 = gx4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / ql7Var.d) + this.n;
                                            if (f3aVar3.h() != j4) {
                                                f3a f3aVar4 = this.s;
                                                ((us5) f3aVar4).d.c = j4;
                                                this.h.S1(f3aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (f3aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        h48 h48Var2 = this.c;
                        h48Var2.N(i4);
                        int m4 = h48Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (tog.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            ql7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.a(ec3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.a(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = ql7Var.c;
                            this.r = i23;
                            long j24 = ec3Var4.d + i23;
                            this.q = j24;
                            f3a f3aVar5 = this.s;
                            if (f3aVar5 instanceof us5) {
                                ts5 ts5Var = ((us5) f3aVar5).d;
                                long j25 = (((this.o + ql7Var.g) * j) / ql7Var.d) + j22;
                                pe peVar = ts5Var.b;
                                int i24 = peVar.b;
                                if (i24 == 0 || j25 - peVar.G(i24 - 1) >= 100000) {
                                    ts5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    pe peVar2 = ts5Var.b;
                                    int i25 = peVar2.b;
                                    if (i25 != 0 && j26 - peVar2.G(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        ec3Var4.j(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(x94Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / ql7Var.d), 1, ql7Var.c, 0, null);
                            this.o += ql7Var.g;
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
        f = this.j.f(x94Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // w94
    public final boolean c(x94 x94Var) {
        return j((ec3) x94Var, true);
    }

    @Override // w94
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        f3a f3aVar = this.s;
        if (f3aVar instanceof us5) {
            pe peVar = ((us5) f3aVar).d.b;
            int i = peVar.b;
            if (i == 0 || j2 - peVar.G(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // w94
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        this.h = y94Var;
        m8f D1 = y94Var.D1(0, 1);
        this.i = D1;
        this.j = D1;
        this.h.O0();
    }

    public final ut2 g(ec3 ec3Var) {
        h48 h48Var = this.c;
        ec3Var.f(h48Var.a, 0, 4, false);
        h48Var.N(0);
        int m = h48Var.m();
        ql7 ql7Var = this.d;
        ql7Var.a(m);
        return new ut2(ec3Var.c, ec3Var.d, ql7Var.f, ql7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof ut2) && ((tt2) obj).d()) {
            long j = this.q;
            if (j == -1 || j == this.s.b()) {
                return;
            }
            ut2 ut2Var = (ut2) this.s;
            this.s = new ut2(this.q, ut2Var.b, ut2Var.e, ut2Var.c, ut2Var.g, false, ut2Var.i);
            y94 y94Var = this.h;
            y94Var.getClass();
            y94Var.S1(this.s);
            m8f m8fVar = this.i;
            m8fVar.getClass();
            m8fVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.i() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(ec3 ec3Var) {
        f3a f3aVar = this.s;
        if (f3aVar != null) {
            long b = f3aVar.b();
            if (b != -1) {
            }
        }
        try {
            return !ec3Var.f(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(ec3 ec3Var, boolean z) {
        int i;
        int i2;
        int a;
        ec3Var.f = 0;
        if (ec3Var.d == 0) {
            int i3 = this.a;
            ij7 E0 = this.f.E0(ec3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? ep5.c : null, 131072);
            this.l = E0;
            if (E0 != null) {
                this.e.b(E0);
            }
            i = (int) ec3Var.i();
            if (!z) {
                ec3Var.j(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(ec3Var)) {
                h48 h48Var = this.c;
                h48Var.N(0);
                int m = h48Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = tog.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    ec3Var.a(a - 4, false);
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
                        ec3Var.f = 0;
                        ec3Var.a(i + i6, false);
                    } else {
                        ec3Var.j(1, false);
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
            ec3Var.j(i + i5, false);
        } else {
            ec3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }

    public bl7(int i) {
        this(i, -9223372036854775807L);
    }
}
