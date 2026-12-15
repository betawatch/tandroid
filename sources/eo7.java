// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class eo7 implements cb4 {
    public static final j57 w = new j57((byte) 27);
    public final int a;
    public final long b;
    public final t68 c;
    public final qo7 d;
    public final uy4 e;
    public final w64 f;
    public final pr3 g;
    public eb4 h;
    public fcc i;
    public fcc j;
    public int k;
    public lm7 l;
    public lm7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public d8a s;
    public boolean t;
    public boolean u;
    public long v;

    public eo7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new t68(10);
        this.d = new qo7();
        this.e = new uy4();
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
    
        if (qs8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((pvb) r10).a.equals("TLEN") == false) goto L152;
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
        uy4 uy4Var;
        qo7 qo7Var;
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
        go7 go7Var;
        boolean z2;
        lm7 lm7Var;
        int i9;
        d8a aw2Var;
        lm7 lm7Var2;
        d8a d8aVar;
        boolean z3;
        d8a d8aVar2;
        d8a aw2Var2;
        lm7 lm7Var3;
        jm7 jm7Var;
        jm7 jm7Var2;
        char c;
        long T;
        uy4 uy4Var2;
        int A;
        this.i.getClass();
        String str = pmc.a;
        int i10 = this.k;
        uy4 uy4Var3 = this.e;
        qo7 qo7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((yd3) db4Var, false);
            } catch (EOFException unused) {
                uy4Var = uy4Var3;
                qo7Var = qo7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            t68 t68Var = new t68(qo7Var2.c);
            j2 = 1;
            ((yd3) db4Var).f(t68Var.a, 0, qo7Var2.c, false);
            int i11 = qo7Var2.a & 1;
            byte b = qo7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (t68Var.c >= i12 + 4) {
                t68Var.N(i12);
                i6 = t68Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        yd3 yd3Var = (yd3) db4Var;
                        long j6 = yd3Var.c;
                        long j7 = yd3Var.d;
                        t68Var.O(6);
                        long j8 = j7 + qo7Var2.c;
                        long m2 = j8 + t68Var.m();
                        int m3 = t68Var.m();
                        if (m3 <= 0) {
                            uy4Var2 = uy4Var3;
                            qo7Var = qo7Var2;
                        } else {
                            uy4 uy4Var4 = uy4Var3;
                            long Z = pmc.Z(qo7Var2.d, (m3 * qo7Var2.g) - 1);
                            int H = t68Var.H();
                            int H2 = t68Var.H();
                            int H3 = t68Var.H();
                            t68Var.O(2);
                            qo7Var = qo7Var2;
                            long j9 = j7 + qo7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                uy4Var2 = uy4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = t68Var.A();
                                    } else if (H3 == 2) {
                                        A = t68Var.H();
                                    } else if (H3 == 3) {
                                        A = t68Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = t68Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    uy4Var4 = uy4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = dt8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        lqd.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = dt8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        lqd.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    aw2Var = new onc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            yd3Var.l(qo7Var.c, false);
                            uy4Var = uy4Var2;
                            lm7Var2 = this.l;
                            yd3 yd3Var2 = (yd3) db4Var;
                            long j10 = yd3Var2.d;
                            if (lm7Var2 != null) {
                            }
                            d8aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = d8aVar2;
                            this.i.d(d8aVar2.h());
                            this.h.w0(this.s);
                            lm7Var3 = this.l;
                            if (lm7Var3 == null) {
                            }
                            lm7Var3 = this.m;
                            hs4 hs4Var = new hs4();
                            hs4Var.r = um7.n("audio/mpeg");
                            hs4Var.s = um7.n(qo7Var.b);
                            hs4Var.t = TLObject.FLAG_12;
                            hs4Var.M = qo7Var.e;
                            hs4Var.O = qo7Var.d;
                            hs4Var.Q = uy4Var.a;
                            hs4Var.R = uy4Var.b;
                            hs4Var.l = lm7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            l4c.v(hs4Var, this.j);
                            this.p = yd3Var2.d;
                        }
                        aw2Var = null;
                        yd3Var.l(qo7Var.c, false);
                        uy4Var = uy4Var2;
                        lm7Var2 = this.l;
                        yd3 yd3Var22 = (yd3) db4Var;
                        long j102 = yd3Var22.d;
                        if (lm7Var2 != null) {
                        }
                        d8aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = d8aVar2;
                        this.i.d(d8aVar2.h());
                        this.h.w0(this.s);
                        lm7Var3 = this.l;
                        if (lm7Var3 == null) {
                        }
                        lm7Var3 = this.m;
                        hs4 hs4Var2 = new hs4();
                        hs4Var2.r = um7.n("audio/mpeg");
                        hs4Var2.s = um7.n(qo7Var.b);
                        hs4Var2.t = TLObject.FLAG_12;
                        hs4Var2.M = qo7Var.e;
                        hs4Var2.O = qo7Var.d;
                        hs4Var2.Q = uy4Var.a;
                        hs4Var2.R = uy4Var.b;
                        hs4Var2.l = lm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        l4c.v(hs4Var2, this.j);
                        this.p = yd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((yd3) db4Var).f = 0;
                        uy4Var = uy4Var3;
                        qo7Var = qo7Var2;
                        aw2Var = null;
                        lm7Var2 = this.l;
                        yd3 yd3Var222 = (yd3) db4Var;
                        long j1022 = yd3Var222.d;
                        if (lm7Var2 != null) {
                            jm7[] jm7VarArr = lm7Var2.a;
                            int length = jm7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    jm7Var = null;
                                    break;
                                }
                                jm7 jm7Var3 = jm7VarArr[i15];
                                if (dn7.class.isAssignableFrom(jm7Var3.getClass())) {
                                    jm7Var = (jm7) dn7.class.cast(jm7Var3);
                                }
                                jm7Var = null;
                                if (jm7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            dn7 dn7Var = (dn7) jm7Var;
                            if (dn7Var != null) {
                                int[] iArr = dn7Var.e;
                                jm7[] jm7VarArr2 = lm7Var2.a;
                                int length2 = jm7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        jm7Var2 = null;
                                        break;
                                    }
                                    jm7 jm7Var4 = jm7VarArr2[i16];
                                    if (pvb.class.isAssignableFrom(jm7Var4.getClass())) {
                                        jm7Var2 = (jm7) pvb.class.cast(jm7Var4);
                                    }
                                    jm7Var2 = null;
                                    if (jm7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                pvb pvbVar = (pvb) jm7Var2;
                                if (pvbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = pmc.T(Long.parseLong((String) pvbVar.c.get(0)));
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
                                    long j12 = j1022 + dn7Var.c + iArr[i19];
                                    j11 += dn7Var.d + dn7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                d8aVar = new en7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (d8aVar == null) {
                                        if (aw2Var == null) {
                                            aw2Var = g(yd3Var222);
                                        }
                                        d8aVar = aw2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !d8aVar.d()) {
                                        aw2Var2 = new wv5(d8aVar.h(), yd3Var222.d, d8aVar.a());
                                    } else if ((d8aVar instanceof aw2) || d8aVar.d() || (i1422 & 1) == 0) {
                                        d8aVar2 = d8aVar;
                                    } else {
                                        long h = d8aVar.h();
                                        long a = d8aVar.a() != -1 ? d8aVar.a() : yd3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            d8aVar2 = g(yd3Var222);
                                        } else {
                                            long b2 = d8aVar.b() != -1 ? d8aVar.b() : 0L;
                                            int a2 = o5f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                d8aVar2 = g(yd3Var222);
                                            } else {
                                                aw2Var2 = new aw2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    d8aVar2 = aw2Var2;
                                } else {
                                    d8aVar2 = new c8a(-9223372036854775807L);
                                }
                                this.s = d8aVar2;
                                this.i.d(d8aVar2.h());
                                this.h.w0(this.s);
                                lm7Var3 = this.l;
                                if (lm7Var3 == null && (i1422 & 8) == 0) {
                                    lm7 lm7Var4 = this.m;
                                    if (lm7Var4 != null) {
                                        lm7Var3 = lm7Var3.b(lm7Var4);
                                    }
                                } else {
                                    lm7Var3 = this.m;
                                }
                                hs4 hs4Var22 = new hs4();
                                hs4Var22.r = um7.n("audio/mpeg");
                                hs4Var22.s = um7.n(qo7Var.b);
                                hs4Var22.t = TLObject.FLAG_12;
                                hs4Var22.M = qo7Var.e;
                                hs4Var22.O = qo7Var.d;
                                hs4Var22.Q = uy4Var.a;
                                hs4Var22.R = uy4Var.b;
                                hs4Var22.l = lm7Var3;
                                if (this.s.g() != -2147483647) {
                                    hs4Var22.i = this.s.g();
                                }
                                l4c.v(hs4Var22, this.j);
                                this.p = yd3Var222.d;
                            }
                        }
                        d8aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = d8aVar2;
                        this.i.d(d8aVar2.h());
                        this.h.w0(this.s);
                        lm7Var3 = this.l;
                        if (lm7Var3 == null) {
                        }
                        lm7Var3 = this.m;
                        hs4 hs4Var222 = new hs4();
                        hs4Var222.r = um7.n("audio/mpeg");
                        hs4Var222.s = um7.n(qo7Var.b);
                        hs4Var222.t = TLObject.FLAG_12;
                        hs4Var222.M = qo7Var.e;
                        hs4Var222.O = qo7Var.d;
                        hs4Var222.Q = uy4Var.a;
                        hs4Var222.R = uy4Var.b;
                        hs4Var222.l = lm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        l4c.v(hs4Var222, this.j);
                        this.p = yd3Var222.d;
                    }
                }
                qo7Var = qo7Var2;
                m = t68Var.m();
                int E = (m & 1) != 0 ? t68Var.E() : -1;
                long C = (m & 2) != 0 ? t68Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = t68Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    t68Var.O(4);
                }
                if (t68Var.a() >= 24) {
                    String y = t68Var.y(9, StandardCharsets.UTF_8);
                    t68Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(t68Var.m());
                    int H4 = t68Var.H();
                    int H5 = t68Var.H();
                    fo7 a3 = fo7.a(H4);
                    fo7 a4 = fo7.a(H5);
                    go7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new go7(intBitsToFloat, a3, a4);
                    t68Var.O(2);
                    int D = t68Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    go7Var = null;
                }
                long j13 = E;
                is6 is6Var = new is6();
                qo7 qo7Var3 = new qo7();
                qo7Var3.a = qo7Var.a;
                qo7Var3.b = qo7Var.b;
                qo7Var3.c = qo7Var.c;
                qo7Var3.d = qo7Var.d;
                qo7Var3.e = qo7Var.e;
                qo7Var3.f = qo7Var.f;
                qo7Var3.g = qo7Var.g;
                is6Var.d = qo7Var3;
                is6Var.a = j13;
                is6Var.b = i8;
                is6Var.c = i7;
                qo7 qo7Var4 = (qo7) is6Var.d;
                uy4Var = uy4Var3;
                if ((uy4Var.a != -1 || uy4Var.b == -1) && i8 != -1 && i7 != -1) {
                    uy4Var.a = i8;
                    uy4Var.b = i7;
                }
                if (go7Var != null) {
                    z2 = false;
                    lm7Var = new lm7(go7Var);
                } else {
                    z2 = false;
                    lm7Var = null;
                }
                this.m = lm7Var;
                yd3 yd3Var3 = (yd3) db4Var;
                long j14 = yd3Var3.d;
                yd3Var3.l(qo7Var.c, z2);
                long j15 = yd3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = is6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = dt8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            lqd.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        aw2Var = new ped(j14, qo7Var4.c, a5, C, jArr);
                        lm7Var2 = this.l;
                        yd3 yd3Var2222 = (yd3) db4Var;
                        long j10222 = yd3Var2222.d;
                        if (lm7Var2 != null) {
                        }
                        d8aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = d8aVar2;
                        this.i.d(d8aVar2.h());
                        this.h.w0(this.s);
                        lm7Var3 = this.l;
                        if (lm7Var3 == null) {
                        }
                        lm7Var3 = this.m;
                        hs4 hs4Var2222 = new hs4();
                        hs4Var2222.r = um7.n("audio/mpeg");
                        hs4Var2222.s = um7.n(qo7Var.b);
                        hs4Var2222.t = TLObject.FLAG_12;
                        hs4Var2222.M = qo7Var.e;
                        hs4Var2222.O = qo7Var.d;
                        hs4Var2222.Q = uy4Var.a;
                        hs4Var2222.R = uy4Var.b;
                        hs4Var2222.l = lm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        l4c.v(hs4Var2222, this.j);
                        this.p = yd3Var2222.d;
                    }
                    aw2Var = null;
                    lm7Var2 = this.l;
                    yd3 yd3Var22222 = (yd3) db4Var;
                    long j102222 = yd3Var22222.d;
                    if (lm7Var2 != null) {
                    }
                    d8aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = d8aVar2;
                    this.i.d(d8aVar2.h());
                    this.h.w0(this.s);
                    lm7Var3 = this.l;
                    if (lm7Var3 == null) {
                    }
                    lm7Var3 = this.m;
                    hs4 hs4Var22222 = new hs4();
                    hs4Var22222.r = um7.n("audio/mpeg");
                    hs4Var22222.s = um7.n(qo7Var.b);
                    hs4Var22222.t = TLObject.FLAG_12;
                    hs4Var22222.M = qo7Var.e;
                    hs4Var22222.O = qo7Var.d;
                    hs4Var22222.Q = uy4Var.a;
                    hs4Var22222.R = uy4Var.b;
                    hs4Var22222.l = lm7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    l4c.v(hs4Var22222, this.j);
                    this.p = yd3Var22222.d;
                } else {
                    long a6 = is6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = qo7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = qo7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = o5f.a(j17, a6);
                        if (a7 != -2147483647) {
                            aw2Var = new aw2(j18, j14 + qo7Var4.c, a7, h1f.b(e4f.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            lm7Var2 = this.l;
                            yd3 yd3Var222222 = (yd3) db4Var;
                            long j1022222 = yd3Var222222.d;
                            if (lm7Var2 != null) {
                            }
                            d8aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = d8aVar2;
                            this.i.d(d8aVar2.h());
                            this.h.w0(this.s);
                            lm7Var3 = this.l;
                            if (lm7Var3 == null) {
                            }
                            lm7Var3 = this.m;
                            hs4 hs4Var222222 = new hs4();
                            hs4Var222222.r = um7.n("audio/mpeg");
                            hs4Var222222.s = um7.n(qo7Var.b);
                            hs4Var222222.t = TLObject.FLAG_12;
                            hs4Var222222.M = qo7Var.e;
                            hs4Var222222.O = qo7Var.d;
                            hs4Var222222.Q = uy4Var.a;
                            hs4Var222222.R = uy4Var.b;
                            hs4Var222222.l = lm7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            l4c.v(hs4Var222222, this.j);
                            this.p = yd3Var222222.d;
                        }
                    }
                    aw2Var = null;
                    lm7Var2 = this.l;
                    yd3 yd3Var2222222 = (yd3) db4Var;
                    long j10222222 = yd3Var2222222.d;
                    if (lm7Var2 != null) {
                    }
                    d8aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = d8aVar2;
                    this.i.d(d8aVar2.h());
                    this.h.w0(this.s);
                    lm7Var3 = this.l;
                    if (lm7Var3 == null) {
                    }
                    lm7Var3 = this.m;
                    hs4 hs4Var2222222 = new hs4();
                    hs4Var2222222.r = um7.n("audio/mpeg");
                    hs4Var2222222.s = um7.n(qo7Var.b);
                    hs4Var2222222.t = TLObject.FLAG_12;
                    hs4Var2222222.M = qo7Var.e;
                    hs4Var2222222.O = qo7Var.d;
                    hs4Var2222222.Q = uy4Var.a;
                    hs4Var2222222.R = uy4Var.b;
                    hs4Var2222222.l = lm7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    l4c.v(hs4Var2222222, this.j);
                    this.p = yd3Var2222222.d;
                }
            }
            if (t68Var.c >= 40) {
                t68Var.N(36);
                if (t68Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    qo7Var = qo7Var2;
                    m = t68Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (t68Var.a() >= 24) {
                    }
                    long j132 = E;
                    is6 is6Var2 = new is6();
                    qo7 qo7Var32 = new qo7();
                    qo7Var32.a = qo7Var.a;
                    qo7Var32.b = qo7Var.b;
                    qo7Var32.c = qo7Var.c;
                    qo7Var32.d = qo7Var.d;
                    qo7Var32.e = qo7Var.e;
                    qo7Var32.f = qo7Var.f;
                    qo7Var32.g = qo7Var.g;
                    is6Var2.d = qo7Var32;
                    is6Var2.a = j132;
                    is6Var2.b = i8;
                    is6Var2.c = i7;
                    qo7 qo7Var42 = (qo7) is6Var2.d;
                    uy4Var = uy4Var3;
                    if (uy4Var.a != -1) {
                    }
                    uy4Var.a = i8;
                    uy4Var.b = i7;
                    if (go7Var != null) {
                    }
                    this.m = lm7Var;
                    yd3 yd3Var32 = (yd3) db4Var;
                    long j142 = yd3Var32.d;
                    yd3Var32.l(qo7Var.c, z2);
                    long j152 = yd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            qo7Var = qo7Var2;
            m = t68Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (t68Var.a() >= 24) {
            }
            long j1322 = E;
            is6 is6Var22 = new is6();
            qo7 qo7Var322 = new qo7();
            qo7Var322.a = qo7Var.a;
            qo7Var322.b = qo7Var.b;
            qo7Var322.c = qo7Var.c;
            qo7Var322.d = qo7Var.d;
            qo7Var322.e = qo7Var.e;
            qo7Var322.f = qo7Var.f;
            qo7Var322.g = qo7Var.g;
            is6Var22.d = qo7Var322;
            is6Var22.a = j1322;
            is6Var22.b = i8;
            is6Var22.c = i7;
            qo7 qo7Var422 = (qo7) is6Var22.d;
            uy4Var = uy4Var3;
            if (uy4Var.a != -1) {
            }
            uy4Var.a = i8;
            uy4Var.b = i7;
            if (go7Var != null) {
            }
            this.m = lm7Var;
            yd3 yd3Var322 = (yd3) db4Var;
            long j1422 = yd3Var322.d;
            yd3Var322.l(qo7Var.c, z2);
            long j1522 = yd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            uy4Var = uy4Var3;
            qo7Var = qo7Var2;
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
                                d8a d8aVar3 = this.s;
                                if (d8aVar3 instanceof wv5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = uy4Var.a;
                                        if (i22 != i && (i3 = uy4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / qo7Var.d) + this.n;
                                            if (d8aVar3.h() != j4) {
                                                d8a d8aVar4 = this.s;
                                                ((wv5) d8aVar4).d.c = j4;
                                                this.h.w0(d8aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (d8aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        t68 t68Var2 = this.c;
                        t68Var2.N(i4);
                        int m4 = t68Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (sqd.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            qo7Var.a(m4);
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
                            int i23 = qo7Var.c;
                            this.r = i23;
                            long j24 = yd3Var4.d + i23;
                            this.q = j24;
                            d8a d8aVar5 = this.s;
                            if (d8aVar5 instanceof wv5) {
                                vv5 vv5Var = ((wv5) d8aVar5).d;
                                long j25 = (((this.o + qo7Var.g) * j) / qo7Var.d) + j22;
                                qd qdVar = vv5Var.b;
                                int i24 = qdVar.b;
                                if (i24 == 0 || j25 - qdVar.g0(i24 - 1) >= 100000) {
                                    vv5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    qd qdVar2 = vv5Var.b;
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
                            this.j.a(this.n + ((this.o * j) / qo7Var.d), 1, qo7Var.c, 0, null);
                            this.o += qo7Var.g;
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
        d8a d8aVar = this.s;
        if (d8aVar instanceof wv5) {
            qd qdVar = ((wv5) d8aVar).d.b;
            int i = qdVar.b;
            if (i == 0 || j2 - qdVar.g0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // cb4
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.h = eb4Var;
        fcc m0 = eb4Var.m0(0, 1);
        this.i = m0;
        this.j = m0;
        this.h.C();
    }

    public final aw2 g(yd3 yd3Var) {
        t68 t68Var = this.c;
        yd3Var.f(t68Var.a, 0, 4, false);
        t68Var.N(0);
        int m = t68Var.m();
        qo7 qo7Var = this.d;
        qo7Var.a(m);
        return new aw2(yd3Var.c, yd3Var.d, qo7Var.f, qo7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        y7a y7aVar = this.s;
        if ((y7aVar instanceof aw2) && ((zv2) y7aVar).d()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            aw2 aw2Var = (aw2) this.s;
            this.s = new aw2(this.q, aw2Var.b, aw2Var.e, aw2Var.c, aw2Var.g, false, aw2Var.i);
            eb4 eb4Var = this.h;
            eb4Var.getClass();
            eb4Var.w0(this.s);
            fcc fccVar = this.i;
            fccVar.getClass();
            fccVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.g() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(yd3 yd3Var) {
        d8a d8aVar = this.s;
        if (d8aVar != null) {
            long a = d8aVar.a();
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
            lm7 p0 = this.f.p0(yd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? gs5.c : null, 131072);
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
                t68 t68Var = this.c;
                t68Var.N(0);
                int m = t68Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = sqd.a(m)) != -1) {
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

    public eo7(int i) {
        this(i, -9223372036854775807L);
    }
}
