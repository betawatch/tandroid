// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ip7 implements za4 {
    public static final o67 w = new o67((byte) 27);
    public final int a;
    public final long b;
    public final m88 c;
    public final up7 d;
    public final az4 e;
    public final zd3 f;
    public final sr3 g;
    public bb4 h;
    public wec i;
    public wec j;
    public int k;
    public pn7 l;
    public pn7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public aaa s;
    public boolean t;
    public boolean u;
    public long v;

    public ip7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new m88(10);
        this.d = new up7();
        this.e = new az4();
        this.n = -9223372036854775807L;
        this.f = new zd3((byte) 15);
        sr3 sr3Var = new sr3();
        this.g = sr3Var;
        this.j = sr3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (iu8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((xxb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, b31 b31Var) {
        az4 az4Var;
        up7 up7Var;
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
        kp7 kp7Var;
        boolean z2;
        pn7 pn7Var;
        int i9;
        aaa yv2Var;
        pn7 pn7Var2;
        aaa aaaVar;
        boolean z3;
        aaa aaaVar2;
        aaa yv2Var2;
        pn7 pn7Var3;
        nn7 nn7Var;
        nn7 nn7Var2;
        char c;
        long T;
        az4 az4Var2;
        int A;
        this.i.getClass();
        String str = spc.a;
        int i10 = this.k;
        az4 az4Var3 = this.e;
        up7 up7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((sd3) ab4Var, false);
            } catch (EOFException unused) {
                az4Var = az4Var3;
                up7Var = up7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            m88 m88Var = new m88(up7Var2.c);
            j2 = 1;
            ((sd3) ab4Var).d(m88Var.a, 0, up7Var2.c, false);
            int i11 = up7Var2.a & 1;
            byte b = up7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (m88Var.c >= i12 + 4) {
                m88Var.N(i12);
                i6 = m88Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        sd3 sd3Var = (sd3) ab4Var;
                        long j6 = sd3Var.c;
                        long j7 = sd3Var.d;
                        m88Var.O(6);
                        long j8 = j7 + up7Var2.c;
                        long m2 = j8 + m88Var.m();
                        int m3 = m88Var.m();
                        if (m3 <= 0) {
                            az4Var2 = az4Var3;
                            up7Var = up7Var2;
                        } else {
                            az4 az4Var4 = az4Var3;
                            long Z = spc.Z(up7Var2.d, (m3 * up7Var2.g) - 1);
                            int H = m88Var.H();
                            int H2 = m88Var.H();
                            int H3 = m88Var.H();
                            m88Var.O(2);
                            up7Var = up7Var2;
                            long j9 = j7 + up7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                az4Var2 = az4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = m88Var.A();
                                    } else if (H3 == 2) {
                                        A = m88Var.H();
                                    } else if (H3 == 3) {
                                        A = m88Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = m88Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    az4Var4 = az4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = vu8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        rtd.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = vu8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        rtd.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    yv2Var = new rqc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            sd3Var.m(up7Var.c, false);
                            az4Var = az4Var2;
                            pn7Var2 = this.l;
                            sd3 sd3Var2 = (sd3) ab4Var;
                            long j10 = sd3Var2.d;
                            if (pn7Var2 != null) {
                            }
                            aaaVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = aaaVar2;
                            this.i.d(aaaVar2.h());
                            this.h.u0(this.s);
                            pn7Var3 = this.l;
                            if (pn7Var3 == null) {
                            }
                            pn7Var3 = this.m;
                            hs4 hs4Var = new hs4();
                            hs4Var.r = yn7.n("audio/mpeg");
                            hs4Var.s = yn7.n(up7Var.b);
                            hs4Var.t = TLObject.FLAG_12;
                            hs4Var.M = up7Var.e;
                            hs4Var.O = up7Var.d;
                            hs4Var.Q = az4Var.a;
                            hs4Var.R = az4Var.b;
                            hs4Var.l = pn7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            m0c.v(hs4Var, this.j);
                            this.p = sd3Var2.d;
                        }
                        yv2Var = null;
                        sd3Var.m(up7Var.c, false);
                        az4Var = az4Var2;
                        pn7Var2 = this.l;
                        sd3 sd3Var22 = (sd3) ab4Var;
                        long j102 = sd3Var22.d;
                        if (pn7Var2 != null) {
                        }
                        aaaVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = aaaVar2;
                        this.i.d(aaaVar2.h());
                        this.h.u0(this.s);
                        pn7Var3 = this.l;
                        if (pn7Var3 == null) {
                        }
                        pn7Var3 = this.m;
                        hs4 hs4Var2 = new hs4();
                        hs4Var2.r = yn7.n("audio/mpeg");
                        hs4Var2.s = yn7.n(up7Var.b);
                        hs4Var2.t = TLObject.FLAG_12;
                        hs4Var2.M = up7Var.e;
                        hs4Var2.O = up7Var.d;
                        hs4Var2.Q = az4Var.a;
                        hs4Var2.R = az4Var.b;
                        hs4Var2.l = pn7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        m0c.v(hs4Var2, this.j);
                        this.p = sd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((sd3) ab4Var).f = 0;
                        az4Var = az4Var3;
                        up7Var = up7Var2;
                        yv2Var = null;
                        pn7Var2 = this.l;
                        sd3 sd3Var222 = (sd3) ab4Var;
                        long j1022 = sd3Var222.d;
                        if (pn7Var2 != null) {
                            nn7[] nn7VarArr = pn7Var2.a;
                            int length = nn7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    nn7Var = null;
                                    break;
                                }
                                nn7 nn7Var3 = nn7VarArr[i15];
                                if (ho7.class.isAssignableFrom(nn7Var3.getClass())) {
                                    nn7Var = (nn7) ho7.class.cast(nn7Var3);
                                }
                                nn7Var = null;
                                if (nn7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            ho7 ho7Var = (ho7) nn7Var;
                            if (ho7Var != null) {
                                int[] iArr = ho7Var.e;
                                nn7[] nn7VarArr2 = pn7Var2.a;
                                int length2 = nn7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        nn7Var2 = null;
                                        break;
                                    }
                                    nn7 nn7Var4 = nn7VarArr2[i16];
                                    if (xxb.class.isAssignableFrom(nn7Var4.getClass())) {
                                        nn7Var2 = (nn7) xxb.class.cast(nn7Var4);
                                    }
                                    nn7Var2 = null;
                                    if (nn7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                xxb xxbVar = (xxb) nn7Var2;
                                if (xxbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = spc.T(Long.parseLong((String) xxbVar.c.get(0)));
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
                                    long j12 = j1022 + ho7Var.c + iArr[i19];
                                    j11 += ho7Var.d + ho7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                aaaVar = new io7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (aaaVar == null) {
                                        if (yv2Var == null) {
                                            yv2Var = g(sd3Var222);
                                        }
                                        aaaVar = yv2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !aaaVar.d()) {
                                        yv2Var2 = new iw5(aaaVar.h(), sd3Var222.d, aaaVar.b());
                                    } else if ((aaaVar instanceof yv2) || aaaVar.d() || (i1422 & 1) == 0) {
                                        aaaVar2 = aaaVar;
                                    } else {
                                        long h = aaaVar.h();
                                        long b2 = aaaVar.b() != -1 ? aaaVar.b() : sd3Var222.c;
                                        if (h == -9223372036854775807L || b2 == -1) {
                                            aaaVar2 = g(sd3Var222);
                                        } else {
                                            long c2 = aaaVar.c() != -1 ? aaaVar.c() : 0L;
                                            int a = u8f.a(b2 - c2, h);
                                            if (a == -2147483647) {
                                                aaaVar2 = g(sd3Var222);
                                            } else {
                                                yv2Var2 = new yv2(b2, c2, a, -1, false, true, h);
                                            }
                                        }
                                    }
                                    aaaVar2 = yv2Var2;
                                } else {
                                    aaaVar2 = new z9a(-9223372036854775807L);
                                }
                                this.s = aaaVar2;
                                this.i.d(aaaVar2.h());
                                this.h.u0(this.s);
                                pn7Var3 = this.l;
                                if (pn7Var3 == null && (i1422 & 8) == 0) {
                                    pn7 pn7Var4 = this.m;
                                    if (pn7Var4 != null) {
                                        pn7Var3 = pn7Var3.b(pn7Var4);
                                    }
                                } else {
                                    pn7Var3 = this.m;
                                }
                                hs4 hs4Var22 = new hs4();
                                hs4Var22.r = yn7.n("audio/mpeg");
                                hs4Var22.s = yn7.n(up7Var.b);
                                hs4Var22.t = TLObject.FLAG_12;
                                hs4Var22.M = up7Var.e;
                                hs4Var22.O = up7Var.d;
                                hs4Var22.Q = az4Var.a;
                                hs4Var22.R = az4Var.b;
                                hs4Var22.l = pn7Var3;
                                if (this.s.g() != -2147483647) {
                                    hs4Var22.i = this.s.g();
                                }
                                m0c.v(hs4Var22, this.j);
                                this.p = sd3Var222.d;
                            }
                        }
                        aaaVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = aaaVar2;
                        this.i.d(aaaVar2.h());
                        this.h.u0(this.s);
                        pn7Var3 = this.l;
                        if (pn7Var3 == null) {
                        }
                        pn7Var3 = this.m;
                        hs4 hs4Var222 = new hs4();
                        hs4Var222.r = yn7.n("audio/mpeg");
                        hs4Var222.s = yn7.n(up7Var.b);
                        hs4Var222.t = TLObject.FLAG_12;
                        hs4Var222.M = up7Var.e;
                        hs4Var222.O = up7Var.d;
                        hs4Var222.Q = az4Var.a;
                        hs4Var222.R = az4Var.b;
                        hs4Var222.l = pn7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        m0c.v(hs4Var222, this.j);
                        this.p = sd3Var222.d;
                    }
                }
                up7Var = up7Var2;
                m = m88Var.m();
                int E = (m & 1) != 0 ? m88Var.E() : -1;
                long C = (m & 2) != 0 ? m88Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = m88Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    m88Var.O(4);
                }
                if (m88Var.a() >= 24) {
                    String y = m88Var.y(9, StandardCharsets.UTF_8);
                    m88Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(m88Var.m());
                    int H4 = m88Var.H();
                    int H5 = m88Var.H();
                    jp7 a2 = jp7.a(H4);
                    jp7 a3 = jp7.a(H5);
                    kp7Var = (intBitsToFloat <= 0.0f && a2 == null && a3 == null) ? null : new kp7(intBitsToFloat, a2, a3);
                    m88Var.O(2);
                    int D = m88Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    kp7Var = null;
                }
                long j13 = E;
                nt6 nt6Var = new nt6();
                up7 up7Var3 = new up7();
                up7Var3.a = up7Var.a;
                up7Var3.b = up7Var.b;
                up7Var3.c = up7Var.c;
                up7Var3.d = up7Var.d;
                up7Var3.e = up7Var.e;
                up7Var3.f = up7Var.f;
                up7Var3.g = up7Var.g;
                nt6Var.d = up7Var3;
                nt6Var.a = j13;
                nt6Var.b = i8;
                nt6Var.c = i7;
                up7 up7Var4 = (up7) nt6Var.d;
                az4Var = az4Var3;
                if ((az4Var.a != -1 || az4Var.b == -1) && i8 != -1 && i7 != -1) {
                    az4Var.a = i8;
                    az4Var.b = i7;
                }
                if (kp7Var != null) {
                    z2 = false;
                    pn7Var = new pn7(kp7Var);
                } else {
                    z2 = false;
                    pn7Var = null;
                }
                this.m = pn7Var;
                sd3 sd3Var3 = (sd3) ab4Var;
                long j14 = sd3Var3.d;
                sd3Var3.m(up7Var.c, z2);
                long j15 = sd3Var3.c;
                if (i6 == 1483304551) {
                    long a4 = nt6Var.a();
                    if (a4 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = vu8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            rtd.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        yv2Var = new bid(j14, up7Var4.c, a4, C, jArr);
                        pn7Var2 = this.l;
                        sd3 sd3Var2222 = (sd3) ab4Var;
                        long j10222 = sd3Var2222.d;
                        if (pn7Var2 != null) {
                        }
                        aaaVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = aaaVar2;
                        this.i.d(aaaVar2.h());
                        this.h.u0(this.s);
                        pn7Var3 = this.l;
                        if (pn7Var3 == null) {
                        }
                        pn7Var3 = this.m;
                        hs4 hs4Var2222 = new hs4();
                        hs4Var2222.r = yn7.n("audio/mpeg");
                        hs4Var2222.s = yn7.n(up7Var.b);
                        hs4Var2222.t = TLObject.FLAG_12;
                        hs4Var2222.M = up7Var.e;
                        hs4Var2222.O = up7Var.d;
                        hs4Var2222.Q = az4Var.a;
                        hs4Var2222.R = az4Var.b;
                        hs4Var2222.l = pn7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        m0c.v(hs4Var2222, this.j);
                        this.p = sd3Var2222.d;
                    }
                    yv2Var = null;
                    pn7Var2 = this.l;
                    sd3 sd3Var22222 = (sd3) ab4Var;
                    long j102222 = sd3Var22222.d;
                    if (pn7Var2 != null) {
                    }
                    aaaVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = aaaVar2;
                    this.i.d(aaaVar2.h());
                    this.h.u0(this.s);
                    pn7Var3 = this.l;
                    if (pn7Var3 == null) {
                    }
                    pn7Var3 = this.m;
                    hs4 hs4Var22222 = new hs4();
                    hs4Var22222.r = yn7.n("audio/mpeg");
                    hs4Var22222.s = yn7.n(up7Var.b);
                    hs4Var22222.t = TLObject.FLAG_12;
                    hs4Var22222.M = up7Var.e;
                    hs4Var22222.O = up7Var.d;
                    hs4Var22222.Q = az4Var.a;
                    hs4Var22222.R = az4Var.b;
                    hs4Var22222.l = pn7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    m0c.v(hs4Var22222, this.j);
                    this.p = sd3Var22222.d;
                } else {
                    long a5 = nt6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = up7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = up7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a6 = u8f.a(j17, a5);
                        if (a6 != -2147483647) {
                            yv2Var = new yv2(j18, j14 + up7Var4.c, a6, p4f.b(l7f.b(j17, j13, RoundingMode.HALF_UP)), false, true, a5);
                            pn7Var2 = this.l;
                            sd3 sd3Var222222 = (sd3) ab4Var;
                            long j1022222 = sd3Var222222.d;
                            if (pn7Var2 != null) {
                            }
                            aaaVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = aaaVar2;
                            this.i.d(aaaVar2.h());
                            this.h.u0(this.s);
                            pn7Var3 = this.l;
                            if (pn7Var3 == null) {
                            }
                            pn7Var3 = this.m;
                            hs4 hs4Var222222 = new hs4();
                            hs4Var222222.r = yn7.n("audio/mpeg");
                            hs4Var222222.s = yn7.n(up7Var.b);
                            hs4Var222222.t = TLObject.FLAG_12;
                            hs4Var222222.M = up7Var.e;
                            hs4Var222222.O = up7Var.d;
                            hs4Var222222.Q = az4Var.a;
                            hs4Var222222.R = az4Var.b;
                            hs4Var222222.l = pn7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            m0c.v(hs4Var222222, this.j);
                            this.p = sd3Var222222.d;
                        }
                    }
                    yv2Var = null;
                    pn7Var2 = this.l;
                    sd3 sd3Var2222222 = (sd3) ab4Var;
                    long j10222222 = sd3Var2222222.d;
                    if (pn7Var2 != null) {
                    }
                    aaaVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = aaaVar2;
                    this.i.d(aaaVar2.h());
                    this.h.u0(this.s);
                    pn7Var3 = this.l;
                    if (pn7Var3 == null) {
                    }
                    pn7Var3 = this.m;
                    hs4 hs4Var2222222 = new hs4();
                    hs4Var2222222.r = yn7.n("audio/mpeg");
                    hs4Var2222222.s = yn7.n(up7Var.b);
                    hs4Var2222222.t = TLObject.FLAG_12;
                    hs4Var2222222.M = up7Var.e;
                    hs4Var2222222.O = up7Var.d;
                    hs4Var2222222.Q = az4Var.a;
                    hs4Var2222222.R = az4Var.b;
                    hs4Var2222222.l = pn7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    m0c.v(hs4Var2222222, this.j);
                    this.p = sd3Var2222222.d;
                }
            }
            if (m88Var.c >= 40) {
                m88Var.N(36);
                if (m88Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    up7Var = up7Var2;
                    m = m88Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (m88Var.a() >= 24) {
                    }
                    long j132 = E;
                    nt6 nt6Var2 = new nt6();
                    up7 up7Var32 = new up7();
                    up7Var32.a = up7Var.a;
                    up7Var32.b = up7Var.b;
                    up7Var32.c = up7Var.c;
                    up7Var32.d = up7Var.d;
                    up7Var32.e = up7Var.e;
                    up7Var32.f = up7Var.f;
                    up7Var32.g = up7Var.g;
                    nt6Var2.d = up7Var32;
                    nt6Var2.a = j132;
                    nt6Var2.b = i8;
                    nt6Var2.c = i7;
                    up7 up7Var42 = (up7) nt6Var2.d;
                    az4Var = az4Var3;
                    if (az4Var.a != -1) {
                    }
                    az4Var.a = i8;
                    az4Var.b = i7;
                    if (kp7Var != null) {
                    }
                    this.m = pn7Var;
                    sd3 sd3Var32 = (sd3) ab4Var;
                    long j142 = sd3Var32.d;
                    sd3Var32.m(up7Var.c, z2);
                    long j152 = sd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            up7Var = up7Var2;
            m = m88Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (m88Var.a() >= 24) {
            }
            long j1322 = E;
            nt6 nt6Var22 = new nt6();
            up7 up7Var322 = new up7();
            up7Var322.a = up7Var.a;
            up7Var322.b = up7Var.b;
            up7Var322.c = up7Var.c;
            up7Var322.d = up7Var.d;
            up7Var322.e = up7Var.e;
            up7Var322.f = up7Var.f;
            up7Var322.g = up7Var.g;
            nt6Var22.d = up7Var322;
            nt6Var22.a = j1322;
            nt6Var22.b = i8;
            nt6Var22.c = i7;
            up7 up7Var422 = (up7) nt6Var22.d;
            az4Var = az4Var3;
            if (az4Var.a != -1) {
            }
            az4Var.a = i8;
            az4Var.b = i7;
            if (kp7Var != null) {
            }
            this.m = pn7Var;
            sd3 sd3Var322 = (sd3) ab4Var;
            long j1422 = sd3Var322.d;
            sd3Var322.m(up7Var.c, z2);
            long j1522 = sd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            az4Var = az4Var3;
            up7Var = up7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((sd3) ab4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((sd3) ab4Var).m(i21, false);
                    if (this.r != 0) {
                        ((sd3) ab4Var).f = i4;
                        sd3 sd3Var4 = (sd3) ab4Var;
                        if (i(sd3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                aaa aaaVar3 = this.s;
                                if (aaaVar3 instanceof iw5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = az4Var.a;
                                        if (i22 != i && (i3 = az4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / up7Var.d) + this.n;
                                            if (aaaVar3.h() != j4) {
                                                aaa aaaVar4 = this.s;
                                                ((iw5) aaaVar4).d.c = j4;
                                                this.h.u0(aaaVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (aaaVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        m88 m88Var2 = this.c;
                        m88Var2.N(i4);
                        int m4 = m88Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (aud.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            up7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.a(sd3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.a(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = up7Var.c;
                            this.r = i23;
                            long j24 = sd3Var4.d + i23;
                            this.q = j24;
                            aaa aaaVar5 = this.s;
                            if (aaaVar5 instanceof iw5) {
                                hw5 hw5Var = ((iw5) aaaVar5).d;
                                long j25 = (((this.o + up7Var.g) * j) / up7Var.d) + j22;
                                qd qdVar = hw5Var.b;
                                int i24 = qdVar.b;
                                if (i24 == 0 || j25 - qdVar.h0(i24 - 1) >= 100000) {
                                    hw5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    qd qdVar2 = hw5Var.b;
                                    int i25 = qdVar2.b;
                                    if (i25 != 0 && j26 - qdVar2.h0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        sd3Var4.m(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(ab4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / up7Var.d), 1, up7Var.c, 0, null);
                            this.o += up7Var.g;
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
        f = this.j.f(ab4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        return j((sd3) ab4Var, true);
    }

    @Override // za4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        aaa aaaVar = this.s;
        if (aaaVar instanceof iw5) {
            qd qdVar = ((iw5) aaaVar).d.b;
            int i = qdVar.b;
            if (i == 0 || j2 - qdVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.h = bb4Var;
        wec r0 = bb4Var.r0(0, 1);
        this.i = r0;
        this.j = r0;
        this.h.j0();
    }

    public final yv2 g(sd3 sd3Var) {
        m88 m88Var = this.c;
        sd3Var.d(m88Var.a, 0, 4, false);
        m88Var.N(0);
        int m = m88Var.m();
        up7 up7Var = this.d;
        up7Var.a(m);
        return new yv2(sd3Var.c, sd3Var.d, up7Var.f, up7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof yv2) && ((xv2) obj).d()) {
            long j = this.q;
            if (j == -1 || j == this.s.b()) {
                return;
            }
            yv2 yv2Var = (yv2) this.s;
            this.s = new yv2(this.q, yv2Var.b, yv2Var.e, yv2Var.c, yv2Var.g, false, yv2Var.i);
            bb4 bb4Var = this.h;
            bb4Var.getClass();
            bb4Var.u0(this.s);
            wec wecVar = this.i;
            wecVar.getClass();
            wecVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.e() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(sd3 sd3Var) {
        aaa aaaVar = this.s;
        if (aaaVar != null) {
            long b = aaaVar.b();
            if (b != -1) {
            }
        }
        try {
            return !sd3Var.d(this.c.a, 0, 4, true);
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
            pn7 G0 = this.f.G0(sd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? ts5.c : null, 131072);
            this.l = G0;
            if (G0 != null) {
                this.e.b(G0);
            }
            i = (int) sd3Var.e();
            if (!z) {
                sd3Var.m(i, false);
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
                m88 m88Var = this.c;
                m88Var.N(0);
                int m = m88Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = aud.a(m)) != -1) {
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
                        sd3Var.m(1, false);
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
            sd3Var.m(i + i5, false);
        } else {
            sd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }

    public ip7(int i) {
        this(i, -9223372036854775807L);
    }
}
