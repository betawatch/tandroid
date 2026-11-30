// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ck7 implements p84 {
    public static final j17 w = new j17((byte) 27);
    public final int a;
    public final long b;
    public final i18 c;
    public final ok7 d;
    public final vv4 e;
    public final h44 f;
    public final cp3 g;
    public r84 h;
    public v5c i;
    public v5c j;
    public int k;
    public fi7 l;
    public fi7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public w2a s;
    public boolean t;
    public boolean u;
    public long v;

    public ck7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new i18(10);
        this.d = new ok7();
        this.e = new vv4();
        this.n = -9223372036854775807L;
        this.f = new h44((byte) 10);
        cp3 cp3Var = new cp3();
        this.g = cp3Var;
        this.j = cp3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (gn8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((gpb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(q84 q84Var, w11 w11Var) {
        vv4 vv4Var;
        ok7 ok7Var;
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
        ek7 ek7Var;
        boolean z2;
        fi7 fi7Var;
        int i9;
        w2a tt2Var;
        fi7 fi7Var2;
        w2a w2aVar;
        boolean z3;
        w2a w2aVar2;
        w2a tt2Var2;
        fi7 fi7Var3;
        di7 di7Var;
        di7 di7Var2;
        char c;
        long T;
        vv4 vv4Var2;
        int A;
        this.i.getClass();
        String str = egc.a;
        int i10 = this.k;
        vv4 vv4Var3 = this.e;
        ok7 ok7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((ob3) q84Var, false);
            } catch (EOFException unused) {
                vv4Var = vv4Var3;
                ok7Var = ok7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            i18 i18Var = new i18(ok7Var2.c);
            j2 = 1;
            ((ob3) q84Var).d(i18Var.a, 0, ok7Var2.c, false);
            int i11 = ok7Var2.a & 1;
            byte b = ok7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (i18Var.c >= i12 + 4) {
                i18Var.N(i12);
                i6 = i18Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        ob3 ob3Var = (ob3) q84Var;
                        long j6 = ob3Var.c;
                        long j7 = ob3Var.d;
                        i18Var.O(6);
                        long j8 = j7 + ok7Var2.c;
                        long m2 = j8 + i18Var.m();
                        int m3 = i18Var.m();
                        if (m3 <= 0) {
                            vv4Var2 = vv4Var3;
                            ok7Var = ok7Var2;
                        } else {
                            vv4 vv4Var4 = vv4Var3;
                            long Z = egc.Z(ok7Var2.d, (m3 * ok7Var2.g) - 1);
                            int H = i18Var.H();
                            int H2 = i18Var.H();
                            int H3 = i18Var.H();
                            i18Var.O(2);
                            ok7Var = ok7Var2;
                            long j9 = j7 + ok7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                vv4Var2 = vv4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = i18Var.A();
                                    } else if (H3 == 2) {
                                        A = i18Var.H();
                                    } else if (H3 == 3) {
                                        A = i18Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = i18Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    vv4Var4 = vv4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = tn8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        xjd.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = tn8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        xjd.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    tt2Var = new chc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            ob3Var.m(ok7Var.c, false);
                            vv4Var = vv4Var2;
                            fi7Var2 = this.l;
                            ob3 ob3Var2 = (ob3) q84Var;
                            long j10 = ob3Var2.d;
                            if (fi7Var2 != null) {
                            }
                            w2aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = w2aVar2;
                            this.i.d(w2aVar2.h());
                            this.h.m0(this.s);
                            fi7Var3 = this.l;
                            if (fi7Var3 == null) {
                            }
                            fi7Var3 = this.m;
                            mp4 mp4Var = new mp4();
                            mp4Var.r = oi7.n("audio/mpeg");
                            mp4Var.s = oi7.n(ok7Var.b);
                            mp4Var.t = TLObject.FLAG_12;
                            mp4Var.M = ok7Var.e;
                            mp4Var.O = ok7Var.d;
                            mp4Var.Q = vv4Var.a;
                            mp4Var.R = vv4Var.b;
                            mp4Var.l = fi7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            irb.w(mp4Var, this.j);
                            this.p = ob3Var2.d;
                        }
                        tt2Var = null;
                        ob3Var.m(ok7Var.c, false);
                        vv4Var = vv4Var2;
                        fi7Var2 = this.l;
                        ob3 ob3Var22 = (ob3) q84Var;
                        long j102 = ob3Var22.d;
                        if (fi7Var2 != null) {
                        }
                        w2aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = w2aVar2;
                        this.i.d(w2aVar2.h());
                        this.h.m0(this.s);
                        fi7Var3 = this.l;
                        if (fi7Var3 == null) {
                        }
                        fi7Var3 = this.m;
                        mp4 mp4Var2 = new mp4();
                        mp4Var2.r = oi7.n("audio/mpeg");
                        mp4Var2.s = oi7.n(ok7Var.b);
                        mp4Var2.t = TLObject.FLAG_12;
                        mp4Var2.M = ok7Var.e;
                        mp4Var2.O = ok7Var.d;
                        mp4Var2.Q = vv4Var.a;
                        mp4Var2.R = vv4Var.b;
                        mp4Var2.l = fi7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        irb.w(mp4Var2, this.j);
                        this.p = ob3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((ob3) q84Var).f = 0;
                        vv4Var = vv4Var3;
                        ok7Var = ok7Var2;
                        tt2Var = null;
                        fi7Var2 = this.l;
                        ob3 ob3Var222 = (ob3) q84Var;
                        long j1022 = ob3Var222.d;
                        if (fi7Var2 != null) {
                            di7[] di7VarArr = fi7Var2.a;
                            int length = di7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    di7Var = null;
                                    break;
                                }
                                di7 di7Var3 = di7VarArr[i15];
                                if (xi7.class.isAssignableFrom(di7Var3.getClass())) {
                                    di7Var = (di7) xi7.class.cast(di7Var3);
                                }
                                di7Var = null;
                                if (di7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            xi7 xi7Var = (xi7) di7Var;
                            if (xi7Var != null) {
                                int[] iArr = xi7Var.e;
                                di7[] di7VarArr2 = fi7Var2.a;
                                int length2 = di7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        di7Var2 = null;
                                        break;
                                    }
                                    di7 di7Var4 = di7VarArr2[i16];
                                    if (gpb.class.isAssignableFrom(di7Var4.getClass())) {
                                        di7Var2 = (di7) gpb.class.cast(di7Var4);
                                    }
                                    di7Var2 = null;
                                    if (di7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                gpb gpbVar = (gpb) di7Var2;
                                if (gpbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = egc.T(Long.parseLong((String) gpbVar.c.get(0)));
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
                                    long j12 = j1022 + xi7Var.c + iArr[i19];
                                    j11 += xi7Var.d + xi7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                w2aVar = new yi7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (w2aVar == null) {
                                        if (tt2Var == null) {
                                            tt2Var = g(ob3Var222);
                                        }
                                        w2aVar = tt2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !w2aVar.c()) {
                                        tt2Var2 = new pr5(w2aVar.h(), ob3Var222.d, w2aVar.a());
                                    } else if ((w2aVar instanceof tt2) || w2aVar.c() || (i1422 & 1) == 0) {
                                        w2aVar2 = w2aVar;
                                    } else {
                                        long h = w2aVar.h();
                                        long a = w2aVar.a() != -1 ? w2aVar.a() : ob3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            w2aVar2 = g(ob3Var222);
                                        } else {
                                            long b2 = w2aVar.b() != -1 ? w2aVar.b() : 0L;
                                            int a2 = xye.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                w2aVar2 = g(ob3Var222);
                                            } else {
                                                tt2Var2 = new tt2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    w2aVar2 = tt2Var2;
                                } else {
                                    w2aVar2 = new v2a(-9223372036854775807L);
                                }
                                this.s = w2aVar2;
                                this.i.d(w2aVar2.h());
                                this.h.m0(this.s);
                                fi7Var3 = this.l;
                                if (fi7Var3 == null && (i1422 & 8) == 0) {
                                    fi7 fi7Var4 = this.m;
                                    if (fi7Var4 != null) {
                                        fi7Var3 = fi7Var3.b(fi7Var4);
                                    }
                                } else {
                                    fi7Var3 = this.m;
                                }
                                mp4 mp4Var22 = new mp4();
                                mp4Var22.r = oi7.n("audio/mpeg");
                                mp4Var22.s = oi7.n(ok7Var.b);
                                mp4Var22.t = TLObject.FLAG_12;
                                mp4Var22.M = ok7Var.e;
                                mp4Var22.O = ok7Var.d;
                                mp4Var22.Q = vv4Var.a;
                                mp4Var22.R = vv4Var.b;
                                mp4Var22.l = fi7Var3;
                                if (this.s.g() != -2147483647) {
                                    mp4Var22.i = this.s.g();
                                }
                                irb.w(mp4Var22, this.j);
                                this.p = ob3Var222.d;
                            }
                        }
                        w2aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = w2aVar2;
                        this.i.d(w2aVar2.h());
                        this.h.m0(this.s);
                        fi7Var3 = this.l;
                        if (fi7Var3 == null) {
                        }
                        fi7Var3 = this.m;
                        mp4 mp4Var222 = new mp4();
                        mp4Var222.r = oi7.n("audio/mpeg");
                        mp4Var222.s = oi7.n(ok7Var.b);
                        mp4Var222.t = TLObject.FLAG_12;
                        mp4Var222.M = ok7Var.e;
                        mp4Var222.O = ok7Var.d;
                        mp4Var222.Q = vv4Var.a;
                        mp4Var222.R = vv4Var.b;
                        mp4Var222.l = fi7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        irb.w(mp4Var222, this.j);
                        this.p = ob3Var222.d;
                    }
                }
                ok7Var = ok7Var2;
                m = i18Var.m();
                int E = (m & 1) != 0 ? i18Var.E() : -1;
                long C = (m & 2) != 0 ? i18Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = i18Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    i18Var.O(4);
                }
                if (i18Var.a() >= 24) {
                    String y = i18Var.y(9, StandardCharsets.UTF_8);
                    i18Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(i18Var.m());
                    int H4 = i18Var.H();
                    int H5 = i18Var.H();
                    dk7 a3 = dk7.a(H4);
                    dk7 a4 = dk7.a(H5);
                    ek7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new ek7(intBitsToFloat, a3, a4);
                    i18Var.O(2);
                    int D = i18Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    ek7Var = null;
                }
                long j13 = E;
                xn6 xn6Var = new xn6();
                ok7 ok7Var3 = new ok7();
                ok7Var3.a = ok7Var.a;
                ok7Var3.b = ok7Var.b;
                ok7Var3.c = ok7Var.c;
                ok7Var3.d = ok7Var.d;
                ok7Var3.e = ok7Var.e;
                ok7Var3.f = ok7Var.f;
                ok7Var3.g = ok7Var.g;
                xn6Var.d = ok7Var3;
                xn6Var.a = j13;
                xn6Var.b = i8;
                xn6Var.c = i7;
                ok7 ok7Var4 = (ok7) xn6Var.d;
                vv4Var = vv4Var3;
                if ((vv4Var.a != -1 || vv4Var.b == -1) && i8 != -1 && i7 != -1) {
                    vv4Var.a = i8;
                    vv4Var.b = i7;
                }
                if (ek7Var != null) {
                    z2 = false;
                    fi7Var = new fi7(ek7Var);
                } else {
                    z2 = false;
                    fi7Var = null;
                }
                this.m = fi7Var;
                ob3 ob3Var3 = (ob3) q84Var;
                long j14 = ob3Var3.d;
                ob3Var3.m(ok7Var.c, z2);
                long j15 = ob3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = xn6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = tn8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            xjd.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        tt2Var = new d8d(j14, ok7Var4.c, a5, C, jArr);
                        fi7Var2 = this.l;
                        ob3 ob3Var2222 = (ob3) q84Var;
                        long j10222 = ob3Var2222.d;
                        if (fi7Var2 != null) {
                        }
                        w2aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = w2aVar2;
                        this.i.d(w2aVar2.h());
                        this.h.m0(this.s);
                        fi7Var3 = this.l;
                        if (fi7Var3 == null) {
                        }
                        fi7Var3 = this.m;
                        mp4 mp4Var2222 = new mp4();
                        mp4Var2222.r = oi7.n("audio/mpeg");
                        mp4Var2222.s = oi7.n(ok7Var.b);
                        mp4Var2222.t = TLObject.FLAG_12;
                        mp4Var2222.M = ok7Var.e;
                        mp4Var2222.O = ok7Var.d;
                        mp4Var2222.Q = vv4Var.a;
                        mp4Var2222.R = vv4Var.b;
                        mp4Var2222.l = fi7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        irb.w(mp4Var2222, this.j);
                        this.p = ob3Var2222.d;
                    }
                    tt2Var = null;
                    fi7Var2 = this.l;
                    ob3 ob3Var22222 = (ob3) q84Var;
                    long j102222 = ob3Var22222.d;
                    if (fi7Var2 != null) {
                    }
                    w2aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = w2aVar2;
                    this.i.d(w2aVar2.h());
                    this.h.m0(this.s);
                    fi7Var3 = this.l;
                    if (fi7Var3 == null) {
                    }
                    fi7Var3 = this.m;
                    mp4 mp4Var22222 = new mp4();
                    mp4Var22222.r = oi7.n("audio/mpeg");
                    mp4Var22222.s = oi7.n(ok7Var.b);
                    mp4Var22222.t = TLObject.FLAG_12;
                    mp4Var22222.M = ok7Var.e;
                    mp4Var22222.O = ok7Var.d;
                    mp4Var22222.Q = vv4Var.a;
                    mp4Var22222.R = vv4Var.b;
                    mp4Var22222.l = fi7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    irb.w(mp4Var22222, this.j);
                    this.p = ob3Var22222.d;
                } else {
                    long a6 = xn6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = ok7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = ok7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = xye.a(j17, a6);
                        if (a7 != -2147483647) {
                            tt2Var = new tt2(j18, j14 + ok7Var4.c, a7, que.b(kxe.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            fi7Var2 = this.l;
                            ob3 ob3Var222222 = (ob3) q84Var;
                            long j1022222 = ob3Var222222.d;
                            if (fi7Var2 != null) {
                            }
                            w2aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = w2aVar2;
                            this.i.d(w2aVar2.h());
                            this.h.m0(this.s);
                            fi7Var3 = this.l;
                            if (fi7Var3 == null) {
                            }
                            fi7Var3 = this.m;
                            mp4 mp4Var222222 = new mp4();
                            mp4Var222222.r = oi7.n("audio/mpeg");
                            mp4Var222222.s = oi7.n(ok7Var.b);
                            mp4Var222222.t = TLObject.FLAG_12;
                            mp4Var222222.M = ok7Var.e;
                            mp4Var222222.O = ok7Var.d;
                            mp4Var222222.Q = vv4Var.a;
                            mp4Var222222.R = vv4Var.b;
                            mp4Var222222.l = fi7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            irb.w(mp4Var222222, this.j);
                            this.p = ob3Var222222.d;
                        }
                    }
                    tt2Var = null;
                    fi7Var2 = this.l;
                    ob3 ob3Var2222222 = (ob3) q84Var;
                    long j10222222 = ob3Var2222222.d;
                    if (fi7Var2 != null) {
                    }
                    w2aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = w2aVar2;
                    this.i.d(w2aVar2.h());
                    this.h.m0(this.s);
                    fi7Var3 = this.l;
                    if (fi7Var3 == null) {
                    }
                    fi7Var3 = this.m;
                    mp4 mp4Var2222222 = new mp4();
                    mp4Var2222222.r = oi7.n("audio/mpeg");
                    mp4Var2222222.s = oi7.n(ok7Var.b);
                    mp4Var2222222.t = TLObject.FLAG_12;
                    mp4Var2222222.M = ok7Var.e;
                    mp4Var2222222.O = ok7Var.d;
                    mp4Var2222222.Q = vv4Var.a;
                    mp4Var2222222.R = vv4Var.b;
                    mp4Var2222222.l = fi7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    irb.w(mp4Var2222222, this.j);
                    this.p = ob3Var2222222.d;
                }
            }
            if (i18Var.c >= 40) {
                i18Var.N(36);
                if (i18Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    ok7Var = ok7Var2;
                    m = i18Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (i18Var.a() >= 24) {
                    }
                    long j132 = E;
                    xn6 xn6Var2 = new xn6();
                    ok7 ok7Var32 = new ok7();
                    ok7Var32.a = ok7Var.a;
                    ok7Var32.b = ok7Var.b;
                    ok7Var32.c = ok7Var.c;
                    ok7Var32.d = ok7Var.d;
                    ok7Var32.e = ok7Var.e;
                    ok7Var32.f = ok7Var.f;
                    ok7Var32.g = ok7Var.g;
                    xn6Var2.d = ok7Var32;
                    xn6Var2.a = j132;
                    xn6Var2.b = i8;
                    xn6Var2.c = i7;
                    ok7 ok7Var42 = (ok7) xn6Var2.d;
                    vv4Var = vv4Var3;
                    if (vv4Var.a != -1) {
                    }
                    vv4Var.a = i8;
                    vv4Var.b = i7;
                    if (ek7Var != null) {
                    }
                    this.m = fi7Var;
                    ob3 ob3Var32 = (ob3) q84Var;
                    long j142 = ob3Var32.d;
                    ob3Var32.m(ok7Var.c, z2);
                    long j152 = ob3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            ok7Var = ok7Var2;
            m = i18Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (i18Var.a() >= 24) {
            }
            long j1322 = E;
            xn6 xn6Var22 = new xn6();
            ok7 ok7Var322 = new ok7();
            ok7Var322.a = ok7Var.a;
            ok7Var322.b = ok7Var.b;
            ok7Var322.c = ok7Var.c;
            ok7Var322.d = ok7Var.d;
            ok7Var322.e = ok7Var.e;
            ok7Var322.f = ok7Var.f;
            ok7Var322.g = ok7Var.g;
            xn6Var22.d = ok7Var322;
            xn6Var22.a = j1322;
            xn6Var22.b = i8;
            xn6Var22.c = i7;
            ok7 ok7Var422 = (ok7) xn6Var22.d;
            vv4Var = vv4Var3;
            if (vv4Var.a != -1) {
            }
            vv4Var.a = i8;
            vv4Var.b = i7;
            if (ek7Var != null) {
            }
            this.m = fi7Var;
            ob3 ob3Var322 = (ob3) q84Var;
            long j1422 = ob3Var322.d;
            ob3Var322.m(ok7Var.c, z2);
            long j1522 = ob3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            vv4Var = vv4Var3;
            ok7Var = ok7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((ob3) q84Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((ob3) q84Var).m(i21, false);
                    if (this.r != 0) {
                        ((ob3) q84Var).f = i4;
                        ob3 ob3Var4 = (ob3) q84Var;
                        if (i(ob3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                w2a w2aVar3 = this.s;
                                if (w2aVar3 instanceof pr5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = vv4Var.a;
                                        if (i22 != i && (i3 = vv4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / ok7Var.d) + this.n;
                                            if (w2aVar3.h() != j4) {
                                                w2a w2aVar4 = this.s;
                                                ((pr5) w2aVar4).d.c = j4;
                                                this.h.m0(w2aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (w2aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        i18 i18Var2 = this.c;
                        i18Var2.N(i4);
                        int m4 = i18Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (ekd.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            ok7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.f(ob3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.f(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = ok7Var.c;
                            this.r = i23;
                            long j24 = ob3Var4.d + i23;
                            this.q = j24;
                            w2a w2aVar5 = this.s;
                            if (w2aVar5 instanceof pr5) {
                                or5 or5Var = ((pr5) w2aVar5).d;
                                long j25 = (((this.o + ok7Var.g) * j) / ok7Var.d) + j22;
                                ed edVar = or5Var.b;
                                int i24 = edVar.b;
                                if (i24 == 0 || j25 - edVar.h0(i24 - 1) >= 100000) {
                                    or5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    ed edVar2 = or5Var.b;
                                    int i25 = edVar2.b;
                                    if (i25 != 0 && j26 - edVar2.h0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        ob3Var4.m(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(q84Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / ok7Var.d), 1, ok7Var.c, 0, null);
                            this.o += ok7Var.g;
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
        f = this.j.f(q84Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        return j((ob3) q84Var, true);
    }

    @Override // p84
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        w2a w2aVar = this.s;
        if (w2aVar instanceof pr5) {
            ed edVar = ((pr5) w2aVar).d.b;
            int i = edVar.b;
            if (i == 0 || j2 - edVar.h0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.h = r84Var;
        v5c e0 = r84Var.e0(0, 1);
        this.i = e0;
        this.j = e0;
        this.h.C();
    }

    public final tt2 g(ob3 ob3Var) {
        i18 i18Var = this.c;
        ob3Var.d(i18Var.a, 0, 4, false);
        i18Var.N(0);
        int m = i18Var.m();
        ok7 ok7Var = this.d;
        ok7Var.a(m);
        return new tt2(ob3Var.c, ob3Var.d, ok7Var.f, ok7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        r2a r2aVar = this.s;
        if ((r2aVar instanceof tt2) && ((st2) r2aVar).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            tt2 tt2Var = (tt2) this.s;
            this.s = new tt2(this.q, tt2Var.b, tt2Var.e, tt2Var.c, tt2Var.g, false, tt2Var.i);
            r84 r84Var = this.h;
            r84Var.getClass();
            r84Var.m0(this.s);
            v5c v5cVar = this.i;
            v5cVar.getClass();
            v5cVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.e() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(ob3 ob3Var) {
        w2a w2aVar = this.s;
        if (w2aVar != null) {
            long a = w2aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !ob3Var.d(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(ob3 ob3Var, boolean z) {
        int i;
        int i2;
        int a;
        ob3Var.f = 0;
        if (ob3Var.d == 0) {
            int i3 = this.a;
            fi7 U = this.f.U(ob3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? yn5.c : null, 131072);
            this.l = U;
            if (U != null) {
                this.e.b(U);
            }
            i = (int) ob3Var.e();
            if (!z) {
                ob3Var.m(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(ob3Var)) {
                i18 i18Var = this.c;
                i18Var.N(0);
                int m = i18Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = ekd.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    ob3Var.a(a - 4, false);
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
                        ob3Var.f = 0;
                        ob3Var.a(i + i6, false);
                    } else {
                        ob3Var.m(1, false);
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
            ob3Var.m(i + i5, false);
        } else {
            ob3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }

    public ck7(int i) {
        this(i, -9223372036854775807L);
    }
}
