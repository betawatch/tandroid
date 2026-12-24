// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class qp7 implements za4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public bb4 F;
    public pp7[] G;
    public long[][] H;
    public int I;
    public final drb a;
    public final int b;
    public final boolean c;
    public final m88 d;
    public final m88 e;
    public final m88 f;
    public final m88 g;
    public final ArrayDeque h;
    public final caa i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public gk9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public m88 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public qp7(drb drbVar, int i) {
        this.a = drbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        jv5 jv5Var = lv5.b;
        this.m = gk9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new caa();
        this.j = new ArrayList();
        this.g = new m88(16);
        this.h = new ArrayDeque();
        this.d = new m88(eud.a);
        this.e = new m88(6);
        this.f = new m88();
        this.s = -1;
        this.F = bb4.v;
        this.G = new pp7[0];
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
    
        throw p88.d("Atom size less than header length (unsupported).");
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
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ab4 ab4Var, b31 b31Var) {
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
        m88 m88Var;
        char c2;
        char c3;
        pp7[] pp7VarArr;
        int i4;
        boolean z;
        nn7 nn7Var;
        boolean z2;
        boolean z3;
        mp7 mp7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                m88 m88Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = ab4Var.getPosition() + j5;
                        m88 m88Var3 = this.r;
                        if (m88Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                b31Var.a = ab4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    b31Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                ab4Var.j((int) j5);
                            }
                        } else {
                            ab4Var.readFully(m88Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                m88Var3.N(8);
                                int i7 = m88Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    m88Var3.O(4);
                                    while (true) {
                                        if (m88Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = m88Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((mp7) arrayDeque.peek()).f.add(new np7(this.o, m88Var3));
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
                            long position3 = ab4Var.getPosition();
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
                                    pp7[] pp7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= pp7VarArr2.length) {
                                        break;
                                    }
                                    pp7 pp7Var = pp7VarArr2[i9];
                                    int i13 = pp7Var.g;
                                    xec xecVar = pp7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == xecVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = xecVar.f[i13];
                                        if (pp7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (pp7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = xecVar.c[i13];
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
                            pp7 pp7Var2 = this.G[i8];
                            wec wecVar = pp7Var2.c;
                            xec xecVar2 = pp7Var2.b;
                            oec oecVar = pp7Var2.a;
                            int i16 = pp7Var2.g;
                            long[] jArr2 = xecVar2.c;
                            int[] iArr = xecVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            gjc gjcVar = pp7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                b31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = oecVar.h;
                            int i18 = oecVar.k;
                            is4 is4Var = oecVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            ab4Var.j((int) j16);
                            String str = is4Var.t;
                            String str2 = is4Var.t;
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
                                is4 is4Var2 = pp7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        hs7.b(i17, m88Var2);
                                        wecVar.e(7, m88Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (is4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            m88Var2.K(4);
                                            ab4Var.b(0, 4, m88Var2.a);
                                            ab4Var.i();
                                            up7 up7Var = new up7();
                                            if (up7Var.a(m88Var2.m()) && !Objects.equals(is4Var2.t, up7Var.b)) {
                                                hs4 a = is4Var2.a();
                                                String str3 = up7Var.b;
                                                str3.getClass();
                                                a.s = yn7.n(str3);
                                                is4Var2 = new is4(a);
                                            }
                                            wecVar.g(is4Var2);
                                            pp7Var2.h = null;
                                        } else if (nkc.f(str2)) {
                                            wecVar.g(nkc.j(ab4Var, i17, is4Var2));
                                            pp7Var2.h = null;
                                        }
                                    }
                                    if (gjcVar != null) {
                                        gjcVar.c(ab4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = wecVar.f(ab4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                m88 m88Var4 = this.e;
                                byte[] bArr = m88Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || eud.e(is4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = eud.e(is4Var);
                                            i = i18 + i2;
                                        }
                                        ab4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        m88Var4.N(0);
                                        int m = m88Var4.m();
                                        if (m < 0) {
                                            throw p88.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        m88 m88Var5 = this.d;
                                        m88Var5.N(0);
                                        wecVar.e(4, m88Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            wecVar.e(i2, m88Var4);
                                            this.u += i2;
                                            if (eud.d(bArr, i2, is4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = wecVar.f(ab4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = xecVar2.f[i16];
                            int i24 = xecVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (gjcVar != null) {
                                gjcVar.b(wecVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == xecVar2.b) {
                                    gjcVar.a(wecVar, null);
                                }
                            } else {
                                wecVar.a(j17, i25, i23, 0, null);
                            }
                            pp7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                cub.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            xec xecVar3 = (xec) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = xecVar3.b;
                            long[] jArr3 = xecVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = xecVar3.c[i27];
                                if (ab4Var.getPosition() != j18) {
                                    b31Var.a = j18;
                                    return 1;
                                }
                                int i29 = xecVar3.d[this.D];
                                m88Var2.K(i29);
                                ab4Var.readFully(m88Var2.a, 0, i29);
                                String y = m88Var2.y(Math.min(m88Var2.H(), m88Var2.a()), StandardCharsets.UTF_8);
                                long i0 = spc.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new cl1(i0, i30 < xecVar3.b ? spc.i0(jArr3[i30]) : spc.i0(xecVar3.i), false, new z56(null, y)));
                                this.D++;
                                return 0;
                            }
                            pp7[] pp7VarArr3 = this.G;
                            int length = pp7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                pp7 pp7Var3 = pp7VarArr3[i31];
                                if (pp7Var3.a.l == xecVar3.a.a) {
                                    is4 is4Var3 = pp7Var3.h;
                                    is4Var3.getClass();
                                    pn7 pn7Var = is4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (pn7Var != null) {
                                        z = z4;
                                        iv5 p = lv5.p();
                                        nn7[] nn7VarArr = pn7Var.a;
                                        int length2 = nn7VarArr.length;
                                        while (i5 < length2) {
                                            nn7 nn7Var2 = nn7VarArr[i5];
                                            pp7[] pp7VarArr4 = pp7VarArr3;
                                            int i32 = length;
                                            if (nn7.class.isAssignableFrom(nn7Var2.getClass())) {
                                                nn7Var = (nn7) nn7.class.cast(nn7Var2);
                                            }
                                            nn7Var = null;
                                            if (nn7Var != null) {
                                                p.c(nn7Var);
                                            }
                                            i5++;
                                            pp7VarArr3 = pp7VarArr4;
                                            length = i32;
                                        }
                                        pp7VarArr = pp7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        pp7VarArr = pp7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    hs4 a2 = is4Var3.a();
                                    a2.l = new pn7(arrayList3);
                                    is4 is4Var4 = new is4(a2);
                                    String str4 = is4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || nkc.f(str4)) {
                                        pp7Var3.h = is4Var4;
                                    } else {
                                        pp7Var3.c.g(is4Var4);
                                        pp7Var3.h = null;
                                    }
                                } else {
                                    pp7VarArr = pp7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                pp7VarArr3 = pp7VarArr;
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
                        caa caaVar = this.i;
                        ArrayList arrayList4 = caaVar.a;
                        byte b2 = caaVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = ab4Var.getLength();
                                    int i33 = caaVar.c - 20;
                                    m88 m88Var6 = new m88(i33);
                                    ab4Var.readFully(m88Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        m88Var6.O(2);
                                        short q = m88Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            m88Var = m88Var6;
                                            arrayList4.add(new baa((length3 - caaVar.c) - m88Var6.o(), m88Var.o()));
                                        } else {
                                            m88Var6.O(8);
                                            m88Var = m88Var6;
                                        }
                                        i34++;
                                        m88Var6 = m88Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        b31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        caaVar.b = (byte) 3;
                                        j4 = ((baa) arrayList4.get(0)).a;
                                        b31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        cub.a();
                                        return 0;
                                    }
                                    long position4 = ab4Var.getPosition();
                                    int length4 = (int) ((ab4Var.getLength() - ab4Var.getPosition()) - caaVar.c);
                                    m88 m88Var7 = new m88(length4);
                                    ab4Var.readFully(m88Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        baa baaVar = (baa) arrayList4.get(i35);
                                        m88Var7.N((int) (baaVar.a - position4));
                                        m88Var7.O(i6);
                                        int o = m88Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = m88Var7.y(o, charset);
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
                                                throw p88.a("Invalid SEF name", null);
                                        }
                                        int i36 = baaVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List n0 = caa.e.n0(m88Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < n0.size(); i37++) {
                                                List n02 = caa.d.n0((CharSequence) n0.get(i37));
                                                if (n02.size() != 3) {
                                                    throw p88.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new dza(Long.parseLong((String) n02.get(0)), 1 << (Integer.parseInt((String) n02.get(2)) - 1), Long.parseLong((String) n02.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw p88.a(null, e);
                                                }
                                            }
                                            this.j.add(new eza(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            cub.a();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    b31Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                m88 m88Var8 = new m88(8);
                                ab4Var.readFully(m88Var8.a, 0, 8);
                                caaVar.c = m88Var8.o() + 8;
                                if (m88Var8.m() != 1397048916) {
                                    b31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = ab4Var.getPosition() - (caaVar.c - 12);
                                    b31Var.a = position;
                                    caaVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = ab4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            b31Var.a = j19;
                            i3 = 1;
                            caaVar.b = (byte) 1;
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
                    m88 m88Var9 = this.g;
                    if (i38 == 0) {
                        if (!ab4Var.c(m88Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        m88Var9.N(0);
                        this.p = m88Var9.C();
                        this.o = m88Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        ab4Var.readFully(m88Var9.a, 8, 8);
                        this.q += 8;
                        this.p = m88Var9.G();
                    } else if (j20 == 0) {
                        long length6 = ab4Var.getLength();
                        if (length6 == -1 && (mp7Var = (mp7) arrayDeque.peek()) != null) {
                            length6 = mp7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - ab4Var.getPosition()) + this.q;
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
                        long position5 = ab4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            m88Var2.K(8);
                            ab4Var.b(0, 8, m88Var2.a);
                            f01.a(m88Var2);
                            ab4Var.j(m88Var2.b);
                            ab4Var.i();
                        }
                        arrayDeque.push(new mp7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        vaf.p(i39 == 8);
                        vaf.p(this.p <= 2147483647L);
                        m88 m88Var10 = new m88((int) this.p);
                        System.arraycopy(m88Var9.a, 0, m88Var10.a, 0, 8);
                        this.r = m88Var10;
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

    @Override // za4
    public final boolean c(ab4 ab4Var) {
        gk9 gk9Var;
        lza a = fwd.a(ab4Var, false);
        if (a != null) {
            gk9Var = lv5.u(a);
        } else {
            jv5 jv5Var = lv5.b;
            gk9Var = gk9.e;
        }
        this.m = gk9Var;
        return a == null;
    }

    @Override // za4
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
                caa caaVar = this.i;
                caaVar.a.clear();
                caaVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (pp7 pp7Var : this.G) {
            xec xecVar = pp7Var.b;
            int a = xecVar.a(j2);
            if (a == -1) {
                a = xecVar.b(j2);
            }
            pp7Var.g = a;
            gjc gjcVar = pp7Var.d;
            if (gjcVar != null) {
                gjcVar.b = false;
                gjcVar.c = 0;
            }
        }
    }

    @Override // za4
    public final List e() {
        return this.m;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        if ((this.b & 16) == 0) {
            bb4Var = new sl4(bb4Var, this.a);
        }
        this.F = bb4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((vt6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((vt6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((vt6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        pn7 pn7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        pn7 pn7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        pn7 pn7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        pp7 pp7Var;
        long j2;
        int i4;
        pn7 pn7Var4;
        is4 is4Var;
        int i5;
        int i6;
        pp7 pp7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        nn7 nn7Var;
        nn7 nn7Var2;
        nn7 nn7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((mp7) arrayDeque2.peek()).e != j) {
                break;
            }
            mp7 mp7Var = (mp7) arrayDeque2.pop();
            if (mp7Var.b == 1836019574) {
                mp7 u = mp7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    pn7Var = f01.f(u);
                    if (this.A) {
                        pn7Var.getClass();
                        nn7[] nn7VarArr = pn7Var.a;
                        int length = nn7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                nn7Var2 = null;
                                break;
                            }
                            nn7 nn7Var4 = nn7VarArr[i13];
                            if (vt6.class.isAssignableFrom(nn7Var4.getClass())) {
                                nn7Var2 = (nn7) vt6.class.cast(nn7Var4);
                            }
                            nn7Var2 = null;
                            if (nn7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        vt6 vt6Var = (vt6) nn7Var2;
                        if (vt6Var != null && vt6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = nn7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                nn7Var3 = null;
                                break;
                            }
                            nn7 nn7Var5 = nn7VarArr[i14];
                            if (vt6.class.isAssignableFrom(nn7Var5.getClass())) {
                                nn7Var3 = (nn7) vt6.class.cast(nn7Var5);
                            }
                            nn7Var3 = null;
                            if (nn7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        vt6 vt6Var2 = (vt6) nn7Var3;
                        vt6Var2.getClass();
                        ArrayList d = vt6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = ho4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (pn7Var != null && (i12 & 64) != 0) {
                            nn7[] nn7VarArr2 = pn7Var.a;
                            int length3 = nn7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    nn7Var = null;
                                    break;
                                }
                                nn7 nn7Var6 = nn7VarArr2[i16];
                                if (vt6.class.isAssignableFrom(nn7Var6.getClass())) {
                                    nn7Var = (nn7) vt6.class.cast(nn7Var6);
                                }
                                nn7Var = null;
                                if (nn7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            vt6 vt6Var3 = (vt6) nn7Var;
                            if (vt6Var3 != null) {
                                long G = new m88(vt6Var3.b).G();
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
                    pn7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                az4 az4Var = new az4();
                np7 v = mp7Var.v(1969517665);
                if (v != null) {
                    pn7Var2 = f01.k(v, (i12 & 512) != 0 ? 1 : i);
                    az4Var.b(pn7Var2);
                } else {
                    pn7Var2 = null;
                }
                np7 v2 = mp7Var.v(1836476516);
                v2.getClass();
                nn7[] nn7VarArr3 = new nn7[1];
                nn7VarArr3[i] = f01.g(v2.e);
                pn7 pn7Var5 = new pn7(nn7VarArr3);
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
                ArrayList j4 = f01.j(mp7Var, az4Var, -9223372036854775807L, null, z2, z4, new jv4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    vaf.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    xec xecVar = (xec) obj;
                    int i19 = xecVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(xecVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    xec xecVar2 = (xec) obj2;
                    if (arrayList10.contains(Integer.valueOf(xecVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(xecVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = p8f.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    xec xecVar3 = (xec) j4.get(i22);
                    pn7 pn7Var6 = pn7Var2;
                    int i24 = xecVar3.b;
                    long[] jArr2 = xecVar3.f;
                    ArrayList arrayList11 = j4;
                    oec oecVar = xecVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        pn7Var3 = pn7Var5;
                    } else {
                        str = a;
                        boolean z6 = oecVar.m;
                        is4 is4Var2 = oecVar.g;
                        pn7Var3 = pn7Var5;
                        int i25 = oecVar.l;
                        arrayList3 = arrayList8;
                        int i26 = oecVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            wec r0 = this.F.r0(i23, i26);
                            pp7 pp7Var3 = new pp7(oecVar, xecVar3, r0);
                            az4 az4Var2 = az4Var;
                            long j6 = oecVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = xecVar3.i;
                            }
                            r0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = is4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = xecVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            hs4 a2 = is4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = is4Var2.f;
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
                            int[] iArr = xecVar3.h;
                            boolean z7 = xecVar3.j;
                            if (!yn7.m(is4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                pp7Var = pp7Var3;
                            } else {
                                int min = Math.min(z7 ? xecVar3.b : iArr.length, 20);
                                vaf.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                pp7Var = pp7Var3;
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
                                        int i36 = xecVar3.d[i35];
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
                                        g4c g4cVar = new g4c(j2);
                                        i4 = 1;
                                        nn7[] nn7VarArr4 = new nn7[1];
                                        nn7VarArr4[i] = g4cVar;
                                        pn7Var4 = new pn7(nn7VarArr4);
                                    } else {
                                        i4 = 1;
                                        pn7Var4 = null;
                                    }
                                    az4Var = az4Var2;
                                    if (i26 == i4 && (i8 = az4Var.a) != -1 && (i9 = az4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    pn7 pn7Var7 = is4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    pn7[] pn7VarArr = new pn7[4];
                                    pn7VarArr[i] = !arrayList13.isEmpty() ? null : new pn7(arrayList13);
                                    pn7VarArr[1] = pn7Var6;
                                    pn7VarArr[2] = pn7Var3;
                                    pn7VarArr[3] = pn7Var4;
                                    o8f.f(i26, pn7Var, a2, pn7Var7, pn7VarArr);
                                    a2.r = yn7.n(str);
                                    is4Var = new is4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || nkc.f(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((xec) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        pp7Var2 = pp7Var;
                                        pp7Var2.h = is4Var;
                                    } else {
                                        pp7Var2 = pp7Var;
                                        pp7Var2.c.g(is4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(pp7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    pn7Var2 = pn7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    pn7Var5 = pn7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            az4Var = az4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            pn7 pn7Var72 = is4Var2.m;
                            ArrayList arrayList132 = this.j;
                            pn7[] pn7VarArr2 = new pn7[4];
                            pn7VarArr2[i] = !arrayList132.isEmpty() ? null : new pn7(arrayList132);
                            pn7VarArr2[1] = pn7Var6;
                            pn7VarArr2[2] = pn7Var3;
                            pn7VarArr2[3] = pn7Var4;
                            o8f.f(i26, pn7Var, a2, pn7Var72, pn7VarArr2);
                            a2.r = yn7.n(str);
                            is4Var = new is4(a2);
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
                            pp7Var2 = pp7Var;
                            pp7Var2.h = is4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(pp7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            pn7Var2 = pn7Var6;
                            a = str;
                            j4 = arrayList11;
                            pn7Var5 = pn7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    pn7Var2 = pn7Var6;
                    a = str;
                    j4 = arrayList11;
                    pn7Var5 = pn7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                pp7[] pp7VarArr = (pp7[]) arrayList8.toArray(new pp7[i]);
                this.G = pp7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[pp7VarArr.length][];
                    int[] iArr2 = new int[pp7VarArr.length];
                    long[] jArr3 = new long[pp7VarArr.length];
                    boolean[] zArr = new boolean[pp7VarArr.length];
                    for (int i38 = 0; i38 < pp7VarArr.length; i38++) {
                        jArr[i38] = new long[pp7VarArr[i38].b.b];
                        jArr3[i38] = pp7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < pp7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < pp7VarArr.length; i41++) {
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
                        xec xecVar4 = pp7VarArr[i40].b;
                        pp7[] pp7VarArr2 = pp7VarArr;
                        j3 += xecVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = xecVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        pp7VarArr = pp7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.j0();
                this.F.u0(new op7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((mp7) arrayDeque2.peek()).g.add(mp7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
