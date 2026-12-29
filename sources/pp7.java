// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class pp7 implements xb4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public zb4 F;
    public op7[] G;
    public long[][] H;
    public int I;
    public final dpb a;
    public final int b;
    public final boolean c;
    public final r88 d;
    public final r88 e;
    public final r88 f;
    public final r88 g;
    public final ArrayDeque h;
    public final i9a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public gj9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public r88 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public pp7(dpb dpbVar, int i) {
        this.a = dpbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        yr4 yr4Var = fv5.b;
        this.m = gj9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new i9a();
        this.j = new ArrayList();
        this.g = new r88(16);
        this.h = new ArrayDeque();
        this.d = new r88(thg.a);
        this.e = new r88(6);
        this.f = new r88();
        this.s = -1;
        this.F = zb4.v;
        this.G = new op7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof hl1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw u88.d("Atom size less than header length (unsupported).");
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
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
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
        r88 r88Var;
        char c2;
        char c3;
        op7[] op7VarArr;
        int i4;
        boolean z;
        mn7 mn7Var;
        boolean z2;
        boolean z3;
        lp7 lp7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                r88 r88Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = yb4Var.getPosition() + j5;
                        r88 r88Var3 = this.r;
                        if (r88Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                p31Var.a = yb4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    p31Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                yb4Var.v((int) j5);
                            }
                        } else {
                            yb4Var.readFully(r88Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                r88Var3.N(8);
                                int i7 = r88Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    r88Var3.O(4);
                                    while (true) {
                                        if (r88Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = r88Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((lp7) arrayDeque.peek()).f.add(new mp7(this.o, r88Var3));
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
                            long position3 = yb4Var.getPosition();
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
                                    op7[] op7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= op7VarArr2.length) {
                                        break;
                                    }
                                    op7 op7Var = op7VarArr2[i9];
                                    int i13 = op7Var.g;
                                    f0f f0fVar = op7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == f0fVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = f0fVar.f[i13];
                                        if (op7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (op7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = f0fVar.c[i13];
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
                            op7 op7Var2 = this.G[i8];
                            e0f e0fVar = op7Var2.c;
                            f0f f0fVar2 = op7Var2.b;
                            wze wzeVar = op7Var2.a;
                            int i16 = op7Var2.g;
                            long[] jArr2 = f0fVar2.c;
                            int[] iArr = f0fVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            b5f b5fVar = op7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                p31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = wzeVar.h;
                            int i18 = wzeVar.k;
                            et4 et4Var = wzeVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            yb4Var.v((int) j16);
                            String str = et4Var.t;
                            String str2 = et4Var.t;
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
                                et4 et4Var2 = op7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        ps7.b(i17, r88Var2);
                                        e0fVar.e(7, r88Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (et4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            r88Var2.K(4);
                                            yb4Var.e(0, 4, r88Var2.a);
                                            yb4Var.t();
                                            wp7 wp7Var = new wp7();
                                            if (wp7Var.a(r88Var2.m()) && !Objects.equals(et4Var2.t, wp7Var.b)) {
                                                dt4 a = et4Var2.a();
                                                String str3 = wp7Var.b;
                                                str3.getClass();
                                                a.s = xn7.n(str3);
                                                et4Var2 = new et4(a);
                                            }
                                            e0fVar.g(et4Var2);
                                            op7Var2.h = null;
                                        } else if (f5g.e(str2)) {
                                            e0fVar.g(f5g.h(yb4Var, i17, et4Var2));
                                            op7Var2.h = null;
                                        }
                                    }
                                    if (b5fVar != null) {
                                        b5fVar.c(yb4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = e0fVar.f(yb4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                r88 r88Var4 = this.e;
                                byte[] bArr = r88Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || thg.e(et4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = thg.e(et4Var);
                                            i = i18 + i2;
                                        }
                                        yb4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        r88Var4.N(0);
                                        int m = r88Var4.m();
                                        if (m < 0) {
                                            throw u88.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        r88 r88Var5 = this.d;
                                        r88Var5.N(0);
                                        e0fVar.e(4, r88Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            e0fVar.e(i2, r88Var4);
                                            this.u += i2;
                                            if (thg.d(bArr, i2, et4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = e0fVar.f(yb4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = f0fVar2.f[i16];
                            int i24 = f0fVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (b5fVar != null) {
                                b5fVar.b(e0fVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == f0fVar2.b) {
                                    b5fVar.a(e0fVar, null);
                                }
                            } else {
                                e0fVar.a(j17, i25, i23, 0, null);
                            }
                            op7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                rfe.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            f0f f0fVar3 = (f0f) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = f0fVar3.b;
                            long[] jArr3 = f0fVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = f0fVar3.c[i27];
                                if (yb4Var.getPosition() != j18) {
                                    p31Var.a = j18;
                                    return 1;
                                }
                                int i29 = f0fVar3.d[this.D];
                                r88Var2.K(i29);
                                yb4Var.readFully(r88Var2.a, 0, i29);
                                String y = r88Var2.y(Math.min(r88Var2.H(), r88Var2.a()), StandardCharsets.UTF_8);
                                long n0 = lbf.n0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new jl1(n0, i30 < f0fVar3.b ? lbf.n0(jArr3[i30]) : lbf.n0(f0fVar3.i), false, new v56(null, y)));
                                this.D++;
                                return 0;
                            }
                            op7[] op7VarArr3 = this.G;
                            int length = op7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                op7 op7Var3 = op7VarArr3[i31];
                                if (op7Var3.a.l == f0fVar3.a.a) {
                                    et4 et4Var3 = op7Var3.h;
                                    et4Var3.getClass();
                                    on7 on7Var = et4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (on7Var != null) {
                                        z = z4;
                                        dv5 p = fv5.p();
                                        mn7[] mn7VarArr = on7Var.a;
                                        int length2 = mn7VarArr.length;
                                        while (i5 < length2) {
                                            mn7 mn7Var2 = mn7VarArr[i5];
                                            op7[] op7VarArr4 = op7VarArr3;
                                            int i32 = length;
                                            if (mn7.class.isAssignableFrom(mn7Var2.getClass())) {
                                                mn7Var = (mn7) mn7.class.cast(mn7Var2);
                                            }
                                            mn7Var = null;
                                            if (mn7Var != null) {
                                                p.c(mn7Var);
                                            }
                                            i5++;
                                            op7VarArr3 = op7VarArr4;
                                            length = i32;
                                        }
                                        op7VarArr = op7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.g());
                                    } else {
                                        op7VarArr = op7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    dt4 a2 = et4Var3.a();
                                    a2.l = new on7(arrayList3);
                                    et4 et4Var4 = new et4(a2);
                                    String str4 = et4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || f5g.e(str4)) {
                                        op7Var3.h = et4Var4;
                                    } else {
                                        op7Var3.c.g(et4Var4);
                                        op7Var3.h = null;
                                    }
                                } else {
                                    op7VarArr = op7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                op7VarArr3 = op7VarArr;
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
                        i9a i9aVar = this.i;
                        ArrayList arrayList4 = i9aVar.a;
                        byte b2 = i9aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = yb4Var.getLength();
                                    int i33 = i9aVar.c - 20;
                                    r88 r88Var6 = new r88(i33);
                                    yb4Var.readFully(r88Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        r88Var6.O(2);
                                        short q = r88Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            r88Var = r88Var6;
                                            arrayList4.add(new h9a((length3 - i9aVar.c) - r88Var6.o(), r88Var.o()));
                                        } else {
                                            r88Var6.O(8);
                                            r88Var = r88Var6;
                                        }
                                        i34++;
                                        r88Var6 = r88Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        p31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        i9aVar.b = (byte) 3;
                                        j4 = ((h9a) arrayList4.get(0)).a;
                                        p31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        rfe.a();
                                        return 0;
                                    }
                                    long position4 = yb4Var.getPosition();
                                    int length4 = (int) ((yb4Var.getLength() - yb4Var.getPosition()) - i9aVar.c);
                                    r88 r88Var7 = new r88(length4);
                                    yb4Var.readFully(r88Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        h9a h9aVar = (h9a) arrayList4.get(i35);
                                        r88Var7.N((int) (h9aVar.a - position4));
                                        r88Var7.O(i6);
                                        int o = r88Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = r88Var7.y(o, charset);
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
                                                throw u88.a("Invalid SEF name", null);
                                        }
                                        int i36 = h9aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List s3 = i9a.e.s(r88Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < s3.size(); i37++) {
                                                List s4 = i9a.d.s((CharSequence) s3.get(i37));
                                                if (s4.size() != 3) {
                                                    throw u88.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new jxa(Long.parseLong((String) s4.get(0)), 1 << (Integer.parseInt((String) s4.get(2)) - 1), Long.parseLong((String) s4.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw u88.a(null, e);
                                                }
                                            }
                                            this.j.add(new kxa(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            rfe.a();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    p31Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                r88 r88Var8 = new r88(8);
                                yb4Var.readFully(r88Var8.a, 0, 8);
                                i9aVar.c = r88Var8.o() + 8;
                                if (r88Var8.m() != 1397048916) {
                                    p31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = yb4Var.getPosition() - (i9aVar.c - 12);
                                    p31Var.a = position;
                                    i9aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = yb4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            p31Var.a = j19;
                            i3 = 1;
                            i9aVar.b = (byte) 1;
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
                    r88 r88Var9 = this.g;
                    if (i38 == 0) {
                        if (!yb4Var.g(r88Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        r88Var9.N(0);
                        this.p = r88Var9.C();
                        this.o = r88Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        yb4Var.readFully(r88Var9.a, 8, 8);
                        this.q += 8;
                        this.p = r88Var9.G();
                    } else if (j20 == 0) {
                        long length6 = yb4Var.getLength();
                        if (length6 == -1 && (lp7Var = (lp7) arrayDeque.peek()) != null) {
                            length6 = lp7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - yb4Var.getPosition()) + this.q;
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
                        long position5 = yb4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            r88Var2.K(8);
                            yb4Var.e(0, 8, r88Var2.a);
                            q01.a(r88Var2);
                            yb4Var.v(r88Var2.b);
                            yb4Var.t();
                        }
                        arrayDeque.push(new lp7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        wyh.q(i39 == 8);
                        wyh.q(this.p <= 2147483647L);
                        r88 r88Var10 = new r88((int) this.p);
                        System.arraycopy(r88Var9.a, 0, r88Var10.a, 0, 8);
                        this.r = r88Var10;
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

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        gj9 gj9Var;
        rxa a = ejg.a(yb4Var, false);
        if (a != null) {
            gj9Var = fv5.u(a);
        } else {
            yr4 yr4Var = fv5.b;
            gj9Var = gj9.e;
        }
        this.m = gj9Var;
        return a == null;
    }

    @Override // xb4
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
                i9a i9aVar = this.i;
                i9aVar.a.clear();
                i9aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (op7 op7Var : this.G) {
            f0f f0fVar = op7Var.b;
            int a = f0fVar.a(j2);
            if (a == -1) {
                a = f0fVar.b(j2);
            }
            op7Var.g = a;
            b5f b5fVar = op7Var.d;
            if (b5fVar != null) {
                b5fVar.b = false;
                b5fVar.c = 0;
            }
        }
    }

    @Override // xb4
    public final List e() {
        return this.m;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        if ((this.b & 16) == 0) {
            zb4Var = new tm4(zb4Var, this.a);
        }
        this.F = zb4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((au6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((au6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((au6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        on7 on7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        on7 on7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        on7 on7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        op7 op7Var;
        long j2;
        int i4;
        on7 on7Var4;
        et4 et4Var;
        int i5;
        int i6;
        op7 op7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        mn7 mn7Var;
        mn7 mn7Var2;
        mn7 mn7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((lp7) arrayDeque2.peek()).e != j) {
                break;
            }
            lp7 lp7Var = (lp7) arrayDeque2.pop();
            if (lp7Var.b == 1836019574) {
                lp7 u = lp7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    on7Var = q01.f(u);
                    if (this.A) {
                        on7Var.getClass();
                        mn7[] mn7VarArr = on7Var.a;
                        int length = mn7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                mn7Var2 = null;
                                break;
                            }
                            mn7 mn7Var4 = mn7VarArr[i13];
                            if (au6.class.isAssignableFrom(mn7Var4.getClass())) {
                                mn7Var2 = (mn7) au6.class.cast(mn7Var4);
                            }
                            mn7Var2 = null;
                            if (mn7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        au6 au6Var = (au6) mn7Var2;
                        if (au6Var != null && au6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = mn7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                mn7Var3 = null;
                                break;
                            }
                            mn7 mn7Var5 = mn7VarArr[i14];
                            if (au6.class.isAssignableFrom(mn7Var5.getClass())) {
                                mn7Var3 = (mn7) au6.class.cast(mn7Var5);
                            }
                            mn7Var3 = null;
                            if (mn7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        au6 au6Var2 = (au6) mn7Var3;
                        au6Var2.getClass();
                        ArrayList d = au6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = zt6.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (on7Var != null && (i12 & 64) != 0) {
                            mn7[] mn7VarArr2 = on7Var.a;
                            int length3 = mn7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    mn7Var = null;
                                    break;
                                }
                                mn7 mn7Var6 = mn7VarArr2[i16];
                                if (au6.class.isAssignableFrom(mn7Var6.getClass())) {
                                    mn7Var = (mn7) au6.class.cast(mn7Var6);
                                }
                                mn7Var = null;
                                if (mn7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            au6 au6Var3 = (au6) mn7Var;
                            if (au6Var3 != null) {
                                long G = new r88(au6Var3.b).G();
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
                    on7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                wz4 wz4Var = new wz4();
                mp7 v = lp7Var.v(1969517665);
                if (v != null) {
                    on7Var2 = q01.k(v, (i12 & 512) != 0 ? 1 : i);
                    wz4Var.b(on7Var2);
                } else {
                    on7Var2 = null;
                }
                mp7 v2 = lp7Var.v(1836476516);
                v2.getClass();
                mn7[] mn7VarArr3 = new mn7[1];
                mn7VarArr3[i] = q01.g(v2.e);
                on7 on7Var5 = new on7(mn7VarArr3);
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
                ArrayList j4 = q01.j(lp7Var, wz4Var, -9223372036854775807L, null, z2, z4, new ew4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    wyh.p("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    f0f f0fVar = (f0f) obj;
                    int i19 = f0fVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(f0fVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    f0f f0fVar2 = (f0f) obj2;
                    if (arrayList10.contains(Integer.valueOf(f0fVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(f0fVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = bwh.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    f0f f0fVar3 = (f0f) j4.get(i22);
                    on7 on7Var6 = on7Var2;
                    int i24 = f0fVar3.b;
                    long[] jArr2 = f0fVar3.f;
                    ArrayList arrayList11 = j4;
                    wze wzeVar = f0fVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        on7Var3 = on7Var5;
                    } else {
                        str = a;
                        boolean z6 = wzeVar.m;
                        et4 et4Var2 = wzeVar.g;
                        on7Var3 = on7Var5;
                        int i25 = wzeVar.l;
                        arrayList3 = arrayList8;
                        int i26 = wzeVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            e0f Z0 = this.F.Z0(i23, i26);
                            op7 op7Var3 = new op7(wzeVar, f0fVar3, Z0);
                            wz4 wz4Var2 = wz4Var;
                            long j6 = wzeVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = f0fVar3.i;
                            }
                            Z0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = et4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = f0fVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            dt4 a2 = et4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = et4Var2.f;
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
                            int[] iArr = f0fVar3.h;
                            boolean z7 = f0fVar3.j;
                            if (!xn7.m(et4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                op7Var = op7Var3;
                            } else {
                                int min = Math.min(z7 ? f0fVar3.b : iArr.length, 20);
                                wyh.q(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                op7Var = op7Var3;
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
                                        int i36 = f0fVar3.d[i35];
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
                                        kpe kpeVar = new kpe(j2);
                                        i4 = 1;
                                        mn7[] mn7VarArr4 = new mn7[1];
                                        mn7VarArr4[i] = kpeVar;
                                        on7Var4 = new on7(mn7VarArr4);
                                    } else {
                                        i4 = 1;
                                        on7Var4 = null;
                                    }
                                    wz4Var = wz4Var2;
                                    if (i26 == i4 && (i8 = wz4Var.a) != -1 && (i9 = wz4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    on7 on7Var7 = et4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    on7[] on7VarArr = new on7[4];
                                    on7VarArr[i] = !arrayList13.isEmpty() ? null : new on7(arrayList13);
                                    on7VarArr[1] = on7Var6;
                                    on7VarArr[2] = on7Var3;
                                    on7VarArr[3] = on7Var4;
                                    awh.f(i26, on7Var, a2, on7Var7, on7VarArr);
                                    a2.r = xn7.n(str);
                                    et4Var = new et4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || f5g.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((f0f) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        op7Var2 = op7Var;
                                        op7Var2.h = et4Var;
                                    } else {
                                        op7Var2 = op7Var;
                                        op7Var2.c.g(et4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(op7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    on7Var2 = on7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    on7Var5 = on7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            wz4Var = wz4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            on7 on7Var72 = et4Var2.m;
                            ArrayList arrayList132 = this.j;
                            on7[] on7VarArr2 = new on7[4];
                            on7VarArr2[i] = !arrayList132.isEmpty() ? null : new on7(arrayList132);
                            on7VarArr2[1] = on7Var6;
                            on7VarArr2[2] = on7Var3;
                            on7VarArr2[3] = on7Var4;
                            awh.f(i26, on7Var, a2, on7Var72, on7VarArr2);
                            a2.r = xn7.n(str);
                            et4Var = new et4(a2);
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
                            op7Var2 = op7Var;
                            op7Var2.h = et4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(op7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            on7Var2 = on7Var6;
                            a = str;
                            j4 = arrayList11;
                            on7Var5 = on7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    on7Var2 = on7Var6;
                    a = str;
                    j4 = arrayList11;
                    on7Var5 = on7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                op7[] op7VarArr = (op7[]) arrayList8.toArray(new op7[i]);
                this.G = op7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[op7VarArr.length][];
                    int[] iArr2 = new int[op7VarArr.length];
                    long[] jArr3 = new long[op7VarArr.length];
                    boolean[] zArr = new boolean[op7VarArr.length];
                    for (int i38 = 0; i38 < op7VarArr.length; i38++) {
                        jArr[i38] = new long[op7VarArr[i38].b.b];
                        jArr3[i38] = op7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < op7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < op7VarArr.length; i41++) {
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
                        f0f f0fVar4 = op7VarArr[i40].b;
                        op7[] op7VarArr2 = op7VarArr;
                        j3 += f0fVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = f0fVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        op7VarArr = op7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.z0();
                this.F.h1(new np7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((lp7) arrayDeque2.peek()).g.add(lp7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
