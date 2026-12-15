// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lo7 implements bb4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public db4 F;
    public ko7[] G;
    public long[][] H;
    public int I;
    public final rob a;
    public final int b;
    public final boolean c;
    public final s68 d;
    public final s68 e;
    public final s68 f;
    public final s68 g;
    public final ArrayDeque h;
    public final e8a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public ii9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public s68 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public lo7(rob robVar, int i) {
        this.a = robVar;
        this.b = i;
        this.c = (i & 256) != 0;
        wu5 wu5Var = yu5.b;
        this.m = ii9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new e8a();
        this.j = new ArrayList();
        this.g = new s68(16);
        this.h = new ArrayDeque();
        this.d = new s68(tqd.a);
        this.e = new s68(6);
        this.f = new s68();
        this.s = -1;
        this.F = db4.v;
        this.G = new ko7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof dl1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw v68.d("Atom size less than header length (unsupported).");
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
    @Override // bb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(cb4 cb4Var, e31 e31Var) {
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
        s68 s68Var;
        char c2;
        char c3;
        ko7[] ko7VarArr;
        int i4;
        boolean z;
        im7 im7Var;
        boolean z2;
        boolean z3;
        ho7 ho7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                s68 s68Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = cb4Var.getPosition() + j5;
                        s68 s68Var3 = this.r;
                        if (s68Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                e31Var.a = cb4Var.getPosition() + j5;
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
                                cb4Var.o((int) j5);
                            }
                        } else {
                            cb4Var.readFully(s68Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                s68Var3.N(8);
                                int i7 = s68Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    s68Var3.O(4);
                                    while (true) {
                                        if (s68Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = s68Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((ho7) arrayDeque.peek()).f.add(new io7(this.o, s68Var3));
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
                            long position3 = cb4Var.getPosition();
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
                                    ko7[] ko7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= ko7VarArr2.length) {
                                        break;
                                    }
                                    ko7 ko7Var = ko7VarArr2[i9];
                                    int i13 = ko7Var.g;
                                    ecc eccVar = ko7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == eccVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = eccVar.f[i13];
                                        if (ko7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (ko7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = eccVar.c[i13];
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
                            ko7 ko7Var2 = this.G[i8];
                            dcc dccVar = ko7Var2.c;
                            ecc eccVar2 = ko7Var2.b;
                            vbc vbcVar = ko7Var2.a;
                            int i16 = ko7Var2.g;
                            long[] jArr2 = eccVar2.c;
                            int[] iArr = eccVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            ngc ngcVar = ko7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                e31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = vbcVar.h;
                            int i18 = vbcVar.k;
                            hs4 hs4Var = vbcVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            cb4Var.o((int) j16);
                            String str = hs4Var.t;
                            String str2 = hs4Var.t;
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
                                hs4 hs4Var2 = ko7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        cr7.b(i17, s68Var2);
                                        dccVar.e(7, s68Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (hs4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            s68Var2.K(4);
                                            cb4Var.b(0, 4, s68Var2.a);
                                            cb4Var.i();
                                            po7 po7Var = new po7();
                                            if (po7Var.a(s68Var2.m()) && !Objects.equals(hs4Var2.t, po7Var.b)) {
                                                gs4 a = hs4Var2.a();
                                                String str3 = po7Var.b;
                                                str3.getClass();
                                                a.s = tm7.n(str3);
                                                hs4Var2 = new hs4(a);
                                            }
                                            dccVar.g(hs4Var2);
                                            ko7Var2.h = null;
                                        } else if (red.e(str2)) {
                                            dccVar.g(red.h(cb4Var, i17, hs4Var2));
                                            ko7Var2.h = null;
                                        }
                                    }
                                    if (ngcVar != null) {
                                        ngcVar.c(cb4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = dccVar.f(cb4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                s68 s68Var4 = this.e;
                                byte[] bArr = s68Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || tqd.e(hs4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = tqd.e(hs4Var);
                                            i = i18 + i2;
                                        }
                                        cb4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        s68Var4.N(0);
                                        int m = s68Var4.m();
                                        if (m < 0) {
                                            throw v68.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        s68 s68Var5 = this.d;
                                        s68Var5.N(0);
                                        dccVar.e(4, s68Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            dccVar.e(i2, s68Var4);
                                            this.u += i2;
                                            if (tqd.d(bArr, i2, hs4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = dccVar.f(cb4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = eccVar2.f[i16];
                            int i24 = eccVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (ngcVar != null) {
                                ngcVar.b(dccVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == eccVar2.b) {
                                    ngcVar.a(dccVar, null);
                                }
                            } else {
                                dccVar.a(j17, i25, i23, 0, null);
                            }
                            ko7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                prb.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            ecc eccVar3 = (ecc) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = eccVar3.b;
                            long[] jArr3 = eccVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = eccVar3.c[i27];
                                if (cb4Var.getPosition() != j18) {
                                    e31Var.a = j18;
                                    return 1;
                                }
                                int i29 = eccVar3.d[this.D];
                                s68Var2.K(i29);
                                cb4Var.readFully(s68Var2.a, 0, i29);
                                String y = s68Var2.y(Math.min(s68Var2.H(), s68Var2.a()), StandardCharsets.UTF_8);
                                long i0 = nmc.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new fl1(i0, i30 < eccVar3.b ? nmc.i0(jArr3[i30]) : nmc.i0(eccVar3.i), false, new k56(null, y)));
                                this.D++;
                                return 0;
                            }
                            ko7[] ko7VarArr3 = this.G;
                            int length = ko7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                ko7 ko7Var3 = ko7VarArr3[i31];
                                if (ko7Var3.a.l == eccVar3.a.a) {
                                    hs4 hs4Var3 = ko7Var3.h;
                                    hs4Var3.getClass();
                                    km7 km7Var = hs4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (km7Var != null) {
                                        z = z4;
                                        vu5 p = yu5.p();
                                        im7[] im7VarArr = km7Var.a;
                                        int length2 = im7VarArr.length;
                                        while (i5 < length2) {
                                            im7 im7Var2 = im7VarArr[i5];
                                            ko7[] ko7VarArr4 = ko7VarArr3;
                                            int i32 = length;
                                            if (im7.class.isAssignableFrom(im7Var2.getClass())) {
                                                im7Var = (im7) im7.class.cast(im7Var2);
                                            }
                                            im7Var = null;
                                            if (im7Var != null) {
                                                p.c(im7Var);
                                            }
                                            i5++;
                                            ko7VarArr3 = ko7VarArr4;
                                            length = i32;
                                        }
                                        ko7VarArr = ko7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        ko7VarArr = ko7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    gs4 a2 = hs4Var3.a();
                                    a2.l = new km7(arrayList3);
                                    hs4 hs4Var4 = new hs4(a2);
                                    String str4 = hs4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || red.e(str4)) {
                                        ko7Var3.h = hs4Var4;
                                    } else {
                                        ko7Var3.c.g(hs4Var4);
                                        ko7Var3.h = null;
                                    }
                                } else {
                                    ko7VarArr = ko7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                ko7VarArr3 = ko7VarArr;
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
                        e8a e8aVar = this.i;
                        ArrayList arrayList4 = e8aVar.a;
                        byte b2 = e8aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = cb4Var.getLength();
                                    int i33 = e8aVar.c - 20;
                                    s68 s68Var6 = new s68(i33);
                                    cb4Var.readFully(s68Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        s68Var6.O(2);
                                        short q = s68Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            s68Var = s68Var6;
                                            arrayList4.add(new d8a((length3 - e8aVar.c) - s68Var6.o(), s68Var.o()));
                                        } else {
                                            s68Var6.O(8);
                                            s68Var = s68Var6;
                                        }
                                        i34++;
                                        s68Var6 = s68Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        e31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        e8aVar.b = (byte) 3;
                                        j4 = ((d8a) arrayList4.get(0)).a;
                                        e31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        prb.a();
                                        return 0;
                                    }
                                    long position4 = cb4Var.getPosition();
                                    int length4 = (int) ((cb4Var.getLength() - cb4Var.getPosition()) - e8aVar.c);
                                    s68 s68Var7 = new s68(length4);
                                    cb4Var.readFully(s68Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        d8a d8aVar = (d8a) arrayList4.get(i35);
                                        s68Var7.N((int) (d8aVar.a - position4));
                                        s68Var7.O(i6);
                                        int o = s68Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = s68Var7.y(o, charset);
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
                                                throw v68.a("Invalid SEF name", null);
                                        }
                                        int i36 = d8aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List G = e8a.e.G(s68Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < G.size(); i37++) {
                                                List G2 = e8a.d.G((CharSequence) G.get(i37));
                                                if (G2.size() != 3) {
                                                    throw v68.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new bxa(Long.parseLong((String) G2.get(0)), 1 << (Integer.parseInt((String) G2.get(2)) - 1), Long.parseLong((String) G2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw v68.a(null, e);
                                                }
                                            }
                                            this.j.add(new cxa(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            prb.a();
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
                                s68 s68Var8 = new s68(8);
                                cb4Var.readFully(s68Var8.a, 0, 8);
                                e8aVar.c = s68Var8.o() + 8;
                                if (s68Var8.m() != 1397048916) {
                                    e31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = cb4Var.getPosition() - (e8aVar.c - 12);
                                    e31Var.a = position;
                                    e8aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = cb4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            e31Var.a = j19;
                            i3 = 1;
                            e8aVar.b = (byte) 1;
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
                    s68 s68Var9 = this.g;
                    if (i38 == 0) {
                        if (!cb4Var.d(s68Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        s68Var9.N(0);
                        this.p = s68Var9.C();
                        this.o = s68Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        cb4Var.readFully(s68Var9.a, 8, 8);
                        this.q += 8;
                        this.p = s68Var9.G();
                    } else if (j20 == 0) {
                        long length6 = cb4Var.getLength();
                        if (length6 == -1 && (ho7Var = (ho7) arrayDeque.peek()) != null) {
                            length6 = ho7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - cb4Var.getPosition()) + this.q;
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
                        long position5 = cb4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            s68Var2.K(8);
                            cb4Var.b(0, 8, s68Var2.a);
                            i01.a(s68Var2);
                            cb4Var.o(s68Var2.b);
                            cb4Var.i();
                        }
                        arrayDeque.push(new ho7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        k7f.p(i39 == 8);
                        k7f.p(this.p <= 2147483647L);
                        s68 s68Var10 = new s68((int) this.p);
                        System.arraycopy(s68Var9.a, 0, s68Var10.a, 0, 8);
                        this.r = s68Var10;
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

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        ii9 ii9Var;
        kxa a = tsd.a(cb4Var, false);
        if (a != null) {
            ii9Var = yu5.u(a);
        } else {
            wu5 wu5Var = yu5.b;
            ii9Var = ii9.e;
        }
        this.m = ii9Var;
        return a == null;
    }

    @Override // bb4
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
                e8a e8aVar = this.i;
                e8aVar.a.clear();
                e8aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (ko7 ko7Var : this.G) {
            ecc eccVar = ko7Var.b;
            int a = eccVar.a(j2);
            if (a == -1) {
                a = eccVar.b(j2);
            }
            ko7Var.g = a;
            ngc ngcVar = ko7Var.d;
            if (ngcVar != null) {
                ngcVar.b = false;
                ngcVar.c = 0;
            }
        }
    }

    @Override // bb4
    public final List e() {
        return this.m;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        if ((this.b & 16) == 0) {
            db4Var = new vl4(db4Var, this.a);
        }
        this.F = db4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((ps6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((ps6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((ps6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        km7 km7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        km7 km7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        km7 km7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        ko7 ko7Var;
        long j2;
        int i4;
        km7 km7Var4;
        hs4 hs4Var;
        int i5;
        int i6;
        ko7 ko7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        im7 im7Var;
        im7 im7Var2;
        im7 im7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((ho7) arrayDeque2.peek()).e != j) {
                break;
            }
            ho7 ho7Var = (ho7) arrayDeque2.pop();
            if (ho7Var.b == 1836019574) {
                ho7 u = ho7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    km7Var = i01.f(u);
                    if (this.A) {
                        km7Var.getClass();
                        im7[] im7VarArr = km7Var.a;
                        int length = im7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                im7Var2 = null;
                                break;
                            }
                            im7 im7Var4 = im7VarArr[i13];
                            if (ps6.class.isAssignableFrom(im7Var4.getClass())) {
                                im7Var2 = (im7) ps6.class.cast(im7Var4);
                            }
                            im7Var2 = null;
                            if (im7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        ps6 ps6Var = (ps6) im7Var2;
                        if (ps6Var != null && ps6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = im7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                im7Var3 = null;
                                break;
                            }
                            im7 im7Var5 = im7VarArr[i14];
                            if (ps6.class.isAssignableFrom(im7Var5.getClass())) {
                                im7Var3 = (im7) ps6.class.cast(im7Var5);
                            }
                            im7Var3 = null;
                            if (im7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        ps6 ps6Var2 = (ps6) im7Var3;
                        ps6Var2.getClass();
                        ArrayList d = ps6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = io4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (km7Var != null && (i12 & 64) != 0) {
                            im7[] im7VarArr2 = km7Var.a;
                            int length3 = im7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    im7Var = null;
                                    break;
                                }
                                im7 im7Var6 = im7VarArr2[i16];
                                if (ps6.class.isAssignableFrom(im7Var6.getClass())) {
                                    im7Var = (im7) ps6.class.cast(im7Var6);
                                }
                                im7Var = null;
                                if (im7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            ps6 ps6Var3 = (ps6) im7Var;
                            if (ps6Var3 != null) {
                                long G = new s68(ps6Var3.b).G();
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
                    km7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                ty4 ty4Var = new ty4();
                io7 v = ho7Var.v(1969517665);
                if (v != null) {
                    km7Var2 = i01.k(v, (i12 & 512) != 0 ? 1 : i);
                    ty4Var.b(km7Var2);
                } else {
                    km7Var2 = null;
                }
                io7 v2 = ho7Var.v(1836476516);
                v2.getClass();
                im7[] im7VarArr3 = new im7[1];
                im7VarArr3[i] = i01.g(v2.e);
                km7 km7Var5 = new km7(im7VarArr3);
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
                ArrayList j4 = i01.j(ho7Var, ty4Var, -9223372036854775807L, null, z2, z4, new bv4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    k7f.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    ecc eccVar = (ecc) obj;
                    int i19 = eccVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(eccVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    ecc eccVar2 = (ecc) obj2;
                    if (arrayList10.contains(Integer.valueOf(eccVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(eccVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = h5f.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    ecc eccVar3 = (ecc) j4.get(i22);
                    km7 km7Var6 = km7Var2;
                    int i24 = eccVar3.b;
                    long[] jArr2 = eccVar3.f;
                    ArrayList arrayList11 = j4;
                    vbc vbcVar = eccVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        km7Var3 = km7Var5;
                    } else {
                        str = a;
                        boolean z6 = vbcVar.m;
                        hs4 hs4Var2 = vbcVar.g;
                        km7Var3 = km7Var5;
                        int i25 = vbcVar.l;
                        arrayList3 = arrayList8;
                        int i26 = vbcVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            dcc m0 = this.F.m0(i23, i26);
                            ko7 ko7Var3 = new ko7(vbcVar, eccVar3, m0);
                            ty4 ty4Var2 = ty4Var;
                            long j6 = vbcVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = eccVar3.i;
                            }
                            m0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = hs4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = eccVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            gs4 a2 = hs4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = hs4Var2.f;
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
                            int[] iArr = eccVar3.h;
                            boolean z7 = eccVar3.j;
                            if (!tm7.m(hs4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                ko7Var = ko7Var3;
                            } else {
                                int min = Math.min(z7 ? eccVar3.b : iArr.length, 20);
                                k7f.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                ko7Var = ko7Var3;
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
                                        int i36 = eccVar3.d[i35];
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
                                        s1c s1cVar = new s1c(j2);
                                        i4 = 1;
                                        im7[] im7VarArr4 = new im7[1];
                                        im7VarArr4[i] = s1cVar;
                                        km7Var4 = new km7(im7VarArr4);
                                    } else {
                                        i4 = 1;
                                        km7Var4 = null;
                                    }
                                    ty4Var = ty4Var2;
                                    if (i26 == i4 && (i8 = ty4Var.a) != -1 && (i9 = ty4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    km7 km7Var7 = hs4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    km7[] km7VarArr = new km7[4];
                                    km7VarArr[i] = !arrayList13.isEmpty() ? null : new km7(arrayList13);
                                    km7VarArr[1] = km7Var6;
                                    km7VarArr[2] = km7Var3;
                                    km7VarArr[3] = km7Var4;
                                    g5f.f(i26, km7Var, a2, km7Var7, km7VarArr);
                                    a2.r = tm7.n(str);
                                    hs4Var = new hs4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || red.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((ecc) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        ko7Var2 = ko7Var;
                                        ko7Var2.h = hs4Var;
                                    } else {
                                        ko7Var2 = ko7Var;
                                        ko7Var2.c.g(hs4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(ko7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    km7Var2 = km7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    km7Var5 = km7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            ty4Var = ty4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            km7 km7Var72 = hs4Var2.m;
                            ArrayList arrayList132 = this.j;
                            km7[] km7VarArr2 = new km7[4];
                            km7VarArr2[i] = !arrayList132.isEmpty() ? null : new km7(arrayList132);
                            km7VarArr2[1] = km7Var6;
                            km7VarArr2[2] = km7Var3;
                            km7VarArr2[3] = km7Var4;
                            g5f.f(i26, km7Var, a2, km7Var72, km7VarArr2);
                            a2.r = tm7.n(str);
                            hs4Var = new hs4(a2);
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
                            ko7Var2 = ko7Var;
                            ko7Var2.h = hs4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(ko7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            km7Var2 = km7Var6;
                            a = str;
                            j4 = arrayList11;
                            km7Var5 = km7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    km7Var2 = km7Var6;
                    a = str;
                    j4 = arrayList11;
                    km7Var5 = km7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                ko7[] ko7VarArr = (ko7[]) arrayList8.toArray(new ko7[i]);
                this.G = ko7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[ko7VarArr.length][];
                    int[] iArr2 = new int[ko7VarArr.length];
                    long[] jArr3 = new long[ko7VarArr.length];
                    boolean[] zArr = new boolean[ko7VarArr.length];
                    for (int i38 = 0; i38 < ko7VarArr.length; i38++) {
                        jArr[i38] = new long[ko7VarArr[i38].b.b];
                        jArr3[i38] = ko7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < ko7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < ko7VarArr.length; i41++) {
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
                        ecc eccVar4 = ko7VarArr[i40].b;
                        ko7[] ko7VarArr2 = ko7VarArr;
                        j3 += eccVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = eccVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        ko7VarArr = ko7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.C();
                this.F.w0(new jo7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((ho7) arrayDeque2.peek()).g.add(ho7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }

    @Override // bb4
    public final void release() {
    }
}
