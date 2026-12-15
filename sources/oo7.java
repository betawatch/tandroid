// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class oo7 implements cb4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public eb4 F;
    public no7[] G;
    public long[][] H;
    public int I;
    public final wob a;
    public final int b;
    public final boolean c;
    public final v68 d;
    public final v68 e;
    public final v68 f;
    public final v68 g;
    public final ArrayDeque h;
    public final h8a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public li9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public v68 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public oo7(wob wobVar, int i) {
        this.a = wobVar;
        this.b = i;
        this.c = (i & 256) != 0;
        zu5 zu5Var = bv5.b;
        this.m = li9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new h8a();
        this.j = new ArrayList();
        this.g = new v68(16);
        this.h = new ArrayDeque();
        this.d = new v68(xqd.a);
        this.e = new v68(6);
        this.f = new v68();
        this.s = -1;
        this.F = eb4.v;
        this.G = new no7[0];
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
    
        throw y68.d("Atom size less than header length (unsupported).");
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
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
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
        v68 v68Var;
        char c2;
        char c3;
        no7[] no7VarArr;
        int i4;
        boolean z;
        lm7 lm7Var;
        boolean z2;
        boolean z3;
        ko7 ko7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                v68 v68Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = db4Var.getPosition() + j5;
                        v68 v68Var3 = this.r;
                        if (v68Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                e31Var.a = db4Var.getPosition() + j5;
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
                                db4Var.o((int) j5);
                            }
                        } else {
                            db4Var.readFully(v68Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                v68Var3.N(8);
                                int i7 = v68Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    v68Var3.O(4);
                                    while (true) {
                                        if (v68Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = v68Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((ko7) arrayDeque.peek()).f.add(new lo7(this.o, v68Var3));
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
                            long position3 = db4Var.getPosition();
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
                                    no7[] no7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= no7VarArr2.length) {
                                        break;
                                    }
                                    no7 no7Var = no7VarArr2[i9];
                                    int i13 = no7Var.g;
                                    icc iccVar = no7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == iccVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = iccVar.f[i13];
                                        if (no7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (no7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = iccVar.c[i13];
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
                            no7 no7Var2 = this.G[i8];
                            hcc hccVar = no7Var2.c;
                            icc iccVar2 = no7Var2.b;
                            zbc zbcVar = no7Var2.a;
                            int i16 = no7Var2.g;
                            long[] jArr2 = iccVar2.c;
                            int[] iArr = iccVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            rgc rgcVar = no7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                e31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = zbcVar.h;
                            int i18 = zbcVar.k;
                            is4 is4Var = zbcVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            db4Var.o((int) j16);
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
                                is4 is4Var2 = no7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        fr7.b(i17, v68Var2);
                                        hccVar.e(7, v68Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (is4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            v68Var2.K(4);
                                            db4Var.b(0, 4, v68Var2.a);
                                            db4Var.i();
                                            so7 so7Var = new so7();
                                            if (so7Var.a(v68Var2.m()) && !Objects.equals(is4Var2.t, so7Var.b)) {
                                                hs4 a = is4Var2.a();
                                                String str3 = so7Var.b;
                                                str3.getClass();
                                                a.s = wm7.n(str3);
                                                is4Var2 = new is4(a);
                                            }
                                            hccVar.g(is4Var2);
                                            no7Var2.h = null;
                                        } else if (ved.e(str2)) {
                                            hccVar.g(ved.h(db4Var, i17, is4Var2));
                                            no7Var2.h = null;
                                        }
                                    }
                                    if (rgcVar != null) {
                                        rgcVar.c(db4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = hccVar.f(db4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                v68 v68Var4 = this.e;
                                byte[] bArr = v68Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || xqd.e(is4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = xqd.e(is4Var);
                                            i = i18 + i2;
                                        }
                                        db4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        v68Var4.N(0);
                                        int m = v68Var4.m();
                                        if (m < 0) {
                                            throw y68.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        v68 v68Var5 = this.d;
                                        v68Var5.N(0);
                                        hccVar.e(4, v68Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            hccVar.e(i2, v68Var4);
                                            this.u += i2;
                                            if (xqd.d(bArr, i2, is4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = hccVar.f(db4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = iccVar2.f[i16];
                            int i24 = iccVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (rgcVar != null) {
                                rgcVar.b(hccVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == iccVar2.b) {
                                    rgcVar.a(hccVar, null);
                                }
                            } else {
                                hccVar.a(j17, i25, i23, 0, null);
                            }
                            no7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                vrb.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            icc iccVar3 = (icc) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = iccVar3.b;
                            long[] jArr3 = iccVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = iccVar3.c[i27];
                                if (db4Var.getPosition() != j18) {
                                    e31Var.a = j18;
                                    return 1;
                                }
                                int i29 = iccVar3.d[this.D];
                                v68Var2.K(i29);
                                db4Var.readFully(v68Var2.a, 0, i29);
                                String y = v68Var2.y(Math.min(v68Var2.H(), v68Var2.a()), StandardCharsets.UTF_8);
                                long i0 = smc.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new fl1(i0, i30 < iccVar3.b ? smc.i0(jArr3[i30]) : smc.i0(iccVar3.i), false, new n56(null, y)));
                                this.D++;
                                return 0;
                            }
                            no7[] no7VarArr3 = this.G;
                            int length = no7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                no7 no7Var3 = no7VarArr3[i31];
                                if (no7Var3.a.l == iccVar3.a.a) {
                                    is4 is4Var3 = no7Var3.h;
                                    is4Var3.getClass();
                                    nm7 nm7Var = is4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (nm7Var != null) {
                                        z = z4;
                                        yu5 p = bv5.p();
                                        lm7[] lm7VarArr = nm7Var.a;
                                        int length2 = lm7VarArr.length;
                                        while (i5 < length2) {
                                            lm7 lm7Var2 = lm7VarArr[i5];
                                            no7[] no7VarArr4 = no7VarArr3;
                                            int i32 = length;
                                            if (lm7.class.isAssignableFrom(lm7Var2.getClass())) {
                                                lm7Var = (lm7) lm7.class.cast(lm7Var2);
                                            }
                                            lm7Var = null;
                                            if (lm7Var != null) {
                                                p.c(lm7Var);
                                            }
                                            i5++;
                                            no7VarArr3 = no7VarArr4;
                                            length = i32;
                                        }
                                        no7VarArr = no7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        no7VarArr = no7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    hs4 a2 = is4Var3.a();
                                    a2.l = new nm7(arrayList3);
                                    is4 is4Var4 = new is4(a2);
                                    String str4 = is4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || ved.e(str4)) {
                                        no7Var3.h = is4Var4;
                                    } else {
                                        no7Var3.c.g(is4Var4);
                                        no7Var3.h = null;
                                    }
                                } else {
                                    no7VarArr = no7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                no7VarArr3 = no7VarArr;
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
                        h8a h8aVar = this.i;
                        ArrayList arrayList4 = h8aVar.a;
                        byte b2 = h8aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = db4Var.getLength();
                                    int i33 = h8aVar.c - 20;
                                    v68 v68Var6 = new v68(i33);
                                    db4Var.readFully(v68Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        v68Var6.O(2);
                                        short q = v68Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            v68Var = v68Var6;
                                            arrayList4.add(new g8a((length3 - h8aVar.c) - v68Var6.o(), v68Var.o()));
                                        } else {
                                            v68Var6.O(8);
                                            v68Var = v68Var6;
                                        }
                                        i34++;
                                        v68Var6 = v68Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        e31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        h8aVar.b = (byte) 3;
                                        j4 = ((g8a) arrayList4.get(0)).a;
                                        e31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        vrb.a();
                                        return 0;
                                    }
                                    long position4 = db4Var.getPosition();
                                    int length4 = (int) ((db4Var.getLength() - db4Var.getPosition()) - h8aVar.c);
                                    v68 v68Var7 = new v68(length4);
                                    db4Var.readFully(v68Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        g8a g8aVar = (g8a) arrayList4.get(i35);
                                        v68Var7.N((int) (g8aVar.a - position4));
                                        v68Var7.O(i6);
                                        int o = v68Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = v68Var7.y(o, charset);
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
                                                throw y68.a("Invalid SEF name", null);
                                        }
                                        int i36 = g8aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List H = h8a.e.H(v68Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < H.size(); i37++) {
                                                List H2 = h8a.d.H((CharSequence) H.get(i37));
                                                if (H2.size() != 3) {
                                                    throw y68.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new exa(Long.parseLong((String) H2.get(0)), 1 << (Integer.parseInt((String) H2.get(2)) - 1), Long.parseLong((String) H2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw y68.a(null, e);
                                                }
                                            }
                                            this.j.add(new fxa(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            vrb.a();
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
                                v68 v68Var8 = new v68(8);
                                db4Var.readFully(v68Var8.a, 0, 8);
                                h8aVar.c = v68Var8.o() + 8;
                                if (v68Var8.m() != 1397048916) {
                                    e31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = db4Var.getPosition() - (h8aVar.c - 12);
                                    e31Var.a = position;
                                    h8aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = db4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            e31Var.a = j19;
                            i3 = 1;
                            h8aVar.b = (byte) 1;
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
                    v68 v68Var9 = this.g;
                    if (i38 == 0) {
                        if (!db4Var.d(v68Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        v68Var9.N(0);
                        this.p = v68Var9.C();
                        this.o = v68Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        db4Var.readFully(v68Var9.a, 8, 8);
                        this.q += 8;
                        this.p = v68Var9.G();
                    } else if (j20 == 0) {
                        long length6 = db4Var.getLength();
                        if (length6 == -1 && (ko7Var = (ko7) arrayDeque.peek()) != null) {
                            length6 = ko7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - db4Var.getPosition()) + this.q;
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
                        long position5 = db4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            v68Var2.K(8);
                            db4Var.b(0, 8, v68Var2.a);
                            i01.a(v68Var2);
                            db4Var.o(v68Var2.b);
                            db4Var.i();
                        }
                        arrayDeque.push(new ko7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        o7f.p(i39 == 8);
                        o7f.p(this.p <= 2147483647L);
                        v68 v68Var10 = new v68((int) this.p);
                        System.arraycopy(v68Var9.a, 0, v68Var10.a, 0, 8);
                        this.r = v68Var10;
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

    @Override // cb4
    public final boolean c(db4 db4Var) {
        li9 li9Var;
        nxa a = xsd.a(db4Var, false);
        if (a != null) {
            li9Var = bv5.u(a);
        } else {
            zu5 zu5Var = bv5.b;
            li9Var = li9.e;
        }
        this.m = li9Var;
        return a == null;
    }

    @Override // cb4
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
                h8a h8aVar = this.i;
                h8aVar.a.clear();
                h8aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (no7 no7Var : this.G) {
            icc iccVar = no7Var.b;
            int a = iccVar.a(j2);
            if (a == -1) {
                a = iccVar.b(j2);
            }
            no7Var.g = a;
            rgc rgcVar = no7Var.d;
            if (rgcVar != null) {
                rgcVar.b = false;
                rgcVar.c = 0;
            }
        }
    }

    @Override // cb4
    public final List e() {
        return this.m;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        if ((this.b & 16) == 0) {
            eb4Var = new wl4(eb4Var, this.a);
        }
        this.F = eb4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((ss6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((ss6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((ss6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        nm7 nm7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        nm7 nm7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        nm7 nm7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        no7 no7Var;
        long j2;
        int i4;
        nm7 nm7Var4;
        is4 is4Var;
        int i5;
        int i6;
        no7 no7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        lm7 lm7Var;
        lm7 lm7Var2;
        lm7 lm7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((ko7) arrayDeque2.peek()).e != j) {
                break;
            }
            ko7 ko7Var = (ko7) arrayDeque2.pop();
            if (ko7Var.b == 1836019574) {
                ko7 u = ko7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    nm7Var = i01.f(u);
                    if (this.A) {
                        nm7Var.getClass();
                        lm7[] lm7VarArr = nm7Var.a;
                        int length = lm7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                lm7Var2 = null;
                                break;
                            }
                            lm7 lm7Var4 = lm7VarArr[i13];
                            if (ss6.class.isAssignableFrom(lm7Var4.getClass())) {
                                lm7Var2 = (lm7) ss6.class.cast(lm7Var4);
                            }
                            lm7Var2 = null;
                            if (lm7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        ss6 ss6Var = (ss6) lm7Var2;
                        if (ss6Var != null && ss6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = lm7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                lm7Var3 = null;
                                break;
                            }
                            lm7 lm7Var5 = lm7VarArr[i14];
                            if (ss6.class.isAssignableFrom(lm7Var5.getClass())) {
                                lm7Var3 = (lm7) ss6.class.cast(lm7Var5);
                            }
                            lm7Var3 = null;
                            if (lm7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        ss6 ss6Var2 = (ss6) lm7Var3;
                        ss6Var2.getClass();
                        ArrayList d = ss6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = jo4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (nm7Var != null && (i12 & 64) != 0) {
                            lm7[] lm7VarArr2 = nm7Var.a;
                            int length3 = lm7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    lm7Var = null;
                                    break;
                                }
                                lm7 lm7Var6 = lm7VarArr2[i16];
                                if (ss6.class.isAssignableFrom(lm7Var6.getClass())) {
                                    lm7Var = (lm7) ss6.class.cast(lm7Var6);
                                }
                                lm7Var = null;
                                if (lm7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            ss6 ss6Var3 = (ss6) lm7Var;
                            if (ss6Var3 != null) {
                                long G = new v68(ss6Var3.b).G();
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
                    nm7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                wy4 wy4Var = new wy4();
                lo7 v = ko7Var.v(1969517665);
                if (v != null) {
                    nm7Var2 = i01.k(v, (i12 & 512) != 0 ? 1 : i);
                    wy4Var.b(nm7Var2);
                } else {
                    nm7Var2 = null;
                }
                lo7 v2 = ko7Var.v(1836476516);
                v2.getClass();
                lm7[] lm7VarArr3 = new lm7[1];
                lm7VarArr3[i] = i01.g(v2.e);
                nm7 nm7Var5 = new nm7(lm7VarArr3);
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
                ArrayList j4 = i01.j(ko7Var, wy4Var, -9223372036854775807L, null, z2, z4, new ev4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    o7f.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    icc iccVar = (icc) obj;
                    int i19 = iccVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(iccVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    icc iccVar2 = (icc) obj2;
                    if (arrayList10.contains(Integer.valueOf(iccVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(iccVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = l5f.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    icc iccVar3 = (icc) j4.get(i22);
                    nm7 nm7Var6 = nm7Var2;
                    int i24 = iccVar3.b;
                    long[] jArr2 = iccVar3.f;
                    ArrayList arrayList11 = j4;
                    zbc zbcVar = iccVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        nm7Var3 = nm7Var5;
                    } else {
                        str = a;
                        boolean z6 = zbcVar.m;
                        is4 is4Var2 = zbcVar.g;
                        nm7Var3 = nm7Var5;
                        int i25 = zbcVar.l;
                        arrayList3 = arrayList8;
                        int i26 = zbcVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            hcc m0 = this.F.m0(i23, i26);
                            no7 no7Var3 = new no7(zbcVar, iccVar3, m0);
                            wy4 wy4Var2 = wy4Var;
                            long j6 = zbcVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = iccVar3.i;
                            }
                            m0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = is4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = iccVar3.e;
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
                            int[] iArr = iccVar3.h;
                            boolean z7 = iccVar3.j;
                            if (!wm7.m(is4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                no7Var = no7Var3;
                            } else {
                                int min = Math.min(z7 ? iccVar3.b : iArr.length, 20);
                                o7f.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                no7Var = no7Var3;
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
                                        int i36 = iccVar3.d[i35];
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
                                        w1c w1cVar = new w1c(j2);
                                        i4 = 1;
                                        lm7[] lm7VarArr4 = new lm7[1];
                                        lm7VarArr4[i] = w1cVar;
                                        nm7Var4 = new nm7(lm7VarArr4);
                                    } else {
                                        i4 = 1;
                                        nm7Var4 = null;
                                    }
                                    wy4Var = wy4Var2;
                                    if (i26 == i4 && (i8 = wy4Var.a) != -1 && (i9 = wy4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    nm7 nm7Var7 = is4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    nm7[] nm7VarArr = new nm7[4];
                                    nm7VarArr[i] = !arrayList13.isEmpty() ? null : new nm7(arrayList13);
                                    nm7VarArr[1] = nm7Var6;
                                    nm7VarArr[2] = nm7Var3;
                                    nm7VarArr[3] = nm7Var4;
                                    k5f.f(i26, nm7Var, a2, nm7Var7, nm7VarArr);
                                    a2.r = wm7.n(str);
                                    is4Var = new is4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || ved.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((icc) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        no7Var2 = no7Var;
                                        no7Var2.h = is4Var;
                                    } else {
                                        no7Var2 = no7Var;
                                        no7Var2.c.g(is4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(no7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    nm7Var2 = nm7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    nm7Var5 = nm7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            wy4Var = wy4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            nm7 nm7Var72 = is4Var2.m;
                            ArrayList arrayList132 = this.j;
                            nm7[] nm7VarArr2 = new nm7[4];
                            nm7VarArr2[i] = !arrayList132.isEmpty() ? null : new nm7(arrayList132);
                            nm7VarArr2[1] = nm7Var6;
                            nm7VarArr2[2] = nm7Var3;
                            nm7VarArr2[3] = nm7Var4;
                            k5f.f(i26, nm7Var, a2, nm7Var72, nm7VarArr2);
                            a2.r = wm7.n(str);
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
                            no7Var2 = no7Var;
                            no7Var2.h = is4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(no7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            nm7Var2 = nm7Var6;
                            a = str;
                            j4 = arrayList11;
                            nm7Var5 = nm7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    nm7Var2 = nm7Var6;
                    a = str;
                    j4 = arrayList11;
                    nm7Var5 = nm7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                no7[] no7VarArr = (no7[]) arrayList8.toArray(new no7[i]);
                this.G = no7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[no7VarArr.length][];
                    int[] iArr2 = new int[no7VarArr.length];
                    long[] jArr3 = new long[no7VarArr.length];
                    boolean[] zArr = new boolean[no7VarArr.length];
                    for (int i38 = 0; i38 < no7VarArr.length; i38++) {
                        jArr[i38] = new long[no7VarArr[i38].b.b];
                        jArr3[i38] = no7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < no7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < no7VarArr.length; i41++) {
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
                        icc iccVar4 = no7VarArr[i40].b;
                        no7[] no7VarArr2 = no7VarArr;
                        j3 += iccVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = iccVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        no7VarArr = no7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.C();
                this.F.w0(new mo7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((ko7) arrayDeque2.peek()).g.add(ko7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }
}
