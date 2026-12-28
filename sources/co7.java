// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class co7 implements wb4 {
    public static final yl7 w = new yl7((byte) 1);
    public final int a;
    public final long b;
    public final z68 c;
    public final ro7 d;
    public final vz4 e;
    public final bf3 f;
    public final es3 g;
    public yb4 h;
    public axe i;
    public axe j;
    public int k;
    public jm7 l;
    public jm7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public l7a s;
    public boolean t;
    public boolean u;
    public long v;

    public co7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new z68(10);
        this.d = new ro7();
        this.e = new vz4();
        this.n = -9223372036854775807L;
        this.f = new bf3((byte) 13);
        es3 es3Var = new es3();
        this.g = es3Var;
        this.j = es3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (is8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((kge) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
        vz4 vz4Var;
        ro7 ro7Var;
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
        eo7 eo7Var;
        boolean z2;
        jm7 jm7Var;
        int i9;
        l7a iv2Var;
        jm7 jm7Var2;
        l7a l7aVar;
        boolean z3;
        l7a l7aVar2;
        l7a iv2Var2;
        jm7 jm7Var3;
        hm7 hm7Var;
        hm7 hm7Var2;
        char c;
        long X;
        vz4 vz4Var2;
        int A;
        this.i.getClass();
        String str = t7f.a;
        int i10 = this.k;
        vz4 vz4Var3 = this.e;
        ro7 ro7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((sd3) xb4Var, false);
            } catch (EOFException unused) {
                vz4Var = vz4Var3;
                ro7Var = ro7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            z68 z68Var = new z68(ro7Var2.c);
            j2 = 1;
            ((sd3) xb4Var).i(z68Var.a, 0, ro7Var2.c, false);
            int i11 = ro7Var2.a & 1;
            byte b = ro7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (z68Var.c >= i12 + 4) {
                z68Var.N(i12);
                i6 = z68Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        sd3 sd3Var = (sd3) xb4Var;
                        long j6 = sd3Var.c;
                        long j7 = sd3Var.d;
                        z68Var.O(6);
                        long j8 = j7 + ro7Var2.c;
                        long m2 = j8 + z68Var.m();
                        int m3 = z68Var.m();
                        if (m3 <= 0) {
                            vz4Var2 = vz4Var3;
                            ro7Var = ro7Var2;
                        } else {
                            vz4 vz4Var4 = vz4Var3;
                            long e0 = t7f.e0(ro7Var2.d, (m3 * ro7Var2.g) - 1);
                            int H = z68Var.H();
                            int H2 = z68Var.H();
                            int H3 = z68Var.H();
                            z68Var.O(2);
                            ro7Var = ro7Var2;
                            long j9 = j7 + ro7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                vz4Var2 = vz4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * e0) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = z68Var.A();
                                    } else if (H3 == 2) {
                                        A = z68Var.H();
                                    } else if (H3 == 3) {
                                        A = z68Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = z68Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    vz4Var4 = vz4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = vs8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        cdg.g("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = vs8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        cdg.g("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    iv2Var = new s8f(jArr4, jArr3, e0, j8, m2);
                                }
                            }
                            sd3Var.h(ro7Var.c, false);
                            vz4Var = vz4Var2;
                            jm7Var2 = this.l;
                            sd3 sd3Var2 = (sd3) xb4Var;
                            long j10 = sd3Var2.d;
                            if (jm7Var2 != null) {
                            }
                            l7aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = l7aVar2;
                            this.i.d(l7aVar2.h());
                            this.h.Z0(this.s);
                            jm7Var3 = this.l;
                            if (jm7Var3 == null) {
                            }
                            jm7Var3 = this.m;
                            ct4 ct4Var = new ct4();
                            ct4Var.r = sm7.n("audio/mpeg");
                            ct4Var.s = sm7.n(ro7Var.b);
                            ct4Var.t = TLObject.FLAG_12;
                            ct4Var.M = ro7Var.e;
                            ct4Var.O = ro7Var.d;
                            ct4Var.Q = vz4Var.a;
                            ct4Var.R = vz4Var.b;
                            ct4Var.l = jm7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            emb.u(ct4Var, this.j);
                            this.p = sd3Var2.d;
                        }
                        iv2Var = null;
                        sd3Var.h(ro7Var.c, false);
                        vz4Var = vz4Var2;
                        jm7Var2 = this.l;
                        sd3 sd3Var22 = (sd3) xb4Var;
                        long j102 = sd3Var22.d;
                        if (jm7Var2 != null) {
                        }
                        l7aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = l7aVar2;
                        this.i.d(l7aVar2.h());
                        this.h.Z0(this.s);
                        jm7Var3 = this.l;
                        if (jm7Var3 == null) {
                        }
                        jm7Var3 = this.m;
                        ct4 ct4Var2 = new ct4();
                        ct4Var2.r = sm7.n("audio/mpeg");
                        ct4Var2.s = sm7.n(ro7Var.b);
                        ct4Var2.t = TLObject.FLAG_12;
                        ct4Var2.M = ro7Var.e;
                        ct4Var2.O = ro7Var.d;
                        ct4Var2.Q = vz4Var.a;
                        ct4Var2.R = vz4Var.b;
                        ct4Var2.l = jm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        emb.u(ct4Var2, this.j);
                        this.p = sd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((sd3) xb4Var).f = 0;
                        vz4Var = vz4Var3;
                        ro7Var = ro7Var2;
                        iv2Var = null;
                        jm7Var2 = this.l;
                        sd3 sd3Var222 = (sd3) xb4Var;
                        long j1022 = sd3Var222.d;
                        if (jm7Var2 != null) {
                            hm7[] hm7VarArr = jm7Var2.a;
                            int length = hm7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    hm7Var = null;
                                    break;
                                }
                                hm7 hm7Var3 = hm7VarArr[i15];
                                if (bn7.class.isAssignableFrom(hm7Var3.getClass())) {
                                    hm7Var = (hm7) bn7.class.cast(hm7Var3);
                                }
                                hm7Var = null;
                                if (hm7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            bn7 bn7Var = (bn7) hm7Var;
                            if (bn7Var != null) {
                                int[] iArr = bn7Var.e;
                                hm7[] hm7VarArr2 = jm7Var2.a;
                                int length2 = hm7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        hm7Var2 = null;
                                        break;
                                    }
                                    hm7 hm7Var4 = hm7VarArr2[i16];
                                    if (kge.class.isAssignableFrom(hm7Var4.getClass())) {
                                        hm7Var2 = (hm7) kge.class.cast(hm7Var4);
                                    }
                                    hm7Var2 = null;
                                    if (hm7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                kge kgeVar = (kge) hm7Var2;
                                if (kgeVar == null) {
                                    X = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    X = t7f.X(Long.parseLong((String) kgeVar.c.get(0)));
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
                                    long j12 = j1022 + bn7Var.c + iArr[i19];
                                    j11 += bn7Var.d + bn7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                l7aVar = new cn7(X, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (l7aVar == null) {
                                        if (iv2Var == null) {
                                            iv2Var = g(sd3Var222);
                                        }
                                        l7aVar = iv2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !l7aVar.d()) {
                                        iv2Var2 = new cw5(l7aVar.h(), sd3Var222.d, l7aVar.a());
                                    } else if ((l7aVar instanceof iv2) || l7aVar.d() || (i1422 & 1) == 0) {
                                        l7aVar2 = l7aVar;
                                    } else {
                                        long h = l7aVar.h();
                                        long a = l7aVar.a() != -1 ? l7aVar.a() : sd3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            l7aVar2 = g(sd3Var222);
                                        } else {
                                            long c2 = l7aVar.c() != -1 ? l7aVar.c() : 0L;
                                            int a2 = rsh.a(a - c2, h);
                                            if (a2 == -2147483647) {
                                                l7aVar2 = g(sd3Var222);
                                            } else {
                                                iv2Var2 = new iv2(a, c2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    l7aVar2 = iv2Var2;
                                } else {
                                    l7aVar2 = new k7a(-9223372036854775807L);
                                }
                                this.s = l7aVar2;
                                this.i.d(l7aVar2.h());
                                this.h.Z0(this.s);
                                jm7Var3 = this.l;
                                if (jm7Var3 == null && (i1422 & 8) == 0) {
                                    jm7 jm7Var4 = this.m;
                                    if (jm7Var4 != null) {
                                        jm7Var3 = jm7Var3.b(jm7Var4);
                                    }
                                } else {
                                    jm7Var3 = this.m;
                                }
                                ct4 ct4Var22 = new ct4();
                                ct4Var22.r = sm7.n("audio/mpeg");
                                ct4Var22.s = sm7.n(ro7Var.b);
                                ct4Var22.t = TLObject.FLAG_12;
                                ct4Var22.M = ro7Var.e;
                                ct4Var22.O = ro7Var.d;
                                ct4Var22.Q = vz4Var.a;
                                ct4Var22.R = vz4Var.b;
                                ct4Var22.l = jm7Var3;
                                if (this.s.g() != -2147483647) {
                                    ct4Var22.i = this.s.g();
                                }
                                emb.u(ct4Var22, this.j);
                                this.p = sd3Var222.d;
                            }
                        }
                        l7aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = l7aVar2;
                        this.i.d(l7aVar2.h());
                        this.h.Z0(this.s);
                        jm7Var3 = this.l;
                        if (jm7Var3 == null) {
                        }
                        jm7Var3 = this.m;
                        ct4 ct4Var222 = new ct4();
                        ct4Var222.r = sm7.n("audio/mpeg");
                        ct4Var222.s = sm7.n(ro7Var.b);
                        ct4Var222.t = TLObject.FLAG_12;
                        ct4Var222.M = ro7Var.e;
                        ct4Var222.O = ro7Var.d;
                        ct4Var222.Q = vz4Var.a;
                        ct4Var222.R = vz4Var.b;
                        ct4Var222.l = jm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        emb.u(ct4Var222, this.j);
                        this.p = sd3Var222.d;
                    }
                }
                ro7Var = ro7Var2;
                m = z68Var.m();
                int E = (m & 1) != 0 ? z68Var.E() : -1;
                long C = (m & 2) != 0 ? z68Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = z68Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    z68Var.O(4);
                }
                if (z68Var.a() >= 24) {
                    String y = z68Var.y(9, StandardCharsets.UTF_8);
                    z68Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(z68Var.m());
                    int H4 = z68Var.H();
                    int H5 = z68Var.H();
                    do7 a3 = do7.a(H4);
                    do7 a4 = do7.a(H5);
                    eo7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new eo7(intBitsToFloat, a3, a4);
                    z68Var.O(2);
                    int D = z68Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    eo7Var = null;
                }
                long j13 = E;
                js6 js6Var = new js6();
                ro7 ro7Var3 = new ro7();
                ro7Var3.a = ro7Var.a;
                ro7Var3.b = ro7Var.b;
                ro7Var3.c = ro7Var.c;
                ro7Var3.d = ro7Var.d;
                ro7Var3.e = ro7Var.e;
                ro7Var3.f = ro7Var.f;
                ro7Var3.g = ro7Var.g;
                js6Var.d = ro7Var3;
                js6Var.a = j13;
                js6Var.b = i8;
                js6Var.c = i7;
                ro7 ro7Var4 = (ro7) js6Var.d;
                vz4Var = vz4Var3;
                if ((vz4Var.a != -1 || vz4Var.b == -1) && i8 != -1 && i7 != -1) {
                    vz4Var.a = i8;
                    vz4Var.b = i7;
                }
                if (eo7Var != null) {
                    z2 = false;
                    jm7Var = new jm7(eo7Var);
                } else {
                    z2 = false;
                    jm7Var = null;
                }
                this.m = jm7Var;
                sd3 sd3Var3 = (sd3) xb4Var;
                long j14 = sd3Var3.d;
                sd3Var3.h(ro7Var.c, z2);
                long j15 = sd3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = js6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = vs8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            cdg.f("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        iv2Var = new g1g(j14, ro7Var4.c, a5, C, jArr);
                        jm7Var2 = this.l;
                        sd3 sd3Var2222 = (sd3) xb4Var;
                        long j10222 = sd3Var2222.d;
                        if (jm7Var2 != null) {
                        }
                        l7aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = l7aVar2;
                        this.i.d(l7aVar2.h());
                        this.h.Z0(this.s);
                        jm7Var3 = this.l;
                        if (jm7Var3 == null) {
                        }
                        jm7Var3 = this.m;
                        ct4 ct4Var2222 = new ct4();
                        ct4Var2222.r = sm7.n("audio/mpeg");
                        ct4Var2222.s = sm7.n(ro7Var.b);
                        ct4Var2222.t = TLObject.FLAG_12;
                        ct4Var2222.M = ro7Var.e;
                        ct4Var2222.O = ro7Var.d;
                        ct4Var2222.Q = vz4Var.a;
                        ct4Var2222.R = vz4Var.b;
                        ct4Var2222.l = jm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        emb.u(ct4Var2222, this.j);
                        this.p = sd3Var2222.d;
                    }
                    iv2Var = null;
                    jm7Var2 = this.l;
                    sd3 sd3Var22222 = (sd3) xb4Var;
                    long j102222 = sd3Var22222.d;
                    if (jm7Var2 != null) {
                    }
                    l7aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = l7aVar2;
                    this.i.d(l7aVar2.h());
                    this.h.Z0(this.s);
                    jm7Var3 = this.l;
                    if (jm7Var3 == null) {
                    }
                    jm7Var3 = this.m;
                    ct4 ct4Var22222 = new ct4();
                    ct4Var22222.r = sm7.n("audio/mpeg");
                    ct4Var22222.s = sm7.n(ro7Var.b);
                    ct4Var22222.t = TLObject.FLAG_12;
                    ct4Var22222.M = ro7Var.e;
                    ct4Var22222.O = ro7Var.d;
                    ct4Var22222.Q = vz4Var.a;
                    ct4Var22222.R = vz4Var.b;
                    ct4Var22222.l = jm7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    emb.u(ct4Var22222, this.j);
                    this.p = sd3Var22222.d;
                } else {
                    long a6 = js6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = ro7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = ro7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = rsh.a(j17, a6);
                        if (a7 != -2147483647) {
                            iv2Var = new iv2(j18, j14 + ro7Var4.c, a7, eph.b(erh.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            jm7Var2 = this.l;
                            sd3 sd3Var222222 = (sd3) xb4Var;
                            long j1022222 = sd3Var222222.d;
                            if (jm7Var2 != null) {
                            }
                            l7aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = l7aVar2;
                            this.i.d(l7aVar2.h());
                            this.h.Z0(this.s);
                            jm7Var3 = this.l;
                            if (jm7Var3 == null) {
                            }
                            jm7Var3 = this.m;
                            ct4 ct4Var222222 = new ct4();
                            ct4Var222222.r = sm7.n("audio/mpeg");
                            ct4Var222222.s = sm7.n(ro7Var.b);
                            ct4Var222222.t = TLObject.FLAG_12;
                            ct4Var222222.M = ro7Var.e;
                            ct4Var222222.O = ro7Var.d;
                            ct4Var222222.Q = vz4Var.a;
                            ct4Var222222.R = vz4Var.b;
                            ct4Var222222.l = jm7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            emb.u(ct4Var222222, this.j);
                            this.p = sd3Var222222.d;
                        }
                    }
                    iv2Var = null;
                    jm7Var2 = this.l;
                    sd3 sd3Var2222222 = (sd3) xb4Var;
                    long j10222222 = sd3Var2222222.d;
                    if (jm7Var2 != null) {
                    }
                    l7aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = l7aVar2;
                    this.i.d(l7aVar2.h());
                    this.h.Z0(this.s);
                    jm7Var3 = this.l;
                    if (jm7Var3 == null) {
                    }
                    jm7Var3 = this.m;
                    ct4 ct4Var2222222 = new ct4();
                    ct4Var2222222.r = sm7.n("audio/mpeg");
                    ct4Var2222222.s = sm7.n(ro7Var.b);
                    ct4Var2222222.t = TLObject.FLAG_12;
                    ct4Var2222222.M = ro7Var.e;
                    ct4Var2222222.O = ro7Var.d;
                    ct4Var2222222.Q = vz4Var.a;
                    ct4Var2222222.R = vz4Var.b;
                    ct4Var2222222.l = jm7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    emb.u(ct4Var2222222, this.j);
                    this.p = sd3Var2222222.d;
                }
            }
            if (z68Var.c >= 40) {
                z68Var.N(36);
                if (z68Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    ro7Var = ro7Var2;
                    m = z68Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (z68Var.a() >= 24) {
                    }
                    long j132 = E;
                    js6 js6Var2 = new js6();
                    ro7 ro7Var32 = new ro7();
                    ro7Var32.a = ro7Var.a;
                    ro7Var32.b = ro7Var.b;
                    ro7Var32.c = ro7Var.c;
                    ro7Var32.d = ro7Var.d;
                    ro7Var32.e = ro7Var.e;
                    ro7Var32.f = ro7Var.f;
                    ro7Var32.g = ro7Var.g;
                    js6Var2.d = ro7Var32;
                    js6Var2.a = j132;
                    js6Var2.b = i8;
                    js6Var2.c = i7;
                    ro7 ro7Var42 = (ro7) js6Var2.d;
                    vz4Var = vz4Var3;
                    if (vz4Var.a != -1) {
                    }
                    vz4Var.a = i8;
                    vz4Var.b = i7;
                    if (eo7Var != null) {
                    }
                    this.m = jm7Var;
                    sd3 sd3Var32 = (sd3) xb4Var;
                    long j142 = sd3Var32.d;
                    sd3Var32.h(ro7Var.c, z2);
                    long j152 = sd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            ro7Var = ro7Var2;
            m = z68Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (z68Var.a() >= 24) {
            }
            long j1322 = E;
            js6 js6Var22 = new js6();
            ro7 ro7Var322 = new ro7();
            ro7Var322.a = ro7Var.a;
            ro7Var322.b = ro7Var.b;
            ro7Var322.c = ro7Var.c;
            ro7Var322.d = ro7Var.d;
            ro7Var322.e = ro7Var.e;
            ro7Var322.f = ro7Var.f;
            ro7Var322.g = ro7Var.g;
            js6Var22.d = ro7Var322;
            js6Var22.a = j1322;
            js6Var22.b = i8;
            js6Var22.c = i7;
            ro7 ro7Var422 = (ro7) js6Var22.d;
            vz4Var = vz4Var3;
            if (vz4Var.a != -1) {
            }
            vz4Var.a = i8;
            vz4Var.b = i7;
            if (eo7Var != null) {
            }
            this.m = jm7Var;
            sd3 sd3Var322 = (sd3) xb4Var;
            long j1422 = sd3Var322.d;
            sd3Var322.h(ro7Var.c, z2);
            long j1522 = sd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            vz4Var = vz4Var3;
            ro7Var = ro7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((sd3) xb4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((sd3) xb4Var).h(i21, false);
                    if (this.r != 0) {
                        ((sd3) xb4Var).f = i4;
                        sd3 sd3Var4 = (sd3) xb4Var;
                        if (i(sd3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                l7a l7aVar3 = this.s;
                                if (l7aVar3 instanceof cw5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = vz4Var.a;
                                        if (i22 != i && (i3 = vz4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / ro7Var.d) + this.n;
                                            if (l7aVar3.h() != j4) {
                                                l7a l7aVar4 = this.s;
                                                ((cw5) l7aVar4).d.c = j4;
                                                this.h.Z0(l7aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (l7aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        z68 z68Var2 = this.c;
                        z68Var2.N(i4);
                        int m4 = z68Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (kdg.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            ro7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.b(sd3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.b(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = ro7Var.c;
                            this.r = i23;
                            long j24 = sd3Var4.d + i23;
                            this.q = j24;
                            l7a l7aVar5 = this.s;
                            if (l7aVar5 instanceof cw5) {
                                bw5 bw5Var = ((cw5) l7aVar5).d;
                                long j25 = (((this.o + ro7Var.g) * j) / ro7Var.d) + j22;
                                ne neVar = bw5Var.b;
                                int i24 = neVar.b;
                                if (i24 == 0 || j25 - neVar.H(i24 - 1) >= 100000) {
                                    bw5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    ne neVar2 = bw5Var.b;
                                    int i25 = neVar2.b;
                                    if (i25 != 0 && j26 - neVar2.H(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        sd3Var4.h(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(xb4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / ro7Var.d), 1, ro7Var.c, 0, null);
                            this.o += ro7Var.g;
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
        f = this.j.f(xb4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        return j((sd3) xb4Var, true);
    }

    @Override // wb4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        l7a l7aVar = this.s;
        if (l7aVar instanceof cw5) {
            ne neVar = ((cw5) l7aVar).d.b;
            int i = neVar.b;
            if (i == 0 || j2 - neVar.H(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        this.h = yb4Var;
        axe X0 = yb4Var.X0(0, 1);
        this.i = X0;
        this.j = X0;
        this.h.n0();
    }

    public final iv2 g(sd3 sd3Var) {
        z68 z68Var = this.c;
        sd3Var.i(z68Var.a, 0, 4, false);
        z68Var.N(0);
        int m = z68Var.m();
        ro7 ro7Var = this.d;
        ro7Var.a(m);
        return new iv2(sd3Var.c, sd3Var.d, ro7Var.f, ro7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        f7a f7aVar = this.s;
        if ((f7aVar instanceof iv2) && ((hv2) f7aVar).d()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            iv2 iv2Var = (iv2) this.s;
            this.s = new iv2(this.q, iv2Var.b, iv2Var.e, iv2Var.c, iv2Var.g, false, iv2Var.i);
            yb4 yb4Var = this.h;
            yb4Var.getClass();
            yb4Var.Z0(this.s);
            axe axeVar = this.i;
            axeVar.getClass();
            axeVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.l() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(sd3 sd3Var) {
        l7a l7aVar = this.s;
        if (l7aVar != null) {
            long a = l7aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !sd3Var.i(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(sd3 sd3Var, boolean z) {
        int i;
        int i2;
        int a;
        sd3Var.f = 0;
        if (sd3Var.d == 0) {
            int i3 = this.a;
            jm7 u = this.f.u(sd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? js5.c : null, 131072);
            this.l = u;
            if (u != null) {
                this.e.b(u);
            }
            i = (int) sd3Var.l();
            if (!z) {
                sd3Var.h(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(sd3Var)) {
                z68 z68Var = this.c;
                z68Var.N(0);
                int m = z68Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = kdg.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    sd3Var.a(a - 4, false);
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
                        sd3Var.f = 0;
                        sd3Var.a(i + i6, false);
                    } else {
                        sd3Var.h(1, false);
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
            sd3Var.h(i + i5, false);
        } else {
            sd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }

    public co7(int i) {
        this(i, -9223372036854775807L);
    }
}
