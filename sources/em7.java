// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class em7 implements ea4 {
    public static final m37 w = new m37((byte) 26);
    public final int a;
    public final long b;
    public final l48 c;
    public final qm7 d;
    public final vx4 e;
    public final ap3 f;
    public final rq3 g;
    public ga4 h;
    public j9c i;
    public j9c j;
    public int k;
    public lk7 l;
    public lk7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public x5a s;
    public boolean t;
    public boolean u;
    public long v;

    public em7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new l48(10);
        this.d = new qm7();
        this.e = new vx4();
        this.n = -9223372036854775807L;
        this.f = new ap3((byte) 12);
        rq3 rq3Var = new rq3();
        this.g = rq3Var;
        this.j = rq3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (kq8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((usb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, u21 u21Var) {
        vx4 vx4Var;
        qm7 qm7Var;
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
        gm7 gm7Var;
        boolean z2;
        lk7 lk7Var;
        int i9;
        x5a gv2Var;
        lk7 lk7Var2;
        x5a x5aVar;
        boolean z3;
        x5a x5aVar2;
        x5a gv2Var2;
        lk7 lk7Var3;
        jk7 jk7Var;
        jk7 jk7Var2;
        char c;
        long T;
        vx4 vx4Var2;
        int A;
        this.i.getClass();
        String str = wjc.a;
        int i10 = this.k;
        vx4 vx4Var3 = this.e;
        qm7 qm7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((bd3) fa4Var, false);
            } catch (EOFException unused) {
                vx4Var = vx4Var3;
                qm7Var = qm7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            l48 l48Var = new l48(qm7Var2.c);
            j2 = 1;
            ((bd3) fa4Var).d(l48Var.a, 0, qm7Var2.c, false);
            int i11 = qm7Var2.a & 1;
            byte b = qm7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (l48Var.c >= i12 + 4) {
                l48Var.N(i12);
                i6 = l48Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        bd3 bd3Var = (bd3) fa4Var;
                        long j6 = bd3Var.c;
                        long j7 = bd3Var.d;
                        l48Var.O(6);
                        long j8 = j7 + qm7Var2.c;
                        long m2 = j8 + l48Var.m();
                        int m3 = l48Var.m();
                        if (m3 <= 0) {
                            vx4Var2 = vx4Var3;
                            qm7Var = qm7Var2;
                        } else {
                            vx4 vx4Var4 = vx4Var3;
                            long Z = wjc.Z(qm7Var2.d, (m3 * qm7Var2.g) - 1);
                            int H = l48Var.H();
                            int H2 = l48Var.H();
                            int H3 = l48Var.H();
                            l48Var.O(2);
                            qm7Var = qm7Var2;
                            long j9 = j7 + qm7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                vx4Var2 = vx4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = l48Var.A();
                                    } else if (H3 == 2) {
                                        A = l48Var.H();
                                    } else if (H3 == 3) {
                                        A = l48Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = l48Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    vx4Var4 = vx4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = xq8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        qnd.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = xq8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        qnd.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    gv2Var = new ukc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            bd3Var.l(qm7Var.c, false);
                            vx4Var = vx4Var2;
                            lk7Var2 = this.l;
                            bd3 bd3Var2 = (bd3) fa4Var;
                            long j10 = bd3Var2.d;
                            if (lk7Var2 != null) {
                            }
                            x5aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = x5aVar2;
                            this.i.d(x5aVar2.h());
                            this.h.m0(this.s);
                            lk7Var3 = this.l;
                            if (lk7Var3 == null) {
                            }
                            lk7Var3 = this.m;
                            lr4 lr4Var = new lr4();
                            lr4Var.r = uk7.n("audio/mpeg");
                            lr4Var.s = uk7.n(qm7Var.b);
                            lr4Var.t = TLObject.FLAG_12;
                            lr4Var.M = qm7Var.e;
                            lr4Var.O = qm7Var.d;
                            lr4Var.Q = vx4Var.a;
                            lr4Var.R = vx4Var.b;
                            lr4Var.l = lk7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            wub.w(lr4Var, this.j);
                            this.p = bd3Var2.d;
                        }
                        gv2Var = null;
                        bd3Var.l(qm7Var.c, false);
                        vx4Var = vx4Var2;
                        lk7Var2 = this.l;
                        bd3 bd3Var22 = (bd3) fa4Var;
                        long j102 = bd3Var22.d;
                        if (lk7Var2 != null) {
                        }
                        x5aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = x5aVar2;
                        this.i.d(x5aVar2.h());
                        this.h.m0(this.s);
                        lk7Var3 = this.l;
                        if (lk7Var3 == null) {
                        }
                        lk7Var3 = this.m;
                        lr4 lr4Var2 = new lr4();
                        lr4Var2.r = uk7.n("audio/mpeg");
                        lr4Var2.s = uk7.n(qm7Var.b);
                        lr4Var2.t = TLObject.FLAG_12;
                        lr4Var2.M = qm7Var.e;
                        lr4Var2.O = qm7Var.d;
                        lr4Var2.Q = vx4Var.a;
                        lr4Var2.R = vx4Var.b;
                        lr4Var2.l = lk7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        wub.w(lr4Var2, this.j);
                        this.p = bd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((bd3) fa4Var).f = 0;
                        vx4Var = vx4Var3;
                        qm7Var = qm7Var2;
                        gv2Var = null;
                        lk7Var2 = this.l;
                        bd3 bd3Var222 = (bd3) fa4Var;
                        long j1022 = bd3Var222.d;
                        if (lk7Var2 != null) {
                            jk7[] jk7VarArr = lk7Var2.a;
                            int length = jk7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    jk7Var = null;
                                    break;
                                }
                                jk7 jk7Var3 = jk7VarArr[i15];
                                if (dl7.class.isAssignableFrom(jk7Var3.getClass())) {
                                    jk7Var = (jk7) dl7.class.cast(jk7Var3);
                                }
                                jk7Var = null;
                                if (jk7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            dl7 dl7Var = (dl7) jk7Var;
                            if (dl7Var != null) {
                                int[] iArr = dl7Var.e;
                                jk7[] jk7VarArr2 = lk7Var2.a;
                                int length2 = jk7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        jk7Var2 = null;
                                        break;
                                    }
                                    jk7 jk7Var4 = jk7VarArr2[i16];
                                    if (usb.class.isAssignableFrom(jk7Var4.getClass())) {
                                        jk7Var2 = (jk7) usb.class.cast(jk7Var4);
                                    }
                                    jk7Var2 = null;
                                    if (jk7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                usb usbVar = (usb) jk7Var2;
                                if (usbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = wjc.T(Long.parseLong((String) usbVar.c.get(0)));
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
                                    long j12 = j1022 + dl7Var.c + iArr[i19];
                                    j11 += dl7Var.d + dl7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                x5aVar = new el7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (x5aVar == null) {
                                        if (gv2Var == null) {
                                            gv2Var = g(bd3Var222);
                                        }
                                        x5aVar = gv2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !x5aVar.c()) {
                                        gv2Var2 = new ot5(x5aVar.h(), bd3Var222.d, x5aVar.a());
                                    } else if ((x5aVar instanceof gv2) || x5aVar.c() || (i1422 & 1) == 0) {
                                        x5aVar2 = x5aVar;
                                    } else {
                                        long h = x5aVar.h();
                                        long a = x5aVar.a() != -1 ? x5aVar.a() : bd3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            x5aVar2 = g(bd3Var222);
                                        } else {
                                            long b2 = x5aVar.b() != -1 ? x5aVar.b() : 0L;
                                            int a2 = p2f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                x5aVar2 = g(bd3Var222);
                                            } else {
                                                gv2Var2 = new gv2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    x5aVar2 = gv2Var2;
                                } else {
                                    x5aVar2 = new w5a(-9223372036854775807L);
                                }
                                this.s = x5aVar2;
                                this.i.d(x5aVar2.h());
                                this.h.m0(this.s);
                                lk7Var3 = this.l;
                                if (lk7Var3 == null && (i1422 & 8) == 0) {
                                    lk7 lk7Var4 = this.m;
                                    if (lk7Var4 != null) {
                                        lk7Var3 = lk7Var3.b(lk7Var4);
                                    }
                                } else {
                                    lk7Var3 = this.m;
                                }
                                lr4 lr4Var22 = new lr4();
                                lr4Var22.r = uk7.n("audio/mpeg");
                                lr4Var22.s = uk7.n(qm7Var.b);
                                lr4Var22.t = TLObject.FLAG_12;
                                lr4Var22.M = qm7Var.e;
                                lr4Var22.O = qm7Var.d;
                                lr4Var22.Q = vx4Var.a;
                                lr4Var22.R = vx4Var.b;
                                lr4Var22.l = lk7Var3;
                                if (this.s.g() != -2147483647) {
                                    lr4Var22.i = this.s.g();
                                }
                                wub.w(lr4Var22, this.j);
                                this.p = bd3Var222.d;
                            }
                        }
                        x5aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = x5aVar2;
                        this.i.d(x5aVar2.h());
                        this.h.m0(this.s);
                        lk7Var3 = this.l;
                        if (lk7Var3 == null) {
                        }
                        lk7Var3 = this.m;
                        lr4 lr4Var222 = new lr4();
                        lr4Var222.r = uk7.n("audio/mpeg");
                        lr4Var222.s = uk7.n(qm7Var.b);
                        lr4Var222.t = TLObject.FLAG_12;
                        lr4Var222.M = qm7Var.e;
                        lr4Var222.O = qm7Var.d;
                        lr4Var222.Q = vx4Var.a;
                        lr4Var222.R = vx4Var.b;
                        lr4Var222.l = lk7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        wub.w(lr4Var222, this.j);
                        this.p = bd3Var222.d;
                    }
                }
                qm7Var = qm7Var2;
                m = l48Var.m();
                int E = (m & 1) != 0 ? l48Var.E() : -1;
                long C = (m & 2) != 0 ? l48Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = l48Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    l48Var.O(4);
                }
                if (l48Var.a() >= 24) {
                    String y = l48Var.y(9, StandardCharsets.UTF_8);
                    l48Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(l48Var.m());
                    int H4 = l48Var.H();
                    int H5 = l48Var.H();
                    fm7 a3 = fm7.a(H4);
                    fm7 a4 = fm7.a(H5);
                    gm7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new gm7(intBitsToFloat, a3, a4);
                    l48Var.O(2);
                    int D = l48Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    gm7Var = null;
                }
                long j13 = E;
                zp6 zp6Var = new zp6();
                qm7 qm7Var3 = new qm7();
                qm7Var3.a = qm7Var.a;
                qm7Var3.b = qm7Var.b;
                qm7Var3.c = qm7Var.c;
                qm7Var3.d = qm7Var.d;
                qm7Var3.e = qm7Var.e;
                qm7Var3.f = qm7Var.f;
                qm7Var3.g = qm7Var.g;
                zp6Var.d = qm7Var3;
                zp6Var.a = j13;
                zp6Var.b = i8;
                zp6Var.c = i7;
                qm7 qm7Var4 = (qm7) zp6Var.d;
                vx4Var = vx4Var3;
                if ((vx4Var.a != -1 || vx4Var.b == -1) && i8 != -1 && i7 != -1) {
                    vx4Var.a = i8;
                    vx4Var.b = i7;
                }
                if (gm7Var != null) {
                    z2 = false;
                    lk7Var = new lk7(gm7Var);
                } else {
                    z2 = false;
                    lk7Var = null;
                }
                this.m = lk7Var;
                bd3 bd3Var3 = (bd3) fa4Var;
                long j14 = bd3Var3.d;
                bd3Var3.l(qm7Var.c, z2);
                long j15 = bd3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = zp6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = xq8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            qnd.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        gv2Var = new ubd(j14, qm7Var4.c, a5, C, jArr);
                        lk7Var2 = this.l;
                        bd3 bd3Var2222 = (bd3) fa4Var;
                        long j10222 = bd3Var2222.d;
                        if (lk7Var2 != null) {
                        }
                        x5aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = x5aVar2;
                        this.i.d(x5aVar2.h());
                        this.h.m0(this.s);
                        lk7Var3 = this.l;
                        if (lk7Var3 == null) {
                        }
                        lk7Var3 = this.m;
                        lr4 lr4Var2222 = new lr4();
                        lr4Var2222.r = uk7.n("audio/mpeg");
                        lr4Var2222.s = uk7.n(qm7Var.b);
                        lr4Var2222.t = TLObject.FLAG_12;
                        lr4Var2222.M = qm7Var.e;
                        lr4Var2222.O = qm7Var.d;
                        lr4Var2222.Q = vx4Var.a;
                        lr4Var2222.R = vx4Var.b;
                        lr4Var2222.l = lk7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        wub.w(lr4Var2222, this.j);
                        this.p = bd3Var2222.d;
                    }
                    gv2Var = null;
                    lk7Var2 = this.l;
                    bd3 bd3Var22222 = (bd3) fa4Var;
                    long j102222 = bd3Var22222.d;
                    if (lk7Var2 != null) {
                    }
                    x5aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = x5aVar2;
                    this.i.d(x5aVar2.h());
                    this.h.m0(this.s);
                    lk7Var3 = this.l;
                    if (lk7Var3 == null) {
                    }
                    lk7Var3 = this.m;
                    lr4 lr4Var22222 = new lr4();
                    lr4Var22222.r = uk7.n("audio/mpeg");
                    lr4Var22222.s = uk7.n(qm7Var.b);
                    lr4Var22222.t = TLObject.FLAG_12;
                    lr4Var22222.M = qm7Var.e;
                    lr4Var22222.O = qm7Var.d;
                    lr4Var22222.Q = vx4Var.a;
                    lr4Var22222.R = vx4Var.b;
                    lr4Var22222.l = lk7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    wub.w(lr4Var22222, this.j);
                    this.p = bd3Var22222.d;
                } else {
                    long a6 = zp6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = qm7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = qm7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = p2f.a(j17, a6);
                        if (a7 != -2147483647) {
                            gv2Var = new gv2(j18, j14 + qm7Var4.c, a7, kye.b(g1f.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            lk7Var2 = this.l;
                            bd3 bd3Var222222 = (bd3) fa4Var;
                            long j1022222 = bd3Var222222.d;
                            if (lk7Var2 != null) {
                            }
                            x5aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = x5aVar2;
                            this.i.d(x5aVar2.h());
                            this.h.m0(this.s);
                            lk7Var3 = this.l;
                            if (lk7Var3 == null) {
                            }
                            lk7Var3 = this.m;
                            lr4 lr4Var222222 = new lr4();
                            lr4Var222222.r = uk7.n("audio/mpeg");
                            lr4Var222222.s = uk7.n(qm7Var.b);
                            lr4Var222222.t = TLObject.FLAG_12;
                            lr4Var222222.M = qm7Var.e;
                            lr4Var222222.O = qm7Var.d;
                            lr4Var222222.Q = vx4Var.a;
                            lr4Var222222.R = vx4Var.b;
                            lr4Var222222.l = lk7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            wub.w(lr4Var222222, this.j);
                            this.p = bd3Var222222.d;
                        }
                    }
                    gv2Var = null;
                    lk7Var2 = this.l;
                    bd3 bd3Var2222222 = (bd3) fa4Var;
                    long j10222222 = bd3Var2222222.d;
                    if (lk7Var2 != null) {
                    }
                    x5aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = x5aVar2;
                    this.i.d(x5aVar2.h());
                    this.h.m0(this.s);
                    lk7Var3 = this.l;
                    if (lk7Var3 == null) {
                    }
                    lk7Var3 = this.m;
                    lr4 lr4Var2222222 = new lr4();
                    lr4Var2222222.r = uk7.n("audio/mpeg");
                    lr4Var2222222.s = uk7.n(qm7Var.b);
                    lr4Var2222222.t = TLObject.FLAG_12;
                    lr4Var2222222.M = qm7Var.e;
                    lr4Var2222222.O = qm7Var.d;
                    lr4Var2222222.Q = vx4Var.a;
                    lr4Var2222222.R = vx4Var.b;
                    lr4Var2222222.l = lk7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    wub.w(lr4Var2222222, this.j);
                    this.p = bd3Var2222222.d;
                }
            }
            if (l48Var.c >= 40) {
                l48Var.N(36);
                if (l48Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    qm7Var = qm7Var2;
                    m = l48Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (l48Var.a() >= 24) {
                    }
                    long j132 = E;
                    zp6 zp6Var2 = new zp6();
                    qm7 qm7Var32 = new qm7();
                    qm7Var32.a = qm7Var.a;
                    qm7Var32.b = qm7Var.b;
                    qm7Var32.c = qm7Var.c;
                    qm7Var32.d = qm7Var.d;
                    qm7Var32.e = qm7Var.e;
                    qm7Var32.f = qm7Var.f;
                    qm7Var32.g = qm7Var.g;
                    zp6Var2.d = qm7Var32;
                    zp6Var2.a = j132;
                    zp6Var2.b = i8;
                    zp6Var2.c = i7;
                    qm7 qm7Var42 = (qm7) zp6Var2.d;
                    vx4Var = vx4Var3;
                    if (vx4Var.a != -1) {
                    }
                    vx4Var.a = i8;
                    vx4Var.b = i7;
                    if (gm7Var != null) {
                    }
                    this.m = lk7Var;
                    bd3 bd3Var32 = (bd3) fa4Var;
                    long j142 = bd3Var32.d;
                    bd3Var32.l(qm7Var.c, z2);
                    long j152 = bd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            qm7Var = qm7Var2;
            m = l48Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (l48Var.a() >= 24) {
            }
            long j1322 = E;
            zp6 zp6Var22 = new zp6();
            qm7 qm7Var322 = new qm7();
            qm7Var322.a = qm7Var.a;
            qm7Var322.b = qm7Var.b;
            qm7Var322.c = qm7Var.c;
            qm7Var322.d = qm7Var.d;
            qm7Var322.e = qm7Var.e;
            qm7Var322.f = qm7Var.f;
            qm7Var322.g = qm7Var.g;
            zp6Var22.d = qm7Var322;
            zp6Var22.a = j1322;
            zp6Var22.b = i8;
            zp6Var22.c = i7;
            qm7 qm7Var422 = (qm7) zp6Var22.d;
            vx4Var = vx4Var3;
            if (vx4Var.a != -1) {
            }
            vx4Var.a = i8;
            vx4Var.b = i7;
            if (gm7Var != null) {
            }
            this.m = lk7Var;
            bd3 bd3Var322 = (bd3) fa4Var;
            long j1422 = bd3Var322.d;
            bd3Var322.l(qm7Var.c, z2);
            long j1522 = bd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            vx4Var = vx4Var3;
            qm7Var = qm7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((bd3) fa4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((bd3) fa4Var).l(i21, false);
                    if (this.r != 0) {
                        ((bd3) fa4Var).f = i4;
                        bd3 bd3Var4 = (bd3) fa4Var;
                        if (i(bd3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                x5a x5aVar3 = this.s;
                                if (x5aVar3 instanceof ot5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = vx4Var.a;
                                        if (i22 != i && (i3 = vx4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / qm7Var.d) + this.n;
                                            if (x5aVar3.h() != j4) {
                                                x5a x5aVar4 = this.s;
                                                ((ot5) x5aVar4).d.c = j4;
                                                this.h.m0(x5aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (x5aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        l48 l48Var2 = this.c;
                        l48Var2.N(i4);
                        int m4 = l48Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (xnd.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            qm7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.f(bd3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.f(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = qm7Var.c;
                            this.r = i23;
                            long j24 = bd3Var4.d + i23;
                            this.q = j24;
                            x5a x5aVar5 = this.s;
                            if (x5aVar5 instanceof ot5) {
                                nt5 nt5Var = ((ot5) x5aVar5).d;
                                long j25 = (((this.o + qm7Var.g) * j) / qm7Var.d) + j22;
                                md mdVar = nt5Var.b;
                                int i24 = mdVar.b;
                                if (i24 == 0 || j25 - mdVar.i0(i24 - 1) >= 100000) {
                                    nt5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    md mdVar2 = nt5Var.b;
                                    int i25 = mdVar2.b;
                                    if (i25 != 0 && j26 - mdVar2.i0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        bd3Var4.l(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(fa4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / qm7Var.d), 1, qm7Var.c, 0, null);
                            this.o += qm7Var.g;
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
        f = this.j.f(fa4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        return j((bd3) fa4Var, true);
    }

    @Override // ea4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        x5a x5aVar = this.s;
        if (x5aVar instanceof ot5) {
            md mdVar = ((ot5) x5aVar).d.b;
            int i = mdVar.b;
            if (i == 0 || j2 - mdVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.h = ga4Var;
        j9c e0 = ga4Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.B();
    }

    public final gv2 g(bd3 bd3Var) {
        l48 l48Var = this.c;
        bd3Var.d(l48Var.a, 0, 4, false);
        l48Var.N(0);
        int m = l48Var.m();
        qm7 qm7Var = this.d;
        qm7Var.a(m);
        return new gv2(bd3Var.c, bd3Var.d, qm7Var.f, qm7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof gv2) && ((fv2) obj).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            gv2 gv2Var = (gv2) this.s;
            this.s = new gv2(this.q, gv2Var.b, gv2Var.e, gv2Var.c, gv2Var.g, false, gv2Var.i);
            ga4 ga4Var = this.h;
            ga4Var.getClass();
            ga4Var.m0(this.s);
            j9c j9cVar = this.i;
            j9cVar.getClass();
            j9cVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.e() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(bd3 bd3Var) {
        x5a x5aVar = this.s;
        if (x5aVar != null) {
            long a = x5aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !bd3Var.d(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(bd3 bd3Var, boolean z) {
        int i;
        int i2;
        int a;
        bd3Var.f = 0;
        if (bd3Var.d == 0) {
            int i3 = this.a;
            lk7 S = this.f.S(bd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? yp5.c : null, 131072);
            this.l = S;
            if (S != null) {
                this.e.b(S);
            }
            i = (int) bd3Var.e();
            if (!z) {
                bd3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(bd3Var)) {
                l48 l48Var = this.c;
                l48Var.N(0);
                int m = l48Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = xnd.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    bd3Var.a(a - 4, false);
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
                        bd3Var.f = 0;
                        bd3Var.a(i + i6, false);
                    } else {
                        bd3Var.l(1, false);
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
            bd3Var.l(i + i5, false);
        } else {
            bd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }

    public em7(int i) {
        this(i, -9223372036854775807L);
    }
}
