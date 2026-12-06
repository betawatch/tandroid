// default package

import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class km7 implements ia4 {
    public static final s37 w = new s37((byte) 26);
    public final int a;
    public final long b;
    public final r48 c;
    public final wm7 d;
    public final by4 e;
    public final pm4 f;
    public final wq3 g;
    public ka4 h;
    public p9c i;
    public p9c j;
    public int k;
    public rk7 l;
    public rk7 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public h6a s;
    public boolean t;
    public boolean u;
    public long v;

    public km7(int i, long j) {
        this.a = i;
        this.b = j;
        this.c = new r48(10);
        this.d = new wm7();
        this.e = new by4();
        this.n = -9223372036854775807L;
        this.f = new pm4((byte) 7);
        wq3 wq3Var = new wq3();
        this.g = wq3Var;
        this.j = wq3Var;
        this.q = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0078, code lost:
    
        if (r3 != 1231971951) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x034d, code lost:
    
        if (rq8.a.apply(r9) == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0384, code lost:
    
        if (((btb) r10).a.equals("TLEN") == false) goto L152;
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
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ja4 ja4Var, z21 z21Var) {
        by4 by4Var;
        wm7 wm7Var;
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
        mm7 mm7Var;
        boolean z2;
        rk7 rk7Var;
        int i9;
        h6a kv2Var;
        rk7 rk7Var2;
        h6a h6aVar;
        boolean z3;
        h6a h6aVar2;
        h6a kv2Var2;
        rk7 rk7Var3;
        pk7 pk7Var;
        pk7 pk7Var2;
        char c;
        long T;
        by4 by4Var2;
        int A;
        this.i.getClass();
        String str = dkc.a;
        int i10 = this.k;
        by4 by4Var3 = this.e;
        wm7 wm7Var2 = this.d;
        if (i10 == 0) {
            try {
                j((hd3) ja4Var, false);
            } catch (EOFException unused) {
                by4Var = by4Var3;
                wm7Var = wm7Var2;
                i = -1;
                i2 = -1;
                j = 1000000;
                j2 = 1;
                j3 = -9223372036854775807L;
            }
        }
        if (this.s == null) {
            j = 1000000;
            r48 r48Var = new r48(wm7Var2.c);
            j2 = 1;
            ((hd3) ja4Var).d(r48Var.a, 0, wm7Var2.c, false);
            int i11 = wm7Var2.a & 1;
            byte b = wm7Var2.e;
            int i12 = 21;
            if (i11 != 0) {
                if (b != 1) {
                    i12 = 36;
                }
            } else if (b == 1) {
                i12 = 13;
            }
            j5 = 0;
            if (r48Var.c >= i12 + 4) {
                r48Var.N(i12);
                i6 = r48Var.m();
                if (i6 != 1483304551) {
                }
                if (i6 != 1231971951) {
                    if (i6 == 1447187017) {
                        hd3 hd3Var = (hd3) ja4Var;
                        long j6 = hd3Var.c;
                        long j7 = hd3Var.d;
                        r48Var.O(6);
                        long j8 = j7 + wm7Var2.c;
                        long m2 = j8 + r48Var.m();
                        int m3 = r48Var.m();
                        if (m3 <= 0) {
                            by4Var2 = by4Var3;
                            wm7Var = wm7Var2;
                        } else {
                            by4 by4Var4 = by4Var3;
                            long Z = dkc.Z(wm7Var2.d, (m3 * wm7Var2.g) - 1);
                            int H = r48Var.H();
                            int H2 = r48Var.H();
                            int H3 = r48Var.H();
                            r48Var.O(2);
                            wm7Var = wm7Var2;
                            long j9 = j7 + wm7Var.c;
                            long[] jArr2 = new long[H];
                            long[] jArr3 = new long[H];
                            int i13 = 0;
                            while (true) {
                                by4Var2 = by4Var4;
                                long[] jArr4 = jArr2;
                                if (i13 < H) {
                                    jArr4[i13] = (i13 * Z) / H;
                                    jArr3[i13] = j9;
                                    if (H3 == 1) {
                                        A = r48Var.A();
                                    } else if (H3 == 2) {
                                        A = r48Var.H();
                                    } else if (H3 == 3) {
                                        A = r48Var.D();
                                    } else {
                                        if (H3 != 4) {
                                            break;
                                        }
                                        A = r48Var.E();
                                    }
                                    j9 += H2 * A;
                                    i13++;
                                    jArr2 = jArr4;
                                    by4Var4 = by4Var2;
                                } else {
                                    if (j6 != -1 && j6 != m2) {
                                        StringBuilder o = er8.o(j6, "VBRI data size mismatch: ", ", ");
                                        o.append(m2);
                                        vnd.f("VbriSeeker", o.toString());
                                    }
                                    if (m2 != j9) {
                                        StringBuilder o2 = er8.o(m2, "VBRI bytes and ToC mismatch (using max): ", ", ");
                                        o2.append(j9);
                                        o2.append("\nSeeking will be inaccurate.");
                                        vnd.f("VbriSeeker", o2.toString());
                                        m2 = Math.max(m2, j9);
                                    }
                                    kv2Var = new blc(jArr4, jArr3, Z, j8, m2);
                                }
                            }
                            hd3Var.l(wm7Var.c, false);
                            by4Var = by4Var2;
                            rk7Var2 = this.l;
                            hd3 hd3Var2 = (hd3) ja4Var;
                            long j10 = hd3Var2.d;
                            if (rk7Var2 != null) {
                            }
                            h6aVar = null;
                            z3 = this.t;
                            int i14 = this.a;
                            if (z3) {
                            }
                            this.s = h6aVar2;
                            this.i.d(h6aVar2.h());
                            this.h.l0(this.s);
                            rk7Var3 = this.l;
                            if (rk7Var3 == null) {
                            }
                            rk7Var3 = this.m;
                            nr4 nr4Var = new nr4();
                            nr4Var.r = al7.n("audio/mpeg");
                            nr4Var.s = al7.n(wm7Var.b);
                            nr4Var.t = TLObject.FLAG_12;
                            nr4Var.M = wm7Var.e;
                            nr4Var.O = wm7Var.d;
                            nr4Var.Q = by4Var.a;
                            nr4Var.R = by4Var.b;
                            nr4Var.l = rk7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            pvb.v(nr4Var, this.j);
                            this.p = hd3Var2.d;
                        }
                        kv2Var = null;
                        hd3Var.l(wm7Var.c, false);
                        by4Var = by4Var2;
                        rk7Var2 = this.l;
                        hd3 hd3Var22 = (hd3) ja4Var;
                        long j102 = hd3Var22.d;
                        if (rk7Var2 != null) {
                        }
                        h6aVar = null;
                        z3 = this.t;
                        int i142 = this.a;
                        if (z3) {
                        }
                        this.s = h6aVar2;
                        this.i.d(h6aVar2.h());
                        this.h.l0(this.s);
                        rk7Var3 = this.l;
                        if (rk7Var3 == null) {
                        }
                        rk7Var3 = this.m;
                        nr4 nr4Var2 = new nr4();
                        nr4Var2.r = al7.n("audio/mpeg");
                        nr4Var2.s = al7.n(wm7Var.b);
                        nr4Var2.t = TLObject.FLAG_12;
                        nr4Var2.M = wm7Var.e;
                        nr4Var2.O = wm7Var.d;
                        nr4Var2.Q = by4Var.a;
                        nr4Var2.R = by4Var.b;
                        nr4Var2.l = rk7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        pvb.v(nr4Var2, this.j);
                        this.p = hd3Var22.d;
                    } else if (i6 != 1483304551) {
                        ((hd3) ja4Var).f = 0;
                        by4Var = by4Var3;
                        wm7Var = wm7Var2;
                        kv2Var = null;
                        rk7Var2 = this.l;
                        hd3 hd3Var222 = (hd3) ja4Var;
                        long j1022 = hd3Var222.d;
                        if (rk7Var2 != null) {
                            pk7[] pk7VarArr = rk7Var2.a;
                            int length = pk7VarArr.length;
                            int i15 = 0;
                            while (true) {
                                if (i15 >= length) {
                                    pk7Var = null;
                                    break;
                                }
                                pk7 pk7Var3 = pk7VarArr[i15];
                                if (jl7.class.isAssignableFrom(pk7Var3.getClass())) {
                                    pk7Var = (pk7) jl7.class.cast(pk7Var3);
                                }
                                pk7Var = null;
                                if (pk7Var != null) {
                                    break;
                                }
                                i15++;
                            }
                            jl7 jl7Var = (jl7) pk7Var;
                            if (jl7Var != null) {
                                int[] iArr = jl7Var.e;
                                pk7[] pk7VarArr2 = rk7Var2.a;
                                int length2 = pk7VarArr2.length;
                                int i16 = 0;
                                while (true) {
                                    if (i16 >= length2) {
                                        pk7Var2 = null;
                                        break;
                                    }
                                    pk7 pk7Var4 = pk7VarArr2[i16];
                                    if (btb.class.isAssignableFrom(pk7Var4.getClass())) {
                                        pk7Var2 = (pk7) btb.class.cast(pk7Var4);
                                    }
                                    pk7Var2 = null;
                                    if (pk7Var2 != null) {
                                        break;
                                    }
                                    i16++;
                                }
                                btb btbVar = (btb) pk7Var2;
                                if (btbVar == null) {
                                    T = -9223372036854775807L;
                                    c = 0;
                                } else {
                                    c = 0;
                                    T = dkc.T(Long.parseLong((String) btbVar.c.get(0)));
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
                                    long j12 = j1022 + jl7Var.c + iArr[i19];
                                    j11 += jl7Var.d + jl7Var.f[i19];
                                    jArr5[i18] = j12;
                                    jArr6[i18] = j11;
                                    i18++;
                                    length3 = length3;
                                    j1022 = j12;
                                }
                                h6aVar = new kl7(T, jArr5, jArr6);
                                z3 = this.t;
                                int i1422 = this.a;
                                if (z3) {
                                    if (h6aVar == null) {
                                        if (kv2Var == null) {
                                            kv2Var = g(hd3Var222);
                                        }
                                        h6aVar = kv2Var;
                                    }
                                    if ((i1422 & 4) != 0 && !h6aVar.c()) {
                                        kv2Var2 = new vt5(h6aVar.h(), hd3Var222.d, h6aVar.a());
                                    } else if ((h6aVar instanceof kv2) || h6aVar.c() || (i1422 & 1) == 0) {
                                        h6aVar2 = h6aVar;
                                    } else {
                                        long h = h6aVar.h();
                                        long a = h6aVar.a() != -1 ? h6aVar.a() : hd3Var222.c;
                                        if (h == -9223372036854775807L || a == -1) {
                                            h6aVar2 = g(hd3Var222);
                                        } else {
                                            long b2 = h6aVar.b() != -1 ? h6aVar.b() : 0L;
                                            int a2 = t2f.a(a - b2, h);
                                            if (a2 == -2147483647) {
                                                h6aVar2 = g(hd3Var222);
                                            } else {
                                                kv2Var2 = new kv2(a, b2, a2, -1, false, true, h);
                                            }
                                        }
                                    }
                                    h6aVar2 = kv2Var2;
                                } else {
                                    h6aVar2 = new g6a(-9223372036854775807L);
                                }
                                this.s = h6aVar2;
                                this.i.d(h6aVar2.h());
                                this.h.l0(this.s);
                                rk7Var3 = this.l;
                                if (rk7Var3 == null && (i1422 & 8) == 0) {
                                    rk7 rk7Var4 = this.m;
                                    if (rk7Var4 != null) {
                                        rk7Var3 = rk7Var3.b(rk7Var4);
                                    }
                                } else {
                                    rk7Var3 = this.m;
                                }
                                nr4 nr4Var22 = new nr4();
                                nr4Var22.r = al7.n("audio/mpeg");
                                nr4Var22.s = al7.n(wm7Var.b);
                                nr4Var22.t = TLObject.FLAG_12;
                                nr4Var22.M = wm7Var.e;
                                nr4Var22.O = wm7Var.d;
                                nr4Var22.Q = by4Var.a;
                                nr4Var22.R = by4Var.b;
                                nr4Var22.l = rk7Var3;
                                if (this.s.g() != -2147483647) {
                                    nr4Var22.i = this.s.g();
                                }
                                pvb.v(nr4Var22, this.j);
                                this.p = hd3Var222.d;
                            }
                        }
                        h6aVar = null;
                        z3 = this.t;
                        int i14222 = this.a;
                        if (z3) {
                        }
                        this.s = h6aVar2;
                        this.i.d(h6aVar2.h());
                        this.h.l0(this.s);
                        rk7Var3 = this.l;
                        if (rk7Var3 == null) {
                        }
                        rk7Var3 = this.m;
                        nr4 nr4Var222 = new nr4();
                        nr4Var222.r = al7.n("audio/mpeg");
                        nr4Var222.s = al7.n(wm7Var.b);
                        nr4Var222.t = TLObject.FLAG_12;
                        nr4Var222.M = wm7Var.e;
                        nr4Var222.O = wm7Var.d;
                        nr4Var222.Q = by4Var.a;
                        nr4Var222.R = by4Var.b;
                        nr4Var222.l = rk7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        pvb.v(nr4Var222, this.j);
                        this.p = hd3Var222.d;
                    }
                }
                wm7Var = wm7Var2;
                m = r48Var.m();
                int E = (m & 1) != 0 ? r48Var.E() : -1;
                long C = (m & 2) != 0 ? r48Var.C() : -1L;
                if ((m & 4) == 4) {
                    long[] jArr7 = new long[100];
                    for (int i20 = 0; i20 < 100; i20++) {
                        jArr7[i20] = r48Var.A();
                    }
                    jArr = jArr7;
                } else {
                    jArr = null;
                }
                if ((m & 8) != 0) {
                    r48Var.O(4);
                }
                if (r48Var.a() >= 24) {
                    String y = r48Var.y(9, StandardCharsets.UTF_8);
                    r48Var.O(2);
                    float intBitsToFloat = Float.intBitsToFloat(r48Var.m());
                    int H4 = r48Var.H();
                    int H5 = r48Var.H();
                    lm7 a3 = lm7.a(H4);
                    lm7 a4 = lm7.a(H5);
                    mm7Var = (intBitsToFloat <= 0.0f && a3 == null && a4 == null) ? null : new mm7(intBitsToFloat, a3, a4);
                    r48Var.O(2);
                    int D = r48Var.D();
                    i8 = (16773120 & D) >> 12;
                    i7 = D & 4095;
                    if (y.startsWith("LAME") || y.startsWith("Lavf") || y.startsWith("Lavc")) {
                        i8 += 529;
                        i7 = Math.max(0, i7 - 529);
                    }
                } else {
                    i7 = -1;
                    i8 = -1;
                    mm7Var = null;
                }
                long j13 = E;
                fq6 fq6Var = new fq6();
                wm7 wm7Var3 = new wm7();
                wm7Var3.a = wm7Var.a;
                wm7Var3.b = wm7Var.b;
                wm7Var3.c = wm7Var.c;
                wm7Var3.d = wm7Var.d;
                wm7Var3.e = wm7Var.e;
                wm7Var3.f = wm7Var.f;
                wm7Var3.g = wm7Var.g;
                fq6Var.d = wm7Var3;
                fq6Var.a = j13;
                fq6Var.b = i8;
                fq6Var.c = i7;
                wm7 wm7Var4 = (wm7) fq6Var.d;
                by4Var = by4Var3;
                if ((by4Var.a != -1 || by4Var.b == -1) && i8 != -1 && i7 != -1) {
                    by4Var.a = i8;
                    by4Var.b = i7;
                }
                if (mm7Var != null) {
                    z2 = false;
                    rk7Var = new rk7(mm7Var);
                } else {
                    z2 = false;
                    rk7Var = null;
                }
                this.m = rk7Var;
                hd3 hd3Var3 = (hd3) ja4Var;
                long j14 = hd3Var3.d;
                hd3Var3.l(wm7Var.c, z2);
                long j15 = hd3Var3.c;
                if (i6 == 1483304551) {
                    long a5 = fq6Var.a();
                    if (a5 != -9223372036854775807L) {
                        if (C != -1 && j15 != -1 && j14 + C != j15) {
                            long j16 = j15 - j14;
                            StringBuilder o3 = er8.o(j16, "Data size mismatch between stream (", ") and Xing frame (");
                            o3.append(C);
                            o3.append("), using smaller value.");
                            vnd.e("XingSeeker", o3.toString());
                            C = Math.min(C, j16);
                        }
                        kv2Var = new acd(j14, wm7Var4.c, a5, C, jArr);
                        rk7Var2 = this.l;
                        hd3 hd3Var2222 = (hd3) ja4Var;
                        long j10222 = hd3Var2222.d;
                        if (rk7Var2 != null) {
                        }
                        h6aVar = null;
                        z3 = this.t;
                        int i142222 = this.a;
                        if (z3) {
                        }
                        this.s = h6aVar2;
                        this.i.d(h6aVar2.h());
                        this.h.l0(this.s);
                        rk7Var3 = this.l;
                        if (rk7Var3 == null) {
                        }
                        rk7Var3 = this.m;
                        nr4 nr4Var2222 = new nr4();
                        nr4Var2222.r = al7.n("audio/mpeg");
                        nr4Var2222.s = al7.n(wm7Var.b);
                        nr4Var2222.t = TLObject.FLAG_12;
                        nr4Var2222.M = wm7Var.e;
                        nr4Var2222.O = wm7Var.d;
                        nr4Var2222.Q = by4Var.a;
                        nr4Var2222.R = by4Var.b;
                        nr4Var2222.l = rk7Var3;
                        if (this.s.g() != -2147483647) {
                        }
                        pvb.v(nr4Var2222, this.j);
                        this.p = hd3Var2222.d;
                    }
                    kv2Var = null;
                    rk7Var2 = this.l;
                    hd3 hd3Var22222 = (hd3) ja4Var;
                    long j102222 = hd3Var22222.d;
                    if (rk7Var2 != null) {
                    }
                    h6aVar = null;
                    z3 = this.t;
                    int i1422222 = this.a;
                    if (z3) {
                    }
                    this.s = h6aVar2;
                    this.i.d(h6aVar2.h());
                    this.h.l0(this.s);
                    rk7Var3 = this.l;
                    if (rk7Var3 == null) {
                    }
                    rk7Var3 = this.m;
                    nr4 nr4Var22222 = new nr4();
                    nr4Var22222.r = al7.n("audio/mpeg");
                    nr4Var22222.s = al7.n(wm7Var.b);
                    nr4Var22222.t = TLObject.FLAG_12;
                    nr4Var22222.M = wm7Var.e;
                    nr4Var22222.O = wm7Var.d;
                    nr4Var22222.Q = by4Var.a;
                    nr4Var22222.R = by4Var.b;
                    nr4Var22222.l = rk7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    pvb.v(nr4Var22222, this.j);
                    this.p = hd3Var22222.d;
                } else {
                    long a6 = fq6Var.a();
                    if (a6 != -9223372036854775807L) {
                        if (C != -1) {
                            j15 = j14 + C;
                            i9 = wm7Var4.c;
                        } else if (j15 != -1) {
                            C = j15 - j14;
                            i9 = wm7Var4.c;
                        }
                        long j17 = C - i9;
                        long j18 = j15;
                        int a7 = t2f.a(j17, a6);
                        if (a7 != -2147483647) {
                            kv2Var = new kv2(j18, j14 + wm7Var4.c, a7, oye.b(k1f.b(j17, j13, RoundingMode.HALF_UP)), false, true, a6);
                            rk7Var2 = this.l;
                            hd3 hd3Var222222 = (hd3) ja4Var;
                            long j1022222 = hd3Var222222.d;
                            if (rk7Var2 != null) {
                            }
                            h6aVar = null;
                            z3 = this.t;
                            int i14222222 = this.a;
                            if (z3) {
                            }
                            this.s = h6aVar2;
                            this.i.d(h6aVar2.h());
                            this.h.l0(this.s);
                            rk7Var3 = this.l;
                            if (rk7Var3 == null) {
                            }
                            rk7Var3 = this.m;
                            nr4 nr4Var222222 = new nr4();
                            nr4Var222222.r = al7.n("audio/mpeg");
                            nr4Var222222.s = al7.n(wm7Var.b);
                            nr4Var222222.t = TLObject.FLAG_12;
                            nr4Var222222.M = wm7Var.e;
                            nr4Var222222.O = wm7Var.d;
                            nr4Var222222.Q = by4Var.a;
                            nr4Var222222.R = by4Var.b;
                            nr4Var222222.l = rk7Var3;
                            if (this.s.g() != -2147483647) {
                            }
                            pvb.v(nr4Var222222, this.j);
                            this.p = hd3Var222222.d;
                        }
                    }
                    kv2Var = null;
                    rk7Var2 = this.l;
                    hd3 hd3Var2222222 = (hd3) ja4Var;
                    long j10222222 = hd3Var2222222.d;
                    if (rk7Var2 != null) {
                    }
                    h6aVar = null;
                    z3 = this.t;
                    int i142222222 = this.a;
                    if (z3) {
                    }
                    this.s = h6aVar2;
                    this.i.d(h6aVar2.h());
                    this.h.l0(this.s);
                    rk7Var3 = this.l;
                    if (rk7Var3 == null) {
                    }
                    rk7Var3 = this.m;
                    nr4 nr4Var2222222 = new nr4();
                    nr4Var2222222.r = al7.n("audio/mpeg");
                    nr4Var2222222.s = al7.n(wm7Var.b);
                    nr4Var2222222.t = TLObject.FLAG_12;
                    nr4Var2222222.M = wm7Var.e;
                    nr4Var2222222.O = wm7Var.d;
                    nr4Var2222222.Q = by4Var.a;
                    nr4Var2222222.R = by4Var.b;
                    nr4Var2222222.l = rk7Var3;
                    if (this.s.g() != -2147483647) {
                    }
                    pvb.v(nr4Var2222222, this.j);
                    this.p = hd3Var2222222.d;
                }
            }
            if (r48Var.c >= 40) {
                r48Var.N(36);
                if (r48Var.m() == 1447187017) {
                    i6 = 1447187017;
                    if (i6 != 1231971951) {
                    }
                    wm7Var = wm7Var2;
                    m = r48Var.m();
                    if ((m & 1) != 0) {
                    }
                    if ((m & 2) != 0) {
                    }
                    if ((m & 4) == 4) {
                    }
                    if ((m & 8) != 0) {
                    }
                    if (r48Var.a() >= 24) {
                    }
                    long j132 = E;
                    fq6 fq6Var2 = new fq6();
                    wm7 wm7Var32 = new wm7();
                    wm7Var32.a = wm7Var.a;
                    wm7Var32.b = wm7Var.b;
                    wm7Var32.c = wm7Var.c;
                    wm7Var32.d = wm7Var.d;
                    wm7Var32.e = wm7Var.e;
                    wm7Var32.f = wm7Var.f;
                    wm7Var32.g = wm7Var.g;
                    fq6Var2.d = wm7Var32;
                    fq6Var2.a = j132;
                    fq6Var2.b = i8;
                    fq6Var2.c = i7;
                    wm7 wm7Var42 = (wm7) fq6Var2.d;
                    by4Var = by4Var3;
                    if (by4Var.a != -1) {
                    }
                    by4Var.a = i8;
                    by4Var.b = i7;
                    if (mm7Var != null) {
                    }
                    this.m = rk7Var;
                    hd3 hd3Var32 = (hd3) ja4Var;
                    long j142 = hd3Var32.d;
                    hd3Var32.l(wm7Var.c, z2);
                    long j152 = hd3Var32.c;
                    if (i6 == 1483304551) {
                    }
                }
            }
            i6 = 0;
            if (i6 != 1231971951) {
            }
            wm7Var = wm7Var2;
            m = r48Var.m();
            if ((m & 1) != 0) {
            }
            if ((m & 2) != 0) {
            }
            if ((m & 4) == 4) {
            }
            if ((m & 8) != 0) {
            }
            if (r48Var.a() >= 24) {
            }
            long j1322 = E;
            fq6 fq6Var22 = new fq6();
            wm7 wm7Var322 = new wm7();
            wm7Var322.a = wm7Var.a;
            wm7Var322.b = wm7Var.b;
            wm7Var322.c = wm7Var.c;
            wm7Var322.d = wm7Var.d;
            wm7Var322.e = wm7Var.e;
            wm7Var322.f = wm7Var.f;
            wm7Var322.g = wm7Var.g;
            fq6Var22.d = wm7Var322;
            fq6Var22.a = j1322;
            fq6Var22.b = i8;
            fq6Var22.c = i7;
            wm7 wm7Var422 = (wm7) fq6Var22.d;
            by4Var = by4Var3;
            if (by4Var.a != -1) {
            }
            by4Var.a = i8;
            by4Var.b = i7;
            if (mm7Var != null) {
            }
            this.m = rk7Var;
            hd3 hd3Var322 = (hd3) ja4Var;
            long j1422 = hd3Var322.d;
            hd3Var322.l(wm7Var.c, z2);
            long j1522 = hd3Var322.c;
            if (i6 == 1483304551) {
            }
        } else {
            by4Var = by4Var3;
            wm7Var = wm7Var2;
            j = 1000000;
            j2 = 1;
            j5 = 0;
            long j19 = this.p;
            if (j19 != 0) {
                long j20 = ((hd3) ja4Var).d;
                if (j20 < j19) {
                    int i21 = (int) (j19 - j20);
                    i4 = 0;
                    ((hd3) ja4Var).l(i21, false);
                    if (this.r != 0) {
                        ((hd3) ja4Var).f = i4;
                        hd3 hd3Var4 = (hd3) ja4Var;
                        if (i(hd3Var4)) {
                            j3 = -9223372036854775807L;
                            i = -1;
                            i2 = -1;
                            if (i2 == i) {
                                h6a h6aVar3 = this.s;
                                if (h6aVar3 instanceof vt5) {
                                    long j21 = this.o - j2;
                                    if (j21 >= 0) {
                                        int i22 = by4Var.a;
                                        if (i22 != i && (i3 = by4Var.b) != i) {
                                            j21 = (j21 - i22) - i3;
                                        }
                                        if (j21 >= 0) {
                                            j4 = ((j21 * j) / wm7Var.d) + this.n;
                                            if (h6aVar3.h() != j4) {
                                                h6a h6aVar4 = this.s;
                                                ((vt5) h6aVar4).d.c = j4;
                                                this.h.l0(h6aVar4);
                                                this.i.d(this.s.h());
                                            }
                                        }
                                    }
                                    j4 = j3;
                                    if (h6aVar3.h() != j4) {
                                    }
                                }
                            }
                            return i2;
                        }
                        r48 r48Var2 = this.c;
                        r48Var2.N(i4);
                        int m4 = r48Var2.m();
                        if (((-128000) & m4) != (this.k & (-128000))) {
                            r4 = 0;
                            j3 = -9223372036854775807L;
                            i5 = 1;
                        } else if (cod.a(m4) == -1) {
                            r4 = 0;
                            i5 = 1;
                            j3 = -9223372036854775807L;
                        } else {
                            wm7Var.a(m4);
                            long j22 = this.n;
                            j3 = -9223372036854775807L;
                            if (j22 == -9223372036854775807L) {
                                j22 = this.s.e(hd3Var4.d);
                                this.n = j22;
                                long j23 = this.b;
                                if (j23 != -9223372036854775807L) {
                                    j22 = (j23 - this.s.e(j5)) + this.n;
                                    this.n = j22;
                                }
                            }
                            int i23 = wm7Var.c;
                            this.r = i23;
                            long j24 = hd3Var4.d + i23;
                            this.q = j24;
                            h6a h6aVar5 = this.s;
                            if (h6aVar5 instanceof vt5) {
                                ut5 ut5Var = ((vt5) h6aVar5).d;
                                long j25 = (((this.o + wm7Var.g) * j) / wm7Var.d) + j22;
                                rd rdVar = ut5Var.b;
                                int i24 = rdVar.b;
                                if (i24 == 0 || j25 - rdVar.i0(i24 - 1) >= 100000) {
                                    ut5Var.i(j25, j24);
                                }
                                if (this.u) {
                                    long j26 = this.v;
                                    rd rdVar2 = ut5Var.b;
                                    int i25 = rdVar2.b;
                                    if (i25 != 0 && j26 - rdVar2.i0(i25 - 1) < 100000) {
                                        this.u = false;
                                        this.j = this.i;
                                    }
                                }
                            }
                            z = true;
                        }
                        hd3Var4.l(i5, r4);
                        this.k = r4;
                        i = -1;
                        i2 = 0;
                        if (i2 == i) {
                        }
                        return i2;
                    }
                    z = true;
                    j3 = -9223372036854775807L;
                    f = this.j.f(ja4Var, this.r, z);
                    if (f != -1) {
                        int i26 = this.r - f;
                        this.r = i26;
                        if (i26 <= 0) {
                            this.j.a(this.n + ((this.o * j) / wm7Var.d), 1, wm7Var.c, 0, null);
                            this.o += wm7Var.g;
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
        f = this.j.f(ja4Var, this.r, z);
        if (f != -1) {
        }
        i = -1;
        i2 = -1;
        if (i2 == i) {
        }
        return i2;
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        return j((hd3) ja4Var, true);
    }

    @Override // ia4
    public final void d(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        h6a h6aVar = this.s;
        if (h6aVar instanceof vt5) {
            rd rdVar = ((vt5) h6aVar).d.b;
            int i = rdVar.b;
            if (i == 0 || j2 - rdVar.i0(i - 1) >= 100000) {
                this.u = true;
                this.j = this.g;
            }
        }
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        this.h = ka4Var;
        p9c a0 = ka4Var.a0(0, 1);
        this.i = a0;
        this.j = a0;
        this.h.B();
    }

    public final kv2 g(hd3 hd3Var) {
        r48 r48Var = this.c;
        hd3Var.d(r48Var.a, 0, 4, false);
        r48Var.N(0);
        int m = r48Var.m();
        wm7 wm7Var = this.d;
        wm7Var.a(m);
        return new kv2(hd3Var.c, hd3Var.d, wm7Var.f, wm7Var.c, (this.a & 2) != 0, true, -9223372036854775807L);
    }

    public final void h() {
        Object obj = this.s;
        if ((obj instanceof kv2) && ((jv2) obj).c()) {
            long j = this.q;
            if (j == -1 || j == this.s.a()) {
                return;
            }
            kv2 kv2Var = (kv2) this.s;
            this.s = new kv2(this.q, kv2Var.b, kv2Var.e, kv2Var.c, kv2Var.g, false, kv2Var.i);
            ka4 ka4Var = this.h;
            ka4Var.getClass();
            ka4Var.l0(this.s);
            p9c p9cVar = this.i;
            p9cVar.getClass();
            p9cVar.d(this.s.h());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (r9.f() > (r2 - 4)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(hd3 hd3Var) {
        h6a h6aVar = this.s;
        if (h6aVar != null) {
            long a = h6aVar.a();
            if (a != -1) {
            }
        }
        try {
            return !hd3Var.d(this.c.a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final boolean j(hd3 hd3Var, boolean z) {
        int i;
        int i2;
        int a;
        hd3Var.f = 0;
        if (hd3Var.d == 0) {
            int i3 = this.a;
            rk7 Z = this.f.Z(hd3Var, !((i3 & 8) == 0) ? w : (i3 & 16) != 0 ? fq5.c : null, 131072);
            this.l = Z;
            if (Z != null) {
                this.e.b(Z);
            }
            i = (int) hd3Var.f();
            if (!z) {
                hd3Var.l(i, false);
            }
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
        }
        int i4 = i2;
        int i5 = i4;
        while (true) {
            if (!i(hd3Var)) {
                r48 r48Var = this.c;
                r48Var.N(0);
                int m = r48Var.m();
                if ((i2 == 0 || ((-128000) & m) == (i2 & (-128000))) && (a = cod.a(m)) != -1) {
                    i4++;
                    if (i4 != 1) {
                        if (i4 == 4) {
                            break;
                        }
                    } else {
                        this.d.a(m);
                        i2 = m;
                    }
                    hd3Var.a(a - 4, false);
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
                        hd3Var.f = 0;
                        hd3Var.a(i + i6, false);
                    } else {
                        hd3Var.l(1, false);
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
            hd3Var.l(i + i5, false);
        } else {
            hd3Var.f = 0;
        }
        this.k = i2;
        return true;
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }

    public km7(int i) {
        this(i, -9223372036854775807L);
    }
}
