// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ui7 implements e84 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public g84 F;
    public ti7[] G;
    public long[][] H;
    public int I;
    public final kcb a;
    public final int b;
    public final boolean c;
    public final r18 d;
    public final r18 e;
    public final r18 f;
    public final r18 g;
    public final ArrayDeque h;
    public final xy9 i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public da9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public r18 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public ui7(kcb kcbVar, int i) {
        this.a = kcbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        sn4 sn4Var = xp5.b;
        this.m = da9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new xy9();
        this.j = new ArrayList();
        this.g = new r18(16);
        this.h = new ArrayDeque();
        this.d = new r18(dpg.a);
        this.e = new r18(6);
        this.f = new r18();
        this.s = -1;
        this.F = g84.v;
        this.G = new ti7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof hk1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw u18.d("Atom size less than header length (unsupported).");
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
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(f84 f84Var, y21 y21Var) {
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
        r18 r18Var;
        char c2;
        char c3;
        ti7[] ti7VarArr;
        int i4;
        boolean z;
        rg7 rg7Var;
        boolean z2;
        boolean z3;
        qi7 qi7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                r18 r18Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = f84Var.getPosition() + j5;
                        r18 r18Var3 = this.r;
                        if (r18Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                y21Var.a = f84Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    y21Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                f84Var.v((int) j5);
                            }
                        } else {
                            f84Var.readFully(r18Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                r18Var3.N(8);
                                int i7 = r18Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    r18Var3.O(4);
                                    while (true) {
                                        if (r18Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = r18Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((qi7) arrayDeque.peek()).f.add(new ri7(this.o, r18Var3));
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
                            long position3 = f84Var.getPosition();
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
                                    ti7[] ti7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= ti7VarArr2.length) {
                                        break;
                                    }
                                    ti7 ti7Var = ti7VarArr2[i9];
                                    int i13 = ti7Var.g;
                                    q8f q8fVar = ti7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == q8fVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = q8fVar.f[i13];
                                        if (ti7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (ti7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = q8fVar.c[i13];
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
                            ti7 ti7Var2 = this.G[i8];
                            p8f p8fVar = ti7Var2.c;
                            q8f q8fVar2 = ti7Var2.b;
                            h8f h8fVar = ti7Var2.a;
                            int i16 = ti7Var2.g;
                            long[] jArr2 = q8fVar2.c;
                            int[] iArr = q8fVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            gdf gdfVar = ti7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                y21Var.a = j15;
                                return 1;
                            }
                            boolean z9 = h8fVar.h;
                            int i18 = h8fVar.k;
                            wo4 wo4Var = h8fVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            f84Var.v((int) j16);
                            String str = wo4Var.t;
                            String str2 = wo4Var.t;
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
                                wo4 wo4Var2 = ti7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        vl7.b(i17, r18Var2);
                                        p8fVar.e(7, r18Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (wo4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            r18Var2.K(4);
                                            f84Var.b(0, 4, r18Var2.a);
                                            f84Var.u();
                                            bj7 bj7Var = new bj7();
                                            if (bj7Var.a(r18Var2.m()) && !Objects.equals(wo4Var2.t, bj7Var.b)) {
                                                vo4 a = wo4Var2.a();
                                                String str3 = bj7Var.b;
                                                str3.getClass();
                                                a.s = ch7.n(str3);
                                                wo4Var2 = new wo4(a);
                                            }
                                            p8fVar.g(wo4Var2);
                                            ti7Var2.h = null;
                                        } else if (oef.f(str2)) {
                                            p8fVar.g(oef.j(f84Var, i17, wo4Var2));
                                            ti7Var2.h = null;
                                        }
                                    }
                                    if (gdfVar != null) {
                                        gdfVar.c(f84Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = p8fVar.f(f84Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                r18 r18Var4 = this.e;
                                byte[] bArr = r18Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || dpg.e(wo4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = dpg.e(wo4Var);
                                            i = i18 + i2;
                                        }
                                        f84Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        r18Var4.N(0);
                                        int m = r18Var4.m();
                                        if (m < 0) {
                                            throw u18.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        r18 r18Var5 = this.d;
                                        r18Var5.N(0);
                                        p8fVar.e(4, r18Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            p8fVar.e(i2, r18Var4);
                                            this.u += i2;
                                            if (dpg.d(bArr, i2, wo4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = p8fVar.f(f84Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = q8fVar2.f[i16];
                            int i24 = q8fVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (gdfVar != null) {
                                gdfVar.b(p8fVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == q8fVar2.b) {
                                    gdfVar.a(p8fVar, null);
                                }
                            } else {
                                p8fVar.a(j17, i25, i23, 0, null);
                            }
                            ti7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                fce.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            q8f q8fVar3 = (q8f) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = q8fVar3.b;
                            long[] jArr3 = q8fVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = q8fVar3.c[i27];
                                if (f84Var.getPosition() != j18) {
                                    y21Var.a = j18;
                                    return 1;
                                }
                                int i29 = q8fVar3.d[this.D];
                                r18Var2.K(i29);
                                f84Var.readFully(r18Var2.a, 0, i29);
                                String y = r18Var2.y(Math.min(r18Var2.H(), r18Var2.a()), StandardCharsets.UTF_8);
                                long n0 = ojf.n0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new jk1(n0, i30 < q8fVar3.b ? ojf.n0(jArr3[i30]) : ojf.n0(q8fVar3.i), false, new h06(null, y)));
                                this.D++;
                                return 0;
                            }
                            ti7[] ti7VarArr3 = this.G;
                            int length = ti7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                ti7 ti7Var3 = ti7VarArr3[i31];
                                if (ti7Var3.a.l == q8fVar3.a.a) {
                                    wo4 wo4Var3 = ti7Var3.h;
                                    wo4Var3.getClass();
                                    tg7 tg7Var = wo4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (tg7Var != null) {
                                        z = z4;
                                        vp5 p = xp5.p();
                                        rg7[] rg7VarArr = tg7Var.a;
                                        int length2 = rg7VarArr.length;
                                        while (i5 < length2) {
                                            rg7 rg7Var2 = rg7VarArr[i5];
                                            ti7[] ti7VarArr4 = ti7VarArr3;
                                            int i32 = length;
                                            if (rg7.class.isAssignableFrom(rg7Var2.getClass())) {
                                                rg7Var = (rg7) rg7.class.cast(rg7Var2);
                                            }
                                            rg7Var = null;
                                            if (rg7Var != null) {
                                                p.c(rg7Var);
                                            }
                                            i5++;
                                            ti7VarArr3 = ti7VarArr4;
                                            length = i32;
                                        }
                                        ti7VarArr = ti7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.g());
                                    } else {
                                        ti7VarArr = ti7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    vo4 a2 = wo4Var3.a();
                                    a2.l = new tg7(arrayList3);
                                    wo4 wo4Var4 = new wo4(a2);
                                    String str4 = wo4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || oef.f(str4)) {
                                        ti7Var3.h = wo4Var4;
                                    } else {
                                        ti7Var3.c.g(wo4Var4);
                                        ti7Var3.h = null;
                                    }
                                } else {
                                    ti7VarArr = ti7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                ti7VarArr3 = ti7VarArr;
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
                        xy9 xy9Var = this.i;
                        ArrayList arrayList4 = xy9Var.a;
                        byte b2 = xy9Var.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = f84Var.getLength();
                                    int i33 = xy9Var.c - 20;
                                    r18 r18Var6 = new r18(i33);
                                    f84Var.readFully(r18Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        r18Var6.O(2);
                                        short q = r18Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            r18Var = r18Var6;
                                            arrayList4.add(new wy9((length3 - xy9Var.c) - r18Var6.o(), r18Var.o()));
                                        } else {
                                            r18Var6.O(8);
                                            r18Var = r18Var6;
                                        }
                                        i34++;
                                        r18Var6 = r18Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        y21Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        xy9Var.b = (byte) 3;
                                        j4 = ((wy9) arrayList4.get(0)).a;
                                        y21Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        fce.a();
                                        return 0;
                                    }
                                    long position4 = f84Var.getPosition();
                                    int length4 = (int) ((f84Var.getLength() - f84Var.getPosition()) - xy9Var.c);
                                    r18 r18Var7 = new r18(length4);
                                    f84Var.readFully(r18Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        wy9 wy9Var = (wy9) arrayList4.get(i35);
                                        r18Var7.N((int) (wy9Var.a - position4));
                                        r18Var7.O(i6);
                                        int o = r18Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = r18Var7.y(o, charset);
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
                                                throw u18.a("Invalid SEF name", null);
                                        }
                                        int i36 = wy9Var.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List l0 = xy9.e.l0(r18Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < l0.size(); i37++) {
                                                List l02 = xy9.d.l0((CharSequence) l0.get(i37));
                                                if (l02.size() != 3) {
                                                    throw u18.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new vla(Long.parseLong((String) l02.get(0)), 1 << (Integer.parseInt((String) l02.get(2)) - 1), Long.parseLong((String) l02.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw u18.a(null, e);
                                                }
                                            }
                                            this.j.add(new wla(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            fce.a();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    y21Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                r18 r18Var8 = new r18(8);
                                f84Var.readFully(r18Var8.a, 0, 8);
                                xy9Var.c = r18Var8.o() + 8;
                                if (r18Var8.m() != 1397048916) {
                                    y21Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = f84Var.getPosition() - (xy9Var.c - 12);
                                    y21Var.a = position;
                                    xy9Var.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = f84Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            y21Var.a = j19;
                            i3 = 1;
                            xy9Var.b = (byte) 1;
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
                    r18 r18Var9 = this.g;
                    if (i38 == 0) {
                        if (!f84Var.f(r18Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        r18Var9.N(0);
                        this.p = r18Var9.C();
                        this.o = r18Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        f84Var.readFully(r18Var9.a, 8, 8);
                        this.q += 8;
                        this.p = r18Var9.G();
                    } else if (j20 == 0) {
                        long length6 = f84Var.getLength();
                        if (length6 == -1 && (qi7Var = (qi7) arrayDeque.peek()) != null) {
                            length6 = qi7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - f84Var.getPosition()) + this.q;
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
                        long position5 = f84Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            r18Var2.K(8);
                            f84Var.b(0, 8, r18Var2.a);
                            a01.a(r18Var2);
                            f84Var.v(r18Var2.b);
                            f84Var.u();
                        }
                        arrayDeque.push(new qi7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        d7i.q(i39 == 8);
                        d7i.q(this.p <= 2147483647L);
                        r18 r18Var10 = new r18((int) this.p);
                        System.arraycopy(r18Var9.a, 0, r18Var10.a, 0, 8);
                        this.r = r18Var10;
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

    @Override // e84
    public final boolean c(f84 f84Var) {
        da9 da9Var;
        dma a = tqg.a(f84Var, false);
        if (a != null) {
            da9Var = xp5.u(a);
        } else {
            sn4 sn4Var = xp5.b;
            da9Var = da9.e;
        }
        this.m = da9Var;
        return a == null;
    }

    @Override // e84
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
                xy9 xy9Var = this.i;
                xy9Var.a.clear();
                xy9Var.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (ti7 ti7Var : this.G) {
            q8f q8fVar = ti7Var.b;
            int a = q8fVar.a(j2);
            if (a == -1) {
                a = q8fVar.b(j2);
            }
            ti7Var.g = a;
            gdf gdfVar = ti7Var.d;
            if (gdfVar != null) {
                gdfVar.b = false;
                gdfVar.c = 0;
            }
        }
    }

    @Override // e84
    public final List e() {
        return this.m;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        if ((this.b & 16) == 0) {
            g84Var = new mi4(g84Var, this.a);
        }
        this.F = g84Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((yn6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((yn6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((yn6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(long j) {
        int i;
        ArrayList arrayList;
        tg7 tg7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        tg7 tg7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        tg7 tg7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        ti7 ti7Var;
        long j2;
        int i4;
        tg7 tg7Var4;
        wo4 wo4Var;
        int i5;
        int i6;
        ti7 ti7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        rg7 rg7Var;
        rg7 rg7Var2;
        rg7 rg7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((qi7) arrayDeque2.peek()).e != j) {
                break;
            }
            qi7 qi7Var = (qi7) arrayDeque2.pop();
            if (qi7Var.b == 1836019574) {
                qi7 u = qi7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    tg7Var = a01.f(u);
                    if (this.A) {
                        tg7Var.getClass();
                        rg7[] rg7VarArr = tg7Var.a;
                        int length = rg7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                rg7Var2 = null;
                                break;
                            }
                            rg7 rg7Var4 = rg7VarArr[i13];
                            if (yn6.class.isAssignableFrom(rg7Var4.getClass())) {
                                rg7Var2 = (rg7) yn6.class.cast(rg7Var4);
                            }
                            rg7Var2 = null;
                            if (rg7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        yn6 yn6Var = (yn6) rg7Var2;
                        if (yn6Var != null && yn6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = rg7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                rg7Var3 = null;
                                break;
                            }
                            rg7 rg7Var5 = rg7VarArr[i14];
                            if (yn6.class.isAssignableFrom(rg7Var5.getClass())) {
                                rg7Var3 = (rg7) yn6.class.cast(rg7Var5);
                            }
                            rg7Var3 = null;
                            if (rg7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        yn6 yn6Var2 = (yn6) rg7Var3;
                        yn6Var2.getClass();
                        ArrayList d = yn6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = tm6.i(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (tg7Var != null && (i12 & 64) != 0) {
                            rg7[] rg7VarArr2 = tg7Var.a;
                            int length3 = rg7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    rg7Var = null;
                                    break;
                                }
                                rg7 rg7Var6 = rg7VarArr2[i16];
                                if (yn6.class.isAssignableFrom(rg7Var6.getClass())) {
                                    rg7Var = (rg7) yn6.class.cast(rg7Var6);
                                }
                                rg7Var = null;
                                if (rg7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            yn6 yn6Var3 = (yn6) rg7Var;
                            if (yn6Var3 != null) {
                                long G = new r18(yn6Var3.b).G();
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
                    tg7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                mv4 mv4Var = new mv4();
                ri7 v = qi7Var.v(1969517665);
                if (v != null) {
                    tg7Var2 = a01.k(v, (i12 & 512) != 0 ? 1 : i);
                    mv4Var.b(tg7Var2);
                } else {
                    tg7Var2 = null;
                }
                ri7 v2 = qi7Var.v(1836476516);
                v2.getClass();
                rg7[] rg7VarArr3 = new rg7[1];
                rg7VarArr3[i] = a01.g(v2.e);
                tg7 tg7Var5 = new tg7(rg7VarArr3);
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
                ArrayList j4 = a01.j(qi7Var, mv4Var, -9223372036854775807L, null, z2, z4, new ur4(this, (byte) 2), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    d7i.p("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    q8f q8fVar = (q8f) obj;
                    int i19 = q8fVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(q8fVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    q8f q8fVar2 = (q8f) obj2;
                    if (arrayList10.contains(Integer.valueOf(q8fVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(q8fVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = m4i.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    q8f q8fVar3 = (q8f) j4.get(i22);
                    tg7 tg7Var6 = tg7Var2;
                    int i24 = q8fVar3.b;
                    long[] jArr2 = q8fVar3.f;
                    ArrayList arrayList11 = j4;
                    h8f h8fVar = q8fVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        tg7Var3 = tg7Var5;
                    } else {
                        str = a;
                        boolean z6 = h8fVar.m;
                        wo4 wo4Var2 = h8fVar.g;
                        tg7Var3 = tg7Var5;
                        int i25 = h8fVar.l;
                        arrayList3 = arrayList8;
                        int i26 = h8fVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            p8f D1 = this.F.D1(i23, i26);
                            ti7 ti7Var3 = new ti7(h8fVar, q8fVar3, D1);
                            mv4 mv4Var2 = mv4Var;
                            long j6 = h8fVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = q8fVar3.i;
                            }
                            D1.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = wo4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = q8fVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            vo4 a2 = wo4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = wo4Var2.f;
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
                            int[] iArr = q8fVar3.h;
                            boolean z7 = q8fVar3.j;
                            if (!ch7.m(wo4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                ti7Var = ti7Var3;
                            } else {
                                int min = Math.min(z7 ? q8fVar3.b : iArr.length, 20);
                                d7i.q(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                ti7Var = ti7Var3;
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
                                        int i36 = q8fVar3.d[i35];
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
                                        kye kyeVar = new kye(j2);
                                        i4 = 1;
                                        rg7[] rg7VarArr4 = new rg7[1];
                                        rg7VarArr4[i] = kyeVar;
                                        tg7Var4 = new tg7(rg7VarArr4);
                                    } else {
                                        i4 = 1;
                                        tg7Var4 = null;
                                    }
                                    mv4Var = mv4Var2;
                                    if (i26 == i4 && (i8 = mv4Var.a) != -1 && (i9 = mv4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    tg7 tg7Var7 = wo4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    tg7[] tg7VarArr = new tg7[4];
                                    tg7VarArr[i] = !arrayList13.isEmpty() ? null : new tg7(arrayList13);
                                    tg7VarArr[1] = tg7Var6;
                                    tg7VarArr[2] = tg7Var3;
                                    tg7VarArr[3] = tg7Var4;
                                    j4i.f(i26, tg7Var, a2, tg7Var7, tg7VarArr);
                                    a2.r = ch7.n(str);
                                    wo4Var = new wo4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || oef.f(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((q8f) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        ti7Var2 = ti7Var;
                                        ti7Var2.h = wo4Var;
                                    } else {
                                        ti7Var2 = ti7Var;
                                        ti7Var2.c.g(wo4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(ti7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    tg7Var2 = tg7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    tg7Var5 = tg7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            mv4Var = mv4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            tg7 tg7Var72 = wo4Var2.m;
                            ArrayList arrayList132 = this.j;
                            tg7[] tg7VarArr2 = new tg7[4];
                            tg7VarArr2[i] = !arrayList132.isEmpty() ? null : new tg7(arrayList132);
                            tg7VarArr2[1] = tg7Var6;
                            tg7VarArr2[2] = tg7Var3;
                            tg7VarArr2[3] = tg7Var4;
                            j4i.f(i26, tg7Var, a2, tg7Var72, tg7VarArr2);
                            a2.r = ch7.n(str);
                            wo4Var = new wo4(a2);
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
                            ti7Var2 = ti7Var;
                            ti7Var2.h = wo4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(ti7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            tg7Var2 = tg7Var6;
                            a = str;
                            j4 = arrayList11;
                            tg7Var5 = tg7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    tg7Var2 = tg7Var6;
                    a = str;
                    j4 = arrayList11;
                    tg7Var5 = tg7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                ti7[] ti7VarArr = (ti7[]) arrayList8.toArray(new ti7[i]);
                this.G = ti7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[ti7VarArr.length][];
                    int[] iArr2 = new int[ti7VarArr.length];
                    long[] jArr3 = new long[ti7VarArr.length];
                    boolean[] zArr = new boolean[ti7VarArr.length];
                    for (int i38 = 0; i38 < ti7VarArr.length; i38++) {
                        jArr[i38] = new long[ti7VarArr[i38].b.b];
                        jArr3[i38] = ti7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < ti7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < ti7VarArr.length; i41++) {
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
                        q8f q8fVar4 = ti7VarArr[i40].b;
                        ti7[] ti7VarArr2 = ti7VarArr;
                        j3 += q8fVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = q8fVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        ti7VarArr = ti7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.J0();
                this.F.I1(new si7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((qi7) arrayDeque2.peek()).g.add(qi7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
