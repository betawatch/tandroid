// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class do7 implements bb4 {
    public static final i57 w = new i57((byte) 27);
    public final int a;
    public final long b;
    public final s68 c;
    public final po7 d;
    public final ty4 e;
    public final v64 f;
    public final or3 g;
    public db4 h;
    public dcc i;
    public dcc j;
    public int k;
    public km7 l;
    public km7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public c8a s;
    public boolean t;
    public boolean u;
    public long v;

    public do7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new s68(10);
        this.d = new po7();
        this.e = new ty4();
        this.n = -9223372036854775807L;
        this.f = new v64((byte) 10);
        or3 or3Var = new or3();
        this.g = or3Var;
        this.j = or3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (ps8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((nvb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // bb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(cb4 cb4Var, e31 e31Var) {
        ty4 ty4Var;
        po7 po7Var;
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
        fo7 fo7Var;
        boolean z2;
        km7 km7Var;
        int i9;
        c8a aw2Var;
        km7 km7Var2;
        c8a c8aVar;
        boolean z3;
        c8a c8aVar2;
        c8a aw2Var2;
        km7 km7Var3;
        im7 im7Var;
        im7 im7Var2;
        char c;
        long T;
        ty4 ty4Var2;
        int A;
        this.i.getClass();
        String str = nmc.a;
        int i10 = this.k;
        ty4 ty4Var3 = this.e;
        po7 po7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((yd3) cb4Var, false);
            } catch (EOFException unused) {
                ty4Var = ty4Var3;
                po7Var = po7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            s68 s68Var = new s68(po7Var2.c);
            j2 = 1;
            ((yd3) cb4Var).f(s68Var.a, 0, po7Var2.c, false);
            int i11 = po7Var2.a & 1;
            byte b = po7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (s68Var.c >= i12 + 4) {
                s68Var.N(i12);
                i6 = s68Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        yd3 yd3Var = (yd3) cb4Var;
                        long j6 = yd3Var.c;
                        long j7 = yd3Var.d;
                        s68Var.O(6);
                        long j8 = j7 + po7Var2.c;
                        long m2 = j8 + s68Var.m();
                        int m3 = s68Var.m();
                        if (m3 <= 0) {
                            ty4Var2 = ty4Var3;
                            po7Var = po7Var2;
                        } else {
                            ty4 ty4Var4 = ty4Var3;
                            long Z = nmc.Z(po7Var2.d, (m3 * po7Var2.g) - 1);
                            int H = s68Var.H();
                            int H2 = s68Var.H();
                            int H3 = s68Var.H();
                            s68Var.O(2);
                            po7Var = po7Var2;
                            long j9 = j7 + po7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                ty4Var2 = ty4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = s68Var.A();
                                    } else if (H3 == 2) {
                                        A = s68Var.H();
                                    } else if (H3 == 3) {
                                        A = s68Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = s68Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    ty4Var4 = ty4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = ct8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        jqd.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = ct8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        jqd.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    aw2Var = new mnc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            yd3Var.l(po7Var.c, false);
                            ty4Var = ty4Var2;
                            km7Var2 = this.l;
                            yd3 yd3Var2 = (yd3) cb4Var;
                            long j10 = yd3Var2.d;
                            if (km7Var2 != null) {
                            }
                            c8aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = c8aVar2;
                            this.i.d(c8aVar2.h());
                            this.h.w0(this.s);
                            km7Var3 = this.l;
                            if (km7Var3 == null) {
                            }
                            km7Var3 = this.m;
                            gs4 gs4Var = new gs4();
                            gs4Var.r = tm7.n("audio/mpeg");
                            gs4Var.s = tm7.n(po7Var.b);
                            gs4Var.t = TLObject.FLAG_12;
                            gs4Var.M = po7Var.e;
                            gs4Var.O = po7Var.d;
                            gs4Var.Q = ty4Var.a;
                            gs4Var.R = ty4Var.b;
                            gs4Var.l = km7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            j4c.v(gs4Var, this.j);
                            this.p = yd3Var2.d;
                        }
                        aw2Var = null;
                        yd3Var.l(po7Var.c, false);
                        ty4Var = ty4Var2;
                        km7Var2 = this.l;
                        yd3 yd3Var22 = (yd3) cb4Var;
                        long j102 = yd3Var22.d;
                        if (km7Var2 != null) {
                        }
                        c8aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = c8aVar2;
                        this.i.d(c8aVar2.h());
                        this.h.w0(this.s);
                        km7Var3 = this.l;
                        if (km7Var3 == null) {
                        }
                        km7Var3 = this.m;
                        gs4 gs4Var2 = new gs4();
                        gs4Var2.r = tm7.n("audio/mpeg");
                        gs4Var2.s = tm7.n(po7Var.b);
                        gs4Var2.t = TLObject.FLAG_12;
                        gs4Var2.M = po7Var.e;
                        gs4Var2.O = po7Var.d;
                        gs4Var2.Q = ty4Var.a;
                        gs4Var2.R = ty4Var.b;
                        gs4Var2.l = km7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        j4c.v(gs4Var2, this.j);
                        this.p = yd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((yd3) cb4Var).f = 0;
                        ty4Var = ty4Var3;
                        po7Var = po7Var2;
                        aw2Var = null;
                        km7Var2 = this.l;
                        yd3 yd3Var222 = (yd3) cb4Var;
                        long j1022 = yd3Var222.d;
                        if (km7Var2 != null) {
                            im7[] im7VarArr = km7Var2.a;
                            int length = im7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    im7Var = null;
                                    break;
                                }
                                im7 im7Var3 = im7VarArr[i15];
                                if (cn7.class.isAssignableFrom(im7Var3.getClass())) {
                                    im7Var = (im7) cn7.class.cast(im7Var3);
                                }
                                im7Var = null;
                                if (im7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            cn7 cn7Var = (cn7) im7Var;
                            if (cn7Var != null) {
                                int[] iArr = cn7Var.e;
                                im7[] im7VarArr2 = km7Var2.a;
                                int length2 = im7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        im7Var2 = null;
                                        break;
                                    }
                                    im7 im7Var4 = im7VarArr2[i16];
                                    if (nvb.class.isAssignableFrom(im7Var4.getClass())) {
                                        im7Var2 = (im7) nvb.class.cast(im7Var4);
                                    }
                                    im7Var2 = null;
                                    if (im7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                nvb nvbVar = (nvb) im7Var2;
                                if (nvbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = nmc.T(Long.parseLong((String) nvbVar.c.get(0)));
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
                                    long j12 = j1022 + cn7Var.c + iArr[i19];
                                    j11 += cn7Var.d + cn7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                c8aVar = new dn7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (c8aVar == null) {
                                        if (aw2Var == null) {
                                            aw2Var = g(yd3Var222);
                                        }
                                        c8aVar = aw2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !c8aVar.d()) {
                                        aw2Var2 = new vv5(c8aVar.h(), yd3Var222.d, c8aVar.a());
                                    } else if ((c8aVar instanceof aw2) || c8aVar.d() || (i1422 & 1) == 0) {
                                        c8aVar2 = c8aVar;
                                    } else {
                                        long h = c8aVar.h();
                                        long a = c8aVar.a() != -1 ? c8aVar.a() : yd3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            c8aVar2 = g(yd3Var222);
                                        } else {
                                            long b2 = c8aVar.b() != -1 ? c8aVar.b() : 0L;
                                            int a2 = m5f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                c8aVar2 = g(yd3Var222);
                                            } else {
                                                aw2Var2 = new aw2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    c8aVar2 = aw2Var2;
                                } else {
                                    c8aVar2 = new b8a(-9223372036854775807L);
                                }
                                this.s = c8aVar2;
                                this.i.d(c8aVar2.h());
                                this.h.w0(this.s);
                                km7Var3 = this.l;
                                if (km7Var3 == null && (i1422 & 8) == 0) {
                                    km7 km7Var4 = this.m;
                                    if (km7Var4 != null) {
                                        km7Var3 = km7Var3.b(km7Var4);
                                    }
                                } else {
                                    km7Var3 = this.m;
                                }
                                gs4 gs4Var22 = new gs4();
                                gs4Var22.r = tm7.n("audio/mpeg");
                                gs4Var22.s = tm7.n(po7Var.b);
                                gs4Var22.t = TLObject.FLAG_12;
                                gs4Var22.M = po7Var.e;
                                gs4Var22.O = po7Var.d;
                                gs4Var22.Q = ty4Var.a;
                                gs4Var22.R = ty4Var.b;
                                gs4Var22.l = km7Var3;
                                if (this.s.g() != -2147483647) {
                                    gs4Var22.i = this.s.g();
                                }
                                j4c.v(gs4Var22, this.j);
                                this.p = yd3Var222.d;
                            }
                        }
                        c8aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = c8aVar2;
                        this.i.d(c8aVar2.h());
                        this.h.w0(this.s);
                        km7Var3 = this.l;
                        if (km7Var3 == null) {
                        }
                        km7Var3 = this.m;
                        gs4 gs4Var222 = new gs4();
                        gs4Var222.r = tm7.n("audio/mpeg");
                        gs4Var222.s = tm7.n(po7Var.b);
                        gs4Var222.t = TLObject.FLAG_12;
                        gs4Var222.M = po7Var.e;
                        gs4Var222.O = po7Var.d;
                        gs4Var222.Q = ty4Var.a;
                        gs4Var222.R = ty4Var.b;
                        gs4Var222.l = km7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        j4c.v(gs4Var222, this.j);
                        this.p = yd3Var222.d;
                    }
                }
                po7Var = po7Var2;
                m = s68Var.m();
                int E = (m & 1) != 0 ? s68Var.E() : -1;
                long C = (m & 2) != 0 ? s68Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = s68Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    s68Var.O(4);
                }
                if (s68Var.a() >= 24) {
                    String y = s68Var.y(9, StandardCharsets.UTF_8);
                    s68Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(s68Var.m());
                    int H4 = s68Var.H();
                    int H5 = s68Var.H();
                    eo7 a3 = eo7.a(H4);
                    eo7 a4 = eo7.a(H5);
                    fo7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new fo7(intBitsToFloat, a3, a4);
                    s68Var.O(2);
                    int D = s68Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    fo7Var = null;
                }
                long j13 = E;
                hs6 hs6Var = new hs6();
                po7 po7Var3 = new po7();
                po7Var3.a = po7Var.a;
                po7Var3.b = po7Var.b;
                po7Var3.c = po7Var.c;
                po7Var3.d = po7Var.d;
                po7Var3.e = po7Var.e;
                po7Var3.f = po7Var.f;
                po7Var3.g = po7Var.g;
                hs6Var.d = po7Var3;
                hs6Var.a = j13;
                hs6Var.b = i8;
                hs6Var.c = i7;
                po7 po7Var4 = (po7) hs6Var.d;
                ty4Var = ty4Var3;
                if ((ty4Var.a != -1 || ty4Var.b == -1) && i8 != -1 && i7 != -1) {
                    ty4Var.a = i8;
                    ty4Var.b = i7;
                }
                if (fo7Var != null) {
                    z2 = false;
                    km7Var = new km7(fo7Var);
                } else {
                    z2 = false;
                    km7Var = null;
                }
                this.m = km7Var;
                yd3 yd3Var3 = (yd3) cb4Var;
                long j14 = yd3Var3.d;
                yd3Var3.l(po7Var.c, z2);
                long j15 = yd3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = hs6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = ct8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            jqd.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        aw2Var = new ned(j14, po7Var4.c, a5, C, jArr);
                        km7Var2 = this.l;
                        yd3 yd3Var2222 = (yd3) cb4Var;
                        long j10222 = yd3Var2222.d;
                        if (km7Var2 != null) {
                        }
                        c8aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = c8aVar2;
                        this.i.d(c8aVar2.h());
                        this.h.w0(this.s);
                        km7Var3 = this.l;
                        if (km7Var3 == null) {
                        }
                        km7Var3 = this.m;
                        gs4 gs4Var2222 = new gs4();
                        gs4Var2222.r = tm7.n("audio/mpeg");
                        gs4Var2222.s = tm7.n(po7Var.b);
                        gs4Var2222.t = TLObject.FLAG_12;
                        gs4Var2222.M = po7Var.e;
                        gs4Var2222.O = po7Var.d;
                        gs4Var2222.Q = ty4Var.a;
                        gs4Var2222.R = ty4Var.b;
                        gs4Var2222.l = km7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        j4c.v(gs4Var2222, this.j);
                        this.p = yd3Var2222.d;
                    }
                    aw2Var = null;
                    km7Var2 = this.l;
                    yd3 yd3Var22222 = (yd3) cb4Var;
                    long j102222 = yd3Var22222.d;
                    if (km7Var2 != null) {
                    }
                    c8aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = c8aVar2;
                    this.i.d(c8aVar2.h());
                    this.h.w0(this.s);
                    km7Var3 = this.l;
                    if (km7Var3 == null) {
                    }
                    km7Var3 = this.m;
                    gs4 gs4Var22222 = new gs4();
                    gs4Var22222.r = tm7.n("audio/mpeg");
                    gs4Var22222.s = tm7.n(po7Var.b);
                    gs4Var22222.t = TLObject.FLAG_12;
                    gs4Var22222.M = po7Var.e;
                    gs4Var22222.O = po7Var.d;
                    gs4Var22222.Q = ty4Var.a;
                    gs4Var22222.R = ty4Var.b;
                    gs4Var22222.l = km7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    j4c.v(gs4Var22222, this.j);
                    this.p = yd3Var22222.d;
                } else {
                    long a6 = hs6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = po7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = po7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = m5f.a(j17, a6);
                        if (a7 != -2147483647) {
                            aw2Var = new aw2(j18, j14 + po7Var4.c, a7, f1f.b(c4f.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            km7Var2 = this.l;
                            yd3 yd3Var222222 = (yd3) cb4Var;
                            long j1022222 = yd3Var222222.d;
                            if (km7Var2 != null) {
                            }
                            c8aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = c8aVar2;
                            this.i.d(c8aVar2.h());
                            this.h.w0(this.s);
                            km7Var3 = this.l;
                            if (km7Var3 == null) {
                            }
                            km7Var3 = this.m;
                            gs4 gs4Var222222 = new gs4();
                            gs4Var222222.r = tm7.n("audio/mpeg");
                            gs4Var222222.s = tm7.n(po7Var.b);
                            gs4Var222222.t = TLObject.FLAG_12;
                            gs4Var222222.M = po7Var.e;
                            gs4Var222222.O = po7Var.d;
                            gs4Var222222.Q = ty4Var.a;
                            gs4Var222222.R = ty4Var.b;
                            gs4Var222222.l = km7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            j4c.v(gs4Var222222, this.j);
                            this.p = yd3Var222222.d;
                        }
                    }
                    aw2Var = null;
                    km7Var2 = this.l;
                    yd3 yd3Var2222222 = (yd3) cb4Var;
                    long j10222222 = yd3Var2222222.d;
                    if (km7Var2 != null) {
                    }
                    c8aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = c8aVar2;
                    this.i.d(c8aVar2.h());
                    this.h.w0(this.s);
                    km7Var3 = this.l;
                    if (km7Var3 == null) {
                    }
                    km7Var3 = this.m;
                    gs4 gs4Var2222222 = new gs4();
                    gs4Var2222222.r = tm7.n("audio/mpeg");
                    gs4Var2222222.s = tm7.n(po7Var.b);
                    gs4Var2222222.t = TLObject.FLAG_12;
                    gs4Var2222222.M = po7Var.e;
                    gs4Var2222222.O = po7Var.d;
                    gs4Var2222222.Q = ty4Var.a;
                    gs4Var2222222.R = ty4Var.b;
                    gs4Var2222222.l = km7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    j4c.v(gs4Var2222222, this.j);
                    this.p = yd3Var2222222.d;
                }
            }
            if (s68Var.c >= 40) {
                s68Var.N(36);
                if (s68Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    po7Var = po7Var2;
                    m = s68Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (s68Var.a() >= 24) {
                    }
                    long j132 = E;
                    hs6 hs6Var2 = new hs6();
                    po7 po7Var32 = new po7();
                    po7Var32.a = po7Var.a;
                    po7Var32.b = po7Var.b;
                    po7Var32.c = po7Var.c;
                    po7Var32.d = po7Var.d;
                    po7Var32.e = po7Var.e;
                    po7Var32.f = po7Var.f;
                    po7Var32.g = po7Var.g;
                    hs6Var2.d = po7Var32;
                    hs6Var2.a = j132;
                    hs6Var2.b = i8;
                    hs6Var2.c = i7;
                    po7 po7Var42 = (po7) hs6Var2.d;
                    ty4Var = ty4Var3;
                    if (ty4Var.a != -1) {
                    }
                    ty4Var.a = i8;
                    ty4Var.b = i7;
                    if (fo7Var != null) {
                    }
                    this.m = km7Var;
                    yd3 yd3Var32 = (yd3) cb4Var;
                    long j142 = yd3Var32.d;
                    yd3Var32.l(po7Var.c, z2);
                    long j152 = yd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            po7Var = po7Var2;
            m = s68Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (s68Var.a() >= 24) {
            }
            long j1322 = E;
            hs6 hs6Var22 = new hs6();
            po7 po7Var322 = new po7();
            po7Var322.a = po7Var.a;
            po7Var322.b = po7Var.b;
            po7Var322.c = po7Var.c;
            po7Var322.d = po7Var.d;
            po7Var322.e = po7Var.e;
            po7Var322.f = po7Var.f;
            po7Var322.g = po7Var.g;
            hs6Var22.d = po7Var322;
            hs6Var22.a = j1322;
            hs6Var22.b = i8;
            hs6Var22.c = i7;
            po7 po7Var422 = (po7) hs6Var22.d;
            ty4Var = ty4Var3;
            if (ty4Var.a != -1) {
            }
            ty4Var.a = i8;
            ty4Var.b = i7;
            if (fo7Var != null) {
            }
            this.m = km7Var;
            yd3 yd3Var322 = (yd3) cb4Var;
            long j1422 = yd3Var322.d;
            yd3Var322.l(po7Var.c, z2);
            long j1522 = yd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            ty4Var = ty4Var3;
            po7Var = po7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((yd3) cb4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((yd3) cb4Var).l(i21, false);
                    if (this.r != 0) {
                        ((yd3) cb4Var).f = i4;
                        yd3 yd3Var4 = (yd3) cb4Var;
                        if (i(yd3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                c8a c8aVar3 = this.s;
                                if (c8aVar3 instanceof vv5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = ty4Var.a;
                                        if (i22 != i && (i3 = ty4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / po7Var.d) + this.n;
                                            if (c8aVar3.h() != j4) {
                                                c8a c8aVar4 = this.s;
                                                ((vv5) c8aVar4).d.c = j4;
                                                this.h.w0(c8aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (c8aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        s68 s68Var2 = this.c;
                        s68Var2.N(i4);
                        int m4 = s68Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (qqd.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            po7Var.a(m4);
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
                            int i23 = po7Var.c;
                            this.r = i23;
                            long j24 = yd3Var4.d + i23;
                            this.q = j24;
                            c8a c8aVar5 = this.s;
                            if (c8aVar5 instanceof vv5) {
                                uv5 uv5Var = ((vv5) c8aVar5).d;
                                long j25 = (((this.o + po7Var.g) * j) / po7Var.d) + j22;
                                qd qdVar = uv5Var.b;
                                int i24 = qdVar.b;
                                if (i24 == 0 || j25 - qdVar.g0(i24 - 1) >= 100000) {
                                    uv5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    qd qdVar2 = uv5Var.b;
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
                    f = this.j.f(cb4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / po7Var.d), 1, po7Var.c, 0, null);
                            this.o += po7Var.g;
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
        f = this.j.f(cb4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        return j((yd3) cb4Var, true);
    }

    @Override // bb4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        c8a c8aVar = this.s;
        if (c8aVar instanceof vv5) {
            qd qdVar = ((vv5) c8aVar).d.b;
            int i = qdVar.b;
            if (i == 0 || j2 - qdVar.g0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        this.h = db4Var;
        dcc m0 = db4Var.m0(0, 1);
        this.i = m0;
        this.j = m0;
        this.h.C();
    }

    public final aw2 g(yd3 yd3Var) {
        s68 s68Var = this.c;
        yd3Var.f(s68Var.a, 0, 4, false);
        s68Var.N(0);
        int m = s68Var.m();
        po7 po7Var = this.d;
        po7Var.a(m);
        return new aw2(yd3Var.c, yd3Var.d, po7Var.f, po7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        x7a x7aVar = this.s;
        if ((x7aVar instanceof aw2) && ((zv2) x7aVar).d()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            aw2 aw2Var = (aw2) this.s;
            this.s = new aw2(this.q, aw2Var.b, aw2Var.e, aw2Var.c, aw2Var.g, false, aw2Var.i);
            db4 db4Var = this.h;
            db4Var.getClass();
            db4Var.w0(this.s);
            dcc dccVar = this.i;
            dccVar.getClass();
            dccVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.g() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(yd3 yd3Var) {
        c8a c8aVar = this.s;
        if (c8aVar != null) {
            long a = c8aVar.a();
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
            km7 p0 = this.f.p0(yd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? fs5.c : null, 131072);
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
                s68 s68Var = this.c;
                s68Var.N(0);
                int m = s68Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = qqd.a(m)) != -1) {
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

    @Override // bb4
    public final bb4 a() {
        return this;
    }

    @Override // bb4
    public final void release() {
    }

    public do7(int i) {
        this(i, -9223372036854775807L);
    }
}
