// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nv7 implements mf4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public of4 F;
    public mv7[] G;
    public long[][] H;
    public int I;
    public final syb a;
    public final int b;
    public final boolean c;
    public final te8 d;
    public final te8 e;
    public final te8 f;
    public final te8 g;
    public final ArrayDeque h;
    public final hha i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public tq9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public te8 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public nv7(syb sybVar, int i) {
        this.a = sybVar;
        this.b = i;
        this.c = (i & 256) != 0;
        vv4 vv4Var = t06.b;
        this.m = tq9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new hha();
        this.j = new ArrayList();
        this.g = new te8(16);
        this.h = new ArrayDeque();
        this.d = new te8(rnf.a);
        this.e = new te8(6);
        this.f = new te8();
        this.s = -1;
        this.F = of4.v;
        this.G = new mv7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof rm1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw we8.d("Atom size less than header length (unsupported).");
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
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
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
        te8 te8Var;
        char c2;
        char c3;
        mv7[] mv7VarArr;
        int i4;
        boolean z;
        kt7 kt7Var;
        boolean z2;
        boolean z3;
        jv7 jv7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                te8 te8Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = nf4Var.getPosition() + j5;
                        te8 te8Var3 = this.r;
                        if (te8Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                q41Var.a = nf4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    q41Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                nf4Var.u((int) j5);
                            }
                        } else {
                            nf4Var.readFully(te8Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                te8Var3.N(8);
                                int i7 = te8Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    te8Var3.O(4);
                                    while (true) {
                                        if (te8Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = te8Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((jv7) arrayDeque.peek()).f.add(new kv7(this.o, te8Var3));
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
                            long position3 = nf4Var.getPosition();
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
                                    mv7[] mv7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= mv7VarArr2.length) {
                                        break;
                                    }
                                    mv7 mv7Var = mv7VarArr2[i9];
                                    int i13 = mv7Var.g;
                                    a6e a6eVar = mv7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == a6eVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = a6eVar.f[i13];
                                        if (mv7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (mv7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = a6eVar.c[i13];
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
                            mv7 mv7Var2 = this.G[i8];
                            z5e z5eVar = mv7Var2.c;
                            a6e a6eVar2 = mv7Var2.b;
                            r5e r5eVar = mv7Var2.a;
                            int i16 = mv7Var2.g;
                            long[] jArr2 = a6eVar2.c;
                            int[] iArr = a6eVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            qae qaeVar = mv7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                q41Var.a = j15;
                                return 1;
                            }
                            boolean z9 = r5eVar.h;
                            int i18 = r5eVar.k;
                            cx4 cx4Var = r5eVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            nf4Var.u((int) j16);
                            String str = cx4Var.t;
                            String str2 = cx4Var.t;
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
                                cx4 cx4Var2 = mv7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        qy7.b(i17, te8Var2);
                                        z5eVar.e(7, te8Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (cx4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            te8Var2.K(4);
                                            nf4Var.b(0, 4, te8Var2.a);
                                            nf4Var.s();
                                            vv7 vv7Var = new vv7();
                                            if (vv7Var.a(te8Var2.m()) && !Objects.equals(cx4Var2.t, vv7Var.b)) {
                                                bx4 a = cx4Var2.a();
                                                String str3 = vv7Var.b;
                                                str3.getClass();
                                                a.s = vt7.n(str3);
                                                cx4Var2 = new cx4(a);
                                            }
                                            z5eVar.g(cx4Var2);
                                            mv7Var2.h = null;
                                        } else if (bbf.e(str2)) {
                                            z5eVar.g(bbf.h(nf4Var, i17, cx4Var2));
                                            mv7Var2.h = null;
                                        }
                                    }
                                    if (qaeVar != null) {
                                        qaeVar.c(nf4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = z5eVar.f(nf4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                te8 te8Var4 = this.e;
                                byte[] bArr = te8Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || rnf.e(cx4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = rnf.e(cx4Var);
                                            i = i18 + i2;
                                        }
                                        nf4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        te8Var4.N(0);
                                        int m = te8Var4.m();
                                        if (m < 0) {
                                            throw we8.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        te8 te8Var5 = this.d;
                                        te8Var5.N(0);
                                        z5eVar.e(4, te8Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            z5eVar.e(i2, te8Var4);
                                            this.u += i2;
                                            if (rnf.d(bArr, i2, cx4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = z5eVar.f(nf4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = a6eVar2.f[i16];
                            int i24 = a6eVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (qaeVar != null) {
                                qaeVar.b(z5eVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == a6eVar2.b) {
                                    qaeVar.a(z5eVar, null);
                                }
                            } else {
                                z5eVar.a(j17, i25, i23, 0, null);
                            }
                            mv7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                dld.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            a6e a6eVar3 = (a6e) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = a6eVar3.b;
                            long[] jArr3 = a6eVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = a6eVar3.c[i27];
                                if (nf4Var.getPosition() != j18) {
                                    q41Var.a = j18;
                                    return 1;
                                }
                                int i29 = a6eVar3.d[this.D];
                                te8Var2.K(i29);
                                nf4Var.readFully(te8Var2.a, 0, i29);
                                String y = te8Var2.y(Math.min(te8Var2.H(), te8Var2.a()), StandardCharsets.UTF_8);
                                long n0 = ghe.n0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new tm1(n0, i30 < a6eVar3.b ? ghe.n0(jArr3[i30]) : ghe.n0(a6eVar3.i), false, new sb6(null, y)));
                                this.D++;
                                return 0;
                            }
                            mv7[] mv7VarArr3 = this.G;
                            int length = mv7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                mv7 mv7Var3 = mv7VarArr3[i31];
                                if (mv7Var3.a.l == a6eVar3.a.a) {
                                    cx4 cx4Var3 = mv7Var3.h;
                                    cx4Var3.getClass();
                                    mt7 mt7Var = cx4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (mt7Var != null) {
                                        z = z4;
                                        r06 p = t06.p();
                                        kt7[] kt7VarArr = mt7Var.a;
                                        int length2 = kt7VarArr.length;
                                        while (i5 < length2) {
                                            kt7 kt7Var2 = kt7VarArr[i5];
                                            mv7[] mv7VarArr4 = mv7VarArr3;
                                            int i32 = length;
                                            if (kt7.class.isAssignableFrom(kt7Var2.getClass())) {
                                                kt7Var = (kt7) kt7.class.cast(kt7Var2);
                                            }
                                            kt7Var = null;
                                            if (kt7Var != null) {
                                                p.c(kt7Var);
                                            }
                                            i5++;
                                            mv7VarArr3 = mv7VarArr4;
                                            length = i32;
                                        }
                                        mv7VarArr = mv7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.g());
                                    } else {
                                        mv7VarArr = mv7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    bx4 a2 = cx4Var3.a();
                                    a2.l = new mt7(arrayList3);
                                    cx4 cx4Var4 = new cx4(a2);
                                    String str4 = cx4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || bbf.e(str4)) {
                                        mv7Var3.h = cx4Var4;
                                    } else {
                                        mv7Var3.c.g(cx4Var4);
                                        mv7Var3.h = null;
                                    }
                                } else {
                                    mv7VarArr = mv7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                mv7VarArr3 = mv7VarArr;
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
                        hha hhaVar = this.i;
                        ArrayList arrayList4 = hhaVar.a;
                        byte b2 = hhaVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = nf4Var.getLength();
                                    int i33 = hhaVar.c - 20;
                                    te8 te8Var6 = new te8(i33);
                                    nf4Var.readFully(te8Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        te8Var6.O(2);
                                        short q = te8Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            te8Var = te8Var6;
                                            arrayList4.add(new gha((length3 - hhaVar.c) - te8Var6.o(), te8Var.o()));
                                        } else {
                                            te8Var6.O(8);
                                            te8Var = te8Var6;
                                        }
                                        i34++;
                                        te8Var6 = te8Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        q41Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        hhaVar.b = (byte) 3;
                                        j4 = ((gha) arrayList4.get(0)).a;
                                        q41Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        dld.a();
                                        return 0;
                                    }
                                    long position4 = nf4Var.getPosition();
                                    int length4 = (int) ((nf4Var.getLength() - nf4Var.getPosition()) - hhaVar.c);
                                    te8 te8Var7 = new te8(length4);
                                    nf4Var.readFully(te8Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        gha ghaVar = (gha) arrayList4.get(i35);
                                        te8Var7.N((int) (ghaVar.a - position4));
                                        te8Var7.O(i6);
                                        int o = te8Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = te8Var7.y(o, charset);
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
                                                throw we8.a("Invalid SEF name", null);
                                        }
                                        int i36 = ghaVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List D = hha.e.D(te8Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < D.size(); i37++) {
                                                List D2 = hha.d.D((CharSequence) D.get(i37));
                                                if (D2.size() != 3) {
                                                    throw we8.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new q6b(Long.parseLong((String) D2.get(0)), 1 << (Integer.parseInt((String) D2.get(2)) - 1), Long.parseLong((String) D2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw we8.a(null, e);
                                                }
                                            }
                                            this.j.add(new r6b(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            dld.a();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    q41Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                te8 te8Var8 = new te8(8);
                                nf4Var.readFully(te8Var8.a, 0, 8);
                                hhaVar.c = te8Var8.o() + 8;
                                if (te8Var8.m() != 1397048916) {
                                    q41Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = nf4Var.getPosition() - (hhaVar.c - 12);
                                    q41Var.a = position;
                                    hhaVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = nf4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            q41Var.a = j19;
                            i3 = 1;
                            hhaVar.b = (byte) 1;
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
                    te8 te8Var9 = this.g;
                    if (i38 == 0) {
                        if (!nf4Var.d(te8Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        te8Var9.N(0);
                        this.p = te8Var9.C();
                        this.o = te8Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        nf4Var.readFully(te8Var9.a, 8, 8);
                        this.q += 8;
                        this.p = te8Var9.G();
                    } else if (j20 == 0) {
                        long length6 = nf4Var.getLength();
                        if (length6 == -1 && (jv7Var = (jv7) arrayDeque.peek()) != null) {
                            length6 = jv7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - nf4Var.getPosition()) + this.q;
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
                        long position5 = nf4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            te8Var2.K(8);
                            nf4Var.b(0, 8, te8Var2.a);
                            r11.a(te8Var2);
                            nf4Var.u(te8Var2.b);
                            nf4Var.s();
                        }
                        arrayDeque.push(new jv7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        i4h.q(i39 == 8);
                        i4h.q(this.p <= 2147483647L);
                        te8 te8Var10 = new te8((int) this.p);
                        System.arraycopy(te8Var9.a, 0, te8Var10.a, 0, 8);
                        this.r = te8Var10;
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

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        tq9 tq9Var;
        y6b a = epf.a(nf4Var, false);
        if (a != null) {
            tq9Var = t06.u(a);
        } else {
            vv4 vv4Var = t06.b;
            tq9Var = tq9.e;
        }
        this.m = tq9Var;
        return a == null;
    }

    @Override // mf4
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
                hha hhaVar = this.i;
                hhaVar.a.clear();
                hhaVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (mv7 mv7Var : this.G) {
            a6e a6eVar = mv7Var.b;
            int a = a6eVar.a(j2);
            if (a == -1) {
                a = a6eVar.b(j2);
            }
            mv7Var.g = a;
            qae qaeVar = mv7Var.d;
            if (qaeVar != null) {
                qaeVar.b = false;
                qaeVar.c = 0;
            }
        }
    }

    @Override // mf4
    public final List e() {
        return this.m;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        if ((this.b & 16) == 0) {
            of4Var = new mq4(of4Var, this.a);
        }
        this.F = of4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((rz6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((rz6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((rz6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        mt7 mt7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        mt7 mt7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        mt7 mt7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        mv7 mv7Var;
        long j2;
        int i4;
        mt7 mt7Var4;
        cx4 cx4Var;
        int i5;
        int i6;
        mv7 mv7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        kt7 kt7Var;
        kt7 kt7Var2;
        kt7 kt7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((jv7) arrayDeque2.peek()).e != j) {
                break;
            }
            jv7 jv7Var = (jv7) arrayDeque2.pop();
            if (jv7Var.b == 1836019574) {
                jv7 u = jv7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    mt7Var = r11.f(u);
                    if (this.A) {
                        mt7Var.getClass();
                        kt7[] kt7VarArr = mt7Var.a;
                        int length = kt7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                kt7Var2 = null;
                                break;
                            }
                            kt7 kt7Var4 = kt7VarArr[i13];
                            if (rz6.class.isAssignableFrom(kt7Var4.getClass())) {
                                kt7Var2 = (kt7) rz6.class.cast(kt7Var4);
                            }
                            kt7Var2 = null;
                            if (kt7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        rz6 rz6Var = (rz6) kt7Var2;
                        if (rz6Var != null && rz6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = kt7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                kt7Var3 = null;
                                break;
                            }
                            kt7 kt7Var5 = kt7VarArr[i14];
                            if (rz6.class.isAssignableFrom(kt7Var5.getClass())) {
                                kt7Var3 = (kt7) rz6.class.cast(kt7Var5);
                            }
                            kt7Var3 = null;
                            if (kt7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        rz6 rz6Var2 = (rz6) kt7Var3;
                        rz6Var2.getClass();
                        ArrayList d = rz6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = qz6.f(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (mt7Var != null && (i12 & 64) != 0) {
                            kt7[] kt7VarArr2 = mt7Var.a;
                            int length3 = kt7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    kt7Var = null;
                                    break;
                                }
                                kt7 kt7Var6 = kt7VarArr2[i16];
                                if (rz6.class.isAssignableFrom(kt7Var6.getClass())) {
                                    kt7Var = (kt7) rz6.class.cast(kt7Var6);
                                }
                                kt7Var = null;
                                if (kt7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            rz6 rz6Var3 = (rz6) kt7Var;
                            if (rz6Var3 != null) {
                                long G = new te8(rz6Var3.b).G();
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
                    mt7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                w35 w35Var = new w35();
                kv7 v = jv7Var.v(1969517665);
                if (v != null) {
                    mt7Var2 = r11.k(v, (i12 & 512) != 0 ? 1 : i);
                    w35Var.b(mt7Var2);
                } else {
                    mt7Var2 = null;
                }
                kv7 v2 = jv7Var.v(1836476516);
                v2.getClass();
                kt7[] kt7VarArr3 = new kt7[1];
                kt7VarArr3[i] = r11.g(v2.e);
                mt7 mt7Var5 = new mt7(kt7VarArr3);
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
                ArrayList j4 = r11.j(jv7Var, w35Var, -9223372036854775807L, null, z2, z4, new d05(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    i4h.p("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    a6e a6eVar = (a6e) obj;
                    int i19 = a6eVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(a6eVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    a6e a6eVar2 = (a6e) obj2;
                    if (arrayList10.contains(Integer.valueOf(a6eVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(a6eVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = u1h.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    a6e a6eVar3 = (a6e) j4.get(i22);
                    mt7 mt7Var6 = mt7Var2;
                    int i24 = a6eVar3.b;
                    long[] jArr2 = a6eVar3.f;
                    ArrayList arrayList11 = j4;
                    r5e r5eVar = a6eVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        mt7Var3 = mt7Var5;
                    } else {
                        str = a;
                        boolean z6 = r5eVar.m;
                        cx4 cx4Var2 = r5eVar.g;
                        mt7Var3 = mt7Var5;
                        int i25 = r5eVar.l;
                        arrayList3 = arrayList8;
                        int i26 = r5eVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            z5e E0 = this.F.E0(i23, i26);
                            mv7 mv7Var3 = new mv7(r5eVar, a6eVar3, E0);
                            w35 w35Var2 = w35Var;
                            long j6 = r5eVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = a6eVar3.i;
                            }
                            E0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = cx4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = a6eVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            bx4 a2 = cx4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = cx4Var2.f;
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
                            int[] iArr = a6eVar3.h;
                            boolean z7 = a6eVar3.j;
                            if (!vt7.m(cx4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                mv7Var = mv7Var3;
                            } else {
                                int min = Math.min(z7 ? a6eVar3.b : iArr.length, 20);
                                i4h.q(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                mv7Var = mv7Var3;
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
                                        int i36 = a6eVar3.d[i35];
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
                                        hvd hvdVar = new hvd(j2);
                                        i4 = 1;
                                        kt7[] kt7VarArr4 = new kt7[1];
                                        kt7VarArr4[i] = hvdVar;
                                        mt7Var4 = new mt7(kt7VarArr4);
                                    } else {
                                        i4 = 1;
                                        mt7Var4 = null;
                                    }
                                    w35Var = w35Var2;
                                    if (i26 == i4 && (i8 = w35Var.a) != -1 && (i9 = w35Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    mt7 mt7Var7 = cx4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    mt7[] mt7VarArr = new mt7[4];
                                    mt7VarArr[i] = !arrayList13.isEmpty() ? null : new mt7(arrayList13);
                                    mt7VarArr[1] = mt7Var6;
                                    mt7VarArr[2] = mt7Var3;
                                    mt7VarArr[3] = mt7Var4;
                                    r1h.f(i26, mt7Var, a2, mt7Var7, mt7VarArr);
                                    a2.r = vt7.n(str);
                                    cx4Var = new cx4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || bbf.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((a6e) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        mv7Var2 = mv7Var;
                                        mv7Var2.h = cx4Var;
                                    } else {
                                        mv7Var2 = mv7Var;
                                        mv7Var2.c.g(cx4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(mv7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    mt7Var2 = mt7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    mt7Var5 = mt7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            w35Var = w35Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            mt7 mt7Var72 = cx4Var2.m;
                            ArrayList arrayList132 = this.j;
                            mt7[] mt7VarArr2 = new mt7[4];
                            mt7VarArr2[i] = !arrayList132.isEmpty() ? null : new mt7(arrayList132);
                            mt7VarArr2[1] = mt7Var6;
                            mt7VarArr2[2] = mt7Var3;
                            mt7VarArr2[3] = mt7Var4;
                            r1h.f(i26, mt7Var, a2, mt7Var72, mt7VarArr2);
                            a2.r = vt7.n(str);
                            cx4Var = new cx4(a2);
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
                            mv7Var2 = mv7Var;
                            mv7Var2.h = cx4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(mv7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            mt7Var2 = mt7Var6;
                            a = str;
                            j4 = arrayList11;
                            mt7Var5 = mt7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    mt7Var2 = mt7Var6;
                    a = str;
                    j4 = arrayList11;
                    mt7Var5 = mt7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                mv7[] mv7VarArr = (mv7[]) arrayList8.toArray(new mv7[i]);
                this.G = mv7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[mv7VarArr.length][];
                    int[] iArr2 = new int[mv7VarArr.length];
                    long[] jArr3 = new long[mv7VarArr.length];
                    boolean[] zArr = new boolean[mv7VarArr.length];
                    for (int i38 = 0; i38 < mv7VarArr.length; i38++) {
                        jArr[i38] = new long[mv7VarArr[i38].b.b];
                        jArr3[i38] = mv7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < mv7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < mv7VarArr.length; i41++) {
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
                        a6e a6eVar4 = mv7VarArr[i40].b;
                        mv7[] mv7VarArr2 = mv7VarArr;
                        j3 += a6eVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = a6eVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        mv7VarArr = mv7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.S();
                this.F.F0(new lv7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((jv7) arrayDeque2.peek()).g.add(jv7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }
}
