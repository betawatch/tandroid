// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aj7 implements n84 {
    public static final l07 w = new l07((byte) 17);
    public final int a;
    public final long b;
    public final b08 c;
    public final mj7 d;
    public final av4 e;
    public final jj3 f;
    public final zo3 g;
    public p84 h;
    public o4c i;
    public o4c j;
    public int k;
    public ch7 l;
    public ch7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public p1a s;
    public boolean t;
    public boolean u;
    public long v;

    public aj7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new b08(10);
        this.d = new mj7();
        this.e = new av4();
        this.n = -9223372036854775807L;
        this.f = new jj3((byte) 12);
        zo3 zo3Var = new zo3();
        this.g = zo3Var;
        this.j = zo3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (xl8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((ynb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o84 o84Var, w11 w11Var) {
        av4 av4Var;
        mj7 mj7Var;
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
        cj7 cj7Var;
        boolean z2;
        ch7 ch7Var;
        int i9;
        p1a tt2Var;
        ch7 ch7Var2;
        p1a p1aVar;
        boolean z3;
        p1a p1aVar2;
        p1a tt2Var2;
        ch7 ch7Var3;
        ah7 ah7Var;
        ah7 ah7Var2;
        char c;
        long T;
        av4 av4Var2;
        int A;
        this.i.getClass();
        String str = xec.a;
        int i10 = this.k;
        av4 av4Var3 = this.e;
        mj7 mj7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((lb3) o84Var, false);
            } catch (EOFException unused) {
                av4Var = av4Var3;
                mj7Var = mj7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            b08 b08Var = new b08(mj7Var2.c);
            j2 = 1;
            ((lb3) o84Var).d(b08Var.a, 0, mj7Var2.c, false);
            int i11 = mj7Var2.a & 1;
            byte b = mj7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (b08Var.c >= i12 + 4) {
                b08Var.N(i12);
                i6 = b08Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        lb3 lb3Var = (lb3) o84Var;
                        long j6 = lb3Var.c;
                        long j7 = lb3Var.d;
                        b08Var.O(6);
                        long j8 = j7 + mj7Var2.c;
                        long m2 = j8 + b08Var.m();
                        int m3 = b08Var.m();
                        if (m3 <= 0) {
                            av4Var2 = av4Var3;
                            mj7Var = mj7Var2;
                        } else {
                            av4 av4Var4 = av4Var3;
                            long Z = xec.Z(mj7Var2.d, (m3 * mj7Var2.g) - 1);
                            int H = b08Var.H();
                            int H2 = b08Var.H();
                            int H3 = b08Var.H();
                            b08Var.O(2);
                            mj7Var = mj7Var2;
                            long j9 = j7 + mj7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                av4Var2 = av4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = b08Var.A();
                                    } else if (H3 == 2) {
                                        A = b08Var.H();
                                    } else if (H3 == 3) {
                                        A = b08Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = b08Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    av4Var4 = av4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = km8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        bid.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = km8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        bid.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    tt2Var = new vfc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            lb3Var.m(mj7Var.c, false);
                            av4Var = av4Var2;
                            ch7Var2 = this.l;
                            lb3 lb3Var2 = (lb3) o84Var;
                            long j10 = lb3Var2.d;
                            if (ch7Var2 != null) {
                            }
                            p1aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = p1aVar2;
                            this.i.d(p1aVar2.h());
                            this.h.m0(this.s);
                            ch7Var3 = this.l;
                            if (ch7Var3 == null) {
                            }
                            ch7Var3 = this.m;
                            hp4 hp4Var = new hp4();
                            hp4Var.r = lh7.n("audio/mpeg");
                            hp4Var.s = lh7.n(mj7Var.b);
                            hp4Var.t = TLObject.FLAG_12;
                            hp4Var.M = mj7Var.e;
                            hp4Var.O = mj7Var.d;
                            hp4Var.Q = av4Var.a;
                            hp4Var.R = av4Var.b;
                            hp4Var.l = ch7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            mqb.v(hp4Var, this.j);
                            this.p = lb3Var2.d;
                        }
                        tt2Var = null;
                        lb3Var.m(mj7Var.c, false);
                        av4Var = av4Var2;
                        ch7Var2 = this.l;
                        lb3 lb3Var22 = (lb3) o84Var;
                        long j102 = lb3Var22.d;
                        if (ch7Var2 != null) {
                        }
                        p1aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = p1aVar2;
                        this.i.d(p1aVar2.h());
                        this.h.m0(this.s);
                        ch7Var3 = this.l;
                        if (ch7Var3 == null) {
                        }
                        ch7Var3 = this.m;
                        hp4 hp4Var2 = new hp4();
                        hp4Var2.r = lh7.n("audio/mpeg");
                        hp4Var2.s = lh7.n(mj7Var.b);
                        hp4Var2.t = TLObject.FLAG_12;
                        hp4Var2.M = mj7Var.e;
                        hp4Var2.O = mj7Var.d;
                        hp4Var2.Q = av4Var.a;
                        hp4Var2.R = av4Var.b;
                        hp4Var2.l = ch7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        mqb.v(hp4Var2, this.j);
                        this.p = lb3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((lb3) o84Var).f = 0;
                        av4Var = av4Var3;
                        mj7Var = mj7Var2;
                        tt2Var = null;
                        ch7Var2 = this.l;
                        lb3 lb3Var222 = (lb3) o84Var;
                        long j1022 = lb3Var222.d;
                        if (ch7Var2 != null) {
                            ah7[] ah7VarArr = ch7Var2.a;
                            int length = ah7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    ah7Var = null;
                                    break;
                                }
                                ah7 ah7Var3 = ah7VarArr[i15];
                                if (uh7.class.isAssignableFrom(ah7Var3.getClass())) {
                                    ah7Var = (ah7) uh7.class.cast(ah7Var3);
                                }
                                ah7Var = null;
                                if (ah7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            uh7 uh7Var = (uh7) ah7Var;
                            if (uh7Var != null) {
                                int[] iArr = uh7Var.e;
                                ah7[] ah7VarArr2 = ch7Var2.a;
                                int length2 = ah7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        ah7Var2 = null;
                                        break;
                                    }
                                    ah7 ah7Var4 = ah7VarArr2[i16];
                                    if (ynb.class.isAssignableFrom(ah7Var4.getClass())) {
                                        ah7Var2 = (ah7) ynb.class.cast(ah7Var4);
                                    }
                                    ah7Var2 = null;
                                    if (ah7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                ynb ynbVar = (ynb) ah7Var2;
                                if (ynbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = xec.T(Long.parseLong((String) ynbVar.c.get(0)));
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
                                    long j12 = j1022 + uh7Var.c + iArr[i19];
                                    j11 += uh7Var.d + uh7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                p1aVar = new vh7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (p1aVar == null) {
                                        if (tt2Var == null) {
                                            tt2Var = g(lb3Var222);
                                        }
                                        p1aVar = tt2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !p1aVar.c()) {
                                        tt2Var2 = new lq5(p1aVar.h(), lb3Var222.d, p1aVar.a());
                                    } else if ((p1aVar instanceof tt2) || p1aVar.c() || (i1422 & 1) == 0) {
                                        p1aVar2 = p1aVar;
                                    } else {
                                        long h = p1aVar.h();
                                        long a = p1aVar.a() != -1 ? p1aVar.a() : lb3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            p1aVar2 = g(lb3Var222);
                                        } else {
                                            long b2 = p1aVar.b() != -1 ? p1aVar.b() : 0L;
                                            int a2 = zwe.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                p1aVar2 = g(lb3Var222);
                                            } else {
                                                tt2Var2 = new tt2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    p1aVar2 = tt2Var2;
                                } else {
                                    p1aVar2 = new o1a(-9223372036854775807L);
                                }
                                this.s = p1aVar2;
                                this.i.d(p1aVar2.h());
                                this.h.m0(this.s);
                                ch7Var3 = this.l;
                                if (ch7Var3 == null && (i1422 & 8) == 0) {
                                    ch7 ch7Var4 = this.m;
                                    if (ch7Var4 != null) {
                                        ch7Var3 = ch7Var3.b(ch7Var4);
                                    }
                                } else {
                                    ch7Var3 = this.m;
                                }
                                hp4 hp4Var22 = new hp4();
                                hp4Var22.r = lh7.n("audio/mpeg");
                                hp4Var22.s = lh7.n(mj7Var.b);
                                hp4Var22.t = TLObject.FLAG_12;
                                hp4Var22.M = mj7Var.e;
                                hp4Var22.O = mj7Var.d;
                                hp4Var22.Q = av4Var.a;
                                hp4Var22.R = av4Var.b;
                                hp4Var22.l = ch7Var3;
                                if (this.s.g() != -2147483647) {
                                    hp4Var22.i = this.s.g();
                                }
                                mqb.v(hp4Var22, this.j);
                                this.p = lb3Var222.d;
                            }
                        }
                        p1aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = p1aVar2;
                        this.i.d(p1aVar2.h());
                        this.h.m0(this.s);
                        ch7Var3 = this.l;
                        if (ch7Var3 == null) {
                        }
                        ch7Var3 = this.m;
                        hp4 hp4Var222 = new hp4();
                        hp4Var222.r = lh7.n("audio/mpeg");
                        hp4Var222.s = lh7.n(mj7Var.b);
                        hp4Var222.t = TLObject.FLAG_12;
                        hp4Var222.M = mj7Var.e;
                        hp4Var222.O = mj7Var.d;
                        hp4Var222.Q = av4Var.a;
                        hp4Var222.R = av4Var.b;
                        hp4Var222.l = ch7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        mqb.v(hp4Var222, this.j);
                        this.p = lb3Var222.d;
                    }
                }
                mj7Var = mj7Var2;
                m = b08Var.m();
                int E = (m & 1) != 0 ? b08Var.E() : -1;
                long C = (m & 2) != 0 ? b08Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = b08Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    b08Var.O(4);
                }
                if (b08Var.a() >= 24) {
                    String y = b08Var.y(9, StandardCharsets.UTF_8);
                    b08Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(b08Var.m());
                    int H4 = b08Var.H();
                    int H5 = b08Var.H();
                    bj7 a3 = bj7.a(H4);
                    bj7 a4 = bj7.a(H5);
                    cj7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new cj7(intBitsToFloat, a3, a4);
                    b08Var.O(2);
                    int D = b08Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    cj7Var = null;
                }
                long j13 = E;
                um6 um6Var = new um6();
                mj7 mj7Var3 = new mj7();
                mj7Var3.a = mj7Var.a;
                mj7Var3.b = mj7Var.b;
                mj7Var3.c = mj7Var.c;
                mj7Var3.d = mj7Var.d;
                mj7Var3.e = mj7Var.e;
                mj7Var3.f = mj7Var.f;
                mj7Var3.g = mj7Var.g;
                um6Var.d = mj7Var3;
                um6Var.a = j13;
                um6Var.b = i8;
                um6Var.c = i7;
                mj7 mj7Var4 = (mj7) um6Var.d;
                av4Var = av4Var3;
                if ((av4Var.a != -1 || av4Var.b == -1) && i8 != -1 && i7 != -1) {
                    av4Var.a = i8;
                    av4Var.b = i7;
                }
                if (cj7Var != null) {
                    z2 = false;
                    ch7Var = new ch7(cj7Var);
                } else {
                    z2 = false;
                    ch7Var = null;
                }
                this.m = ch7Var;
                lb3 lb3Var3 = (lb3) o84Var;
                long j14 = lb3Var3.d;
                lb3Var3.m(mj7Var.c, z2);
                long j15 = lb3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = um6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = km8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            bid.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        tt2Var = new k6d(j14, mj7Var4.c, a5, C, jArr);
                        ch7Var2 = this.l;
                        lb3 lb3Var2222 = (lb3) o84Var;
                        long j10222 = lb3Var2222.d;
                        if (ch7Var2 != null) {
                        }
                        p1aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = p1aVar2;
                        this.i.d(p1aVar2.h());
                        this.h.m0(this.s);
                        ch7Var3 = this.l;
                        if (ch7Var3 == null) {
                        }
                        ch7Var3 = this.m;
                        hp4 hp4Var2222 = new hp4();
                        hp4Var2222.r = lh7.n("audio/mpeg");
                        hp4Var2222.s = lh7.n(mj7Var.b);
                        hp4Var2222.t = TLObject.FLAG_12;
                        hp4Var2222.M = mj7Var.e;
                        hp4Var2222.O = mj7Var.d;
                        hp4Var2222.Q = av4Var.a;
                        hp4Var2222.R = av4Var.b;
                        hp4Var2222.l = ch7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        mqb.v(hp4Var2222, this.j);
                        this.p = lb3Var2222.d;
                    }
                    tt2Var = null;
                    ch7Var2 = this.l;
                    lb3 lb3Var22222 = (lb3) o84Var;
                    long j102222 = lb3Var22222.d;
                    if (ch7Var2 != null) {
                    }
                    p1aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = p1aVar2;
                    this.i.d(p1aVar2.h());
                    this.h.m0(this.s);
                    ch7Var3 = this.l;
                    if (ch7Var3 == null) {
                    }
                    ch7Var3 = this.m;
                    hp4 hp4Var22222 = new hp4();
                    hp4Var22222.r = lh7.n("audio/mpeg");
                    hp4Var22222.s = lh7.n(mj7Var.b);
                    hp4Var22222.t = TLObject.FLAG_12;
                    hp4Var22222.M = mj7Var.e;
                    hp4Var22222.O = mj7Var.d;
                    hp4Var22222.Q = av4Var.a;
                    hp4Var22222.R = av4Var.b;
                    hp4Var22222.l = ch7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    mqb.v(hp4Var22222, this.j);
                    this.p = lb3Var22222.d;
                } else {
                    long a6 = um6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = mj7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = mj7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = zwe.a(j17, a6);
                        if (a7 != -2147483647) {
                            tt2Var = new tt2(j18, j14 + mj7Var4.c, a7, vse.b(nve.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            ch7Var2 = this.l;
                            lb3 lb3Var222222 = (lb3) o84Var;
                            long j1022222 = lb3Var222222.d;
                            if (ch7Var2 != null) {
                            }
                            p1aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = p1aVar2;
                            this.i.d(p1aVar2.h());
                            this.h.m0(this.s);
                            ch7Var3 = this.l;
                            if (ch7Var3 == null) {
                            }
                            ch7Var3 = this.m;
                            hp4 hp4Var222222 = new hp4();
                            hp4Var222222.r = lh7.n("audio/mpeg");
                            hp4Var222222.s = lh7.n(mj7Var.b);
                            hp4Var222222.t = TLObject.FLAG_12;
                            hp4Var222222.M = mj7Var.e;
                            hp4Var222222.O = mj7Var.d;
                            hp4Var222222.Q = av4Var.a;
                            hp4Var222222.R = av4Var.b;
                            hp4Var222222.l = ch7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            mqb.v(hp4Var222222, this.j);
                            this.p = lb3Var222222.d;
                        }
                    }
                    tt2Var = null;
                    ch7Var2 = this.l;
                    lb3 lb3Var2222222 = (lb3) o84Var;
                    long j10222222 = lb3Var2222222.d;
                    if (ch7Var2 != null) {
                    }
                    p1aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = p1aVar2;
                    this.i.d(p1aVar2.h());
                    this.h.m0(this.s);
                    ch7Var3 = this.l;
                    if (ch7Var3 == null) {
                    }
                    ch7Var3 = this.m;
                    hp4 hp4Var2222222 = new hp4();
                    hp4Var2222222.r = lh7.n("audio/mpeg");
                    hp4Var2222222.s = lh7.n(mj7Var.b);
                    hp4Var2222222.t = TLObject.FLAG_12;
                    hp4Var2222222.M = mj7Var.e;
                    hp4Var2222222.O = mj7Var.d;
                    hp4Var2222222.Q = av4Var.a;
                    hp4Var2222222.R = av4Var.b;
                    hp4Var2222222.l = ch7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    mqb.v(hp4Var2222222, this.j);
                    this.p = lb3Var2222222.d;
                }
            }
            if (b08Var.c >= 40) {
                b08Var.N(36);
                if (b08Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    mj7Var = mj7Var2;
                    m = b08Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (b08Var.a() >= 24) {
                    }
                    long j132 = E;
                    um6 um6Var2 = new um6();
                    mj7 mj7Var32 = new mj7();
                    mj7Var32.a = mj7Var.a;
                    mj7Var32.b = mj7Var.b;
                    mj7Var32.c = mj7Var.c;
                    mj7Var32.d = mj7Var.d;
                    mj7Var32.e = mj7Var.e;
                    mj7Var32.f = mj7Var.f;
                    mj7Var32.g = mj7Var.g;
                    um6Var2.d = mj7Var32;
                    um6Var2.a = j132;
                    um6Var2.b = i8;
                    um6Var2.c = i7;
                    mj7 mj7Var42 = (mj7) um6Var2.d;
                    av4Var = av4Var3;
                    if (av4Var.a != -1) {
                    }
                    av4Var.a = i8;
                    av4Var.b = i7;
                    if (cj7Var != null) {
                    }
                    this.m = ch7Var;
                    lb3 lb3Var32 = (lb3) o84Var;
                    long j142 = lb3Var32.d;
                    lb3Var32.m(mj7Var.c, z2);
                    long j152 = lb3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            mj7Var = mj7Var2;
            m = b08Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (b08Var.a() >= 24) {
            }
            long j1322 = E;
            um6 um6Var22 = new um6();
            mj7 mj7Var322 = new mj7();
            mj7Var322.a = mj7Var.a;
            mj7Var322.b = mj7Var.b;
            mj7Var322.c = mj7Var.c;
            mj7Var322.d = mj7Var.d;
            mj7Var322.e = mj7Var.e;
            mj7Var322.f = mj7Var.f;
            mj7Var322.g = mj7Var.g;
            um6Var22.d = mj7Var322;
            um6Var22.a = j1322;
            um6Var22.b = i8;
            um6Var22.c = i7;
            mj7 mj7Var422 = (mj7) um6Var22.d;
            av4Var = av4Var3;
            if (av4Var.a != -1) {
            }
            av4Var.a = i8;
            av4Var.b = i7;
            if (cj7Var != null) {
            }
            this.m = ch7Var;
            lb3 lb3Var322 = (lb3) o84Var;
            long j1422 = lb3Var322.d;
            lb3Var322.m(mj7Var.c, z2);
            long j1522 = lb3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            av4Var = av4Var3;
            mj7Var = mj7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((lb3) o84Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((lb3) o84Var).m(i21, false);
                    if (this.r != 0) {
                        ((lb3) o84Var).f = i4;
                        lb3 lb3Var4 = (lb3) o84Var;
                        if (i(lb3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                p1a p1aVar3 = this.s;
                                if (p1aVar3 instanceof lq5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = av4Var.a;
                                        if (i22 != i && (i3 = av4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / mj7Var.d) + this.n;
                                            if (p1aVar3.h() != j4) {
                                                p1a p1aVar4 = this.s;
                                                ((lq5) p1aVar4).d.c = j4;
                                                this.h.m0(p1aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (p1aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        b08 b08Var2 = this.c;
                        b08Var2.N(i4);
                        int m4 = b08Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (kid.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            mj7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.f(lb3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.f(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = mj7Var.c;
                            this.r = i23;
                            long j24 = lb3Var4.d + i23;
                            this.q = j24;
                            p1a p1aVar5 = this.s;
                            if (p1aVar5 instanceof lq5) {
                                kq5 kq5Var = ((lq5) p1aVar5).d;
                                long j25 = (((this.o + mj7Var.g) * j) / mj7Var.d) + j22;
                                dd ddVar = kq5Var.b;
                                int i24 = ddVar.b;
                                if (i24 == 0 || j25 - ddVar.h0(i24 - 1) >= 100000) {
                                    kq5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    dd ddVar2 = kq5Var.b;
                                    int i25 = ddVar2.b;
                                    if (i25 != 0 && j26 - ddVar2.h0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        lb3Var4.m(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(o84Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / mj7Var.d), 1, mj7Var.c, 0, null);
                            this.o += mj7Var.g;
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
        f = this.j.f(o84Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // n84
    public final boolean c(o84 o84Var) {
        return j((lb3) o84Var, true);
    }

    @Override // n84
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        p1a p1aVar = this.s;
        if (p1aVar instanceof lq5) {
            dd ddVar = ((lq5) p1aVar).d.b;
            int i = ddVar.b;
            if (i == 0 || j2 - ddVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // n84
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        this.h = p84Var;
        o4c e0 = p84Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.D();
    }

    public final tt2 g(lb3 lb3Var) {
        b08 b08Var = this.c;
        lb3Var.d(b08Var.a, 0, 4, false);
        b08Var.N(0);
        int m = b08Var.m();
        mj7 mj7Var = this.d;
        mj7Var.a(m);
        return new tt2(lb3Var.c, lb3Var.d, mj7Var.f, mj7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof tt2) && ((st2) obj).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            tt2 tt2Var = (tt2) this.s;
            this.s = new tt2(this.q, tt2Var.b, tt2Var.e, tt2Var.c, tt2Var.g, false, tt2Var.i);
            p84 p84Var = this.h;
            p84Var.getClass();
            p84Var.m0(this.s);
            o4c o4cVar = this.i;
            o4cVar.getClass();
            o4cVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.e() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(lb3 lb3Var) {
        p1a p1aVar = this.s;
        if (p1aVar != null) {
            long a = p1aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !lb3Var.d(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(lb3 lb3Var, boolean z) {
        int i;
        int i2;
        int a;
        lb3Var.f = 0;
        if (lb3Var.d == 0) {
            int i3 = this.a;
            ch7 c0 = this.f.c0(lb3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? um5.c : null, 131072);
            this.l = c0;
            if (c0 != null) {
                this.e.b(c0);
            }
            i = (int) lb3Var.e();
            if (!z) {
                lb3Var.m(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(lb3Var)) {
                b08 b08Var = this.c;
                b08Var.N(0);
                int m = b08Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = kid.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    lb3Var.a(a - 4, false);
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
                        lb3Var.f = 0;
                        lb3Var.a(i + i6, false);
                    } else {
                        lb3Var.m(1, false);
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
            lb3Var.m(i + i5, false);
        } else {
            lb3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }

    public aj7(int i) {
        this(i, -9223372036854775807L);
    }
}
