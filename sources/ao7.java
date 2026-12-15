// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ao7 implements za4 {
    public static final f57 w = new f57((byte) 27);
    public final int a;
    public final long b;
    public final p68 c;
    public final mo7 d;
    public final ry4 e;
    public final t64 f;
    public final mr3 g;
    public bb4 h;
    public wbc i;
    public wbc j;
    public int k;
    public hm7 l;
    public hm7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public z7a s;
    public boolean t;
    public boolean u;
    public long v;

    public ao7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new p68(10);
        this.d = new mo7();
        this.e = new ry4();
        this.n = -9223372036854775807L;
        this.f = new t64((byte) 10);
        mr3 mr3Var = new mr3();
        this.g = mr3Var;
        this.j = mr3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (ms8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((gvb) r10).a.equals("TLEN") == false) goto L152;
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
    public final int b(ab4 ab4Var, e31 e31Var) {
        ry4 ry4Var;
        mo7 mo7Var;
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
        co7 co7Var;
        boolean z2;
        hm7 hm7Var;
        int i9;
        z7a aw2Var;
        hm7 hm7Var2;
        z7a z7aVar;
        boolean z3;
        z7a z7aVar2;
        z7a aw2Var2;
        hm7 hm7Var3;
        fm7 fm7Var;
        fm7 fm7Var2;
        char c;
        long T;
        ry4 ry4Var2;
        int A;
        this.i.getClass();
        String str = gmc.a;
        int i10 = this.k;
        ry4 ry4Var3 = this.e;
        mo7 mo7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((yd3) ab4Var, false);
            } catch (EOFException unused) {
                ry4Var = ry4Var3;
                mo7Var = mo7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            p68 p68Var = new p68(mo7Var2.c);
            j2 = 1;
            ((yd3) ab4Var).f(p68Var.a, 0, mo7Var2.c, false);
            int i11 = mo7Var2.a & 1;
            byte b = mo7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (p68Var.c >= i12 + 4) {
                p68Var.N(i12);
                i6 = p68Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        yd3 yd3Var = (yd3) ab4Var;
                        long j6 = yd3Var.c;
                        long j7 = yd3Var.d;
                        p68Var.O(6);
                        long j8 = j7 + mo7Var2.c;
                        long m2 = j8 + p68Var.m();
                        int m3 = p68Var.m();
                        if (m3 <= 0) {
                            ry4Var2 = ry4Var3;
                            mo7Var = mo7Var2;
                        } else {
                            ry4 ry4Var4 = ry4Var3;
                            long Z = gmc.Z(mo7Var2.d, (m3 * mo7Var2.g) - 1);
                            int H = p68Var.H();
                            int H2 = p68Var.H();
                            int H3 = p68Var.H();
                            p68Var.O(2);
                            mo7Var = mo7Var2;
                            long j9 = j7 + mo7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                ry4Var2 = ry4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = p68Var.A();
                                    } else if (H3 == 2) {
                                        A = p68Var.H();
                                    } else if (H3 == 3) {
                                        A = p68Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = p68Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    ry4Var4 = ry4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = zs8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        zpd.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = zs8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        zpd.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    aw2Var = new fnc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            yd3Var.l(mo7Var.c, false);
                            ry4Var = ry4Var2;
                            hm7Var2 = this.l;
                            yd3 yd3Var2 = (yd3) ab4Var;
                            long j10 = yd3Var2.d;
                            if (hm7Var2 != null) {
                            }
                            z7aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = z7aVar2;
                            this.i.d(z7aVar2.h());
                            this.h.w0(this.s);
                            hm7Var3 = this.l;
                            if (hm7Var3 == null) {
                            }
                            hm7Var3 = this.m;
                            es4 es4Var = new es4();
                            es4Var.r = qm7.n("audio/mpeg");
                            es4Var.s = qm7.n(mo7Var.b);
                            es4Var.t = TLObject.FLAG_12;
                            es4Var.M = mo7Var.e;
                            es4Var.O = mo7Var.d;
                            es4Var.Q = ry4Var.a;
                            es4Var.R = ry4Var.b;
                            es4Var.l = hm7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            c4c.v(es4Var, this.j);
                            this.p = yd3Var2.d;
                        }
                        aw2Var = null;
                        yd3Var.l(mo7Var.c, false);
                        ry4Var = ry4Var2;
                        hm7Var2 = this.l;
                        yd3 yd3Var22 = (yd3) ab4Var;
                        long j102 = yd3Var22.d;
                        if (hm7Var2 != null) {
                        }
                        z7aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = z7aVar2;
                        this.i.d(z7aVar2.h());
                        this.h.w0(this.s);
                        hm7Var3 = this.l;
                        if (hm7Var3 == null) {
                        }
                        hm7Var3 = this.m;
                        es4 es4Var2 = new es4();
                        es4Var2.r = qm7.n("audio/mpeg");
                        es4Var2.s = qm7.n(mo7Var.b);
                        es4Var2.t = TLObject.FLAG_12;
                        es4Var2.M = mo7Var.e;
                        es4Var2.O = mo7Var.d;
                        es4Var2.Q = ry4Var.a;
                        es4Var2.R = ry4Var.b;
                        es4Var2.l = hm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        c4c.v(es4Var2, this.j);
                        this.p = yd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((yd3) ab4Var).f = 0;
                        ry4Var = ry4Var3;
                        mo7Var = mo7Var2;
                        aw2Var = null;
                        hm7Var2 = this.l;
                        yd3 yd3Var222 = (yd3) ab4Var;
                        long j1022 = yd3Var222.d;
                        if (hm7Var2 != null) {
                            fm7[] fm7VarArr = hm7Var2.a;
                            int length = fm7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    fm7Var = null;
                                    break;
                                }
                                fm7 fm7Var3 = fm7VarArr[i15];
                                if (zm7.class.isAssignableFrom(fm7Var3.getClass())) {
                                    fm7Var = (fm7) zm7.class.cast(fm7Var3);
                                }
                                fm7Var = null;
                                if (fm7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            zm7 zm7Var = (zm7) fm7Var;
                            if (zm7Var != null) {
                                int[] iArr = zm7Var.e;
                                fm7[] fm7VarArr2 = hm7Var2.a;
                                int length2 = fm7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        fm7Var2 = null;
                                        break;
                                    }
                                    fm7 fm7Var4 = fm7VarArr2[i16];
                                    if (gvb.class.isAssignableFrom(fm7Var4.getClass())) {
                                        fm7Var2 = (fm7) gvb.class.cast(fm7Var4);
                                    }
                                    fm7Var2 = null;
                                    if (fm7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                gvb gvbVar = (gvb) fm7Var2;
                                if (gvbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = gmc.T(Long.parseLong((String) gvbVar.c.get(0)));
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
                                    long j12 = j1022 + zm7Var.c + iArr[i19];
                                    j11 += zm7Var.d + zm7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                z7aVar = new an7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (z7aVar == null) {
                                        if (aw2Var == null) {
                                            aw2Var = g(yd3Var222);
                                        }
                                        z7aVar = aw2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !z7aVar.d()) {
                                        aw2Var2 = new tv5(z7aVar.h(), yd3Var222.d, z7aVar.a());
                                    } else if ((z7aVar instanceof aw2) || z7aVar.d() || (i1422 & 1) == 0) {
                                        z7aVar2 = z7aVar;
                                    } else {
                                        long h = z7aVar.h();
                                        long a = z7aVar.a() != -1 ? z7aVar.a() : yd3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            z7aVar2 = g(yd3Var222);
                                        } else {
                                            long b2 = z7aVar.b() != -1 ? z7aVar.b() : 0L;
                                            int a2 = c5f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                z7aVar2 = g(yd3Var222);
                                            } else {
                                                aw2Var2 = new aw2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    z7aVar2 = aw2Var2;
                                } else {
                                    z7aVar2 = new y7a(-9223372036854775807L);
                                }
                                this.s = z7aVar2;
                                this.i.d(z7aVar2.h());
                                this.h.w0(this.s);
                                hm7Var3 = this.l;
                                if (hm7Var3 == null && (i1422 & 8) == 0) {
                                    hm7 hm7Var4 = this.m;
                                    if (hm7Var4 != null) {
                                        hm7Var3 = hm7Var3.b(hm7Var4);
                                    }
                                } else {
                                    hm7Var3 = this.m;
                                }
                                es4 es4Var22 = new es4();
                                es4Var22.r = qm7.n("audio/mpeg");
                                es4Var22.s = qm7.n(mo7Var.b);
                                es4Var22.t = TLObject.FLAG_12;
                                es4Var22.M = mo7Var.e;
                                es4Var22.O = mo7Var.d;
                                es4Var22.Q = ry4Var.a;
                                es4Var22.R = ry4Var.b;
                                es4Var22.l = hm7Var3;
                                if (this.s.g() != -2147483647) {
                                    es4Var22.i = this.s.g();
                                }
                                c4c.v(es4Var22, this.j);
                                this.p = yd3Var222.d;
                            }
                        }
                        z7aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = z7aVar2;
                        this.i.d(z7aVar2.h());
                        this.h.w0(this.s);
                        hm7Var3 = this.l;
                        if (hm7Var3 == null) {
                        }
                        hm7Var3 = this.m;
                        es4 es4Var222 = new es4();
                        es4Var222.r = qm7.n("audio/mpeg");
                        es4Var222.s = qm7.n(mo7Var.b);
                        es4Var222.t = TLObject.FLAG_12;
                        es4Var222.M = mo7Var.e;
                        es4Var222.O = mo7Var.d;
                        es4Var222.Q = ry4Var.a;
                        es4Var222.R = ry4Var.b;
                        es4Var222.l = hm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        c4c.v(es4Var222, this.j);
                        this.p = yd3Var222.d;
                    }
                }
                mo7Var = mo7Var2;
                m = p68Var.m();
                int E = (m & 1) != 0 ? p68Var.E() : -1;
                long C = (m & 2) != 0 ? p68Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = p68Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    p68Var.O(4);
                }
                if (p68Var.a() >= 24) {
                    String y = p68Var.y(9, StandardCharsets.UTF_8);
                    p68Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(p68Var.m());
                    int H4 = p68Var.H();
                    int H5 = p68Var.H();
                    bo7 a3 = bo7.a(H4);
                    bo7 a4 = bo7.a(H5);
                    co7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new co7(intBitsToFloat, a3, a4);
                    p68Var.O(2);
                    int D = p68Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    co7Var = null;
                }
                long j13 = E;
                fs6 fs6Var = new fs6();
                mo7 mo7Var3 = new mo7();
                mo7Var3.a = mo7Var.a;
                mo7Var3.b = mo7Var.b;
                mo7Var3.c = mo7Var.c;
                mo7Var3.d = mo7Var.d;
                mo7Var3.e = mo7Var.e;
                mo7Var3.f = mo7Var.f;
                mo7Var3.g = mo7Var.g;
                fs6Var.d = mo7Var3;
                fs6Var.a = j13;
                fs6Var.b = i8;
                fs6Var.c = i7;
                mo7 mo7Var4 = (mo7) fs6Var.d;
                ry4Var = ry4Var3;
                if ((ry4Var.a != -1 || ry4Var.b == -1) && i8 != -1 && i7 != -1) {
                    ry4Var.a = i8;
                    ry4Var.b = i7;
                }
                if (co7Var != null) {
                    z2 = false;
                    hm7Var = new hm7(co7Var);
                } else {
                    z2 = false;
                    hm7Var = null;
                }
                this.m = hm7Var;
                yd3 yd3Var3 = (yd3) ab4Var;
                long j14 = yd3Var3.d;
                yd3Var3.l(mo7Var.c, z2);
                long j15 = yd3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = fs6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = zs8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            zpd.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        aw2Var = new eed(j14, mo7Var4.c, a5, C, jArr);
                        hm7Var2 = this.l;
                        yd3 yd3Var2222 = (yd3) ab4Var;
                        long j10222 = yd3Var2222.d;
                        if (hm7Var2 != null) {
                        }
                        z7aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = z7aVar2;
                        this.i.d(z7aVar2.h());
                        this.h.w0(this.s);
                        hm7Var3 = this.l;
                        if (hm7Var3 == null) {
                        }
                        hm7Var3 = this.m;
                        es4 es4Var2222 = new es4();
                        es4Var2222.r = qm7.n("audio/mpeg");
                        es4Var2222.s = qm7.n(mo7Var.b);
                        es4Var2222.t = TLObject.FLAG_12;
                        es4Var2222.M = mo7Var.e;
                        es4Var2222.O = mo7Var.d;
                        es4Var2222.Q = ry4Var.a;
                        es4Var2222.R = ry4Var.b;
                        es4Var2222.l = hm7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        c4c.v(es4Var2222, this.j);
                        this.p = yd3Var2222.d;
                    }
                    aw2Var = null;
                    hm7Var2 = this.l;
                    yd3 yd3Var22222 = (yd3) ab4Var;
                    long j102222 = yd3Var22222.d;
                    if (hm7Var2 != null) {
                    }
                    z7aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = z7aVar2;
                    this.i.d(z7aVar2.h());
                    this.h.w0(this.s);
                    hm7Var3 = this.l;
                    if (hm7Var3 == null) {
                    }
                    hm7Var3 = this.m;
                    es4 es4Var22222 = new es4();
                    es4Var22222.r = qm7.n("audio/mpeg");
                    es4Var22222.s = qm7.n(mo7Var.b);
                    es4Var22222.t = TLObject.FLAG_12;
                    es4Var22222.M = mo7Var.e;
                    es4Var22222.O = mo7Var.d;
                    es4Var22222.Q = ry4Var.a;
                    es4Var22222.R = ry4Var.b;
                    es4Var22222.l = hm7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    c4c.v(es4Var22222, this.j);
                    this.p = yd3Var22222.d;
                } else {
                    long a6 = fs6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = mo7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = mo7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = c5f.a(j17, a6);
                        if (a7 != -2147483647) {
                            aw2Var = new aw2(j18, j14 + mo7Var4.c, a7, v0f.b(s3f.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            hm7Var2 = this.l;
                            yd3 yd3Var222222 = (yd3) ab4Var;
                            long j1022222 = yd3Var222222.d;
                            if (hm7Var2 != null) {
                            }
                            z7aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = z7aVar2;
                            this.i.d(z7aVar2.h());
                            this.h.w0(this.s);
                            hm7Var3 = this.l;
                            if (hm7Var3 == null) {
                            }
                            hm7Var3 = this.m;
                            es4 es4Var222222 = new es4();
                            es4Var222222.r = qm7.n("audio/mpeg");
                            es4Var222222.s = qm7.n(mo7Var.b);
                            es4Var222222.t = TLObject.FLAG_12;
                            es4Var222222.M = mo7Var.e;
                            es4Var222222.O = mo7Var.d;
                            es4Var222222.Q = ry4Var.a;
                            es4Var222222.R = ry4Var.b;
                            es4Var222222.l = hm7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            c4c.v(es4Var222222, this.j);
                            this.p = yd3Var222222.d;
                        }
                    }
                    aw2Var = null;
                    hm7Var2 = this.l;
                    yd3 yd3Var2222222 = (yd3) ab4Var;
                    long j10222222 = yd3Var2222222.d;
                    if (hm7Var2 != null) {
                    }
                    z7aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = z7aVar2;
                    this.i.d(z7aVar2.h());
                    this.h.w0(this.s);
                    hm7Var3 = this.l;
                    if (hm7Var3 == null) {
                    }
                    hm7Var3 = this.m;
                    es4 es4Var2222222 = new es4();
                    es4Var2222222.r = qm7.n("audio/mpeg");
                    es4Var2222222.s = qm7.n(mo7Var.b);
                    es4Var2222222.t = TLObject.FLAG_12;
                    es4Var2222222.M = mo7Var.e;
                    es4Var2222222.O = mo7Var.d;
                    es4Var2222222.Q = ry4Var.a;
                    es4Var2222222.R = ry4Var.b;
                    es4Var2222222.l = hm7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    c4c.v(es4Var2222222, this.j);
                    this.p = yd3Var2222222.d;
                }
            }
            if (p68Var.c >= 40) {
                p68Var.N(36);
                if (p68Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    mo7Var = mo7Var2;
                    m = p68Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (p68Var.a() >= 24) {
                    }
                    long j132 = E;
                    fs6 fs6Var2 = new fs6();
                    mo7 mo7Var32 = new mo7();
                    mo7Var32.a = mo7Var.a;
                    mo7Var32.b = mo7Var.b;
                    mo7Var32.c = mo7Var.c;
                    mo7Var32.d = mo7Var.d;
                    mo7Var32.e = mo7Var.e;
                    mo7Var32.f = mo7Var.f;
                    mo7Var32.g = mo7Var.g;
                    fs6Var2.d = mo7Var32;
                    fs6Var2.a = j132;
                    fs6Var2.b = i8;
                    fs6Var2.c = i7;
                    mo7 mo7Var42 = (mo7) fs6Var2.d;
                    ry4Var = ry4Var3;
                    if (ry4Var.a != -1) {
                    }
                    ry4Var.a = i8;
                    ry4Var.b = i7;
                    if (co7Var != null) {
                    }
                    this.m = hm7Var;
                    yd3 yd3Var32 = (yd3) ab4Var;
                    long j142 = yd3Var32.d;
                    yd3Var32.l(mo7Var.c, z2);
                    long j152 = yd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            mo7Var = mo7Var2;
            m = p68Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (p68Var.a() >= 24) {
            }
            long j1322 = E;
            fs6 fs6Var22 = new fs6();
            mo7 mo7Var322 = new mo7();
            mo7Var322.a = mo7Var.a;
            mo7Var322.b = mo7Var.b;
            mo7Var322.c = mo7Var.c;
            mo7Var322.d = mo7Var.d;
            mo7Var322.e = mo7Var.e;
            mo7Var322.f = mo7Var.f;
            mo7Var322.g = mo7Var.g;
            fs6Var22.d = mo7Var322;
            fs6Var22.a = j1322;
            fs6Var22.b = i8;
            fs6Var22.c = i7;
            mo7 mo7Var422 = (mo7) fs6Var22.d;
            ry4Var = ry4Var3;
            if (ry4Var.a != -1) {
            }
            ry4Var.a = i8;
            ry4Var.b = i7;
            if (co7Var != null) {
            }
            this.m = hm7Var;
            yd3 yd3Var322 = (yd3) ab4Var;
            long j1422 = yd3Var322.d;
            yd3Var322.l(mo7Var.c, z2);
            long j1522 = yd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            ry4Var = ry4Var3;
            mo7Var = mo7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((yd3) ab4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((yd3) ab4Var).l(i21, false);
                    if (this.r != 0) {
                        ((yd3) ab4Var).f = i4;
                        yd3 yd3Var4 = (yd3) ab4Var;
                        if (i(yd3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                z7a z7aVar3 = this.s;
                                if (z7aVar3 instanceof tv5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = ry4Var.a;
                                        if (i22 != i && (i3 = ry4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / mo7Var.d) + this.n;
                                            if (z7aVar3.h() != j4) {
                                                z7a z7aVar4 = this.s;
                                                ((tv5) z7aVar4).d.c = j4;
                                                this.h.w0(z7aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (z7aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        p68 p68Var2 = this.c;
                        p68Var2.N(i4);
                        int m4 = p68Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (gqd.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            mo7Var.a(m4);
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
                            int i23 = mo7Var.c;
                            this.r = i23;
                            long j24 = yd3Var4.d + i23;
                            this.q = j24;
                            z7a z7aVar5 = this.s;
                            if (z7aVar5 instanceof tv5) {
                                sv5 sv5Var = ((tv5) z7aVar5).d;
                                long j25 = (((this.o + mo7Var.g) * j) / mo7Var.d) + j22;
                                qd qdVar = sv5Var.b;
                                int i24 = qdVar.b;
                                if (i24 == 0 || j25 - qdVar.g0(i24 - 1) >= 100000) {
                                    sv5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    qd qdVar2 = sv5Var.b;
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
                    f = this.j.f(ab4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / mo7Var.d), 1, mo7Var.c, 0, null);
                            this.o += mo7Var.g;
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
        return j((yd3) ab4Var, true);
    }

    @Override // za4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        z7a z7aVar = this.s;
        if (z7aVar instanceof tv5) {
            qd qdVar = ((tv5) z7aVar).d.b;
            int i = qdVar.b;
            if (i == 0 || j2 - qdVar.g0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // za4
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        this.h = bb4Var;
        wbc m0 = bb4Var.m0(0, 1);
        this.i = m0;
        this.j = m0;
        this.h.C();
    }

    public final aw2 g(yd3 yd3Var) {
        p68 p68Var = this.c;
        yd3Var.f(p68Var.a, 0, 4, false);
        p68Var.N(0);
        int m = p68Var.m();
        mo7 mo7Var = this.d;
        mo7Var.a(m);
        return new aw2(yd3Var.c, yd3Var.d, mo7Var.f, mo7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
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
            bb4 bb4Var = this.h;
            bb4Var.getClass();
            bb4Var.w0(this.s);
            wbc wbcVar = this.i;
            wbcVar.getClass();
            wbcVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.g() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(yd3 yd3Var) {
        z7a z7aVar = this.s;
        if (z7aVar != null) {
            long a = z7aVar.a();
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
            hm7 p0 = this.f.p0(yd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? ds5.c : null, 131072);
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
                p68 p68Var = this.c;
                p68Var.N(0);
                int m = p68Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = gqd.a(m)) != -1) {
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

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }

    public ao7(int i) {
        this(i, -9223372036854775807L);
    }
}
