// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dl7 implements l94 {
    public static final i27 w = new i27((byte) 27);
    public final int a;
    public final long b;
    public final m28 c;
    public final pl7 d;
    public final sw4 e;
    public final fo3 f;
    public final wp3 g;
    public n94 h;
    public a7c i;
    public a7c j;
    public int k;
    public gj7 l;
    public gj7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public y3a s;
    public boolean t;
    public boolean u;
    public long v;

    public dl7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new m28(10);
        this.d = new pl7();
        this.e = new sw4();
        this.n = -9223372036854775807L;
        this.f = new fo3((byte) 11);
        wp3 wp3Var = new wp3();
        this.g = wp3Var;
        this.j = wp3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (lo8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((mqb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // l94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(m94 m94Var, h21 h21Var) {
        sw4 sw4Var;
        pl7 pl7Var;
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
        fl7 fl7Var;
        boolean z2;
        gj7 gj7Var;
        int i9;
        y3a nu2Var;
        gj7 gj7Var2;
        y3a y3aVar;
        boolean z3;
        y3a y3aVar2;
        y3a nu2Var2;
        gj7 gj7Var3;
        ej7 ej7Var;
        ej7 ej7Var2;
        char c;
        long T;
        sw4 sw4Var2;
        int A;
        this.i.getClass();
        String str = jhc.a;
        int i10 = this.k;
        sw4 sw4Var3 = this.e;
        pl7 pl7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((ic3) m94Var, false);
            } catch (EOFException unused) {
                sw4Var = sw4Var3;
                pl7Var = pl7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            m28 m28Var = new m28(pl7Var2.c);
            j2 = 1;
            ((ic3) m94Var).d(m28Var.a, 0, pl7Var2.c, false);
            int i11 = pl7Var2.a & 1;
            byte b = pl7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (m28Var.c >= i12 + 4) {
                m28Var.N(i12);
                i6 = m28Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        ic3 ic3Var = (ic3) m94Var;
                        long j6 = ic3Var.c;
                        long j7 = ic3Var.d;
                        m28Var.O(6);
                        long j8 = j7 + pl7Var2.c;
                        long m2 = j8 + m28Var.m();
                        int m3 = m28Var.m();
                        if (m3 <= 0) {
                            sw4Var2 = sw4Var3;
                            pl7Var = pl7Var2;
                        } else {
                            sw4 sw4Var4 = sw4Var3;
                            long Z = jhc.Z(pl7Var2.d, (m3 * pl7Var2.g) - 1);
                            int H = m28Var.H();
                            int H2 = m28Var.H();
                            int H3 = m28Var.H();
                            m28Var.O(2);
                            pl7Var = pl7Var2;
                            long j9 = j7 + pl7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                sw4Var2 = sw4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = m28Var.A();
                                    } else if (H3 == 2) {
                                        A = m28Var.H();
                                    } else if (H3 == 3) {
                                        A = m28Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = m28Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    sw4Var4 = sw4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = yo8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        ald.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = yo8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        ald.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    nu2Var = new hic(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            ic3Var.l(pl7Var.c, false);
                            sw4Var = sw4Var2;
                            gj7Var2 = this.l;
                            ic3 ic3Var2 = (ic3) m94Var;
                            long j10 = ic3Var2.d;
                            if (gj7Var2 != null) {
                            }
                            y3aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = y3aVar2;
                            this.i.d(y3aVar2.h());
                            this.h.f0(this.s);
                            gj7Var3 = this.l;
                            if (gj7Var3 == null) {
                            }
                            gj7Var3 = this.m;
                            jq4 jq4Var = new jq4();
                            jq4Var.r = pj7.n("audio/mpeg");
                            jq4Var.s = pj7.n(pl7Var.b);
                            jq4Var.t = TLObject.FLAG_12;
                            jq4Var.M = pl7Var.e;
                            jq4Var.O = pl7Var.d;
                            jq4Var.Q = sw4Var.a;
                            jq4Var.R = sw4Var.b;
                            jq4Var.l = gj7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            nsb.w(jq4Var, this.j);
                            this.p = ic3Var2.d;
                        }
                        nu2Var = null;
                        ic3Var.l(pl7Var.c, false);
                        sw4Var = sw4Var2;
                        gj7Var2 = this.l;
                        ic3 ic3Var22 = (ic3) m94Var;
                        long j102 = ic3Var22.d;
                        if (gj7Var2 != null) {
                        }
                        y3aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = y3aVar2;
                        this.i.d(y3aVar2.h());
                        this.h.f0(this.s);
                        gj7Var3 = this.l;
                        if (gj7Var3 == null) {
                        }
                        gj7Var3 = this.m;
                        jq4 jq4Var2 = new jq4();
                        jq4Var2.r = pj7.n("audio/mpeg");
                        jq4Var2.s = pj7.n(pl7Var.b);
                        jq4Var2.t = TLObject.FLAG_12;
                        jq4Var2.M = pl7Var.e;
                        jq4Var2.O = pl7Var.d;
                        jq4Var2.Q = sw4Var.a;
                        jq4Var2.R = sw4Var.b;
                        jq4Var2.l = gj7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        nsb.w(jq4Var2, this.j);
                        this.p = ic3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((ic3) m94Var).f = 0;
                        sw4Var = sw4Var3;
                        pl7Var = pl7Var2;
                        nu2Var = null;
                        gj7Var2 = this.l;
                        ic3 ic3Var222 = (ic3) m94Var;
                        long j1022 = ic3Var222.d;
                        if (gj7Var2 != null) {
                            ej7[] ej7VarArr = gj7Var2.a;
                            int length = ej7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    ej7Var = null;
                                    break;
                                }
                                ej7 ej7Var3 = ej7VarArr[i15];
                                if (yj7.class.isAssignableFrom(ej7Var3.getClass())) {
                                    ej7Var = (ej7) yj7.class.cast(ej7Var3);
                                }
                                ej7Var = null;
                                if (ej7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            yj7 yj7Var = (yj7) ej7Var;
                            if (yj7Var != null) {
                                int[] iArr = yj7Var.e;
                                ej7[] ej7VarArr2 = gj7Var2.a;
                                int length2 = ej7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        ej7Var2 = null;
                                        break;
                                    }
                                    ej7 ej7Var4 = ej7VarArr2[i16];
                                    if (mqb.class.isAssignableFrom(ej7Var4.getClass())) {
                                        ej7Var2 = (ej7) mqb.class.cast(ej7Var4);
                                    }
                                    ej7Var2 = null;
                                    if (ej7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                mqb mqbVar = (mqb) ej7Var2;
                                if (mqbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = jhc.T(Long.parseLong((String) mqbVar.c.get(0)));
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
                                    long j12 = j1022 + yj7Var.c + iArr[i19];
                                    j11 += yj7Var.d + yj7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                y3aVar = new zj7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (y3aVar == null) {
                                        if (nu2Var == null) {
                                            nu2Var = g(ic3Var222);
                                        }
                                        y3aVar = nu2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !y3aVar.c()) {
                                        nu2Var2 = new ms5(y3aVar.h(), ic3Var222.d, y3aVar.a());
                                    } else if ((y3aVar instanceof nu2) || y3aVar.c() || (i1422 & 1) == 0) {
                                        y3aVar2 = y3aVar;
                                    } else {
                                        long h = y3aVar.h();
                                        long a = y3aVar.a() != -1 ? y3aVar.a() : ic3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            y3aVar2 = g(ic3Var222);
                                        } else {
                                            long b2 = y3aVar.b() != -1 ? y3aVar.b() : 0L;
                                            int a2 = a0f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                y3aVar2 = g(ic3Var222);
                                            } else {
                                                nu2Var2 = new nu2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    y3aVar2 = nu2Var2;
                                } else {
                                    y3aVar2 = new x3a(-9223372036854775807L);
                                }
                                this.s = y3aVar2;
                                this.i.d(y3aVar2.h());
                                this.h.f0(this.s);
                                gj7Var3 = this.l;
                                if (gj7Var3 == null && (i1422 & 8) == 0) {
                                    gj7 gj7Var4 = this.m;
                                    if (gj7Var4 != null) {
                                        gj7Var3 = gj7Var3.b(gj7Var4);
                                    }
                                } else {
                                    gj7Var3 = this.m;
                                }
                                jq4 jq4Var22 = new jq4();
                                jq4Var22.r = pj7.n("audio/mpeg");
                                jq4Var22.s = pj7.n(pl7Var.b);
                                jq4Var22.t = TLObject.FLAG_12;
                                jq4Var22.M = pl7Var.e;
                                jq4Var22.O = pl7Var.d;
                                jq4Var22.Q = sw4Var.a;
                                jq4Var22.R = sw4Var.b;
                                jq4Var22.l = gj7Var3;
                                if (this.s.g() != -2147483647) {
                                    jq4Var22.i = this.s.g();
                                }
                                nsb.w(jq4Var22, this.j);
                                this.p = ic3Var222.d;
                            }
                        }
                        y3aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = y3aVar2;
                        this.i.d(y3aVar2.h());
                        this.h.f0(this.s);
                        gj7Var3 = this.l;
                        if (gj7Var3 == null) {
                        }
                        gj7Var3 = this.m;
                        jq4 jq4Var222 = new jq4();
                        jq4Var222.r = pj7.n("audio/mpeg");
                        jq4Var222.s = pj7.n(pl7Var.b);
                        jq4Var222.t = TLObject.FLAG_12;
                        jq4Var222.M = pl7Var.e;
                        jq4Var222.O = pl7Var.d;
                        jq4Var222.Q = sw4Var.a;
                        jq4Var222.R = sw4Var.b;
                        jq4Var222.l = gj7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        nsb.w(jq4Var222, this.j);
                        this.p = ic3Var222.d;
                    }
                }
                pl7Var = pl7Var2;
                m = m28Var.m();
                int E = (m & 1) != 0 ? m28Var.E() : -1;
                long C = (m & 2) != 0 ? m28Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = m28Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    m28Var.O(4);
                }
                if (m28Var.a() >= 24) {
                    String y = m28Var.y(9, StandardCharsets.UTF_8);
                    m28Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(m28Var.m());
                    int H4 = m28Var.H();
                    int H5 = m28Var.H();
                    el7 a3 = el7.a(H4);
                    el7 a4 = el7.a(H5);
                    fl7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new fl7(intBitsToFloat, a3, a4);
                    m28Var.O(2);
                    int D = m28Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    fl7Var = null;
                }
                long j13 = E;
                vo6 vo6Var = new vo6();
                pl7 pl7Var3 = new pl7();
                pl7Var3.a = pl7Var.a;
                pl7Var3.b = pl7Var.b;
                pl7Var3.c = pl7Var.c;
                pl7Var3.d = pl7Var.d;
                pl7Var3.e = pl7Var.e;
                pl7Var3.f = pl7Var.f;
                pl7Var3.g = pl7Var.g;
                vo6Var.d = pl7Var3;
                vo6Var.a = j13;
                vo6Var.b = i8;
                vo6Var.c = i7;
                pl7 pl7Var4 = (pl7) vo6Var.d;
                sw4Var = sw4Var3;
                if ((sw4Var.a != -1 || sw4Var.b == -1) && i8 != -1 && i7 != -1) {
                    sw4Var.a = i8;
                    sw4Var.b = i7;
                }
                if (fl7Var != null) {
                    z2 = false;
                    gj7Var = new gj7(fl7Var);
                } else {
                    z2 = false;
                    gj7Var = null;
                }
                this.m = gj7Var;
                ic3 ic3Var3 = (ic3) m94Var;
                long j14 = ic3Var3.d;
                ic3Var3.l(pl7Var.c, z2);
                long j15 = ic3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = vo6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = yo8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            ald.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        nu2Var = new g9d(j14, pl7Var4.c, a5, C, jArr);
                        gj7Var2 = this.l;
                        ic3 ic3Var2222 = (ic3) m94Var;
                        long j10222 = ic3Var2222.d;
                        if (gj7Var2 != null) {
                        }
                        y3aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = y3aVar2;
                        this.i.d(y3aVar2.h());
                        this.h.f0(this.s);
                        gj7Var3 = this.l;
                        if (gj7Var3 == null) {
                        }
                        gj7Var3 = this.m;
                        jq4 jq4Var2222 = new jq4();
                        jq4Var2222.r = pj7.n("audio/mpeg");
                        jq4Var2222.s = pj7.n(pl7Var.b);
                        jq4Var2222.t = TLObject.FLAG_12;
                        jq4Var2222.M = pl7Var.e;
                        jq4Var2222.O = pl7Var.d;
                        jq4Var2222.Q = sw4Var.a;
                        jq4Var2222.R = sw4Var.b;
                        jq4Var2222.l = gj7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        nsb.w(jq4Var2222, this.j);
                        this.p = ic3Var2222.d;
                    }
                    nu2Var = null;
                    gj7Var2 = this.l;
                    ic3 ic3Var22222 = (ic3) m94Var;
                    long j102222 = ic3Var22222.d;
                    if (gj7Var2 != null) {
                    }
                    y3aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = y3aVar2;
                    this.i.d(y3aVar2.h());
                    this.h.f0(this.s);
                    gj7Var3 = this.l;
                    if (gj7Var3 == null) {
                    }
                    gj7Var3 = this.m;
                    jq4 jq4Var22222 = new jq4();
                    jq4Var22222.r = pj7.n("audio/mpeg");
                    jq4Var22222.s = pj7.n(pl7Var.b);
                    jq4Var22222.t = TLObject.FLAG_12;
                    jq4Var22222.M = pl7Var.e;
                    jq4Var22222.O = pl7Var.d;
                    jq4Var22222.Q = sw4Var.a;
                    jq4Var22222.R = sw4Var.b;
                    jq4Var22222.l = gj7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    nsb.w(jq4Var22222, this.j);
                    this.p = ic3Var22222.d;
                } else {
                    long a6 = vo6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = pl7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = pl7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = a0f.a(j17, a6);
                        if (a7 != -2147483647) {
                            nu2Var = new nu2(j18, j14 + pl7Var4.c, a7, vve.b(rye.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            gj7Var2 = this.l;
                            ic3 ic3Var222222 = (ic3) m94Var;
                            long j1022222 = ic3Var222222.d;
                            if (gj7Var2 != null) {
                            }
                            y3aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = y3aVar2;
                            this.i.d(y3aVar2.h());
                            this.h.f0(this.s);
                            gj7Var3 = this.l;
                            if (gj7Var3 == null) {
                            }
                            gj7Var3 = this.m;
                            jq4 jq4Var222222 = new jq4();
                            jq4Var222222.r = pj7.n("audio/mpeg");
                            jq4Var222222.s = pj7.n(pl7Var.b);
                            jq4Var222222.t = TLObject.FLAG_12;
                            jq4Var222222.M = pl7Var.e;
                            jq4Var222222.O = pl7Var.d;
                            jq4Var222222.Q = sw4Var.a;
                            jq4Var222222.R = sw4Var.b;
                            jq4Var222222.l = gj7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            nsb.w(jq4Var222222, this.j);
                            this.p = ic3Var222222.d;
                        }
                    }
                    nu2Var = null;
                    gj7Var2 = this.l;
                    ic3 ic3Var2222222 = (ic3) m94Var;
                    long j10222222 = ic3Var2222222.d;
                    if (gj7Var2 != null) {
                    }
                    y3aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = y3aVar2;
                    this.i.d(y3aVar2.h());
                    this.h.f0(this.s);
                    gj7Var3 = this.l;
                    if (gj7Var3 == null) {
                    }
                    gj7Var3 = this.m;
                    jq4 jq4Var2222222 = new jq4();
                    jq4Var2222222.r = pj7.n("audio/mpeg");
                    jq4Var2222222.s = pj7.n(pl7Var.b);
                    jq4Var2222222.t = TLObject.FLAG_12;
                    jq4Var2222222.M = pl7Var.e;
                    jq4Var2222222.O = pl7Var.d;
                    jq4Var2222222.Q = sw4Var.a;
                    jq4Var2222222.R = sw4Var.b;
                    jq4Var2222222.l = gj7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    nsb.w(jq4Var2222222, this.j);
                    this.p = ic3Var2222222.d;
                }
            }
            if (m28Var.c >= 40) {
                m28Var.N(36);
                if (m28Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    pl7Var = pl7Var2;
                    m = m28Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (m28Var.a() >= 24) {
                    }
                    long j132 = E;
                    vo6 vo6Var2 = new vo6();
                    pl7 pl7Var32 = new pl7();
                    pl7Var32.a = pl7Var.a;
                    pl7Var32.b = pl7Var.b;
                    pl7Var32.c = pl7Var.c;
                    pl7Var32.d = pl7Var.d;
                    pl7Var32.e = pl7Var.e;
                    pl7Var32.f = pl7Var.f;
                    pl7Var32.g = pl7Var.g;
                    vo6Var2.d = pl7Var32;
                    vo6Var2.a = j132;
                    vo6Var2.b = i8;
                    vo6Var2.c = i7;
                    pl7 pl7Var42 = (pl7) vo6Var2.d;
                    sw4Var = sw4Var3;
                    if (sw4Var.a != -1) {
                    }
                    sw4Var.a = i8;
                    sw4Var.b = i7;
                    if (fl7Var != null) {
                    }
                    this.m = gj7Var;
                    ic3 ic3Var32 = (ic3) m94Var;
                    long j142 = ic3Var32.d;
                    ic3Var32.l(pl7Var.c, z2);
                    long j152 = ic3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            pl7Var = pl7Var2;
            m = m28Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (m28Var.a() >= 24) {
            }
            long j1322 = E;
            vo6 vo6Var22 = new vo6();
            pl7 pl7Var322 = new pl7();
            pl7Var322.a = pl7Var.a;
            pl7Var322.b = pl7Var.b;
            pl7Var322.c = pl7Var.c;
            pl7Var322.d = pl7Var.d;
            pl7Var322.e = pl7Var.e;
            pl7Var322.f = pl7Var.f;
            pl7Var322.g = pl7Var.g;
            vo6Var22.d = pl7Var322;
            vo6Var22.a = j1322;
            vo6Var22.b = i8;
            vo6Var22.c = i7;
            pl7 pl7Var422 = (pl7) vo6Var22.d;
            sw4Var = sw4Var3;
            if (sw4Var.a != -1) {
            }
            sw4Var.a = i8;
            sw4Var.b = i7;
            if (fl7Var != null) {
            }
            this.m = gj7Var;
            ic3 ic3Var322 = (ic3) m94Var;
            long j1422 = ic3Var322.d;
            ic3Var322.l(pl7Var.c, z2);
            long j1522 = ic3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            sw4Var = sw4Var3;
            pl7Var = pl7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((ic3) m94Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((ic3) m94Var).l(i21, false);
                    if (this.r != 0) {
                        ((ic3) m94Var).f = i4;
                        ic3 ic3Var4 = (ic3) m94Var;
                        if (i(ic3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                y3a y3aVar3 = this.s;
                                if (y3aVar3 instanceof ms5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = sw4Var.a;
                                        if (i22 != i && (i3 = sw4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / pl7Var.d) + this.n;
                                            if (y3aVar3.h() != j4) {
                                                y3a y3aVar4 = this.s;
                                                ((ms5) y3aVar4).d.c = j4;
                                                this.h.f0(y3aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (y3aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        m28 m28Var2 = this.c;
                        m28Var2.N(i4);
                        int m4 = m28Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (hld.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            pl7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.f(ic3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.f(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = pl7Var.c;
                            this.r = i23;
                            long j24 = ic3Var4.d + i23;
                            this.q = j24;
                            y3a y3aVar5 = this.s;
                            if (y3aVar5 instanceof ms5) {
                                ls5 ls5Var = ((ms5) y3aVar5).d;
                                long j25 = (((this.o + pl7Var.g) * j) / pl7Var.d) + j22;
                                dd ddVar = ls5Var.b;
                                int i24 = ddVar.b;
                                if (i24 == 0 || j25 - ddVar.h0(i24 - 1) >= 100000) {
                                    ls5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    dd ddVar2 = ls5Var.b;
                                    int i25 = ddVar2.b;
                                    if (i25 != 0 && j26 - ddVar2.h0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        ic3Var4.l(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(m94Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / pl7Var.d), 1, pl7Var.c, 0, null);
                            this.o += pl7Var.g;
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
        f = this.j.f(m94Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // l94
    public final boolean c(m94 m94Var) {
        return j((ic3) m94Var, true);
    }

    @Override // l94
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        y3a y3aVar = this.s;
        if (y3aVar instanceof ms5) {
            dd ddVar = ((ms5) y3aVar).d.b;
            int i = ddVar.b;
            if (i == 0 || j2 - ddVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        this.h = n94Var;
        a7c c0 = n94Var.c0(0, 1);
        this.i = c0;
        this.j = c0;
        this.h.B();
    }

    public final nu2 g(ic3 ic3Var) {
        m28 m28Var = this.c;
        ic3Var.d(m28Var.a, 0, 4, false);
        m28Var.N(0);
        int m = m28Var.m();
        pl7 pl7Var = this.d;
        pl7Var.a(m);
        return new nu2(ic3Var.c, ic3Var.d, pl7Var.f, pl7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        t3a t3aVar = this.s;
        if ((t3aVar instanceof nu2) && ((mu2) t3aVar).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            nu2 nu2Var = (nu2) this.s;
            this.s = new nu2(this.q, nu2Var.b, nu2Var.e, nu2Var.c, nu2Var.g, false, nu2Var.i);
            n94 n94Var = this.h;
            n94Var.getClass();
            n94Var.f0(this.s);
            a7c a7cVar = this.i;
            a7cVar.getClass();
            a7cVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.e() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(ic3 ic3Var) {
        y3a y3aVar = this.s;
        if (y3aVar != null) {
            long a = y3aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !ic3Var.d(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(ic3 ic3Var, boolean z) {
        int i;
        int i2;
        int a;
        ic3Var.f = 0;
        if (ic3Var.d == 0) {
            int i3 = this.a;
            gj7 P = this.f.P(ic3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? wo5.c : null, 131072);
            this.l = P;
            if (P != null) {
                this.e.b(P);
            }
            i = (int) ic3Var.e();
            if (!z) {
                ic3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(ic3Var)) {
                m28 m28Var = this.c;
                m28Var.N(0);
                int m = m28Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = hld.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    ic3Var.a(a - 4, false);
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
                        ic3Var.f = 0;
                        ic3Var.a(i + i6, false);
                    } else {
                        ic3Var.l(1, false);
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
            ic3Var.l(i + i5, false);
        } else {
            ic3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }

    public dl7(int i) {
        this(i, -9223372036854775807L);
    }
}
