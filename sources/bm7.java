// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class bm7 implements fa4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public ha4 F;
    public am7[] G;
    public long[][] H;
    public int I;
    public final mkb a;
    public final int b;
    public final boolean c;
    public final d38 d;
    public final d38 e;
    public final d38 f;
    public final d38 g;
    public final ArrayDeque h;
    public final r4a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public te9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public d38 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public bm7(mkb mkbVar, int i) {
        this.a = mkbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        is5 is5Var = ks5.b;
        this.m = te9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new r4a();
        this.j = new ArrayList();
        this.g = new d38(16);
        this.h = new ArrayDeque();
        this.d = new d38(kmd.a);
        this.e = new d38(6);
        this.f = new d38();
        this.s = -1;
        this.F = ha4.v;
        this.G = new am7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof tk1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw g38.d("Atom size less than header length (unsupported).");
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
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, u21 u21Var) {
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
        d38 d38Var;
        char c2;
        char c3;
        am7[] am7VarArr;
        int i4;
        boolean z;
        yj7 yj7Var;
        boolean z2;
        boolean z3;
        xl7 xl7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                d38 d38Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = ga4Var.getPosition() + j5;
                        d38 d38Var3 = this.r;
                        if (d38Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                u21Var.a = ga4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    u21Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                ga4Var.n((int) j5);
                            }
                        } else {
                            ga4Var.readFully(d38Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                d38Var3.N(8);
                                int i7 = d38Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    d38Var3.O(4);
                                    while (true) {
                                        if (d38Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = d38Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((xl7) arrayDeque.peek()).f.add(new yl7(this.o, d38Var3));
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
                            long position3 = ga4Var.getPosition();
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
                                    am7[] am7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= am7VarArr2.length) {
                                        break;
                                    }
                                    am7 am7Var = am7VarArr2[i9];
                                    int i13 = am7Var.g;
                                    w7c w7cVar = am7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == w7cVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = w7cVar.f[i13];
                                        if (am7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (am7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = w7cVar.c[i13];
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
                            am7 am7Var2 = this.G[i8];
                            v7c v7cVar = am7Var2.c;
                            w7c w7cVar2 = am7Var2.b;
                            n7c n7cVar = am7Var2.a;
                            int i16 = am7Var2.g;
                            long[] jArr2 = w7cVar2.c;
                            int[] iArr = w7cVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            ecc eccVar = am7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                u21Var.a = j15;
                                return 1;
                            }
                            boolean z9 = n7cVar.h;
                            int i18 = n7cVar.k;
                            er4 er4Var = n7cVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            ga4Var.n((int) j16);
                            String str = er4Var.t;
                            String str2 = er4Var.t;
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
                                er4 er4Var2 = am7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        ro7.b(i17, d38Var2);
                                        v7cVar.e(7, d38Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (er4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            d38Var2.K(4);
                                            ga4Var.b(0, 4, d38Var2.a);
                                            ga4Var.h();
                                            fm7 fm7Var = new fm7();
                                            if (fm7Var.a(d38Var2.m()) && !Objects.equals(er4Var2.t, fm7Var.b)) {
                                                dr4 a = er4Var2.a();
                                                String str3 = fm7Var.b;
                                                str3.getClass();
                                                a.s = jk7.n(str3);
                                                er4Var2 = new er4(a);
                                            }
                                            v7cVar.g(er4Var2);
                                            am7Var2.h = null;
                                        } else if (jad.e(str2)) {
                                            v7cVar.g(jad.h(ga4Var, i17, er4Var2));
                                            am7Var2.h = null;
                                        }
                                    }
                                    if (eccVar != null) {
                                        eccVar.c(ga4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = v7cVar.f(ga4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                d38 d38Var4 = this.e;
                                byte[] bArr = d38Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || kmd.e(er4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = kmd.e(er4Var);
                                            i = i18 + i2;
                                        }
                                        ga4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        d38Var4.N(0);
                                        int m = d38Var4.m();
                                        if (m < 0) {
                                            throw g38.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        d38 d38Var5 = this.d;
                                        d38Var5.N(0);
                                        v7cVar.e(4, d38Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            v7cVar.e(i2, d38Var4);
                                            this.u += i2;
                                            if (kmd.d(bArr, i2, er4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = v7cVar.f(ga4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = w7cVar2.f[i16];
                            int i24 = w7cVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (eccVar != null) {
                                eccVar.b(v7cVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == w7cVar2.b) {
                                    eccVar.a(v7cVar, null);
                                }
                            } else {
                                v7cVar.a(j17, i25, i23, 0, null);
                            }
                            am7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                knb.c();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            w7c w7cVar3 = (w7c) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = w7cVar3.b;
                            long[] jArr3 = w7cVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = w7cVar3.c[i27];
                                if (ga4Var.getPosition() != j18) {
                                    u21Var.a = j18;
                                    return 1;
                                }
                                int i29 = w7cVar3.d[this.D];
                                d38Var2.K(i29);
                                ga4Var.readFully(d38Var2.a, 0, i29);
                                String y = d38Var2.y(Math.min(d38Var2.H(), d38Var2.a()), StandardCharsets.UTF_8);
                                long i0 = hic.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new vk1(i0, i30 < w7cVar3.b ? hic.i0(jArr3[i30]) : hic.i0(w7cVar3.i), false, new v26(null, y)));
                                this.D++;
                                return 0;
                            }
                            am7[] am7VarArr3 = this.G;
                            int length = am7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                am7 am7Var3 = am7VarArr3[i31];
                                if (am7Var3.a.l == w7cVar3.a.a) {
                                    er4 er4Var3 = am7Var3.h;
                                    er4Var3.getClass();
                                    ak7 ak7Var = er4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (ak7Var != null) {
                                        z = z4;
                                        hs5 p = ks5.p();
                                        yj7[] yj7VarArr = ak7Var.a;
                                        int length2 = yj7VarArr.length;
                                        while (i5 < length2) {
                                            yj7 yj7Var2 = yj7VarArr[i5];
                                            am7[] am7VarArr4 = am7VarArr3;
                                            int i32 = length;
                                            if (yj7.class.isAssignableFrom(yj7Var2.getClass())) {
                                                yj7Var = (yj7) yj7.class.cast(yj7Var2);
                                            }
                                            yj7Var = null;
                                            if (yj7Var != null) {
                                                p.c(yj7Var);
                                            }
                                            i5++;
                                            am7VarArr3 = am7VarArr4;
                                            length = i32;
                                        }
                                        am7VarArr = am7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        am7VarArr = am7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    dr4 a2 = er4Var3.a();
                                    a2.l = new ak7(arrayList3);
                                    er4 er4Var4 = new er4(a2);
                                    String str4 = er4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || jad.e(str4)) {
                                        am7Var3.h = er4Var4;
                                    } else {
                                        am7Var3.c.g(er4Var4);
                                        am7Var3.h = null;
                                    }
                                } else {
                                    am7VarArr = am7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                am7VarArr3 = am7VarArr;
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
                        r4a r4aVar = this.i;
                        ArrayList arrayList4 = r4aVar.a;
                        byte b2 = r4aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = ga4Var.getLength();
                                    int i33 = r4aVar.c - 20;
                                    d38 d38Var6 = new d38(i33);
                                    ga4Var.readFully(d38Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        d38Var6.O(2);
                                        short q = d38Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            d38Var = d38Var6;
                                            arrayList4.add(new q4a((length3 - r4aVar.c) - d38Var6.o(), d38Var.o()));
                                        } else {
                                            d38Var6.O(8);
                                            d38Var = d38Var6;
                                        }
                                        i34++;
                                        d38Var6 = d38Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        u21Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        r4aVar.b = (byte) 3;
                                        j4 = ((q4a) arrayList4.get(0)).a;
                                        u21Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        knb.c();
                                        return 0;
                                    }
                                    long position4 = ga4Var.getPosition();
                                    int length4 = (int) ((ga4Var.getLength() - ga4Var.getPosition()) - r4aVar.c);
                                    d38 d38Var7 = new d38(length4);
                                    ga4Var.readFully(d38Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        q4a q4aVar = (q4a) arrayList4.get(i35);
                                        d38Var7.N((int) (q4aVar.a - position4));
                                        d38Var7.O(i6);
                                        int o = d38Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = d38Var7.y(o, charset);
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
                                                throw g38.a("Invalid SEF name", null);
                                        }
                                        int i36 = q4aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List f0 = r4a.e.f0(d38Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < f0.size(); i37++) {
                                                List f02 = r4a.d.f0((CharSequence) f0.get(i37));
                                                if (f02.size() != 3) {
                                                    throw g38.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new fta(Long.parseLong((String) f02.get(0)), 1 << (Integer.parseInt((String) f02.get(2)) - 1), Long.parseLong((String) f02.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw g38.a(null, e);
                                                }
                                            }
                                            this.j.add(new gta(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            knb.c();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    u21Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                d38 d38Var8 = new d38(8);
                                ga4Var.readFully(d38Var8.a, 0, 8);
                                r4aVar.c = d38Var8.o() + 8;
                                if (d38Var8.m() != 1397048916) {
                                    u21Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = ga4Var.getPosition() - (r4aVar.c - 12);
                                    u21Var.a = position;
                                    r4aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = ga4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            u21Var.a = j19;
                            i3 = 1;
                            r4aVar.b = (byte) 1;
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
                    d38 d38Var9 = this.g;
                    if (i38 == 0) {
                        if (!ga4Var.c(d38Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        d38Var9.N(0);
                        this.p = d38Var9.C();
                        this.o = d38Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        ga4Var.readFully(d38Var9.a, 8, 8);
                        this.q += 8;
                        this.p = d38Var9.G();
                    } else if (j20 == 0) {
                        long length6 = ga4Var.getLength();
                        if (length6 == -1 && (xl7Var = (xl7) arrayDeque.peek()) != null) {
                            length6 = xl7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - ga4Var.getPosition()) + this.q;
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
                        long position5 = ga4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            d38Var2.K(8);
                            ga4Var.b(0, 8, d38Var2.a);
                            yz0.a(d38Var2);
                            ga4Var.n(d38Var2.b);
                            ga4Var.h();
                        }
                        arrayDeque.push(new xl7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        v2f.p(i39 == 8);
                        v2f.p(this.p <= 2147483647L);
                        d38 d38Var10 = new d38((int) this.p);
                        System.arraycopy(d38Var9.a, 0, d38Var10.a, 0, 8);
                        this.r = d38Var10;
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

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        te9 te9Var;
        nta a = lod.a(ga4Var, false);
        if (a != null) {
            te9Var = ks5.u(a);
        } else {
            is5 is5Var = ks5.b;
            te9Var = te9.e;
        }
        this.m = te9Var;
        return a == null;
    }

    @Override // fa4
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
                r4a r4aVar = this.i;
                r4aVar.a.clear();
                r4aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (am7 am7Var : this.G) {
            w7c w7cVar = am7Var.b;
            int a = w7cVar.a(j2);
            if (a == -1) {
                a = w7cVar.b(j2);
            }
            am7Var.g = a;
            ecc eccVar = am7Var.d;
            if (eccVar != null) {
                eccVar.b = false;
                eccVar.c = 0;
            }
        }
    }

    @Override // fa4
    public final List e() {
        return this.m;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        if ((this.b & 16) == 0) {
            ha4Var = new qk4(ha4Var, this.a);
        }
        this.F = ha4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((xp6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((xp6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((xp6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        ak7 ak7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        ak7 ak7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        ak7 ak7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        am7 am7Var;
        long j2;
        int i4;
        ak7 ak7Var4;
        er4 er4Var;
        int i5;
        int i6;
        am7 am7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        yj7 yj7Var;
        yj7 yj7Var2;
        yj7 yj7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((xl7) arrayDeque2.peek()).e != j) {
                break;
            }
            xl7 xl7Var = (xl7) arrayDeque2.pop();
            if (xl7Var.b == 1836019574) {
                xl7 u = xl7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    ak7Var = yz0.f(u);
                    if (this.A) {
                        ak7Var.getClass();
                        yj7[] yj7VarArr = ak7Var.a;
                        int length = yj7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                yj7Var2 = null;
                                break;
                            }
                            yj7 yj7Var4 = yj7VarArr[i13];
                            if (xp6.class.isAssignableFrom(yj7Var4.getClass())) {
                                yj7Var2 = (yj7) xp6.class.cast(yj7Var4);
                            }
                            yj7Var2 = null;
                            if (yj7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        xp6 xp6Var = (xp6) yj7Var2;
                        if (xp6Var != null && xp6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = yj7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                yj7Var3 = null;
                                break;
                            }
                            yj7 yj7Var5 = yj7VarArr[i14];
                            if (xp6.class.isAssignableFrom(yj7Var5.getClass())) {
                                yj7Var3 = (yj7) xp6.class.cast(yj7Var5);
                            }
                            yj7Var3 = null;
                            if (yj7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        xp6 xp6Var2 = (xp6) yj7Var3;
                        xp6Var2.getClass();
                        ArrayList d = xp6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = en4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (ak7Var != null && (i12 & 64) != 0) {
                            yj7[] yj7VarArr2 = ak7Var.a;
                            int length3 = yj7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    yj7Var = null;
                                    break;
                                }
                                yj7 yj7Var6 = yj7VarArr2[i16];
                                if (xp6.class.isAssignableFrom(yj7Var6.getClass())) {
                                    yj7Var = (yj7) xp6.class.cast(yj7Var6);
                                }
                                yj7Var = null;
                                if (yj7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            xp6 xp6Var3 = (xp6) yj7Var;
                            if (xp6Var3 != null) {
                                long G = new d38(xp6Var3.b).G();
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
                    ak7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                nx4 nx4Var = new nx4();
                yl7 v = xl7Var.v(1969517665);
                if (v != null) {
                    ak7Var2 = yz0.k(v, (i12 & 512) != 0 ? 1 : i);
                    nx4Var.b(ak7Var2);
                } else {
                    ak7Var2 = null;
                }
                yl7 v2 = xl7Var.v(1836476516);
                v2.getClass();
                yj7[] yj7VarArr3 = new yj7[1];
                yj7VarArr3[i] = yz0.g(v2.e);
                ak7 ak7Var5 = new ak7(yj7VarArr3);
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
                ArrayList j4 = yz0.j(xl7Var, nx4Var, -9223372036854775807L, null, z2, z4, new wt4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    v2f.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    w7c w7cVar = (w7c) obj;
                    int i19 = w7cVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(w7cVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    w7c w7cVar2 = (w7c) obj2;
                    if (arrayList10.contains(Integer.valueOf(w7cVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(w7cVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = t0f.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    w7c w7cVar3 = (w7c) j4.get(i22);
                    ak7 ak7Var6 = ak7Var2;
                    int i24 = w7cVar3.b;
                    long[] jArr2 = w7cVar3.f;
                    ArrayList arrayList11 = j4;
                    n7c n7cVar = w7cVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        ak7Var3 = ak7Var5;
                    } else {
                        str = a;
                        boolean z6 = n7cVar.m;
                        er4 er4Var2 = n7cVar.g;
                        ak7Var3 = ak7Var5;
                        int i25 = n7cVar.l;
                        arrayList3 = arrayList8;
                        int i26 = n7cVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            v7c e0 = this.F.e0(i23, i26);
                            am7 am7Var3 = new am7(n7cVar, w7cVar3, e0);
                            nx4 nx4Var2 = nx4Var;
                            long j6 = n7cVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = w7cVar3.i;
                            }
                            e0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = er4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = w7cVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            dr4 a2 = er4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = er4Var2.f;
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
                            int[] iArr = w7cVar3.h;
                            boolean z7 = w7cVar3.j;
                            if (!jk7.m(er4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                am7Var = am7Var3;
                            } else {
                                int min = Math.min(z7 ? w7cVar3.b : iArr.length, 20);
                                v2f.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                am7Var = am7Var3;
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
                                        int i36 = w7cVar3.d[i35];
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
                                        hxb hxbVar = new hxb(j2);
                                        i4 = 1;
                                        yj7[] yj7VarArr4 = new yj7[1];
                                        yj7VarArr4[i] = hxbVar;
                                        ak7Var4 = new ak7(yj7VarArr4);
                                    } else {
                                        i4 = 1;
                                        ak7Var4 = null;
                                    }
                                    nx4Var = nx4Var2;
                                    if (i26 == i4 && (i8 = nx4Var.a) != -1 && (i9 = nx4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    ak7 ak7Var7 = er4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    ak7[] ak7VarArr = new ak7[4];
                                    ak7VarArr[i] = !arrayList13.isEmpty() ? null : new ak7(arrayList13);
                                    ak7VarArr[1] = ak7Var6;
                                    ak7VarArr[2] = ak7Var3;
                                    ak7VarArr[3] = ak7Var4;
                                    s0f.f(i26, ak7Var, a2, ak7Var7, ak7VarArr);
                                    a2.r = jk7.n(str);
                                    er4Var = new er4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || jad.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((w7c) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        am7Var2 = am7Var;
                                        am7Var2.h = er4Var;
                                    } else {
                                        am7Var2 = am7Var;
                                        am7Var2.c.g(er4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(am7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    ak7Var2 = ak7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    ak7Var5 = ak7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            nx4Var = nx4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            ak7 ak7Var72 = er4Var2.m;
                            ArrayList arrayList132 = this.j;
                            ak7[] ak7VarArr2 = new ak7[4];
                            ak7VarArr2[i] = !arrayList132.isEmpty() ? null : new ak7(arrayList132);
                            ak7VarArr2[1] = ak7Var6;
                            ak7VarArr2[2] = ak7Var3;
                            ak7VarArr2[3] = ak7Var4;
                            s0f.f(i26, ak7Var, a2, ak7Var72, ak7VarArr2);
                            a2.r = jk7.n(str);
                            er4Var = new er4(a2);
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
                            am7Var2 = am7Var;
                            am7Var2.h = er4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(am7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            ak7Var2 = ak7Var6;
                            a = str;
                            j4 = arrayList11;
                            ak7Var5 = ak7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    ak7Var2 = ak7Var6;
                    a = str;
                    j4 = arrayList11;
                    ak7Var5 = ak7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                am7[] am7VarArr = (am7[]) arrayList8.toArray(new am7[i]);
                this.G = am7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[am7VarArr.length][];
                    int[] iArr2 = new int[am7VarArr.length];
                    long[] jArr3 = new long[am7VarArr.length];
                    boolean[] zArr = new boolean[am7VarArr.length];
                    for (int i38 = 0; i38 < am7VarArr.length; i38++) {
                        jArr[i38] = new long[am7VarArr[i38].b.b];
                        jArr3[i38] = am7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < am7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < am7VarArr.length; i41++) {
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
                        w7c w7cVar4 = am7VarArr[i40].b;
                        am7[] am7VarArr2 = am7VarArr;
                        j3 += w7cVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = w7cVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        am7VarArr = am7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.B();
                this.F.m0(new zl7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((xl7) arrayDeque2.peek()).g.add(xl7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
