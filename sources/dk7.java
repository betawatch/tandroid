// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class dk7 implements h94 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public j94 F;
    public ck7[] G;
    public long[][] H;
    public int I;
    public final qhb a;
    public final int b;
    public final boolean c;
    public final n08 d;
    public final n08 e;
    public final n08 f;
    public final n08 g;
    public final ArrayDeque h;
    public final z1a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public bc9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public n08 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public dk7(qhb qhbVar, int i) {
        this.a = qhbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        iq5 iq5Var = kq5.b;
        this.m = bc9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new z1a();
        this.j = new ArrayList();
        this.g = new n08(16);
        this.h = new ArrayDeque();
        this.d = new n08(bjd.a);
        this.e = new n08(6);
        this.f = new n08();
        this.s = -1;
        this.F = j94.v;
        this.G = new ck7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof rk1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw q08.d("Atom size less than header length (unsupported).");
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
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(i94 i94Var, v21 v21Var) {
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
        n08 n08Var;
        char c2;
        char c3;
        ck7[] ck7VarArr;
        int i4;
        boolean z;
        wh7 wh7Var;
        boolean z2;
        boolean z3;
        zj7 zj7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                n08 n08Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = i94Var.getPosition() + j5;
                        n08 n08Var3 = this.r;
                        if (n08Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                v21Var.a = i94Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    v21Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                i94Var.i((int) j5);
                            }
                        } else {
                            i94Var.readFully(n08Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                n08Var3.N(8);
                                int i7 = n08Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    n08Var3.O(4);
                                    while (true) {
                                        if (n08Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = n08Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((zj7) arrayDeque.peek()).f.add(new ak7(this.o, n08Var3));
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
                            long position3 = i94Var.getPosition();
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
                                    ck7[] ck7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= ck7VarArr2.length) {
                                        break;
                                    }
                                    ck7 ck7Var = ck7VarArr2[i9];
                                    int i13 = ck7Var.g;
                                    z4c z4cVar = ck7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == z4cVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = z4cVar.f[i13];
                                        if (ck7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (ck7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = z4cVar.c[i13];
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
                            ck7 ck7Var2 = this.G[i8];
                            y4c y4cVar = ck7Var2.c;
                            z4c z4cVar2 = ck7Var2.b;
                            q4c q4cVar = ck7Var2.a;
                            int i16 = ck7Var2.g;
                            long[] jArr2 = z4cVar2.c;
                            int[] iArr = z4cVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            h9c h9cVar = ck7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                v21Var.a = j15;
                                return 1;
                            }
                            boolean z9 = q4cVar.h;
                            int i18 = q4cVar.k;
                            np4 np4Var = q4cVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            i94Var.i((int) j16);
                            String str = np4Var.t;
                            String str2 = np4Var.t;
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
                                np4 np4Var2 = ck7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        um7.b(i17, n08Var2);
                                        y4cVar.e(7, n08Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (np4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            n08Var2.K(4);
                                            i94Var.b(0, 4, n08Var2.a);
                                            i94Var.h();
                                            hk7 hk7Var = new hk7();
                                            if (hk7Var.a(n08Var2.m()) && !Objects.equals(np4Var2.t, hk7Var.b)) {
                                                mp4 a = np4Var2.a();
                                                String str3 = hk7Var.b;
                                                str3.getClass();
                                                a.s = hi7.n(str3);
                                                np4Var2 = new np4(a);
                                            }
                                            y4cVar.g(np4Var2);
                                            ck7Var2.h = null;
                                        } else if (b7d.e(str2)) {
                                            y4cVar.g(b7d.h(i94Var, i17, np4Var2));
                                            ck7Var2.h = null;
                                        }
                                    }
                                    if (h9cVar != null) {
                                        h9cVar.c(i94Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = y4cVar.f(i94Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                n08 n08Var4 = this.e;
                                byte[] bArr = n08Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || bjd.e(np4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = bjd.e(np4Var);
                                            i = i18 + i2;
                                        }
                                        i94Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        n08Var4.N(0);
                                        int m = n08Var4.m();
                                        if (m < 0) {
                                            throw q08.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        n08 n08Var5 = this.d;
                                        n08Var5.N(0);
                                        y4cVar.e(4, n08Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            y4cVar.e(i2, n08Var4);
                                            this.u += i2;
                                            if (bjd.d(bArr, i2, np4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = y4cVar.f(i94Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = z4cVar2.f[i16];
                            int i24 = z4cVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (h9cVar != null) {
                                h9cVar.b(y4cVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == z4cVar2.b) {
                                    h9cVar.a(y4cVar, null);
                                }
                            } else {
                                y4cVar.a(j17, i25, i23, 0, null);
                            }
                            ck7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                okb.c();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            z4c z4cVar3 = (z4c) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = z4cVar3.b;
                            long[] jArr3 = z4cVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = z4cVar3.c[i27];
                                if (i94Var.getPosition() != j18) {
                                    v21Var.a = j18;
                                    return 1;
                                }
                                int i29 = z4cVar3.d[this.D];
                                n08Var2.K(i29);
                                i94Var.readFully(n08Var2.a, 0, i29);
                                String y = n08Var2.y(Math.min(n08Var2.H(), n08Var2.a()), StandardCharsets.UTF_8);
                                long i0 = ifc.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new tk1(i0, i30 < z4cVar3.b ? ifc.i0(jArr3[i30]) : ifc.i0(z4cVar3.i), false, new u06(null, y)));
                                this.D++;
                                return 0;
                            }
                            ck7[] ck7VarArr3 = this.G;
                            int length = ck7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                ck7 ck7Var3 = ck7VarArr3[i31];
                                if (ck7Var3.a.l == z4cVar3.a.a) {
                                    np4 np4Var3 = ck7Var3.h;
                                    np4Var3.getClass();
                                    yh7 yh7Var = np4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (yh7Var != null) {
                                        z = z4;
                                        hq5 p = kq5.p();
                                        wh7[] wh7VarArr = yh7Var.a;
                                        int length2 = wh7VarArr.length;
                                        while (i5 < length2) {
                                            wh7 wh7Var2 = wh7VarArr[i5];
                                            ck7[] ck7VarArr4 = ck7VarArr3;
                                            int i32 = length;
                                            if (wh7.class.isAssignableFrom(wh7Var2.getClass())) {
                                                wh7Var = (wh7) wh7.class.cast(wh7Var2);
                                            }
                                            wh7Var = null;
                                            if (wh7Var != null) {
                                                p.c(wh7Var);
                                            }
                                            i5++;
                                            ck7VarArr3 = ck7VarArr4;
                                            length = i32;
                                        }
                                        ck7VarArr = ck7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        ck7VarArr = ck7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    mp4 a2 = np4Var3.a();
                                    a2.l = new yh7(arrayList3);
                                    np4 np4Var4 = new np4(a2);
                                    String str4 = np4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || b7d.e(str4)) {
                                        ck7Var3.h = np4Var4;
                                    } else {
                                        ck7Var3.c.g(np4Var4);
                                        ck7Var3.h = null;
                                    }
                                } else {
                                    ck7VarArr = ck7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                ck7VarArr3 = ck7VarArr;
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
                        z1a z1aVar = this.i;
                        ArrayList arrayList4 = z1aVar.a;
                        byte b2 = z1aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = i94Var.getLength();
                                    int i33 = z1aVar.c - 20;
                                    n08 n08Var6 = new n08(i33);
                                    i94Var.readFully(n08Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        n08Var6.O(2);
                                        short q = n08Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            n08Var = n08Var6;
                                            arrayList4.add(new y1a((length3 - z1aVar.c) - n08Var6.o(), n08Var.o()));
                                        } else {
                                            n08Var6.O(8);
                                            n08Var = n08Var6;
                                        }
                                        i34++;
                                        n08Var6 = n08Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        v21Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        z1aVar.b = (byte) 3;
                                        j4 = ((y1a) arrayList4.get(0)).a;
                                        v21Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        okb.c();
                                        return 0;
                                    }
                                    long position4 = i94Var.getPosition();
                                    int length4 = (int) ((i94Var.getLength() - i94Var.getPosition()) - z1aVar.c);
                                    n08 n08Var7 = new n08(length4);
                                    i94Var.readFully(n08Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        y1a y1aVar = (y1a) arrayList4.get(i35);
                                        n08Var7.N((int) (y1aVar.a - position4));
                                        n08Var7.O(i6);
                                        int o = n08Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = n08Var7.y(o, charset);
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
                                                throw q08.a("Invalid SEF name", null);
                                        }
                                        int i36 = y1aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List f0 = z1a.e.f0(n08Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < f0.size(); i37++) {
                                                List f02 = z1a.d.f0((CharSequence) f0.get(i37));
                                                if (f02.size() != 3) {
                                                    throw q08.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new iqa(Long.parseLong((String) f02.get(0)), 1 << (Integer.parseInt((String) f02.get(2)) - 1), Long.parseLong((String) f02.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw q08.a(null, e);
                                                }
                                            }
                                            this.j.add(new jqa(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            okb.c();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    v21Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                n08 n08Var8 = new n08(8);
                                i94Var.readFully(n08Var8.a, 0, 8);
                                z1aVar.c = n08Var8.o() + 8;
                                if (n08Var8.m() != 1397048916) {
                                    v21Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = i94Var.getPosition() - (z1aVar.c - 12);
                                    v21Var.a = position;
                                    z1aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = i94Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            v21Var.a = j19;
                            i3 = 1;
                            z1aVar.b = (byte) 1;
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
                    n08 n08Var9 = this.g;
                    if (i38 == 0) {
                        if (!i94Var.c(n08Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        n08Var9.N(0);
                        this.p = n08Var9.C();
                        this.o = n08Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        i94Var.readFully(n08Var9.a, 8, 8);
                        this.q += 8;
                        this.p = n08Var9.G();
                    } else if (j20 == 0) {
                        long length6 = i94Var.getLength();
                        if (length6 == -1 && (zj7Var = (zj7) arrayDeque.peek()) != null) {
                            length6 = zj7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - i94Var.getPosition()) + this.q;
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
                        long position5 = i94Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            n08Var2.K(8);
                            i94Var.b(0, 8, n08Var2.a);
                            zz0.a(n08Var2);
                            i94Var.i(n08Var2.b);
                            i94Var.h();
                        }
                        arrayDeque.push(new zj7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        kze.p(i39 == 8);
                        kze.p(this.p <= 2147483647L);
                        n08 n08Var10 = new n08((int) this.p);
                        System.arraycopy(n08Var9.a, 0, n08Var10.a, 0, 8);
                        this.r = n08Var10;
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

    @Override // h94
    public final boolean c(i94 i94Var) {
        bc9 bc9Var;
        qqa a = ald.a(i94Var, false);
        if (a != null) {
            bc9Var = kq5.u(a);
        } else {
            iq5 iq5Var = kq5.b;
            bc9Var = bc9.e;
        }
        this.m = bc9Var;
        return a == null;
    }

    @Override // h94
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
                z1a z1aVar = this.i;
                z1aVar.a.clear();
                z1aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (ck7 ck7Var : this.G) {
            z4c z4cVar = ck7Var.b;
            int a = z4cVar.a(j2);
            if (a == -1) {
                a = z4cVar.b(j2);
            }
            ck7Var.g = a;
            h9c h9cVar = ck7Var.d;
            if (h9cVar != null) {
                h9cVar.b = false;
                h9cVar.c = 0;
            }
        }
    }

    @Override // h94
    public final List e() {
        return this.m;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        if ((this.b & 16) == 0) {
            j94Var = new bj4(j94Var, this.a);
        }
        this.F = j94Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((wn6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((wn6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((wn6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        yh7 yh7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        yh7 yh7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        yh7 yh7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        ck7 ck7Var;
        long j2;
        int i4;
        yh7 yh7Var4;
        np4 np4Var;
        int i5;
        int i6;
        ck7 ck7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        wh7 wh7Var;
        wh7 wh7Var2;
        wh7 wh7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((zj7) arrayDeque2.peek()).e != j) {
                break;
            }
            zj7 zj7Var = (zj7) arrayDeque2.pop();
            if (zj7Var.b == 1836019574) {
                zj7 u = zj7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    yh7Var = zz0.f(u);
                    if (this.A) {
                        yh7Var.getClass();
                        wh7[] wh7VarArr = yh7Var.a;
                        int length = wh7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                wh7Var2 = null;
                                break;
                            }
                            wh7 wh7Var4 = wh7VarArr[i13];
                            if (wn6.class.isAssignableFrom(wh7Var4.getClass())) {
                                wh7Var2 = (wh7) wn6.class.cast(wh7Var4);
                            }
                            wh7Var2 = null;
                            if (wh7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        wn6 wn6Var = (wn6) wh7Var2;
                        if (wn6Var != null && wn6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = wh7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                wh7Var3 = null;
                                break;
                            }
                            wh7 wh7Var5 = wh7VarArr[i14];
                            if (wn6.class.isAssignableFrom(wh7Var5.getClass())) {
                                wh7Var3 = (wh7) wn6.class.cast(wh7Var5);
                            }
                            wh7Var3 = null;
                            if (wh7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        wn6 wn6Var2 = (wn6) wh7Var3;
                        wn6Var2.getClass();
                        ArrayList d = wn6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = te4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (yh7Var != null && (i12 & 64) != 0) {
                            wh7[] wh7VarArr2 = yh7Var.a;
                            int length3 = wh7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    wh7Var = null;
                                    break;
                                }
                                wh7 wh7Var6 = wh7VarArr2[i16];
                                if (wn6.class.isAssignableFrom(wh7Var6.getClass())) {
                                    wh7Var = (wh7) wn6.class.cast(wh7Var6);
                                }
                                wh7Var = null;
                                if (wh7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            wn6 wn6Var3 = (wn6) wh7Var;
                            if (wn6Var3 != null) {
                                long G = new n08(wn6Var3.b).G();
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
                    yh7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                vv4 vv4Var = new vv4();
                ak7 v = zj7Var.v(1969517665);
                if (v != null) {
                    yh7Var2 = zz0.k(v, (i12 & 512) != 0 ? 1 : i);
                    vv4Var.b(yh7Var2);
                } else {
                    yh7Var2 = null;
                }
                ak7 v2 = zj7Var.v(1836476516);
                v2.getClass();
                wh7[] wh7VarArr3 = new wh7[1];
                wh7VarArr3[i] = zz0.g(v2.e);
                yh7 yh7Var5 = new yh7(wh7VarArr3);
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
                ArrayList j4 = zz0.j(zj7Var, vv4Var, -9223372036854775807L, null, z2, z4, new fs4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    kze.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    z4c z4cVar = (z4c) obj;
                    int i19 = z4cVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(z4cVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    z4c z4cVar2 = (z4c) obj2;
                    if (arrayList10.contains(Integer.valueOf(z4cVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(z4cVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = gxe.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    z4c z4cVar3 = (z4c) j4.get(i22);
                    yh7 yh7Var6 = yh7Var2;
                    int i24 = z4cVar3.b;
                    long[] jArr2 = z4cVar3.f;
                    ArrayList arrayList11 = j4;
                    q4c q4cVar = z4cVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        yh7Var3 = yh7Var5;
                    } else {
                        str = a;
                        boolean z6 = q4cVar.m;
                        np4 np4Var2 = q4cVar.g;
                        yh7Var3 = yh7Var5;
                        int i25 = q4cVar.l;
                        arrayList3 = arrayList8;
                        int i26 = q4cVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            y4c e0 = this.F.e0(i23, i26);
                            ck7 ck7Var3 = new ck7(q4cVar, z4cVar3, e0);
                            vv4 vv4Var2 = vv4Var;
                            long j6 = q4cVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = z4cVar3.i;
                            }
                            e0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = np4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = z4cVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            mp4 a2 = np4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = np4Var2.f;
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
                            int[] iArr = z4cVar3.h;
                            boolean z7 = z4cVar3.j;
                            if (!hi7.m(np4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                ck7Var = ck7Var3;
                            } else {
                                int min = Math.min(z7 ? z4cVar3.b : iArr.length, 20);
                                kze.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                ck7Var = ck7Var3;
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
                                        int i36 = z4cVar3.d[i35];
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
                                        nub nubVar = new nub(j2);
                                        i4 = 1;
                                        wh7[] wh7VarArr4 = new wh7[1];
                                        wh7VarArr4[i] = nubVar;
                                        yh7Var4 = new yh7(wh7VarArr4);
                                    } else {
                                        i4 = 1;
                                        yh7Var4 = null;
                                    }
                                    vv4Var = vv4Var2;
                                    if (i26 == i4 && (i8 = vv4Var.a) != -1 && (i9 = vv4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    yh7 yh7Var7 = np4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    yh7[] yh7VarArr = new yh7[4];
                                    yh7VarArr[i] = !arrayList13.isEmpty() ? null : new yh7(arrayList13);
                                    yh7VarArr[1] = yh7Var6;
                                    yh7VarArr[2] = yh7Var3;
                                    yh7VarArr[3] = yh7Var4;
                                    dxe.f(i26, yh7Var, a2, yh7Var7, yh7VarArr);
                                    a2.r = hi7.n(str);
                                    np4Var = new np4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || b7d.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((z4c) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        ck7Var2 = ck7Var;
                                        ck7Var2.h = np4Var;
                                    } else {
                                        ck7Var2 = ck7Var;
                                        ck7Var2.c.g(np4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(ck7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    yh7Var2 = yh7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    yh7Var5 = yh7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            vv4Var = vv4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            yh7 yh7Var72 = np4Var2.m;
                            ArrayList arrayList132 = this.j;
                            yh7[] yh7VarArr2 = new yh7[4];
                            yh7VarArr2[i] = !arrayList132.isEmpty() ? null : new yh7(arrayList132);
                            yh7VarArr2[1] = yh7Var6;
                            yh7VarArr2[2] = yh7Var3;
                            yh7VarArr2[3] = yh7Var4;
                            dxe.f(i26, yh7Var, a2, yh7Var72, yh7VarArr2);
                            a2.r = hi7.n(str);
                            np4Var = new np4(a2);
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
                            ck7Var2 = ck7Var;
                            ck7Var2.h = np4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(ck7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            yh7Var2 = yh7Var6;
                            a = str;
                            j4 = arrayList11;
                            yh7Var5 = yh7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    yh7Var2 = yh7Var6;
                    a = str;
                    j4 = arrayList11;
                    yh7Var5 = yh7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                ck7[] ck7VarArr = (ck7[]) arrayList8.toArray(new ck7[i]);
                this.G = ck7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[ck7VarArr.length][];
                    int[] iArr2 = new int[ck7VarArr.length];
                    long[] jArr3 = new long[ck7VarArr.length];
                    boolean[] zArr = new boolean[ck7VarArr.length];
                    for (int i38 = 0; i38 < ck7VarArr.length; i38++) {
                        jArr[i38] = new long[ck7VarArr[i38].b.b];
                        jArr3[i38] = ck7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < ck7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < ck7VarArr.length; i41++) {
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
                        z4c z4cVar4 = ck7VarArr[i40].b;
                        ck7[] ck7VarArr2 = ck7VarArr;
                        j3 += z4cVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = z4cVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        ck7VarArr = ck7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.B();
                this.F.m0(new bk7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((zj7) arrayDeque2.peek()).g.add(zj7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
