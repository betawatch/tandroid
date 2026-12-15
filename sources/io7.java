// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class io7 implements za4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public bb4 F;
    public ho7[] G;
    public long[][] H;
    public int I;
    public final kob a;
    public final int b;
    public final boolean c;
    public final p68 d;
    public final p68 e;
    public final p68 f;
    public final p68 g;
    public final ArrayDeque h;
    public final b8a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public fi9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public p68 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public io7(kob kobVar, int i) {
        this.a = kobVar;
        this.b = i;
        this.c = (i & 256) != 0;
        uu5 uu5Var = wu5.b;
        this.m = fi9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new b8a();
        this.j = new ArrayList();
        this.g = new p68(16);
        this.h = new ArrayDeque();
        this.d = new p68(jqd.a);
        this.e = new p68(6);
        this.f = new p68();
        this.s = -1;
        this.F = bb4.v;
        this.G = new ho7[0];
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
    
        throw s68.d("Atom size less than header length (unsupported).");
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
    public final int b(ab4 ab4Var, e31 e31Var) {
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
        p68 p68Var;
        char c2;
        char c3;
        ho7[] ho7VarArr;
        int i4;
        boolean z;
        fm7 fm7Var;
        boolean z2;
        boolean z3;
        eo7 eo7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                p68 p68Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = ab4Var.getPosition() + j5;
                        p68 p68Var3 = this.r;
                        if (p68Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                e31Var.a = ab4Var.getPosition() + j5;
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
                                ab4Var.o((int) j5);
                            }
                        } else {
                            ab4Var.readFully(p68Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                p68Var3.N(8);
                                int i7 = p68Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    p68Var3.O(4);
                                    while (true) {
                                        if (p68Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = p68Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((eo7) arrayDeque.peek()).f.add(new fo7(this.o, p68Var3));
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
                                    ho7[] ho7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= ho7VarArr2.length) {
                                        break;
                                    }
                                    ho7 ho7Var = ho7VarArr2[i9];
                                    int i13 = ho7Var.g;
                                    xbc xbcVar = ho7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == xbcVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = xbcVar.f[i13];
                                        if (ho7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (ho7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = xbcVar.c[i13];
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
                            ho7 ho7Var2 = this.G[i8];
                            wbc wbcVar = ho7Var2.c;
                            xbc xbcVar2 = ho7Var2.b;
                            obc obcVar = ho7Var2.a;
                            int i16 = ho7Var2.g;
                            long[] jArr2 = xbcVar2.c;
                            int[] iArr = xbcVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            ggc ggcVar = ho7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                e31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = obcVar.h;
                            int i18 = obcVar.k;
                            fs4 fs4Var = obcVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            ab4Var.o((int) j16);
                            String str = fs4Var.t;
                            String str2 = fs4Var.t;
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
                                fs4 fs4Var2 = ho7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        zq7.b(i17, p68Var2);
                                        wbcVar.e(7, p68Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (fs4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            p68Var2.K(4);
                                            ab4Var.b(0, 4, p68Var2.a);
                                            ab4Var.i();
                                            mo7 mo7Var = new mo7();
                                            if (mo7Var.a(p68Var2.m()) && !Objects.equals(fs4Var2.t, mo7Var.b)) {
                                                es4 a = fs4Var2.a();
                                                String str3 = mo7Var.b;
                                                str3.getClass();
                                                a.s = qm7.n(str3);
                                                fs4Var2 = new fs4(a);
                                            }
                                            wbcVar.g(fs4Var2);
                                            ho7Var2.h = null;
                                        } else if (ied.e(str2)) {
                                            wbcVar.g(ied.h(ab4Var, i17, fs4Var2));
                                            ho7Var2.h = null;
                                        }
                                    }
                                    if (ggcVar != null) {
                                        ggcVar.c(ab4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = wbcVar.f(ab4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                p68 p68Var4 = this.e;
                                byte[] bArr = p68Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || jqd.e(fs4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = jqd.e(fs4Var);
                                            i = i18 + i2;
                                        }
                                        ab4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        p68Var4.N(0);
                                        int m = p68Var4.m();
                                        if (m < 0) {
                                            throw s68.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        p68 p68Var5 = this.d;
                                        p68Var5.N(0);
                                        wbcVar.e(4, p68Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            wbcVar.e(i2, p68Var4);
                                            this.u += i2;
                                            if (jqd.d(bArr, i2, fs4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = wbcVar.f(ab4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = xbcVar2.f[i16];
                            int i24 = xbcVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (ggcVar != null) {
                                ggcVar.b(wbcVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == xbcVar2.b) {
                                    ggcVar.a(wbcVar, null);
                                }
                            } else {
                                wbcVar.a(j17, i25, i23, 0, null);
                            }
                            ho7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                irb.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            xbc xbcVar3 = (xbc) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = xbcVar3.b;
                            long[] jArr3 = xbcVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = xbcVar3.c[i27];
                                if (ab4Var.getPosition() != j18) {
                                    e31Var.a = j18;
                                    return 1;
                                }
                                int i29 = xbcVar3.d[this.D];
                                p68Var2.K(i29);
                                ab4Var.readFully(p68Var2.a, 0, i29);
                                String y = p68Var2.y(Math.min(p68Var2.H(), p68Var2.a()), StandardCharsets.UTF_8);
                                long i0 = gmc.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new fl1(i0, i30 < xbcVar3.b ? gmc.i0(jArr3[i30]) : gmc.i0(xbcVar3.i), false, new i56(null, y)));
                                this.D++;
                                return 0;
                            }
                            ho7[] ho7VarArr3 = this.G;
                            int length = ho7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                ho7 ho7Var3 = ho7VarArr3[i31];
                                if (ho7Var3.a.l == xbcVar3.a.a) {
                                    fs4 fs4Var3 = ho7Var3.h;
                                    fs4Var3.getClass();
                                    hm7 hm7Var = fs4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (hm7Var != null) {
                                        z = z4;
                                        tu5 p = wu5.p();
                                        fm7[] fm7VarArr = hm7Var.a;
                                        int length2 = fm7VarArr.length;
                                        while (i5 < length2) {
                                            fm7 fm7Var2 = fm7VarArr[i5];
                                            ho7[] ho7VarArr4 = ho7VarArr3;
                                            int i32 = length;
                                            if (fm7.class.isAssignableFrom(fm7Var2.getClass())) {
                                                fm7Var = (fm7) fm7.class.cast(fm7Var2);
                                            }
                                            fm7Var = null;
                                            if (fm7Var != null) {
                                                p.c(fm7Var);
                                            }
                                            i5++;
                                            ho7VarArr3 = ho7VarArr4;
                                            length = i32;
                                        }
                                        ho7VarArr = ho7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        ho7VarArr = ho7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    es4 a2 = fs4Var3.a();
                                    a2.l = new hm7(arrayList3);
                                    fs4 fs4Var4 = new fs4(a2);
                                    String str4 = fs4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || ied.e(str4)) {
                                        ho7Var3.h = fs4Var4;
                                    } else {
                                        ho7Var3.c.g(fs4Var4);
                                        ho7Var3.h = null;
                                    }
                                } else {
                                    ho7VarArr = ho7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                ho7VarArr3 = ho7VarArr;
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
                        b8a b8aVar = this.i;
                        ArrayList arrayList4 = b8aVar.a;
                        byte b2 = b8aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = ab4Var.getLength();
                                    int i33 = b8aVar.c - 20;
                                    p68 p68Var6 = new p68(i33);
                                    ab4Var.readFully(p68Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        p68Var6.O(2);
                                        short q = p68Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            p68Var = p68Var6;
                                            arrayList4.add(new a8a((length3 - b8aVar.c) - p68Var6.o(), p68Var.o()));
                                        } else {
                                            p68Var6.O(8);
                                            p68Var = p68Var6;
                                        }
                                        i34++;
                                        p68Var6 = p68Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        e31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        b8aVar.b = (byte) 3;
                                        j4 = ((a8a) arrayList4.get(0)).a;
                                        e31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        irb.a();
                                        return 0;
                                    }
                                    long position4 = ab4Var.getPosition();
                                    int length4 = (int) ((ab4Var.getLength() - ab4Var.getPosition()) - b8aVar.c);
                                    p68 p68Var7 = new p68(length4);
                                    ab4Var.readFully(p68Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        a8a a8aVar = (a8a) arrayList4.get(i35);
                                        p68Var7.N((int) (a8aVar.a - position4));
                                        p68Var7.O(i6);
                                        int o = p68Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = p68Var7.y(o, charset);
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
                                                throw s68.a("Invalid SEF name", null);
                                        }
                                        int i36 = a8aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List G = b8a.e.G(p68Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < G.size(); i37++) {
                                                List G2 = b8a.d.G((CharSequence) G.get(i37));
                                                if (G2.size() != 3) {
                                                    throw s68.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new ywa(Long.parseLong((String) G2.get(0)), 1 << (Integer.parseInt((String) G2.get(2)) - 1), Long.parseLong((String) G2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw s68.a(null, e);
                                                }
                                            }
                                            this.j.add(new zwa(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            irb.a();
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
                                p68 p68Var8 = new p68(8);
                                ab4Var.readFully(p68Var8.a, 0, 8);
                                b8aVar.c = p68Var8.o() + 8;
                                if (p68Var8.m() != 1397048916) {
                                    e31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = ab4Var.getPosition() - (b8aVar.c - 12);
                                    e31Var.a = position;
                                    b8aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = ab4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            e31Var.a = j19;
                            i3 = 1;
                            b8aVar.b = (byte) 1;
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
                    p68 p68Var9 = this.g;
                    if (i38 == 0) {
                        if (!ab4Var.d(p68Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        p68Var9.N(0);
                        this.p = p68Var9.C();
                        this.o = p68Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        ab4Var.readFully(p68Var9.a, 8, 8);
                        this.q += 8;
                        this.p = p68Var9.G();
                    } else if (j20 == 0) {
                        long length6 = ab4Var.getLength();
                        if (length6 == -1 && (eo7Var = (eo7) arrayDeque.peek()) != null) {
                            length6 = eo7Var.e;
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
                            p68Var2.K(8);
                            ab4Var.b(0, 8, p68Var2.a);
                            i01.a(p68Var2);
                            ab4Var.o(p68Var2.b);
                            ab4Var.i();
                        }
                        arrayDeque.push(new eo7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        a7f.p(i39 == 8);
                        a7f.p(this.p <= 2147483647L);
                        p68 p68Var10 = new p68((int) this.p);
                        System.arraycopy(p68Var9.a, 0, p68Var10.a, 0, 8);
                        this.r = p68Var10;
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
        fi9 fi9Var;
        hxa a = jsd.a(ab4Var, false);
        if (a != null) {
            fi9Var = wu5.u(a);
        } else {
            uu5 uu5Var = wu5.b;
            fi9Var = fi9.e;
        }
        this.m = fi9Var;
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
                b8a b8aVar = this.i;
                b8aVar.a.clear();
                b8aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (ho7 ho7Var : this.G) {
            xbc xbcVar = ho7Var.b;
            int a = xbcVar.a(j2);
            if (a == -1) {
                a = xbcVar.b(j2);
            }
            ho7Var.g = a;
            ggc ggcVar = ho7Var.d;
            if (ggcVar != null) {
                ggcVar.b = false;
                ggcVar.c = 0;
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
            bb4Var = new tl4(bb4Var, this.a);
        }
        this.F = bb4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((ns6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((ns6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((ns6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        hm7 hm7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        hm7 hm7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        hm7 hm7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        ho7 ho7Var;
        long j2;
        int i4;
        hm7 hm7Var4;
        fs4 fs4Var;
        int i5;
        int i6;
        ho7 ho7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        fm7 fm7Var;
        fm7 fm7Var2;
        fm7 fm7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((eo7) arrayDeque2.peek()).e != j) {
                break;
            }
            eo7 eo7Var = (eo7) arrayDeque2.pop();
            if (eo7Var.b == 1836019574) {
                eo7 u = eo7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    hm7Var = i01.f(u);
                    if (this.A) {
                        hm7Var.getClass();
                        fm7[] fm7VarArr = hm7Var.a;
                        int length = fm7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                fm7Var2 = null;
                                break;
                            }
                            fm7 fm7Var4 = fm7VarArr[i13];
                            if (ns6.class.isAssignableFrom(fm7Var4.getClass())) {
                                fm7Var2 = (fm7) ns6.class.cast(fm7Var4);
                            }
                            fm7Var2 = null;
                            if (fm7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        ns6 ns6Var = (ns6) fm7Var2;
                        if (ns6Var != null && ns6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = fm7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                fm7Var3 = null;
                                break;
                            }
                            fm7 fm7Var5 = fm7VarArr[i14];
                            if (ns6.class.isAssignableFrom(fm7Var5.getClass())) {
                                fm7Var3 = (fm7) ns6.class.cast(fm7Var5);
                            }
                            fm7Var3 = null;
                            if (fm7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        ns6 ns6Var2 = (ns6) fm7Var3;
                        ns6Var2.getClass();
                        ArrayList d = ns6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = go4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (hm7Var != null && (i12 & 64) != 0) {
                            fm7[] fm7VarArr2 = hm7Var.a;
                            int length3 = fm7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    fm7Var = null;
                                    break;
                                }
                                fm7 fm7Var6 = fm7VarArr2[i16];
                                if (ns6.class.isAssignableFrom(fm7Var6.getClass())) {
                                    fm7Var = (fm7) ns6.class.cast(fm7Var6);
                                }
                                fm7Var = null;
                                if (fm7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            ns6 ns6Var3 = (ns6) fm7Var;
                            if (ns6Var3 != null) {
                                long G = new p68(ns6Var3.b).G();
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
                    hm7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                ry4 ry4Var = new ry4();
                fo7 v = eo7Var.v(1969517665);
                if (v != null) {
                    hm7Var2 = i01.k(v, (i12 & 512) != 0 ? 1 : i);
                    ry4Var.b(hm7Var2);
                } else {
                    hm7Var2 = null;
                }
                fo7 v2 = eo7Var.v(1836476516);
                v2.getClass();
                fm7[] fm7VarArr3 = new fm7[1];
                fm7VarArr3[i] = i01.g(v2.e);
                hm7 hm7Var5 = new hm7(fm7VarArr3);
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
                ArrayList j4 = i01.j(eo7Var, ry4Var, -9223372036854775807L, null, z2, z4, new zu4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    a7f.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    xbc xbcVar = (xbc) obj;
                    int i19 = xbcVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(xbcVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    xbc xbcVar2 = (xbc) obj2;
                    if (arrayList10.contains(Integer.valueOf(xbcVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(xbcVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = x4f.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    xbc xbcVar3 = (xbc) j4.get(i22);
                    hm7 hm7Var6 = hm7Var2;
                    int i24 = xbcVar3.b;
                    long[] jArr2 = xbcVar3.f;
                    ArrayList arrayList11 = j4;
                    obc obcVar = xbcVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        hm7Var3 = hm7Var5;
                    } else {
                        str = a;
                        boolean z6 = obcVar.m;
                        fs4 fs4Var2 = obcVar.g;
                        hm7Var3 = hm7Var5;
                        int i25 = obcVar.l;
                        arrayList3 = arrayList8;
                        int i26 = obcVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            wbc m0 = this.F.m0(i23, i26);
                            ho7 ho7Var3 = new ho7(obcVar, xbcVar3, m0);
                            ry4 ry4Var2 = ry4Var;
                            long j6 = obcVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = xbcVar3.i;
                            }
                            m0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = fs4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = xbcVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            es4 a2 = fs4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = fs4Var2.f;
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
                            int[] iArr = xbcVar3.h;
                            boolean z7 = xbcVar3.j;
                            if (!qm7.m(fs4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                ho7Var = ho7Var3;
                            } else {
                                int min = Math.min(z7 ? xbcVar3.b : iArr.length, 20);
                                a7f.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                ho7Var = ho7Var3;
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
                                        int i36 = xbcVar3.d[i35];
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
                                        l1c l1cVar = new l1c(j2);
                                        i4 = 1;
                                        fm7[] fm7VarArr4 = new fm7[1];
                                        fm7VarArr4[i] = l1cVar;
                                        hm7Var4 = new hm7(fm7VarArr4);
                                    } else {
                                        i4 = 1;
                                        hm7Var4 = null;
                                    }
                                    ry4Var = ry4Var2;
                                    if (i26 == i4 && (i8 = ry4Var.a) != -1 && (i9 = ry4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    hm7 hm7Var7 = fs4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    hm7[] hm7VarArr = new hm7[4];
                                    hm7VarArr[i] = !arrayList13.isEmpty() ? null : new hm7(arrayList13);
                                    hm7VarArr[1] = hm7Var6;
                                    hm7VarArr[2] = hm7Var3;
                                    hm7VarArr[3] = hm7Var4;
                                    w4f.f(i26, hm7Var, a2, hm7Var7, hm7VarArr);
                                    a2.r = qm7.n(str);
                                    fs4Var = new fs4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || ied.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((xbc) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        ho7Var2 = ho7Var;
                                        ho7Var2.h = fs4Var;
                                    } else {
                                        ho7Var2 = ho7Var;
                                        ho7Var2.c.g(fs4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(ho7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    hm7Var2 = hm7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    hm7Var5 = hm7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            ry4Var = ry4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            hm7 hm7Var72 = fs4Var2.m;
                            ArrayList arrayList132 = this.j;
                            hm7[] hm7VarArr2 = new hm7[4];
                            hm7VarArr2[i] = !arrayList132.isEmpty() ? null : new hm7(arrayList132);
                            hm7VarArr2[1] = hm7Var6;
                            hm7VarArr2[2] = hm7Var3;
                            hm7VarArr2[3] = hm7Var4;
                            w4f.f(i26, hm7Var, a2, hm7Var72, hm7VarArr2);
                            a2.r = qm7.n(str);
                            fs4Var = new fs4(a2);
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
                            ho7Var2 = ho7Var;
                            ho7Var2.h = fs4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(ho7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            hm7Var2 = hm7Var6;
                            a = str;
                            j4 = arrayList11;
                            hm7Var5 = hm7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    hm7Var2 = hm7Var6;
                    a = str;
                    j4 = arrayList11;
                    hm7Var5 = hm7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                ho7[] ho7VarArr = (ho7[]) arrayList8.toArray(new ho7[i]);
                this.G = ho7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[ho7VarArr.length][];
                    int[] iArr2 = new int[ho7VarArr.length];
                    long[] jArr3 = new long[ho7VarArr.length];
                    boolean[] zArr = new boolean[ho7VarArr.length];
                    for (int i38 = 0; i38 < ho7VarArr.length; i38++) {
                        jArr[i38] = new long[ho7VarArr[i38].b.b];
                        jArr3[i38] = ho7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < ho7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < ho7VarArr.length; i41++) {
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
                        xbc xbcVar4 = ho7VarArr[i40].b;
                        ho7[] ho7VarArr2 = ho7VarArr;
                        j3 += xbcVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = xbcVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        ho7VarArr = ho7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.C();
                this.F.w0(new go7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((eo7) arrayDeque2.peek()).g.add(eo7Var);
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
