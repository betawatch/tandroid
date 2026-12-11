// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ln7 implements la4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public na4 F;
    public kn7[] G;
    public long[][] H;
    public int I;
    public final zmb a;
    public final int b;
    public final boolean c;
    public final o58 d;
    public final o58 e;
    public final o58 f;
    public final o58 g;
    public final ArrayDeque h;
    public final x6a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public dh9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public o58 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public ln7(zmb zmbVar, int i) {
        this.a = zmbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        zt5 zt5Var = bu5.b;
        this.m = dh9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new x6a();
        this.j = new ArrayList();
        this.g = new o58(16);
        this.h = new ArrayDeque();
        this.d = new o58(rod.a);
        this.e = new o58(6);
        this.f = new o58();
        this.s = -1;
        this.F = na4.v;
        this.G = new kn7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof al1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw r58.d("Atom size less than header length (unsupported).");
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
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ma4 ma4Var, e31 e31Var) {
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
        o58 o58Var;
        char c2;
        char c3;
        kn7[] kn7VarArr;
        int i4;
        boolean z;
        il7 il7Var;
        boolean z2;
        boolean z3;
        hn7 hn7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                o58 o58Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = ma4Var.getPosition() + j5;
                        o58 o58Var3 = this.r;
                        if (o58Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                e31Var.a = ma4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    e31Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                ma4Var.p((int) j5);
                            }
                        } else {
                            ma4Var.readFully(o58Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                o58Var3.N(8);
                                int i7 = o58Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    o58Var3.O(4);
                                    while (true) {
                                        if (o58Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = o58Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((hn7) arrayDeque.peek()).f.add(new in7(this.o, o58Var3));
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
                            long position3 = ma4Var.getPosition();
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
                                    kn7[] kn7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= kn7VarArr2.length) {
                                        break;
                                    }
                                    kn7 kn7Var = kn7VarArr2[i9];
                                    int i13 = kn7Var.g;
                                    eac eacVar = kn7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == eacVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = eacVar.f[i13];
                                        if (kn7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (kn7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = eacVar.c[i13];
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
                            kn7 kn7Var2 = this.G[i8];
                            dac dacVar = kn7Var2.c;
                            eac eacVar2 = kn7Var2.b;
                            v9c v9cVar = kn7Var2.a;
                            int i16 = kn7Var2.g;
                            long[] jArr2 = eacVar2.c;
                            int[] iArr = eacVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            nec necVar = kn7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                e31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = v9cVar.h;
                            int i18 = v9cVar.k;
                            sr4 sr4Var = v9cVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            ma4Var.p((int) j16);
                            String str = sr4Var.t;
                            String str2 = sr4Var.t;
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
                                sr4 sr4Var2 = kn7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        dq7.b(i17, o58Var2);
                                        dacVar.e(7, o58Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (sr4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            o58Var2.K(4);
                                            ma4Var.b(0, 4, o58Var2.a);
                                            ma4Var.i();
                                            pn7 pn7Var = new pn7();
                                            if (pn7Var.a(o58Var2.m()) && !Objects.equals(sr4Var2.t, pn7Var.b)) {
                                                rr4 a = sr4Var2.a();
                                                String str3 = pn7Var.b;
                                                str3.getClass();
                                                a.s = tl7.n(str3);
                                                sr4Var2 = new sr4(a);
                                            }
                                            dacVar.g(sr4Var2);
                                            kn7Var2.h = null;
                                        } else if (pcd.e(str2)) {
                                            dacVar.g(pcd.h(ma4Var, i17, sr4Var2));
                                            kn7Var2.h = null;
                                        }
                                    }
                                    if (necVar != null) {
                                        necVar.c(ma4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = dacVar.f(ma4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                o58 o58Var4 = this.e;
                                byte[] bArr = o58Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || rod.e(sr4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = rod.e(sr4Var);
                                            i = i18 + i2;
                                        }
                                        ma4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        o58Var4.N(0);
                                        int m = o58Var4.m();
                                        if (m < 0) {
                                            throw r58.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        o58 o58Var5 = this.d;
                                        o58Var5.N(0);
                                        dacVar.e(4, o58Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            dacVar.e(i2, o58Var4);
                                            this.u += i2;
                                            if (rod.d(bArr, i2, sr4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = dacVar.f(ma4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = eacVar2.f[i16];
                            int i24 = eacVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (necVar != null) {
                                necVar.b(dacVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == eacVar2.b) {
                                    necVar.a(dacVar, null);
                                }
                            } else {
                                dacVar.a(j17, i25, i23, 0, null);
                            }
                            kn7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                xpb.b();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            eac eacVar3 = (eac) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = eacVar3.b;
                            long[] jArr3 = eacVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = eacVar3.c[i27];
                                if (ma4Var.getPosition() != j18) {
                                    e31Var.a = j18;
                                    return 1;
                                }
                                int i29 = eacVar3.d[this.D];
                                o58Var2.K(i29);
                                ma4Var.readFully(o58Var2.a, 0, i29);
                                String y = o58Var2.y(Math.min(o58Var2.H(), o58Var2.a()), StandardCharsets.UTF_8);
                                long i0 = nkc.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new cl1(i0, i30 < eacVar3.b ? nkc.i0(jArr3[i30]) : nkc.i0(eacVar3.i), false, new m46(null, y)));
                                this.D++;
                                return 0;
                            }
                            kn7[] kn7VarArr3 = this.G;
                            int length = kn7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                kn7 kn7Var3 = kn7VarArr3[i31];
                                if (kn7Var3.a.l == eacVar3.a.a) {
                                    sr4 sr4Var3 = kn7Var3.h;
                                    sr4Var3.getClass();
                                    kl7 kl7Var = sr4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (kl7Var != null) {
                                        z = z4;
                                        yt5 p = bu5.p();
                                        il7[] il7VarArr = kl7Var.a;
                                        int length2 = il7VarArr.length;
                                        while (i5 < length2) {
                                            il7 il7Var2 = il7VarArr[i5];
                                            kn7[] kn7VarArr4 = kn7VarArr3;
                                            int i32 = length;
                                            if (il7.class.isAssignableFrom(il7Var2.getClass())) {
                                                il7Var = (il7) il7.class.cast(il7Var2);
                                            }
                                            il7Var = null;
                                            if (il7Var != null) {
                                                p.c(il7Var);
                                            }
                                            i5++;
                                            kn7VarArr3 = kn7VarArr4;
                                            length = i32;
                                        }
                                        kn7VarArr = kn7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        kn7VarArr = kn7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    rr4 a2 = sr4Var3.a();
                                    a2.l = new kl7(arrayList3);
                                    sr4 sr4Var4 = new sr4(a2);
                                    String str4 = sr4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || pcd.e(str4)) {
                                        kn7Var3.h = sr4Var4;
                                    } else {
                                        kn7Var3.c.g(sr4Var4);
                                        kn7Var3.h = null;
                                    }
                                } else {
                                    kn7VarArr = kn7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                kn7VarArr3 = kn7VarArr;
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
                        x6a x6aVar = this.i;
                        ArrayList arrayList4 = x6aVar.a;
                        byte b2 = x6aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = ma4Var.getLength();
                                    int i33 = x6aVar.c - 20;
                                    o58 o58Var6 = new o58(i33);
                                    ma4Var.readFully(o58Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        o58Var6.O(2);
                                        short q = o58Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            o58Var = o58Var6;
                                            arrayList4.add(new w6a((length3 - x6aVar.c) - o58Var6.o(), o58Var.o()));
                                        } else {
                                            o58Var6.O(8);
                                            o58Var = o58Var6;
                                        }
                                        i34++;
                                        o58Var6 = o58Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        e31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        x6aVar.b = (byte) 3;
                                        j4 = ((w6a) arrayList4.get(0)).a;
                                        e31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        xpb.b();
                                        return 0;
                                    }
                                    long position4 = ma4Var.getPosition();
                                    int length4 = (int) ((ma4Var.getLength() - ma4Var.getPosition()) - x6aVar.c);
                                    o58 o58Var7 = new o58(length4);
                                    ma4Var.readFully(o58Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        w6a w6aVar = (w6a) arrayList4.get(i35);
                                        o58Var7.N((int) (w6aVar.a - position4));
                                        o58Var7.O(i6);
                                        int o = o58Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = o58Var7.y(o, charset);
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
                                                throw r58.a("Invalid SEF name", null);
                                        }
                                        int i36 = w6aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List L = x6a.e.L(o58Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < L.size(); i37++) {
                                                List L2 = x6a.d.L((CharSequence) L.get(i37));
                                                if (L2.size() != 3) {
                                                    throw r58.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new qva(Long.parseLong((String) L2.get(0)), 1 << (Integer.parseInt((String) L2.get(2)) - 1), Long.parseLong((String) L2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw r58.a(null, e);
                                                }
                                            }
                                            this.j.add(new rva(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            xpb.b();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    e31Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                o58 o58Var8 = new o58(8);
                                ma4Var.readFully(o58Var8.a, 0, 8);
                                x6aVar.c = o58Var8.o() + 8;
                                if (o58Var8.m() != 1397048916) {
                                    e31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = ma4Var.getPosition() - (x6aVar.c - 12);
                                    e31Var.a = position;
                                    x6aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = ma4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            e31Var.a = j19;
                            i3 = 1;
                            x6aVar.b = (byte) 1;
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
                    o58 o58Var9 = this.g;
                    if (i38 == 0) {
                        if (!ma4Var.c(o58Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        o58Var9.N(0);
                        this.p = o58Var9.C();
                        this.o = o58Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        ma4Var.readFully(o58Var9.a, 8, 8);
                        this.q += 8;
                        this.p = o58Var9.G();
                    } else if (j20 == 0) {
                        long length6 = ma4Var.getLength();
                        if (length6 == -1 && (hn7Var = (hn7) arrayDeque.peek()) != null) {
                            length6 = hn7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - ma4Var.getPosition()) + this.q;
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
                        long position5 = ma4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            o58Var2.K(8);
                            ma4Var.b(0, 8, o58Var2.a);
                            i01.a(o58Var2);
                            ma4Var.p(o58Var2.b);
                            ma4Var.i();
                        }
                        arrayDeque.push(new hn7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        g5f.p(i39 == 8);
                        g5f.p(this.p <= 2147483647L);
                        o58 o58Var10 = new o58((int) this.p);
                        System.arraycopy(o58Var9.a, 0, o58Var10.a, 0, 8);
                        this.r = o58Var10;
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

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        dh9 dh9Var;
        yva a = rqd.a(ma4Var, false);
        if (a != null) {
            dh9Var = bu5.u(a);
        } else {
            zt5 zt5Var = bu5.b;
            dh9Var = dh9.e;
        }
        this.m = dh9Var;
        return a == null;
    }

    @Override // la4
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
                x6a x6aVar = this.i;
                x6aVar.a.clear();
                x6aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (kn7 kn7Var : this.G) {
            eac eacVar = kn7Var.b;
            int a = eacVar.a(j2);
            if (a == -1) {
                a = eacVar.b(j2);
            }
            kn7Var.g = a;
            nec necVar = kn7Var.d;
            if (necVar != null) {
                necVar.b = false;
                necVar.c = 0;
            }
        }
    }

    @Override // la4
    public final List e() {
        return this.m;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        if ((this.b & 16) == 0) {
            na4Var = new hl4(na4Var, this.a);
        }
        this.F = na4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((tr6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((tr6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((tr6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        kl7 kl7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        kl7 kl7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        kl7 kl7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        kn7 kn7Var;
        long j2;
        int i4;
        kl7 kl7Var4;
        sr4 sr4Var;
        int i5;
        int i6;
        kn7 kn7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        il7 il7Var;
        il7 il7Var2;
        il7 il7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((hn7) arrayDeque2.peek()).e != j) {
                break;
            }
            hn7 hn7Var = (hn7) arrayDeque2.pop();
            if (hn7Var.b == 1836019574) {
                hn7 u = hn7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    kl7Var = i01.f(u);
                    if (this.A) {
                        kl7Var.getClass();
                        il7[] il7VarArr = kl7Var.a;
                        int length = il7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                il7Var2 = null;
                                break;
                            }
                            il7 il7Var4 = il7VarArr[i13];
                            if (tr6.class.isAssignableFrom(il7Var4.getClass())) {
                                il7Var2 = (il7) tr6.class.cast(il7Var4);
                            }
                            il7Var2 = null;
                            if (il7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        tr6 tr6Var = (tr6) il7Var2;
                        if (tr6Var != null && tr6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = il7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                il7Var3 = null;
                                break;
                            }
                            il7 il7Var5 = il7VarArr[i14];
                            if (tr6.class.isAssignableFrom(il7Var5.getClass())) {
                                il7Var3 = (il7) tr6.class.cast(il7Var5);
                            }
                            il7Var3 = null;
                            if (il7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        tr6 tr6Var2 = (tr6) il7Var3;
                        tr6Var2.getClass();
                        ArrayList d = tr6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = ah4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (kl7Var != null && (i12 & 64) != 0) {
                            il7[] il7VarArr2 = kl7Var.a;
                            int length3 = il7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    il7Var = null;
                                    break;
                                }
                                il7 il7Var6 = il7VarArr2[i16];
                                if (tr6.class.isAssignableFrom(il7Var6.getClass())) {
                                    il7Var = (il7) tr6.class.cast(il7Var6);
                                }
                                il7Var = null;
                                if (il7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            tr6 tr6Var3 = (tr6) il7Var;
                            if (tr6Var3 != null) {
                                long G = new o58(tr6Var3.b).G();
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
                    kl7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                dy4 dy4Var = new dy4();
                in7 v = hn7Var.v(1969517665);
                if (v != null) {
                    kl7Var2 = i01.k(v, (i12 & 512) != 0 ? 1 : i);
                    dy4Var.b(kl7Var2);
                } else {
                    kl7Var2 = null;
                }
                in7 v2 = hn7Var.v(1836476516);
                v2.getClass();
                il7[] il7VarArr3 = new il7[1];
                il7VarArr3[i] = i01.g(v2.e);
                kl7 kl7Var5 = new kl7(il7VarArr3);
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
                ArrayList j4 = i01.j(hn7Var, dy4Var, -9223372036854775807L, null, z2, z4, new lu4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    g5f.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    eac eacVar = (eac) obj;
                    int i19 = eacVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(eacVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    eac eacVar2 = (eac) obj2;
                    if (arrayList10.contains(Integer.valueOf(eacVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(eacVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = d3f.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    eac eacVar3 = (eac) j4.get(i22);
                    kl7 kl7Var6 = kl7Var2;
                    int i24 = eacVar3.b;
                    long[] jArr2 = eacVar3.f;
                    ArrayList arrayList11 = j4;
                    v9c v9cVar = eacVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        kl7Var3 = kl7Var5;
                    } else {
                        str = a;
                        boolean z6 = v9cVar.m;
                        sr4 sr4Var2 = v9cVar.g;
                        kl7Var3 = kl7Var5;
                        int i25 = v9cVar.l;
                        arrayList3 = arrayList8;
                        int i26 = v9cVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            dac o0 = this.F.o0(i23, i26);
                            kn7 kn7Var3 = new kn7(v9cVar, eacVar3, o0);
                            dy4 dy4Var2 = dy4Var;
                            long j6 = v9cVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = eacVar3.i;
                            }
                            o0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = sr4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = eacVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            rr4 a2 = sr4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = sr4Var2.f;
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
                            int[] iArr = eacVar3.h;
                            boolean z7 = eacVar3.j;
                            if (!tl7.m(sr4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                kn7Var = kn7Var3;
                            } else {
                                int min = Math.min(z7 ? eacVar3.b : iArr.length, 20);
                                g5f.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                kn7Var = kn7Var3;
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
                                        int i36 = eacVar3.d[i35];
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
                                        uzb uzbVar = new uzb(j2);
                                        i4 = 1;
                                        il7[] il7VarArr4 = new il7[1];
                                        il7VarArr4[i] = uzbVar;
                                        kl7Var4 = new kl7(il7VarArr4);
                                    } else {
                                        i4 = 1;
                                        kl7Var4 = null;
                                    }
                                    dy4Var = dy4Var2;
                                    if (i26 == i4 && (i8 = dy4Var.a) != -1 && (i9 = dy4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    kl7 kl7Var7 = sr4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    kl7[] kl7VarArr = new kl7[4];
                                    kl7VarArr[i] = !arrayList13.isEmpty() ? null : new kl7(arrayList13);
                                    kl7VarArr[1] = kl7Var6;
                                    kl7VarArr[2] = kl7Var3;
                                    kl7VarArr[3] = kl7Var4;
                                    z2f.f(i26, kl7Var, a2, kl7Var7, kl7VarArr);
                                    a2.r = tl7.n(str);
                                    sr4Var = new sr4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || pcd.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((eac) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        kn7Var2 = kn7Var;
                                        kn7Var2.h = sr4Var;
                                    } else {
                                        kn7Var2 = kn7Var;
                                        kn7Var2.c.g(sr4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(kn7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    kl7Var2 = kl7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    kl7Var5 = kl7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            dy4Var = dy4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            kl7 kl7Var72 = sr4Var2.m;
                            ArrayList arrayList132 = this.j;
                            kl7[] kl7VarArr2 = new kl7[4];
                            kl7VarArr2[i] = !arrayList132.isEmpty() ? null : new kl7(arrayList132);
                            kl7VarArr2[1] = kl7Var6;
                            kl7VarArr2[2] = kl7Var3;
                            kl7VarArr2[3] = kl7Var4;
                            z2f.f(i26, kl7Var, a2, kl7Var72, kl7VarArr2);
                            a2.r = tl7.n(str);
                            sr4Var = new sr4(a2);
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
                            kn7Var2 = kn7Var;
                            kn7Var2.h = sr4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(kn7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            kl7Var2 = kl7Var6;
                            a = str;
                            j4 = arrayList11;
                            kl7Var5 = kl7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    kl7Var2 = kl7Var6;
                    a = str;
                    j4 = arrayList11;
                    kl7Var5 = kl7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                kn7[] kn7VarArr = (kn7[]) arrayList8.toArray(new kn7[i]);
                this.G = kn7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[kn7VarArr.length][];
                    int[] iArr2 = new int[kn7VarArr.length];
                    long[] jArr3 = new long[kn7VarArr.length];
                    boolean[] zArr = new boolean[kn7VarArr.length];
                    for (int i38 = 0; i38 < kn7VarArr.length; i38++) {
                        jArr[i38] = new long[kn7VarArr[i38].b.b];
                        jArr3[i38] = kn7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < kn7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < kn7VarArr.length; i41++) {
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
                        eac eacVar4 = kn7VarArr[i40].b;
                        kn7[] kn7VarArr2 = kn7VarArr;
                        j3 += eacVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = eacVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        kn7VarArr = kn7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.B();
                this.F.Q0(new jn7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((hn7) arrayDeque2.peek()).g.add(hn7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
