// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dv7 implements rf4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public tf4 F;
    public cv7[] G;
    public long[][] H;
    public int I;
    public final sxb a;
    public final int b;
    public final boolean c;
    public final yd8 d;
    public final yd8 e;
    public final yd8 f;
    public final yd8 g;
    public final ArrayDeque h;
    public final pga i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public zp9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public yd8 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public dv7(sxb sxbVar, int i) {
        this.a = sxbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        zv4 zv4Var = x06.b;
        this.m = zp9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new pga();
        this.j = new ArrayList();
        this.g = new yd8(16);
        this.h = new ArrayDeque();
        this.d = new yd8(b3e.a);
        this.e = new yd8(6);
        this.f = new yd8();
        this.s = -1;
        this.F = tf4.v;
        this.G = new cv7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof vm1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw be8.d("Atom size less than header length (unsupported).");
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
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(sf4 sf4Var, u41 u41Var) {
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
        yd8 yd8Var;
        char c2;
        char c3;
        cv7[] cv7VarArr;
        int i4;
        boolean z;
        at7 at7Var;
        boolean z2;
        boolean z3;
        zu7 zu7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                yd8 yd8Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = sf4Var.getPosition() + j5;
                        yd8 yd8Var3 = this.r;
                        if (yd8Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                u41Var.a = sf4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    u41Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                sf4Var.v((int) j5);
                            }
                        } else {
                            sf4Var.readFully(yd8Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                yd8Var3.N(8);
                                int i7 = yd8Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    yd8Var3.O(4);
                                    while (true) {
                                        if (yd8Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = yd8Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((zu7) arrayDeque.peek()).f.add(new av7(this.o, yd8Var3));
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
                            long position3 = sf4Var.getPosition();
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
                                    cv7[] cv7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= cv7VarArr2.length) {
                                        break;
                                    }
                                    cv7 cv7Var = cv7VarArr2[i9];
                                    int i13 = cv7Var.g;
                                    mlc mlcVar = cv7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == mlcVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = mlcVar.f[i13];
                                        if (cv7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (cv7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = mlcVar.c[i13];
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
                            cv7 cv7Var2 = this.G[i8];
                            llc llcVar = cv7Var2.c;
                            mlc mlcVar2 = cv7Var2.b;
                            dlc dlcVar = cv7Var2.a;
                            int i16 = cv7Var2.g;
                            long[] jArr2 = mlcVar2.c;
                            int[] iArr = mlcVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            dqc dqcVar = cv7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                u41Var.a = j15;
                                return 1;
                            }
                            boolean z9 = dlcVar.h;
                            int i18 = dlcVar.k;
                            gx4 gx4Var = dlcVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            sf4Var.v((int) j16);
                            String str = gx4Var.t;
                            String str2 = gx4Var.t;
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
                                gx4 gx4Var2 = cv7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        fy7.b(i17, yd8Var2);
                                        llcVar.e(7, yd8Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (gx4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            yd8Var2.K(4);
                                            sf4Var.e(0, 4, yd8Var2.a);
                                            sf4Var.t();
                                            lv7 lv7Var = new lv7();
                                            if (lv7Var.a(yd8Var2.m()) && !Objects.equals(gx4Var2.t, lv7Var.b)) {
                                                fx4 a = gx4Var2.a();
                                                String str3 = lv7Var.b;
                                                str3.getClass();
                                                a.s = lt7.n(str3);
                                                gx4Var2 = new gx4(a);
                                            }
                                            llcVar.g(gx4Var2);
                                            cv7Var2.h = null;
                                        } else if (mqd.e(str2)) {
                                            llcVar.g(mqd.h(sf4Var, i17, gx4Var2));
                                            cv7Var2.h = null;
                                        }
                                    }
                                    if (dqcVar != null) {
                                        dqcVar.c(sf4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = llcVar.f(sf4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                yd8 yd8Var4 = this.e;
                                byte[] bArr = yd8Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || b3e.e(gx4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = b3e.e(gx4Var);
                                            i = i18 + i2;
                                        }
                                        sf4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        yd8Var4.N(0);
                                        int m = yd8Var4.m();
                                        if (m < 0) {
                                            throw be8.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        yd8 yd8Var5 = this.d;
                                        yd8Var5.N(0);
                                        llcVar.e(4, yd8Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            llcVar.e(i2, yd8Var4);
                                            this.u += i2;
                                            if (b3e.d(bArr, i2, gx4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = llcVar.f(sf4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = mlcVar2.f[i16];
                            int i24 = mlcVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (dqcVar != null) {
                                dqcVar.b(llcVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == mlcVar2.b) {
                                    dqcVar.a(llcVar, null);
                                }
                            } else {
                                llcVar.a(j17, i25, i23, 0, null);
                            }
                            cv7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                qac.e();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            mlc mlcVar3 = (mlc) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = mlcVar3.b;
                            long[] jArr3 = mlcVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = mlcVar3.c[i27];
                                if (sf4Var.getPosition() != j18) {
                                    u41Var.a = j18;
                                    return 1;
                                }
                                int i29 = mlcVar3.d[this.D];
                                yd8Var2.K(i29);
                                sf4Var.readFully(yd8Var2.a, 0, i29);
                                String y = yd8Var2.y(Math.min(yd8Var2.H(), yd8Var2.a()), StandardCharsets.UTF_8);
                                long n0 = swc.n0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new xm1(n0, i30 < mlcVar3.b ? swc.n0(jArr3[i30]) : swc.n0(mlcVar3.i), false, new xb6(null, y)));
                                this.D++;
                                return 0;
                            }
                            cv7[] cv7VarArr3 = this.G;
                            int length = cv7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                cv7 cv7Var3 = cv7VarArr3[i31];
                                if (cv7Var3.a.l == mlcVar3.a.a) {
                                    gx4 gx4Var3 = cv7Var3.h;
                                    gx4Var3.getClass();
                                    ct7 ct7Var = gx4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (ct7Var != null) {
                                        z = z4;
                                        v06 p = x06.p();
                                        at7[] at7VarArr = ct7Var.a;
                                        int length2 = at7VarArr.length;
                                        while (i5 < length2) {
                                            at7 at7Var2 = at7VarArr[i5];
                                            cv7[] cv7VarArr4 = cv7VarArr3;
                                            int i32 = length;
                                            if (at7.class.isAssignableFrom(at7Var2.getClass())) {
                                                at7Var = (at7) at7.class.cast(at7Var2);
                                            }
                                            at7Var = null;
                                            if (at7Var != null) {
                                                p.c(at7Var);
                                            }
                                            i5++;
                                            cv7VarArr3 = cv7VarArr4;
                                            length = i32;
                                        }
                                        cv7VarArr = cv7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.g());
                                    } else {
                                        cv7VarArr = cv7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    fx4 a2 = gx4Var3.a();
                                    a2.l = new ct7(arrayList3);
                                    gx4 gx4Var4 = new gx4(a2);
                                    String str4 = gx4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || mqd.e(str4)) {
                                        cv7Var3.h = gx4Var4;
                                    } else {
                                        cv7Var3.c.g(gx4Var4);
                                        cv7Var3.h = null;
                                    }
                                } else {
                                    cv7VarArr = cv7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                cv7VarArr3 = cv7VarArr;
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
                        pga pgaVar = this.i;
                        ArrayList arrayList4 = pgaVar.a;
                        byte b2 = pgaVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = sf4Var.getLength();
                                    int i33 = pgaVar.c - 20;
                                    yd8 yd8Var6 = new yd8(i33);
                                    sf4Var.readFully(yd8Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        yd8Var6.O(2);
                                        short q = yd8Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            yd8Var = yd8Var6;
                                            arrayList4.add(new oga((length3 - pgaVar.c) - yd8Var6.o(), yd8Var.o()));
                                        } else {
                                            yd8Var6.O(8);
                                            yd8Var = yd8Var6;
                                        }
                                        i34++;
                                        yd8Var6 = yd8Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        u41Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        pgaVar.b = (byte) 3;
                                        j4 = ((oga) arrayList4.get(0)).a;
                                        u41Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        qac.e();
                                        return 0;
                                    }
                                    long position4 = sf4Var.getPosition();
                                    int length4 = (int) ((sf4Var.getLength() - sf4Var.getPosition()) - pgaVar.c);
                                    yd8 yd8Var7 = new yd8(length4);
                                    sf4Var.readFully(yd8Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        oga ogaVar = (oga) arrayList4.get(i35);
                                        yd8Var7.N((int) (ogaVar.a - position4));
                                        yd8Var7.O(i6);
                                        int o = yd8Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = yd8Var7.y(o, charset);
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
                                                throw be8.a("Invalid SEF name", null);
                                        }
                                        int i36 = ogaVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List E = pga.e.E(yd8Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < E.size(); i37++) {
                                                List E2 = pga.d.E((CharSequence) E.get(i37));
                                                if (E2.size() != 3) {
                                                    throw be8.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new y5b(Long.parseLong((String) E2.get(0)), 1 << (Integer.parseInt((String) E2.get(2)) - 1), Long.parseLong((String) E2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw be8.a(null, e);
                                                }
                                            }
                                            this.j.add(new z5b(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            qac.e();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    u41Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                yd8 yd8Var8 = new yd8(8);
                                sf4Var.readFully(yd8Var8.a, 0, 8);
                                pgaVar.c = yd8Var8.o() + 8;
                                if (yd8Var8.m() != 1397048916) {
                                    u41Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = sf4Var.getPosition() - (pgaVar.c - 12);
                                    u41Var.a = position;
                                    pgaVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = sf4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            u41Var.a = j19;
                            i3 = 1;
                            pgaVar.b = (byte) 1;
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
                    yd8 yd8Var9 = this.g;
                    if (i38 == 0) {
                        if (!sf4Var.f(yd8Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        yd8Var9.N(0);
                        this.p = yd8Var9.C();
                        this.o = yd8Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        sf4Var.readFully(yd8Var9.a, 8, 8);
                        this.q += 8;
                        this.p = yd8Var9.G();
                    } else if (j20 == 0) {
                        long length6 = sf4Var.getLength();
                        if (length6 == -1 && (zu7Var = (zu7) arrayDeque.peek()) != null) {
                            length6 = zu7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - sf4Var.getPosition()) + this.q;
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
                        long position5 = sf4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            yd8Var2.K(8);
                            sf4Var.e(0, 8, yd8Var2.a);
                            v11.a(yd8Var2);
                            sf4Var.v(yd8Var2.b);
                            sf4Var.t();
                        }
                        arrayDeque.push(new zu7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        tjf.q(i39 == 8);
                        tjf.q(this.p <= 2147483647L);
                        yd8 yd8Var10 = new yd8((int) this.p);
                        System.arraycopy(yd8Var9.a, 0, yd8Var10.a, 0, 8);
                        this.r = yd8Var10;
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

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        zp9 zp9Var;
        g6b a = o4e.a(sf4Var, false);
        if (a != null) {
            zp9Var = x06.u(a);
        } else {
            zv4 zv4Var = x06.b;
            zp9Var = zp9.e;
        }
        this.m = zp9Var;
        return a == null;
    }

    @Override // rf4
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
                pga pgaVar = this.i;
                pgaVar.a.clear();
                pgaVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (cv7 cv7Var : this.G) {
            mlc mlcVar = cv7Var.b;
            int a = mlcVar.a(j2);
            if (a == -1) {
                a = mlcVar.b(j2);
            }
            cv7Var.g = a;
            dqc dqcVar = cv7Var.d;
            if (dqcVar != null) {
                dqcVar.b = false;
                dqcVar.c = 0;
            }
        }
    }

    @Override // rf4
    public final List e() {
        return this.m;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        if ((this.b & 16) == 0) {
            tf4Var = new tq4(tf4Var, this.a);
        }
        this.F = tf4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((kz6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((kz6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((kz6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        ct7 ct7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        ct7 ct7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        ct7 ct7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        cv7 cv7Var;
        long j2;
        int i4;
        ct7 ct7Var4;
        gx4 gx4Var;
        int i5;
        int i6;
        cv7 cv7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        at7 at7Var;
        at7 at7Var2;
        at7 at7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((zu7) arrayDeque2.peek()).e != j) {
                break;
            }
            zu7 zu7Var = (zu7) arrayDeque2.pop();
            if (zu7Var.b == 1836019574) {
                zu7 u = zu7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    ct7Var = v11.f(u);
                    if (this.A) {
                        ct7Var.getClass();
                        at7[] at7VarArr = ct7Var.a;
                        int length = at7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                at7Var2 = null;
                                break;
                            }
                            at7 at7Var4 = at7VarArr[i13];
                            if (kz6.class.isAssignableFrom(at7Var4.getClass())) {
                                at7Var2 = (at7) kz6.class.cast(at7Var4);
                            }
                            at7Var2 = null;
                            if (at7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        kz6 kz6Var = (kz6) at7Var2;
                        if (kz6Var != null && kz6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = at7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                at7Var3 = null;
                                break;
                            }
                            at7 at7Var5 = at7VarArr[i14];
                            if (kz6.class.isAssignableFrom(at7Var5.getClass())) {
                                at7Var3 = (at7) kz6.class.cast(at7Var5);
                            }
                            at7Var3 = null;
                            if (at7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        kz6 kz6Var2 = (kz6) at7Var3;
                        kz6Var2.getClass();
                        ArrayList d = kz6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = jz6.f(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (ct7Var != null && (i12 & 64) != 0) {
                            at7[] at7VarArr2 = ct7Var.a;
                            int length3 = at7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    at7Var = null;
                                    break;
                                }
                                at7 at7Var6 = at7VarArr2[i16];
                                if (kz6.class.isAssignableFrom(at7Var6.getClass())) {
                                    at7Var = (at7) kz6.class.cast(at7Var6);
                                }
                                at7Var = null;
                                if (at7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            kz6 kz6Var3 = (kz6) at7Var;
                            if (kz6Var3 != null) {
                                long G = new yd8(kz6Var3.b).G();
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
                    ct7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                z35 z35Var = new z35();
                av7 v = zu7Var.v(1969517665);
                if (v != null) {
                    ct7Var2 = v11.k(v, (i12 & 512) != 0 ? 1 : i);
                    z35Var.b(ct7Var2);
                } else {
                    ct7Var2 = null;
                }
                av7 v2 = zu7Var.v(1836476516);
                v2.getClass();
                at7[] at7VarArr3 = new at7[1];
                at7VarArr3[i] = v11.g(v2.e);
                ct7 ct7Var5 = new ct7(at7VarArr3);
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
                ArrayList j4 = v11.j(zu7Var, z35Var, -9223372036854775807L, null, z2, z4, new h05(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    tjf.p("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    mlc mlcVar = (mlc) obj;
                    int i19 = mlcVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(mlcVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    mlc mlcVar2 = (mlc) obj2;
                    if (arrayList10.contains(Integer.valueOf(mlcVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(mlcVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = fhf.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    mlc mlcVar3 = (mlc) j4.get(i22);
                    ct7 ct7Var6 = ct7Var2;
                    int i24 = mlcVar3.b;
                    long[] jArr2 = mlcVar3.f;
                    ArrayList arrayList11 = j4;
                    dlc dlcVar = mlcVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        ct7Var3 = ct7Var5;
                    } else {
                        str = a;
                        boolean z6 = dlcVar.m;
                        gx4 gx4Var2 = dlcVar.g;
                        ct7Var3 = ct7Var5;
                        int i25 = dlcVar.l;
                        arrayList3 = arrayList8;
                        int i26 = dlcVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            llc m1 = this.F.m1(i23, i26);
                            cv7 cv7Var3 = new cv7(dlcVar, mlcVar3, m1);
                            z35 z35Var2 = z35Var;
                            long j6 = dlcVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = mlcVar3.i;
                            }
                            m1.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = gx4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = mlcVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            fx4 a2 = gx4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = gx4Var2.f;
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
                            int[] iArr = mlcVar3.h;
                            boolean z7 = mlcVar3.j;
                            if (!lt7.m(gx4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                cv7Var = cv7Var3;
                            } else {
                                int min = Math.min(z7 ? mlcVar3.b : iArr.length, 20);
                                tjf.q(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                cv7Var = cv7Var3;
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
                                        int i36 = mlcVar3.d[i35];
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
                                        vac vacVar = new vac(j2);
                                        i4 = 1;
                                        at7[] at7VarArr4 = new at7[1];
                                        at7VarArr4[i] = vacVar;
                                        ct7Var4 = new ct7(at7VarArr4);
                                    } else {
                                        i4 = 1;
                                        ct7Var4 = null;
                                    }
                                    z35Var = z35Var2;
                                    if (i26 == i4 && (i8 = z35Var.a) != -1 && (i9 = z35Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    ct7 ct7Var7 = gx4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    ct7[] ct7VarArr = new ct7[4];
                                    ct7VarArr[i] = !arrayList13.isEmpty() ? null : new ct7(arrayList13);
                                    ct7VarArr[1] = ct7Var6;
                                    ct7VarArr[2] = ct7Var3;
                                    ct7VarArr[3] = ct7Var4;
                                    chf.f(i26, ct7Var, a2, ct7Var7, ct7VarArr);
                                    a2.r = lt7.n(str);
                                    gx4Var = new gx4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || mqd.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((mlc) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        cv7Var2 = cv7Var;
                                        cv7Var2.h = gx4Var;
                                    } else {
                                        cv7Var2 = cv7Var;
                                        cv7Var2.c.g(gx4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(cv7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    ct7Var2 = ct7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    ct7Var5 = ct7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            z35Var = z35Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            ct7 ct7Var72 = gx4Var2.m;
                            ArrayList arrayList132 = this.j;
                            ct7[] ct7VarArr2 = new ct7[4];
                            ct7VarArr2[i] = !arrayList132.isEmpty() ? null : new ct7(arrayList132);
                            ct7VarArr2[1] = ct7Var6;
                            ct7VarArr2[2] = ct7Var3;
                            ct7VarArr2[3] = ct7Var4;
                            chf.f(i26, ct7Var, a2, ct7Var72, ct7VarArr2);
                            a2.r = lt7.n(str);
                            gx4Var = new gx4(a2);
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
                            cv7Var2 = cv7Var;
                            cv7Var2.h = gx4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(cv7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            ct7Var2 = ct7Var6;
                            a = str;
                            j4 = arrayList11;
                            ct7Var5 = ct7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    ct7Var2 = ct7Var6;
                    a = str;
                    j4 = arrayList11;
                    ct7Var5 = ct7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                cv7[] cv7VarArr = (cv7[]) arrayList8.toArray(new cv7[i]);
                this.G = cv7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[cv7VarArr.length][];
                    int[] iArr2 = new int[cv7VarArr.length];
                    long[] jArr3 = new long[cv7VarArr.length];
                    boolean[] zArr = new boolean[cv7VarArr.length];
                    for (int i38 = 0; i38 < cv7VarArr.length; i38++) {
                        jArr[i38] = new long[cv7VarArr[i38].b.b];
                        jArr3[i38] = cv7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < cv7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < cv7VarArr.length; i41++) {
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
                        mlc mlcVar4 = cv7VarArr[i40].b;
                        cv7[] cv7VarArr2 = cv7VarArr;
                        j3 += mlcVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = mlcVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        cv7VarArr = cv7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.Z();
                this.F.z1(new bv7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((zu7) arrayDeque2.peek()).g.add(zu7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
