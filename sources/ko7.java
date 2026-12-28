// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ko7 implements wb4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public yb4 F;
    public jo7[] G;
    public long[][] H;
    public int I;
    public final vmb a;
    public final int b;
    public final boolean c;
    public final z68 d;
    public final z68 e;
    public final z68 f;
    public final z68 g;
    public final ArrayDeque h;
    public final n7a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public oh9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public z68 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public ko7(vmb vmbVar, int i) {
        this.a = vmbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        xr4 xr4Var = dv5.b;
        this.m = oh9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new n7a();
        this.j = new ArrayList();
        this.g = new z68(16);
        this.h = new ArrayDeque();
        this.d = new z68(aeg.a);
        this.e = new z68(6);
        this.f = new z68();
        this.s = -1;
        this.F = yb4.v;
        this.G = new jo7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof gl1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw c78.d("Atom size less than header length (unsupported).");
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
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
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
        z68 z68Var;
        char c2;
        char c3;
        jo7[] jo7VarArr;
        int i4;
        boolean z;
        hm7 hm7Var;
        boolean z2;
        boolean z3;
        go7 go7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                z68 z68Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = xb4Var.getPosition() + j5;
                        z68 z68Var3 = this.r;
                        if (z68Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                o31Var.a = xb4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    o31Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                xb4Var.v((int) j5);
                            }
                        } else {
                            xb4Var.readFully(z68Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                z68Var3.N(8);
                                int i7 = z68Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    z68Var3.O(4);
                                    while (true) {
                                        if (z68Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = z68Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((go7) arrayDeque.peek()).f.add(new ho7(this.o, z68Var3));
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
                            long position3 = xb4Var.getPosition();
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
                                    jo7[] jo7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= jo7VarArr2.length) {
                                        break;
                                    }
                                    jo7 jo7Var = jo7VarArr2[i9];
                                    int i13 = jo7Var.g;
                                    bxe bxeVar = jo7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == bxeVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = bxeVar.f[i13];
                                        if (jo7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (jo7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = bxeVar.c[i13];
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
                            jo7 jo7Var2 = this.G[i8];
                            axe axeVar = jo7Var2.c;
                            bxe bxeVar2 = jo7Var2.b;
                            swe sweVar = jo7Var2.a;
                            int i16 = jo7Var2.g;
                            long[] jArr2 = bxeVar2.c;
                            int[] iArr = bxeVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            j1f j1fVar = jo7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                o31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = sweVar.h;
                            int i18 = sweVar.k;
                            dt4 dt4Var = sweVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            xb4Var.v((int) j16);
                            String str = dt4Var.t;
                            String str2 = dt4Var.t;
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
                                dt4 dt4Var2 = jo7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        kr7.b(i17, z68Var2);
                                        axeVar.e(7, z68Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (dt4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            z68Var2.K(4);
                                            xb4Var.e(0, 4, z68Var2.a);
                                            xb4Var.t();
                                            ro7 ro7Var = new ro7();
                                            if (ro7Var.a(z68Var2.m()) && !Objects.equals(dt4Var2.t, ro7Var.b)) {
                                                ct4 a = dt4Var2.a();
                                                String str3 = ro7Var.b;
                                                str3.getClass();
                                                a.s = sm7.n(str3);
                                                dt4Var2 = new dt4(a);
                                            }
                                            axeVar.g(dt4Var2);
                                            jo7Var2.h = null;
                                        } else if (bbg.e(str2)) {
                                            axeVar.g(bbg.h(xb4Var, i17, dt4Var2));
                                            jo7Var2.h = null;
                                        }
                                    }
                                    if (j1fVar != null) {
                                        j1fVar.c(xb4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = axeVar.f(xb4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                z68 z68Var4 = this.e;
                                byte[] bArr = z68Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || aeg.e(dt4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = aeg.e(dt4Var);
                                            i = i18 + i2;
                                        }
                                        xb4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        z68Var4.N(0);
                                        int m = z68Var4.m();
                                        if (m < 0) {
                                            throw c78.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        z68 z68Var5 = this.d;
                                        z68Var5.N(0);
                                        axeVar.e(4, z68Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            axeVar.e(i2, z68Var4);
                                            this.u += i2;
                                            if (aeg.d(bArr, i2, dt4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = axeVar.f(xb4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = bxeVar2.f[i16];
                            int i24 = bxeVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (j1fVar != null) {
                                j1fVar.b(axeVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == bxeVar2.b) {
                                    j1fVar.a(axeVar, null);
                                }
                            } else {
                                axeVar.a(j17, i25, i23, 0, null);
                            }
                            jo7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                vce.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            bxe bxeVar3 = (bxe) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = bxeVar3.b;
                            long[] jArr3 = bxeVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = bxeVar3.c[i27];
                                if (xb4Var.getPosition() != j18) {
                                    o31Var.a = j18;
                                    return 1;
                                }
                                int i29 = bxeVar3.d[this.D];
                                z68Var2.K(i29);
                                xb4Var.readFully(z68Var2.a, 0, i29);
                                String y = z68Var2.y(Math.min(z68Var2.H(), z68Var2.a()), StandardCharsets.UTF_8);
                                long n0 = t7f.n0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new il1(n0, i30 < bxeVar3.b ? t7f.n0(jArr3[i30]) : t7f.n0(bxeVar3.i), false, new u56(null, y)));
                                this.D++;
                                return 0;
                            }
                            jo7[] jo7VarArr3 = this.G;
                            int length = jo7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                jo7 jo7Var3 = jo7VarArr3[i31];
                                if (jo7Var3.a.l == bxeVar3.a.a) {
                                    dt4 dt4Var3 = jo7Var3.h;
                                    dt4Var3.getClass();
                                    jm7 jm7Var = dt4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (jm7Var != null) {
                                        z = z4;
                                        bv5 p = dv5.p();
                                        hm7[] hm7VarArr = jm7Var.a;
                                        int length2 = hm7VarArr.length;
                                        while (i5 < length2) {
                                            hm7 hm7Var2 = hm7VarArr[i5];
                                            jo7[] jo7VarArr4 = jo7VarArr3;
                                            int i32 = length;
                                            if (hm7.class.isAssignableFrom(hm7Var2.getClass())) {
                                                hm7Var = (hm7) hm7.class.cast(hm7Var2);
                                            }
                                            hm7Var = null;
                                            if (hm7Var != null) {
                                                p.c(hm7Var);
                                            }
                                            i5++;
                                            jo7VarArr3 = jo7VarArr4;
                                            length = i32;
                                        }
                                        jo7VarArr = jo7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.g());
                                    } else {
                                        jo7VarArr = jo7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    ct4 a2 = dt4Var3.a();
                                    a2.l = new jm7(arrayList3);
                                    dt4 dt4Var4 = new dt4(a2);
                                    String str4 = dt4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || bbg.e(str4)) {
                                        jo7Var3.h = dt4Var4;
                                    } else {
                                        jo7Var3.c.g(dt4Var4);
                                        jo7Var3.h = null;
                                    }
                                } else {
                                    jo7VarArr = jo7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                jo7VarArr3 = jo7VarArr;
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
                        n7a n7aVar = this.i;
                        ArrayList arrayList4 = n7aVar.a;
                        byte b2 = n7aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = xb4Var.getLength();
                                    int i33 = n7aVar.c - 20;
                                    z68 z68Var6 = new z68(i33);
                                    xb4Var.readFully(z68Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        z68Var6.O(2);
                                        short q = z68Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            z68Var = z68Var6;
                                            arrayList4.add(new m7a((length3 - n7aVar.c) - z68Var6.o(), z68Var.o()));
                                        } else {
                                            z68Var6.O(8);
                                            z68Var = z68Var6;
                                        }
                                        i34++;
                                        z68Var6 = z68Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        o31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        n7aVar.b = (byte) 3;
                                        j4 = ((m7a) arrayList4.get(0)).a;
                                        o31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        vce.a();
                                        return 0;
                                    }
                                    long position4 = xb4Var.getPosition();
                                    int length4 = (int) ((xb4Var.getLength() - xb4Var.getPosition()) - n7aVar.c);
                                    z68 z68Var7 = new z68(length4);
                                    xb4Var.readFully(z68Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        m7a m7aVar = (m7a) arrayList4.get(i35);
                                        z68Var7.N((int) (m7aVar.a - position4));
                                        z68Var7.O(i6);
                                        int o = z68Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = z68Var7.y(o, charset);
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
                                                throw c78.a("Invalid SEF name", null);
                                        }
                                        int i36 = m7aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List q2 = n7a.e.q(z68Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < q2.size(); i37++) {
                                                List q3 = n7a.d.q((CharSequence) q2.get(i37));
                                                if (q3.size() != 3) {
                                                    throw c78.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new ova(Long.parseLong((String) q3.get(0)), 1 << (Integer.parseInt((String) q3.get(2)) - 1), Long.parseLong((String) q3.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw c78.a(null, e);
                                                }
                                            }
                                            this.j.add(new pva(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            vce.a();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    o31Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                z68 z68Var8 = new z68(8);
                                xb4Var.readFully(z68Var8.a, 0, 8);
                                n7aVar.c = z68Var8.o() + 8;
                                if (z68Var8.m() != 1397048916) {
                                    o31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = xb4Var.getPosition() - (n7aVar.c - 12);
                                    o31Var.a = position;
                                    n7aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = xb4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            o31Var.a = j19;
                            i3 = 1;
                            n7aVar.b = (byte) 1;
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
                    z68 z68Var9 = this.g;
                    if (i38 == 0) {
                        if (!xb4Var.g(z68Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        z68Var9.N(0);
                        this.p = z68Var9.C();
                        this.o = z68Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        xb4Var.readFully(z68Var9.a, 8, 8);
                        this.q += 8;
                        this.p = z68Var9.G();
                    } else if (j20 == 0) {
                        long length6 = xb4Var.getLength();
                        if (length6 == -1 && (go7Var = (go7) arrayDeque.peek()) != null) {
                            length6 = go7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - xb4Var.getPosition()) + this.q;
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
                        long position5 = xb4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            z68Var2.K(8);
                            xb4Var.e(0, 8, z68Var2.a);
                            p01.a(z68Var2);
                            xb4Var.v(z68Var2.b);
                            xb4Var.t();
                        }
                        arrayDeque.push(new go7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        evh.q(i39 == 8);
                        evh.q(this.p <= 2147483647L);
                        z68 z68Var10 = new z68((int) this.p);
                        System.arraycopy(z68Var9.a, 0, z68Var10.a, 0, 8);
                        this.r = z68Var10;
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

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        oh9 oh9Var;
        wva a = pfg.a(xb4Var, false);
        if (a != null) {
            oh9Var = dv5.u(a);
        } else {
            xr4 xr4Var = dv5.b;
            oh9Var = oh9.e;
        }
        this.m = oh9Var;
        return a == null;
    }

    @Override // wb4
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
                n7a n7aVar = this.i;
                n7aVar.a.clear();
                n7aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (jo7 jo7Var : this.G) {
            bxe bxeVar = jo7Var.b;
            int a = bxeVar.a(j2);
            if (a == -1) {
                a = bxeVar.b(j2);
            }
            jo7Var.g = a;
            j1f j1fVar = jo7Var.d;
            if (j1fVar != null) {
                j1fVar.b = false;
                j1fVar.c = 0;
            }
        }
    }

    @Override // wb4
    public final List e() {
        return this.m;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        if ((this.b & 16) == 0) {
            yb4Var = new sm4(yb4Var, this.a);
        }
        this.F = yb4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((ts6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((ts6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((ts6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        jm7 jm7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        jm7 jm7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        jm7 jm7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        jo7 jo7Var;
        long j2;
        int i4;
        jm7 jm7Var4;
        dt4 dt4Var;
        int i5;
        int i6;
        jo7 jo7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        hm7 hm7Var;
        hm7 hm7Var2;
        hm7 hm7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((go7) arrayDeque2.peek()).e != j) {
                break;
            }
            go7 go7Var = (go7) arrayDeque2.pop();
            if (go7Var.b == 1836019574) {
                go7 u = go7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    jm7Var = p01.f(u);
                    if (this.A) {
                        jm7Var.getClass();
                        hm7[] hm7VarArr = jm7Var.a;
                        int length = hm7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                hm7Var2 = null;
                                break;
                            }
                            hm7 hm7Var4 = hm7VarArr[i13];
                            if (ts6.class.isAssignableFrom(hm7Var4.getClass())) {
                                hm7Var2 = (hm7) ts6.class.cast(hm7Var4);
                            }
                            hm7Var2 = null;
                            if (hm7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        ts6 ts6Var = (ts6) hm7Var2;
                        if (ts6Var != null && ts6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = hm7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                hm7Var3 = null;
                                break;
                            }
                            hm7 hm7Var5 = hm7VarArr[i14];
                            if (ts6.class.isAssignableFrom(hm7Var5.getClass())) {
                                hm7Var3 = (hm7) ts6.class.cast(hm7Var5);
                            }
                            hm7Var3 = null;
                            if (hm7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        ts6 ts6Var2 = (ts6) hm7Var3;
                        ts6Var2.getClass();
                        ArrayList d = ts6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = ss6.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (jm7Var != null && (i12 & 64) != 0) {
                            hm7[] hm7VarArr2 = jm7Var.a;
                            int length3 = hm7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    hm7Var = null;
                                    break;
                                }
                                hm7 hm7Var6 = hm7VarArr2[i16];
                                if (ts6.class.isAssignableFrom(hm7Var6.getClass())) {
                                    hm7Var = (hm7) ts6.class.cast(hm7Var6);
                                }
                                hm7Var = null;
                                if (hm7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            ts6 ts6Var3 = (ts6) hm7Var;
                            if (ts6Var3 != null) {
                                long G = new z68(ts6Var3.b).G();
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
                    jm7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                vz4 vz4Var = new vz4();
                ho7 v = go7Var.v(1969517665);
                if (v != null) {
                    jm7Var2 = p01.k(v, (i12 & 512) != 0 ? 1 : i);
                    vz4Var.b(jm7Var2);
                } else {
                    jm7Var2 = null;
                }
                ho7 v2 = go7Var.v(1836476516);
                v2.getClass();
                hm7[] hm7VarArr3 = new hm7[1];
                hm7VarArr3[i] = p01.g(v2.e);
                jm7 jm7Var5 = new jm7(hm7VarArr3);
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
                ArrayList j4 = p01.j(go7Var, vz4Var, -9223372036854775807L, null, z2, z4, new dw4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    evh.p("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    bxe bxeVar = (bxe) obj;
                    int i19 = bxeVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(bxeVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    bxe bxeVar2 = (bxe) obj2;
                    if (arrayList10.contains(Integer.valueOf(bxeVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(bxeVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = jsh.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    bxe bxeVar3 = (bxe) j4.get(i22);
                    jm7 jm7Var6 = jm7Var2;
                    int i24 = bxeVar3.b;
                    long[] jArr2 = bxeVar3.f;
                    ArrayList arrayList11 = j4;
                    swe sweVar = bxeVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        jm7Var3 = jm7Var5;
                    } else {
                        str = a;
                        boolean z6 = sweVar.m;
                        dt4 dt4Var2 = sweVar.g;
                        jm7Var3 = jm7Var5;
                        int i25 = sweVar.l;
                        arrayList3 = arrayList8;
                        int i26 = sweVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            axe X0 = this.F.X0(i23, i26);
                            jo7 jo7Var3 = new jo7(sweVar, bxeVar3, X0);
                            vz4 vz4Var2 = vz4Var;
                            long j6 = sweVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = bxeVar3.i;
                            }
                            X0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = dt4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = bxeVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            ct4 a2 = dt4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = dt4Var2.f;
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
                            int[] iArr = bxeVar3.h;
                            boolean z7 = bxeVar3.j;
                            if (!sm7.m(dt4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                jo7Var = jo7Var3;
                            } else {
                                int min = Math.min(z7 ? bxeVar3.b : iArr.length, 20);
                                evh.q(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                jo7Var = jo7Var3;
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
                                        int i36 = bxeVar3.d[i35];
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
                                        mme mmeVar = new mme(j2);
                                        i4 = 1;
                                        hm7[] hm7VarArr4 = new hm7[1];
                                        hm7VarArr4[i] = mmeVar;
                                        jm7Var4 = new jm7(hm7VarArr4);
                                    } else {
                                        i4 = 1;
                                        jm7Var4 = null;
                                    }
                                    vz4Var = vz4Var2;
                                    if (i26 == i4 && (i8 = vz4Var.a) != -1 && (i9 = vz4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    jm7 jm7Var7 = dt4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    jm7[] jm7VarArr = new jm7[4];
                                    jm7VarArr[i] = !arrayList13.isEmpty() ? null : new jm7(arrayList13);
                                    jm7VarArr[1] = jm7Var6;
                                    jm7VarArr[2] = jm7Var3;
                                    jm7VarArr[3] = jm7Var4;
                                    hsh.f(i26, jm7Var, a2, jm7Var7, jm7VarArr);
                                    a2.r = sm7.n(str);
                                    dt4Var = new dt4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || bbg.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((bxe) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        jo7Var2 = jo7Var;
                                        jo7Var2.h = dt4Var;
                                    } else {
                                        jo7Var2 = jo7Var;
                                        jo7Var2.c.g(dt4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(jo7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    jm7Var2 = jm7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    jm7Var5 = jm7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            vz4Var = vz4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            jm7 jm7Var72 = dt4Var2.m;
                            ArrayList arrayList132 = this.j;
                            jm7[] jm7VarArr2 = new jm7[4];
                            jm7VarArr2[i] = !arrayList132.isEmpty() ? null : new jm7(arrayList132);
                            jm7VarArr2[1] = jm7Var6;
                            jm7VarArr2[2] = jm7Var3;
                            jm7VarArr2[3] = jm7Var4;
                            hsh.f(i26, jm7Var, a2, jm7Var72, jm7VarArr2);
                            a2.r = sm7.n(str);
                            dt4Var = new dt4(a2);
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
                            jo7Var2 = jo7Var;
                            jo7Var2.h = dt4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(jo7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            jm7Var2 = jm7Var6;
                            a = str;
                            j4 = arrayList11;
                            jm7Var5 = jm7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    jm7Var2 = jm7Var6;
                    a = str;
                    j4 = arrayList11;
                    jm7Var5 = jm7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                jo7[] jo7VarArr = (jo7[]) arrayList8.toArray(new jo7[i]);
                this.G = jo7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[jo7VarArr.length][];
                    int[] iArr2 = new int[jo7VarArr.length];
                    long[] jArr3 = new long[jo7VarArr.length];
                    boolean[] zArr = new boolean[jo7VarArr.length];
                    for (int i38 = 0; i38 < jo7VarArr.length; i38++) {
                        jArr[i38] = new long[jo7VarArr[i38].b.b];
                        jArr3[i38] = jo7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < jo7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < jo7VarArr.length; i41++) {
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
                        bxe bxeVar4 = jo7VarArr[i40].b;
                        jo7[] jo7VarArr2 = jo7VarArr;
                        j3 += bxeVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = bxeVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        jo7VarArr = jo7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.n0();
                this.F.Z0(new io7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((go7) arrayDeque2.peek()).g.add(go7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
