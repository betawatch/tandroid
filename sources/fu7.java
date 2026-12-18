// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class fu7 implements pe4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public re4 F;
    public eu7[] G;
    public long[][] H;
    public int I;
    public final wwb a;
    public final int b;
    public final boolean c;
    public final jd8 d;
    public final jd8 e;
    public final jd8 f;
    public final jd8 g;
    public final ArrayDeque h;
    public final zfa i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public hp9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public jd8 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public fu7(wwb wwbVar, int i) {
        this.a = wwbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        xu4 xu4Var = uz5.b;
        this.m = hp9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new zfa();
        this.j = new ArrayList();
        this.g = new jd8(16);
        this.h = new ArrayDeque();
        this.d = new jd8(h1e.c);
        this.e = new jd8(6);
        this.f = new jd8();
        this.s = -1;
        this.F = re4.v;
        this.G = new eu7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof zl1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw md8.d("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x04ac, code lost:
    
        if ((r14 & 32) != 0) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x04bd, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x04bb, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:509:0x04b9, code lost:
    
        if ((r14 & 128) != 0) goto L225;
     */
    /* JADX WARN: Removed duplicated region for block: B:180:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x06df  */
    @Override // pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(qe4 qe4Var, w31 w31Var) {
        long j;
        boolean equals;
        char c;
        int i;
        int i2;
        int i3;
        long j2;
        long j3;
        long position;
        long j4;
        jd8 jd8Var;
        char c2;
        char c3;
        eu7[] eu7VarArr;
        int i4;
        boolean z;
        cs7 cs7Var;
        boolean z2;
        boolean z3;
        bu7 bu7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                jd8 jd8Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = qe4Var.getPosition() + j5;
                        jd8 jd8Var3 = this.r;
                        if (jd8Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                w31Var.a = qe4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    w31Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                qe4Var.v((int) j5);
                            }
                        } else {
                            qe4Var.readFully(jd8Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                jd8Var3.N(8);
                                int i7 = jd8Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    jd8Var3.O(4);
                                    while (true) {
                                        if (jd8Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = jd8Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((bu7) arrayDeque.peek()).f.add(new cu7(this.o, jd8Var3));
                            }
                        }
                        z2 = false;
                        g(position2);
                        i3 = 1;
                        if (this.y) {
                        }
                        if (z3) {
                            break;
                            break;
                        }
                        continue;
                    } else {
                        if (b == 2) {
                            long position3 = qe4Var.getPosition();
                            int i8 = this.s;
                            if (i8 == -1) {
                                long j6 = Long.MAX_VALUE;
                                boolean z5 = true;
                                boolean z6 = true;
                                int i9 = 0;
                                int i10 = -1;
                                int i11 = -1;
                                int i12 = -1;
                                long j7 = Long.MAX_VALUE;
                                long j8 = Long.MAX_VALUE;
                                long j9 = Long.MAX_VALUE;
                                long j10 = Long.MAX_VALUE;
                                while (true) {
                                    eu7[] eu7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= eu7VarArr2.length) {
                                        break;
                                    }
                                    eu7 eu7Var = eu7VarArr2[i9];
                                    int i13 = eu7Var.g;
                                    skc skcVar = eu7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == skcVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = skcVar.f[i13];
                                        if (eu7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (eu7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = skcVar.c[i13];
                                        long[][] jArr = this.H;
                                        jArr.getClass();
                                        long j13 = jArr[i9][i13];
                                        long j14 = j12 - j;
                                        boolean z8 = j14 < 0 || j14 >= 262144;
                                        if ((z8 || !z6) && (z8 != z6 || j14 >= j10)) {
                                            i12 = i15;
                                        } else {
                                            z6 = z8;
                                            j10 = j14;
                                            j8 = j13;
                                            i12 = i9;
                                        }
                                        if (j13 < j9) {
                                            z5 = z8;
                                            i11 = i9;
                                            j9 = j13;
                                        } else {
                                            z5 = z7;
                                            i11 = i14;
                                        }
                                    }
                                    i9++;
                                    position3 = j;
                                }
                                i8 = (j6 == Long.MAX_VALUE || i10 == -1 || j7 > j6) ? (j9 == Long.MAX_VALUE || !z5 || j8 < j9 + 524288) ? i12 : i11 : i10;
                                this.s = i8;
                                if (i8 == -1) {
                                    return -1;
                                }
                            } else {
                                j = position3;
                            }
                            eu7 eu7Var2 = this.G[i8];
                            rkc rkcVar = eu7Var2.c;
                            skc skcVar2 = eu7Var2.b;
                            jkc jkcVar = eu7Var2.a;
                            int i16 = eu7Var2.g;
                            long[] jArr2 = skcVar2.c;
                            int[] iArr = skcVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            hpc hpcVar = eu7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                w31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = jkcVar.h;
                            int i18 = jkcVar.k;
                            ew4 ew4Var = jkcVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            qe4Var.v((int) j16);
                            String str = ew4Var.t;
                            String str2 = ew4Var.t;
                            boolean equals2 = Objects.equals(str, "video/avc");
                            int i19 = this.b;
                            if (!equals2) {
                                if (!Objects.equals(str, "video/hevc")) {
                                    equals = Objects.equals(str, "video/apv");
                                }
                            }
                            if (equals) {
                                c = 1;
                            } else {
                                c = 1;
                                this.w = true;
                            }
                            if (i18 == 0) {
                                ew4 ew4Var2 = eu7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        ix7.b(i17, jd8Var2);
                                        rkcVar.e(7, jd8Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (ew4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            jd8Var2.K(4);
                                            qe4Var.e(0, 4, jd8Var2.a);
                                            qe4Var.t();
                                            nu7 nu7Var = new nu7();
                                            if (nu7Var.a(jd8Var2.m()) && !Objects.equals(ew4Var2.t, nu7Var.b)) {
                                                dw4 a = ew4Var2.a();
                                                String str3 = nu7Var.b;
                                                str3.getClass();
                                                a.s = ns7.n(str3);
                                                ew4Var2 = new ew4(a);
                                            }
                                            rkcVar.g(ew4Var2);
                                            eu7Var2.h = null;
                                        } else if (oqc.f(str2)) {
                                            rkcVar.g(oqc.j(qe4Var, i17, ew4Var2));
                                            eu7Var2.h = null;
                                        }
                                    }
                                    if (hpcVar != null) {
                                        hpcVar.c(qe4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = rkcVar.f(qe4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                jd8 jd8Var4 = this.e;
                                byte[] bArr = jd8Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || h1e.e(ew4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = h1e.e(ew4Var);
                                            i = i18 + i2;
                                        }
                                        qe4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        jd8Var4.N(0);
                                        int m = jd8Var4.m();
                                        if (m < 0) {
                                            throw md8.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        jd8 jd8Var5 = this.d;
                                        jd8Var5.N(0);
                                        rkcVar.e(4, jd8Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            rkcVar.e(i2, jd8Var4);
                                            this.u += i2;
                                            if (h1e.d(bArr, i2, ew4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = rkcVar.f(qe4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = skcVar2.f[i16];
                            int i24 = skcVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (hpcVar != null) {
                                hpcVar.b(rkcVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == skcVar2.b) {
                                    hpcVar.a(rkcVar, null);
                                }
                            } else {
                                rkcVar.a(j17, i25, i23, 0, null);
                            }
                            eu7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                wzb.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            skc skcVar3 = (skc) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = skcVar3.b;
                            long[] jArr3 = skcVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = skcVar3.c[i27];
                                if (qe4Var.getPosition() != j18) {
                                    w31Var.a = j18;
                                    return 1;
                                }
                                int i29 = skcVar3.d[this.D];
                                jd8Var2.K(i29);
                                qe4Var.readFully(jd8Var2.a, 0, i29);
                                String y = jd8Var2.y(Math.min(jd8Var2.H(), jd8Var2.a()), StandardCharsets.UTF_8);
                                long n0 = ovc.n0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new bm1(n0, i30 < skcVar3.b ? ovc.n0(jArr3[i30]) : ovc.n0(skcVar3.i), false, new sa6(null, y)));
                                this.D++;
                                return 0;
                            }
                            eu7[] eu7VarArr3 = this.G;
                            int length = eu7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                eu7 eu7Var3 = eu7VarArr3[i31];
                                if (eu7Var3.a.l == skcVar3.a.a) {
                                    ew4 ew4Var3 = eu7Var3.h;
                                    ew4Var3.getClass();
                                    es7 es7Var = ew4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (es7Var != null) {
                                        z = z4;
                                        sz5 p = uz5.p();
                                        cs7[] cs7VarArr = es7Var.a;
                                        int length2 = cs7VarArr.length;
                                        while (i5 < length2) {
                                            cs7 cs7Var2 = cs7VarArr[i5];
                                            eu7[] eu7VarArr4 = eu7VarArr3;
                                            int i32 = length;
                                            if (cs7.class.isAssignableFrom(cs7Var2.getClass())) {
                                                cs7Var = (cs7) cs7.class.cast(cs7Var2);
                                            }
                                            cs7Var = null;
                                            if (cs7Var != null) {
                                                p.c(cs7Var);
                                            }
                                            i5++;
                                            eu7VarArr3 = eu7VarArr4;
                                            length = i32;
                                        }
                                        eu7VarArr = eu7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.g());
                                    } else {
                                        eu7VarArr = eu7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    dw4 a2 = ew4Var3.a();
                                    a2.l = new es7(arrayList3);
                                    ew4 ew4Var4 = new ew4(a2);
                                    String str4 = ew4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || oqc.f(str4)) {
                                        eu7Var3.h = ew4Var4;
                                    } else {
                                        eu7Var3.c.g(ew4Var4);
                                        eu7Var3.h = null;
                                    }
                                } else {
                                    eu7VarArr = eu7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                eu7VarArr3 = eu7VarArr;
                                length = i4;
                                z4 = z;
                                i5 = 0;
                            }
                            this.C++;
                            this.D = 0;
                            arrayList2.clear();
                            if (this.C == arrayList.size()) {
                                this.n = (byte) 2;
                            }
                            return 0;
                        }
                        zfa zfaVar = this.i;
                        ArrayList arrayList4 = zfaVar.a;
                        byte b2 = zfaVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = qe4Var.getLength();
                                    int i33 = zfaVar.c - 20;
                                    jd8 jd8Var6 = new jd8(i33);
                                    qe4Var.readFully(jd8Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        jd8Var6.O(2);
                                        short q = jd8Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            jd8Var = jd8Var6;
                                            arrayList4.add(new yfa((length3 - zfaVar.c) - jd8Var6.o(), jd8Var.o()));
                                        } else {
                                            jd8Var6.O(8);
                                            jd8Var = jd8Var6;
                                        }
                                        i34++;
                                        jd8Var6 = jd8Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        w31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        zfaVar.b = (byte) 3;
                                        j4 = ((yfa) arrayList4.get(0)).a;
                                        w31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        wzb.a();
                                        return 0;
                                    }
                                    long position4 = qe4Var.getPosition();
                                    int length4 = (int) ((qe4Var.getLength() - qe4Var.getPosition()) - zfaVar.c);
                                    jd8 jd8Var7 = new jd8(length4);
                                    qe4Var.readFully(jd8Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        yfa yfaVar = (yfa) arrayList4.get(i35);
                                        jd8Var7.N((int) (yfaVar.a - position4));
                                        jd8Var7.O(i6);
                                        int o = jd8Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = jd8Var7.y(o, charset);
                                        switch (y2.hashCode()) {
                                            case -1711564334:
                                                if (y2.equals("SlowMotion_Data")) {
                                                    c2 = 0;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -1332107749:
                                                if (y2.equals("Super_SlowMotion_Edit_Data")) {
                                                    c2 = 1;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -1251387154:
                                                if (y2.equals("Super_SlowMotion_Data")) {
                                                    c2 = 2;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case -830665521:
                                                if (y2.equals("Super_SlowMotion_Deflickering_On")) {
                                                    c2 = 3;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            case 1760745220:
                                                if (y2.equals("Super_SlowMotion_BGM")) {
                                                    c2 = 4;
                                                    break;
                                                }
                                                c2 = 65535;
                                                break;
                                            default:
                                                c2 = 65535;
                                                break;
                                        }
                                        switch (c2) {
                                            case 0:
                                                c3 = 2192;
                                                break;
                                            case 1:
                                                c3 = 2819;
                                                break;
                                            case 2:
                                                c3 = 2816;
                                                break;
                                            case 3:
                                                c3 = 2820;
                                                break;
                                            case 4:
                                                c3 = 2817;
                                                break;
                                            default:
                                                throw md8.a("Invalid SEF name", null);
                                        }
                                        int i36 = yfaVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List K = zfa.e.K(jd8Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < K.size(); i37++) {
                                                List K2 = zfa.d.K((CharSequence) K.get(i37));
                                                if (K2.size() != 3) {
                                                    throw md8.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new a5b(Long.parseLong((String) K2.get(0)), 1 << (Integer.parseInt((String) K2.get(2)) - 1), Long.parseLong((String) K2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw md8.a(null, e);
                                                }
                                            }
                                            this.j.add(new b5b(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            wzb.a();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    w31Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                jd8 jd8Var8 = new jd8(8);
                                qe4Var.readFully(jd8Var8.a, 0, 8);
                                zfaVar.c = jd8Var8.o() + 8;
                                if (jd8Var8.m() != 1397048916) {
                                    w31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = qe4Var.getPosition() - (zfaVar.c - 12);
                                    w31Var.a = position;
                                    zfaVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = qe4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            w31Var.a = j19;
                            i3 = 1;
                            zfaVar.b = (byte) 1;
                            j2 = j19;
                            j3 = 0;
                        }
                        if (j2 == j3) {
                            this.n = (byte) 0;
                            this.q = 0;
                            return i3;
                        }
                    }
                } else {
                    int i38 = this.q;
                    jd8 jd8Var9 = this.g;
                    if (i38 == 0) {
                        if (!qe4Var.f(jd8Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        jd8Var9.N(0);
                        this.p = jd8Var9.C();
                        this.o = jd8Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        qe4Var.readFully(jd8Var9.a, 8, 8);
                        this.q += 8;
                        this.p = jd8Var9.G();
                    } else if (j20 == 0) {
                        long length6 = qe4Var.getLength();
                        if (length6 == -1 && (bu7Var = (bu7) arrayDeque.peek()) != null) {
                            length6 = bu7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - qe4Var.getPosition()) + this.q;
                        }
                    }
                    long j21 = this.p;
                    int i39 = this.q;
                    long j22 = i39;
                    if (j21 < j22) {
                        if (this.o != 1718773093 || i39 != 8) {
                            break;
                        }
                        this.p = j22;
                    }
                    int i40 = this.o;
                    if (i40 == 1836019574 || i40 == 1953653099 || i40 == 1835297121 || i40 == 1835626086 || i40 == 1937007212 || i40 == 1701082227 || i40 == 1835365473 || i40 == 1635284069 || i40 == 1953654118) {
                        long position5 = qe4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            jd8Var2.K(8);
                            qe4Var.e(0, 8, jd8Var2.a);
                            x01.a(jd8Var2);
                            qe4Var.v(jd8Var2.b);
                            qe4Var.t();
                        }
                        arrayDeque.push(new bu7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        nif.q(i39 == 8);
                        nif.q(this.p <= 2147483647L);
                        jd8 jd8Var10 = new jd8((int) this.p);
                        System.arraycopy(jd8Var9.a, 0, jd8Var10.a, 0, 8);
                        this.r = jd8Var10;
                        this.n = (byte) 1;
                    } else {
                        this.r = null;
                        this.n = (byte) 1;
                    }
                }
            }
        }
        return -1;
    }

    @Override // pe4
    public final boolean c(qe4 qe4Var) {
        hp9 hp9Var;
        j5b a = h3e.a(qe4Var, false);
        if (a != null) {
            hp9Var = uz5.u(a);
        } else {
            xu4 xu4Var = uz5.b;
            hp9Var = hp9.e;
        }
        this.m = hp9Var;
        return a == null;
    }

    @Override // pe4
    public final void d(long j, long j2) {
        this.h.clear();
        this.q = 0;
        this.s = -1;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = false;
        this.B = false;
        this.C = 0;
        this.D = 0;
        this.k.clear();
        this.l.clear();
        if (j == 0) {
            if (this.n != 3) {
                this.n = (byte) 0;
                this.q = 0;
                return;
            } else {
                zfa zfaVar = this.i;
                zfaVar.a.clear();
                zfaVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (eu7 eu7Var : this.G) {
            skc skcVar = eu7Var.b;
            int a = skcVar.a(j2);
            if (a == -1) {
                a = skcVar.b(j2);
            }
            eu7Var.g = a;
            hpc hpcVar = eu7Var.d;
            if (hpcVar != null) {
                hpcVar.b = false;
                hpcVar.c = 0;
            }
        }
    }

    @Override // pe4
    public final List e() {
        return this.m;
    }

    @Override // pe4
    public final void f(re4 re4Var) {
        if ((this.b & 16) == 0) {
            re4Var = new pp4(re4Var, this.a);
        }
        this.F = re4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((oy6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((oy6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((oy6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(long j) {
        int i;
        ArrayList arrayList;
        es7 es7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        es7 es7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        es7 es7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        eu7 eu7Var;
        long j2;
        int i4;
        es7 es7Var4;
        ew4 ew4Var;
        int i5;
        int i6;
        eu7 eu7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        cs7 cs7Var;
        cs7 cs7Var2;
        cs7 cs7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((bu7) arrayDeque2.peek()).e != j) {
                break;
            }
            bu7 bu7Var = (bu7) arrayDeque2.pop();
            if (bu7Var.b == 1836019574) {
                bu7 u = bu7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    es7Var = x01.f(u);
                    if (this.A) {
                        es7Var.getClass();
                        cs7[] cs7VarArr = es7Var.a;
                        int length = cs7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                cs7Var2 = null;
                                break;
                            }
                            cs7 cs7Var4 = cs7VarArr[i13];
                            if (oy6.class.isAssignableFrom(cs7Var4.getClass())) {
                                cs7Var2 = (cs7) oy6.class.cast(cs7Var4);
                            }
                            cs7Var2 = null;
                            if (cs7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        oy6 oy6Var = (oy6) cs7Var2;
                        if (oy6Var != null && oy6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = cs7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                cs7Var3 = null;
                                break;
                            }
                            cs7 cs7Var5 = cs7VarArr[i14];
                            if (oy6.class.isAssignableFrom(cs7Var5.getClass())) {
                                cs7Var3 = (cs7) oy6.class.cast(cs7Var5);
                            }
                            cs7Var3 = null;
                            if (cs7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        oy6 oy6Var2 = (oy6) cs7Var3;
                        oy6Var2.getClass();
                        ArrayList d = oy6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = ny6.e(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (es7Var != null && (i12 & 64) != 0) {
                            cs7[] cs7VarArr2 = es7Var.a;
                            int length3 = cs7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    cs7Var = null;
                                    break;
                                }
                                cs7 cs7Var6 = cs7VarArr2[i16];
                                if (oy6.class.isAssignableFrom(cs7Var6.getClass())) {
                                    cs7Var = (cs7) oy6.class.cast(cs7Var6);
                                }
                                cs7Var = null;
                                if (cs7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            oy6 oy6Var3 = (oy6) cs7Var;
                            if (oy6Var3 != null) {
                                long G = new jd8(oy6Var3.b).G();
                                if (G > 0) {
                                    this.z = G;
                                    this.y = true;
                                    arrayDeque = arrayDeque2;
                                    arrayList2 = arrayList7;
                                    z = z3;
                                    arrayDeque.clear();
                                    this.B = true;
                                    if (!this.y && !z) {
                                        this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = arrayList6;
                } else {
                    i = 0;
                    arrayList = arrayList6;
                    es7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                x25 x25Var = new x25();
                cu7 v = bu7Var.v(1969517665);
                if (v != null) {
                    es7Var2 = x01.k(v, (i12 & 512) != 0 ? 1 : i);
                    x25Var.b(es7Var2);
                } else {
                    es7Var2 = null;
                }
                cu7 v2 = bu7Var.v(1836476516);
                v2.getClass();
                cs7[] cs7VarArr3 = new cs7[1];
                cs7VarArr3[i] = x01.g(v2.e);
                es7 es7Var5 = new es7(cs7VarArr3);
                if ((i12 & 1) != 0) {
                    i2 = i12;
                    z2 = 1;
                } else {
                    i2 = i12;
                    z2 = i;
                }
                int i17 = i2;
                ArrayList arrayList9 = arrayList7;
                z = z3;
                arrayDeque = arrayDeque2;
                ArrayList j4 = x01.j(bu7Var, x25Var, -9223372036854775807L, null, z2, z4, new ez4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    nif.p("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    skc skcVar = (skc) obj;
                    int i19 = skcVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(skcVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    skc skcVar2 = (skc) obj2;
                    if (arrayList10.contains(Integer.valueOf(skcVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(skcVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = yff.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    skc skcVar3 = (skc) j4.get(i22);
                    es7 es7Var6 = es7Var2;
                    int i24 = skcVar3.b;
                    long[] jArr2 = skcVar3.f;
                    ArrayList arrayList11 = j4;
                    jkc jkcVar = skcVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        es7Var3 = es7Var5;
                    } else {
                        str = a;
                        boolean z6 = jkcVar.m;
                        ew4 ew4Var2 = jkcVar.g;
                        es7Var3 = es7Var5;
                        int i25 = jkcVar.l;
                        arrayList3 = arrayList8;
                        int i26 = jkcVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            rkc I1 = this.F.I1(i23, i26);
                            eu7 eu7Var3 = new eu7(jkcVar, skcVar3, I1);
                            x25 x25Var2 = x25Var;
                            long j6 = jkcVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = skcVar3.i;
                            }
                            I1.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = ew4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = skcVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            dw4 a2 = ew4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = ew4Var2.f;
                                if ((i17 & 8) != 0) {
                                    i30 |= i21 == -1 ? 1 : 2;
                                }
                                int i31 = i30;
                                if (this.A) {
                                    i11 = i31 | 32768;
                                    arrayList4 = arrayList;
                                    a2.h = ((Integer) arrayList.get(i22)).intValue();
                                } else {
                                    arrayList4 = arrayList;
                                    i11 = i31;
                                }
                                a2.f = i11;
                            } else {
                                arrayList4 = arrayList;
                            }
                            int[] iArr = skcVar3.h;
                            boolean z7 = skcVar3.j;
                            if (!ns7.m(ew4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                eu7Var = eu7Var3;
                            } else {
                                int min = Math.min(z7 ? skcVar3.b : iArr.length, 20);
                                nif.q(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                eu7Var = eu7Var3;
                                long min2 = Math.min(j6, 10000000L);
                                int i32 = i;
                                int i33 = i32;
                                int i34 = -1;
                                while (i32 < min) {
                                    int i35 = z7 ? i32 : iArr[i32];
                                    long j7 = jArr2[i35];
                                    if (j7 > min2) {
                                        break;
                                    }
                                    if (j7 >= 0) {
                                        i10 = min;
                                        int i36 = skcVar3.d[i35];
                                        if (i36 > i33) {
                                            i33 = i36;
                                            i34 = i35;
                                        }
                                    } else {
                                        i10 = min;
                                    }
                                    i32++;
                                    min = i10;
                                }
                                if (i34 != -1) {
                                    j2 = jArr2[i34];
                                    if (j2 == -9223372036854775807L) {
                                        bac bacVar = new bac(j2);
                                        i4 = 1;
                                        cs7[] cs7VarArr4 = new cs7[1];
                                        cs7VarArr4[i] = bacVar;
                                        es7Var4 = new es7(cs7VarArr4);
                                    } else {
                                        i4 = 1;
                                        es7Var4 = null;
                                    }
                                    x25Var = x25Var2;
                                    if (i26 == i4 && (i8 = x25Var.a) != -1 && (i9 = x25Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    es7 es7Var7 = ew4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    es7[] es7VarArr = new es7[4];
                                    es7VarArr[i] = !arrayList13.isEmpty() ? null : new es7(arrayList13);
                                    es7VarArr[1] = es7Var6;
                                    es7VarArr[2] = es7Var3;
                                    es7VarArr[3] = es7Var4;
                                    xff.f(i26, es7Var, a2, es7Var7, es7VarArr);
                                    a2.r = ns7.n(str);
                                    ew4Var = new ew4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || oqc.f(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((skc) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        eu7Var2 = eu7Var;
                                        eu7Var2.h = ew4Var;
                                    } else {
                                        eu7Var2 = eu7Var;
                                        eu7Var2.c.g(ew4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(eu7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    es7Var2 = es7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    es7Var5 = es7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            x25Var = x25Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            es7 es7Var72 = ew4Var2.m;
                            ArrayList arrayList132 = this.j;
                            es7[] es7VarArr2 = new es7[4];
                            es7VarArr2[i] = !arrayList132.isEmpty() ? null : new es7(arrayList132);
                            es7VarArr2[1] = es7Var6;
                            es7VarArr2[2] = es7Var3;
                            es7VarArr2[3] = es7Var4;
                            xff.f(i26, es7Var, a2, es7Var72, es7VarArr2);
                            a2.r = ns7.n(str);
                            ew4Var = new ew4(a2);
                            if (Objects.equals(str2, "audio/mpeg")) {
                            }
                            if (!z) {
                                size = arrayList12.size();
                                i7 = i;
                                while (i7 < size) {
                                }
                            }
                            arrayList2 = arrayList12;
                            i6 = i;
                            if (i5 == 0) {
                            }
                            eu7Var2 = eu7Var;
                            eu7Var2.h = ew4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(eu7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            es7Var2 = es7Var6;
                            a = str;
                            j4 = arrayList11;
                            es7Var5 = es7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    es7Var2 = es7Var6;
                    a = str;
                    j4 = arrayList11;
                    es7Var5 = es7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                eu7[] eu7VarArr = (eu7[]) arrayList8.toArray(new eu7[i]);
                this.G = eu7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[eu7VarArr.length][];
                    int[] iArr2 = new int[eu7VarArr.length];
                    long[] jArr3 = new long[eu7VarArr.length];
                    boolean[] zArr = new boolean[eu7VarArr.length];
                    for (int i38 = 0; i38 < eu7VarArr.length; i38++) {
                        jArr[i38] = new long[eu7VarArr[i38].b.b];
                        jArr3[i38] = eu7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < eu7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < eu7VarArr.length; i41++) {
                            if (!zArr[i41]) {
                                long j9 = jArr3[i41];
                                if (j9 <= j8) {
                                    i40 = i41;
                                    j8 = j9;
                                }
                            }
                        }
                        int i42 = iArr2[i40];
                        long[] jArr4 = jArr[i40];
                        jArr4[i42] = j3;
                        skc skcVar4 = eu7VarArr[i40].b;
                        eu7[] eu7VarArr2 = eu7VarArr;
                        j3 += skcVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = skcVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        eu7VarArr = eu7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.E0();
                this.F.S1(new du7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((bu7) arrayDeque2.peek()).g.add(bu7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // pe4
    public final pe4 a() {
        return this;
    }

    @Override // pe4
    public final void release() {
    }
}
