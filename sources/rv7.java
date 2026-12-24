// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rv7 implements tf4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public vf4 F;
    public qv7[] G;
    public long[][] H;
    public int I;
    public final yyb a;
    public final int b;
    public final boolean c;
    public final ye8 d;
    public final ye8 e;
    public final ye8 f;
    public final ye8 g;
    public final ArrayDeque h;
    public final pha i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public zq9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public ye8 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public rv7(yyb yybVar, int i) {
        this.a = yybVar;
        this.b = i;
        this.c = (i & 256) != 0;
        bw4 bw4Var = b16.b;
        this.m = zq9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new pha();
        this.j = new ArrayList();
        this.g = new ye8(16);
        this.h = new ArrayDeque();
        this.d = new ye8(v3e.c);
        this.e = new ye8(6);
        this.f = new ye8();
        this.s = -1;
        this.F = vf4.v;
        this.G = new qv7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof xm1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw bf8.d("Atom size less than header length (unsupported).");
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
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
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
        ye8 ye8Var;
        char c2;
        char c3;
        qv7[] qv7VarArr;
        int i4;
        boolean z;
        ot7 ot7Var;
        boolean z2;
        boolean z3;
        nv7 nv7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                ye8 ye8Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = uf4Var.getPosition() + j5;
                        ye8 ye8Var3 = this.r;
                        if (ye8Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                w41Var.a = uf4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    w41Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                uf4Var.v((int) j5);
                            }
                        } else {
                            uf4Var.readFully(ye8Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                ye8Var3.N(8);
                                int i7 = ye8Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    ye8Var3.O(4);
                                    while (true) {
                                        if (ye8Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = ye8Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((nv7) arrayDeque.peek()).f.add(new ov7(this.o, ye8Var3));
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
                            long position3 = uf4Var.getPosition();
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
                                    qv7[] qv7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= qv7VarArr2.length) {
                                        break;
                                    }
                                    qv7 qv7Var = qv7VarArr2[i9];
                                    int i13 = qv7Var.g;
                                    wmc wmcVar = qv7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == wmcVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = wmcVar.f[i13];
                                        if (qv7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (qv7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = wmcVar.c[i13];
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
                            qv7 qv7Var2 = this.G[i8];
                            vmc vmcVar = qv7Var2.c;
                            wmc wmcVar2 = qv7Var2.b;
                            nmc nmcVar = qv7Var2.a;
                            int i16 = qv7Var2.g;
                            long[] jArr2 = wmcVar2.c;
                            int[] iArr = wmcVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            mrc mrcVar = qv7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                w41Var.a = j15;
                                return 1;
                            }
                            boolean z9 = nmcVar.h;
                            int i18 = nmcVar.k;
                            ix4 ix4Var = nmcVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            uf4Var.v((int) j16);
                            String str = ix4Var.t;
                            String str2 = ix4Var.t;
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
                                ix4 ix4Var2 = qv7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        ty7.b(i17, ye8Var2);
                                        vmcVar.e(7, ye8Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (ix4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            ye8Var2.K(4);
                                            uf4Var.e(0, 4, ye8Var2.a);
                                            uf4Var.t();
                                            zv7 zv7Var = new zv7();
                                            if (zv7Var.a(ye8Var2.m()) && !Objects.equals(ix4Var2.t, zv7Var.b)) {
                                                hx4 a = ix4Var2.a();
                                                String str3 = zv7Var.b;
                                                str3.getClass();
                                                a.s = zt7.n(str3);
                                                ix4Var2 = new ix4(a);
                                            }
                                            vmcVar.g(ix4Var2);
                                            qv7Var2.h = null;
                                        } else if (wsc.f(str2)) {
                                            vmcVar.g(wsc.j(uf4Var, i17, ix4Var2));
                                            qv7Var2.h = null;
                                        }
                                    }
                                    if (mrcVar != null) {
                                        mrcVar.c(uf4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = vmcVar.f(uf4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                ye8 ye8Var4 = this.e;
                                byte[] bArr = ye8Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || v3e.e(ix4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = v3e.e(ix4Var);
                                            i = i18 + i2;
                                        }
                                        uf4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        ye8Var4.N(0);
                                        int m = ye8Var4.m();
                                        if (m < 0) {
                                            throw bf8.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        ye8 ye8Var5 = this.d;
                                        ye8Var5.N(0);
                                        vmcVar.e(4, ye8Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            vmcVar.e(i2, ye8Var4);
                                            this.u += i2;
                                            if (v3e.d(bArr, i2, ix4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = vmcVar.f(uf4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = wmcVar2.f[i16];
                            int i24 = wmcVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (mrcVar != null) {
                                mrcVar.b(vmcVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == wmcVar2.b) {
                                    mrcVar.a(vmcVar, null);
                                }
                            } else {
                                vmcVar.a(j17, i25, i23, 0, null);
                            }
                            qv7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                w5c.e();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            wmc wmcVar3 = (wmc) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = wmcVar3.b;
                            long[] jArr3 = wmcVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = wmcVar3.c[i27];
                                if (uf4Var.getPosition() != j18) {
                                    w41Var.a = j18;
                                    return 1;
                                }
                                int i29 = wmcVar3.d[this.D];
                                ye8Var2.K(i29);
                                uf4Var.readFully(ye8Var2.a, 0, i29);
                                String y = ye8Var2.y(Math.min(ye8Var2.H(), ye8Var2.a()), StandardCharsets.UTF_8);
                                long n0 = ayc.n0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new zm1(n0, i30 < wmcVar3.b ? ayc.n0(jArr3[i30]) : ayc.n0(wmcVar3.i), false, new ac6(null, y)));
                                this.D++;
                                return 0;
                            }
                            qv7[] qv7VarArr3 = this.G;
                            int length = qv7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                qv7 qv7Var3 = qv7VarArr3[i31];
                                if (qv7Var3.a.l == wmcVar3.a.a) {
                                    ix4 ix4Var3 = qv7Var3.h;
                                    ix4Var3.getClass();
                                    qt7 qt7Var = ix4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (qt7Var != null) {
                                        z = z4;
                                        z06 p = b16.p();
                                        ot7[] ot7VarArr = qt7Var.a;
                                        int length2 = ot7VarArr.length;
                                        while (i5 < length2) {
                                            ot7 ot7Var2 = ot7VarArr[i5];
                                            qv7[] qv7VarArr4 = qv7VarArr3;
                                            int i32 = length;
                                            if (ot7.class.isAssignableFrom(ot7Var2.getClass())) {
                                                ot7Var = (ot7) ot7.class.cast(ot7Var2);
                                            }
                                            ot7Var = null;
                                            if (ot7Var != null) {
                                                p.c(ot7Var);
                                            }
                                            i5++;
                                            qv7VarArr3 = qv7VarArr4;
                                            length = i32;
                                        }
                                        qv7VarArr = qv7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.g());
                                    } else {
                                        qv7VarArr = qv7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    hx4 a2 = ix4Var3.a();
                                    a2.l = new qt7(arrayList3);
                                    ix4 ix4Var4 = new ix4(a2);
                                    String str4 = ix4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || wsc.f(str4)) {
                                        qv7Var3.h = ix4Var4;
                                    } else {
                                        qv7Var3.c.g(ix4Var4);
                                        qv7Var3.h = null;
                                    }
                                } else {
                                    qv7VarArr = qv7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                qv7VarArr3 = qv7VarArr;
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
                        pha phaVar = this.i;
                        ArrayList arrayList4 = phaVar.a;
                        byte b2 = phaVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = uf4Var.getLength();
                                    int i33 = phaVar.c - 20;
                                    ye8 ye8Var6 = new ye8(i33);
                                    uf4Var.readFully(ye8Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        ye8Var6.O(2);
                                        short q = ye8Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            ye8Var = ye8Var6;
                                            arrayList4.add(new oha((length3 - phaVar.c) - ye8Var6.o(), ye8Var.o()));
                                        } else {
                                            ye8Var6.O(8);
                                            ye8Var = ye8Var6;
                                        }
                                        i34++;
                                        ye8Var6 = ye8Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        w41Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        phaVar.b = (byte) 3;
                                        j4 = ((oha) arrayList4.get(0)).a;
                                        w41Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        w5c.e();
                                        return 0;
                                    }
                                    long position4 = uf4Var.getPosition();
                                    int length4 = (int) ((uf4Var.getLength() - uf4Var.getPosition()) - phaVar.c);
                                    ye8 ye8Var7 = new ye8(length4);
                                    uf4Var.readFully(ye8Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        oha ohaVar = (oha) arrayList4.get(i35);
                                        ye8Var7.N((int) (ohaVar.a - position4));
                                        ye8Var7.O(i6);
                                        int o = ye8Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = ye8Var7.y(o, charset);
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
                                                throw bf8.a("Invalid SEF name", null);
                                        }
                                        int i36 = ohaVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List E = pha.e.E(ye8Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < E.size(); i37++) {
                                                List E2 = pha.d.E((CharSequence) E.get(i37));
                                                if (E2.size() != 3) {
                                                    throw bf8.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new x6b(Long.parseLong((String) E2.get(0)), 1 << (Integer.parseInt((String) E2.get(2)) - 1), Long.parseLong((String) E2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw bf8.a(null, e);
                                                }
                                            }
                                            this.j.add(new y6b(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            w5c.e();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    w41Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                ye8 ye8Var8 = new ye8(8);
                                uf4Var.readFully(ye8Var8.a, 0, 8);
                                phaVar.c = ye8Var8.o() + 8;
                                if (ye8Var8.m() != 1397048916) {
                                    w41Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = uf4Var.getPosition() - (phaVar.c - 12);
                                    w41Var.a = position;
                                    phaVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = uf4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            w41Var.a = j19;
                            i3 = 1;
                            phaVar.b = (byte) 1;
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
                    ye8 ye8Var9 = this.g;
                    if (i38 == 0) {
                        if (!uf4Var.f(ye8Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        ye8Var9.N(0);
                        this.p = ye8Var9.C();
                        this.o = ye8Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        uf4Var.readFully(ye8Var9.a, 8, 8);
                        this.q += 8;
                        this.p = ye8Var9.G();
                    } else if (j20 == 0) {
                        long length6 = uf4Var.getLength();
                        if (length6 == -1 && (nv7Var = (nv7) arrayDeque.peek()) != null) {
                            length6 = nv7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - uf4Var.getPosition()) + this.q;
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
                        long position5 = uf4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            ye8Var2.K(8);
                            uf4Var.e(0, 8, ye8Var2.a);
                            x11.a(ye8Var2);
                            uf4Var.v(ye8Var2.b);
                            uf4Var.t();
                        }
                        arrayDeque.push(new nv7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        alf.q(i39 == 8);
                        alf.q(this.p <= 2147483647L);
                        ye8 ye8Var10 = new ye8((int) this.p);
                        System.arraycopy(ye8Var9.a, 0, ye8Var10.a, 0, 8);
                        this.r = ye8Var10;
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

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        zq9 zq9Var;
        f7b a = w5e.a(uf4Var, false);
        if (a != null) {
            zq9Var = b16.u(a);
        } else {
            bw4 bw4Var = b16.b;
            zq9Var = zq9.e;
        }
        this.m = zq9Var;
        return a == null;
    }

    @Override // tf4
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
                pha phaVar = this.i;
                phaVar.a.clear();
                phaVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (qv7 qv7Var : this.G) {
            wmc wmcVar = qv7Var.b;
            int a = wmcVar.a(j2);
            if (a == -1) {
                a = wmcVar.b(j2);
            }
            qv7Var.g = a;
            mrc mrcVar = qv7Var.d;
            if (mrcVar != null) {
                mrcVar.b = false;
                mrcVar.c = 0;
            }
        }
    }

    @Override // tf4
    public final List e() {
        return this.m;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        if ((this.b & 16) == 0) {
            vf4Var = new vq4(vf4Var, this.a);
        }
        this.F = vf4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((zz6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((zz6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((zz6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        qt7 qt7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        qt7 qt7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        qt7 qt7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        qv7 qv7Var;
        long j2;
        int i4;
        qt7 qt7Var4;
        ix4 ix4Var;
        int i5;
        int i6;
        qv7 qv7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        ot7 ot7Var;
        ot7 ot7Var2;
        ot7 ot7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((nv7) arrayDeque2.peek()).e != j) {
                break;
            }
            nv7 nv7Var = (nv7) arrayDeque2.pop();
            if (nv7Var.b == 1836019574) {
                nv7 u = nv7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    qt7Var = x11.f(u);
                    if (this.A) {
                        qt7Var.getClass();
                        ot7[] ot7VarArr = qt7Var.a;
                        int length = ot7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                ot7Var2 = null;
                                break;
                            }
                            ot7 ot7Var4 = ot7VarArr[i13];
                            if (zz6.class.isAssignableFrom(ot7Var4.getClass())) {
                                ot7Var2 = (ot7) zz6.class.cast(ot7Var4);
                            }
                            ot7Var2 = null;
                            if (ot7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        zz6 zz6Var = (zz6) ot7Var2;
                        if (zz6Var != null && zz6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = ot7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                ot7Var3 = null;
                                break;
                            }
                            ot7 ot7Var5 = ot7VarArr[i14];
                            if (zz6.class.isAssignableFrom(ot7Var5.getClass())) {
                                ot7Var3 = (ot7) zz6.class.cast(ot7Var5);
                            }
                            ot7Var3 = null;
                            if (ot7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        zz6 zz6Var2 = (zz6) ot7Var3;
                        zz6Var2.getClass();
                        ArrayList d = zz6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = yz6.e(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (qt7Var != null && (i12 & 64) != 0) {
                            ot7[] ot7VarArr2 = qt7Var.a;
                            int length3 = ot7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    ot7Var = null;
                                    break;
                                }
                                ot7 ot7Var6 = ot7VarArr2[i16];
                                if (zz6.class.isAssignableFrom(ot7Var6.getClass())) {
                                    ot7Var = (ot7) zz6.class.cast(ot7Var6);
                                }
                                ot7Var = null;
                                if (ot7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            zz6 zz6Var3 = (zz6) ot7Var;
                            if (zz6Var3 != null) {
                                long G = new ye8(zz6Var3.b).G();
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
                    qt7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                b45 b45Var = new b45();
                ov7 v = nv7Var.v(1969517665);
                if (v != null) {
                    qt7Var2 = x11.k(v, (i12 & 512) != 0 ? 1 : i);
                    b45Var.b(qt7Var2);
                } else {
                    qt7Var2 = null;
                }
                ov7 v2 = nv7Var.v(1836476516);
                v2.getClass();
                ot7[] ot7VarArr3 = new ot7[1];
                ot7VarArr3[i] = x11.g(v2.e);
                qt7 qt7Var5 = new qt7(ot7VarArr3);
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
                ArrayList j4 = x11.j(nv7Var, b45Var, -9223372036854775807L, null, z2, z4, new j05(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    alf.p("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    wmc wmcVar = (wmc) obj;
                    int i19 = wmcVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(wmcVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    wmc wmcVar2 = (wmc) obj2;
                    if (arrayList10.contains(Integer.valueOf(wmcVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(wmcVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = lif.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    wmc wmcVar3 = (wmc) j4.get(i22);
                    qt7 qt7Var6 = qt7Var2;
                    int i24 = wmcVar3.b;
                    long[] jArr2 = wmcVar3.f;
                    ArrayList arrayList11 = j4;
                    nmc nmcVar = wmcVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        qt7Var3 = qt7Var5;
                    } else {
                        str = a;
                        boolean z6 = nmcVar.m;
                        ix4 ix4Var2 = nmcVar.g;
                        qt7Var3 = qt7Var5;
                        int i25 = nmcVar.l;
                        arrayList3 = arrayList8;
                        int i26 = nmcVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            vmc n1 = this.F.n1(i23, i26);
                            qv7 qv7Var3 = new qv7(nmcVar, wmcVar3, n1);
                            b45 b45Var2 = b45Var;
                            long j6 = nmcVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = wmcVar3.i;
                            }
                            n1.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = ix4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = wmcVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            hx4 a2 = ix4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = ix4Var2.f;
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
                            int[] iArr = wmcVar3.h;
                            boolean z7 = wmcVar3.j;
                            if (!zt7.m(ix4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                qv7Var = qv7Var3;
                            } else {
                                int min = Math.min(z7 ? wmcVar3.b : iArr.length, 20);
                                alf.q(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                qv7Var = qv7Var3;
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
                                        int i36 = wmcVar3.d[i35];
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
                                        dcc dccVar = new dcc(j2);
                                        i4 = 1;
                                        ot7[] ot7VarArr4 = new ot7[1];
                                        ot7VarArr4[i] = dccVar;
                                        qt7Var4 = new qt7(ot7VarArr4);
                                    } else {
                                        i4 = 1;
                                        qt7Var4 = null;
                                    }
                                    b45Var = b45Var2;
                                    if (i26 == i4 && (i8 = b45Var.a) != -1 && (i9 = b45Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    qt7 qt7Var7 = ix4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    qt7[] qt7VarArr = new qt7[4];
                                    qt7VarArr[i] = !arrayList13.isEmpty() ? null : new qt7(arrayList13);
                                    qt7VarArr[1] = qt7Var6;
                                    qt7VarArr[2] = qt7Var3;
                                    qt7VarArr[3] = qt7Var4;
                                    kif.f(i26, qt7Var, a2, qt7Var7, qt7VarArr);
                                    a2.r = zt7.n(str);
                                    ix4Var = new ix4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || wsc.f(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((wmc) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        qv7Var2 = qv7Var;
                                        qv7Var2.h = ix4Var;
                                    } else {
                                        qv7Var2 = qv7Var;
                                        qv7Var2.c.g(ix4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(qv7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    qt7Var2 = qt7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    qt7Var5 = qt7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            b45Var = b45Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            qt7 qt7Var72 = ix4Var2.m;
                            ArrayList arrayList132 = this.j;
                            qt7[] qt7VarArr2 = new qt7[4];
                            qt7VarArr2[i] = !arrayList132.isEmpty() ? null : new qt7(arrayList132);
                            qt7VarArr2[1] = qt7Var6;
                            qt7VarArr2[2] = qt7Var3;
                            qt7VarArr2[3] = qt7Var4;
                            kif.f(i26, qt7Var, a2, qt7Var72, qt7VarArr2);
                            a2.r = zt7.n(str);
                            ix4Var = new ix4(a2);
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
                            qv7Var2 = qv7Var;
                            qv7Var2.h = ix4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(qv7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            qt7Var2 = qt7Var6;
                            a = str;
                            j4 = arrayList11;
                            qt7Var5 = qt7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    qt7Var2 = qt7Var6;
                    a = str;
                    j4 = arrayList11;
                    qt7Var5 = qt7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                qv7[] qv7VarArr = (qv7[]) arrayList8.toArray(new qv7[i]);
                this.G = qv7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[qv7VarArr.length][];
                    int[] iArr2 = new int[qv7VarArr.length];
                    long[] jArr3 = new long[qv7VarArr.length];
                    boolean[] zArr = new boolean[qv7VarArr.length];
                    for (int i38 = 0; i38 < qv7VarArr.length; i38++) {
                        jArr[i38] = new long[qv7VarArr[i38].b.b];
                        jArr3[i38] = qv7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < qv7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < qv7VarArr.length; i41++) {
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
                        wmc wmcVar4 = qv7VarArr[i40].b;
                        qv7[] qv7VarArr2 = qv7VarArr;
                        j3 += wmcVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = wmcVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        qv7VarArr = qv7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.a0();
                this.F.A1(new pv7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((nv7) arrayDeque2.peek()).g.add(nv7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
