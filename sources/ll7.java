// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ll7 implements k94 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public m94 F;
    public kl7[] G;
    public long[][] H;
    public int I;
    public final tjb a;
    public final int b;
    public final boolean c;
    public final n28 d;
    public final n28 e;
    public final n28 f;
    public final n28 g;
    public final ArrayDeque h;
    public final b4a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public de9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public n28 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public ll7(tjb tjbVar, int i) {
        this.a = tjbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        mr5 mr5Var = or5.b;
        this.m = de9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new b4a();
        this.j = new ArrayList();
        this.g = new n28(16);
        this.h = new ArrayDeque();
        this.d = new n28(lld.a);
        this.e = new n28(6);
        this.f = new n28();
        this.s = -1;
        this.F = m94.v;
        this.G = new kl7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof fk1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw q28.d("Atom size less than header length (unsupported).");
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
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(l94 l94Var, h21 h21Var) {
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
        n28 n28Var;
        char c2;
        char c3;
        kl7[] kl7VarArr;
        int i4;
        boolean z;
        ej7 ej7Var;
        boolean z2;
        boolean z3;
        hl7 hl7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                n28 n28Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = l94Var.getPosition() + j5;
                        n28 n28Var3 = this.r;
                        if (n28Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                h21Var.a = l94Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    h21Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                l94Var.n((int) j5);
                            }
                        } else {
                            l94Var.readFully(n28Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                n28Var3.N(8);
                                int i7 = n28Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    n28Var3.O(4);
                                    while (true) {
                                        if (n28Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = n28Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((hl7) arrayDeque.peek()).f.add(new il7(this.o, n28Var3));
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
                            long position3 = l94Var.getPosition();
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
                                    kl7[] kl7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= kl7VarArr2.length) {
                                        break;
                                    }
                                    kl7 kl7Var = kl7VarArr2[i9];
                                    int i13 = kl7Var.g;
                                    d7c d7cVar = kl7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == d7cVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = d7cVar.f[i13];
                                        if (kl7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (kl7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = d7cVar.c[i13];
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
                            kl7 kl7Var2 = this.G[i8];
                            c7c c7cVar = kl7Var2.c;
                            d7c d7cVar2 = kl7Var2.b;
                            u6c u6cVar = kl7Var2.a;
                            int i16 = kl7Var2.g;
                            long[] jArr2 = d7cVar2.c;
                            int[] iArr = d7cVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            lbc lbcVar = kl7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                h21Var.a = j15;
                                return 1;
                            }
                            boolean z9 = u6cVar.h;
                            int i18 = u6cVar.k;
                            jq4 jq4Var = u6cVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            l94Var.n((int) j16);
                            String str = jq4Var.t;
                            String str2 = jq4Var.t;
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
                                jq4 jq4Var2 = kl7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        bo7.b(i17, n28Var2);
                                        c7cVar.e(7, n28Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (jq4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            n28Var2.K(4);
                                            l94Var.b(0, 4, n28Var2.a);
                                            l94Var.k();
                                            pl7 pl7Var = new pl7();
                                            if (pl7Var.a(n28Var2.m()) && !Objects.equals(jq4Var2.t, pl7Var.b)) {
                                                iq4 a = jq4Var2.a();
                                                String str3 = pl7Var.b;
                                                str3.getClass();
                                                a.s = pj7.n(str3);
                                                jq4Var2 = new jq4(a);
                                            }
                                            c7cVar.g(jq4Var2);
                                            kl7Var2.h = null;
                                        } else if (l9d.e(str2)) {
                                            c7cVar.g(l9d.h(l94Var, i17, jq4Var2));
                                            kl7Var2.h = null;
                                        }
                                    }
                                    if (lbcVar != null) {
                                        lbcVar.c(l94Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = c7cVar.f(l94Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                n28 n28Var4 = this.e;
                                byte[] bArr = n28Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || lld.e(jq4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = lld.e(jq4Var);
                                            i = i18 + i2;
                                        }
                                        l94Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        n28Var4.N(0);
                                        int m = n28Var4.m();
                                        if (m < 0) {
                                            throw q28.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        n28 n28Var5 = this.d;
                                        n28Var5.N(0);
                                        c7cVar.e(4, n28Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            c7cVar.e(i2, n28Var4);
                                            this.u += i2;
                                            if (lld.d(bArr, i2, jq4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = c7cVar.f(l94Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = d7cVar2.f[i16];
                            int i24 = d7cVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (lbcVar != null) {
                                lbcVar.b(c7cVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == d7cVar2.b) {
                                    lbcVar.a(c7cVar, null);
                                }
                            } else {
                                c7cVar.a(j17, i25, i23, 0, null);
                            }
                            kl7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                rmb.c();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            d7c d7cVar3 = (d7c) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = d7cVar3.b;
                            long[] jArr3 = d7cVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = d7cVar3.c[i27];
                                if (l94Var.getPosition() != j18) {
                                    h21Var.a = j18;
                                    return 1;
                                }
                                int i29 = d7cVar3.d[this.D];
                                n28Var2.K(i29);
                                l94Var.readFully(n28Var2.a, 0, i29);
                                String y = n28Var2.y(Math.min(n28Var2.H(), n28Var2.a()), StandardCharsets.UTF_8);
                                long i0 = mhc.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new hk1(i0, i30 < d7cVar3.b ? mhc.i0(jArr3[i30]) : mhc.i0(d7cVar3.i), false, new z16(null, y)));
                                this.D++;
                                return 0;
                            }
                            kl7[] kl7VarArr3 = this.G;
                            int length = kl7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                kl7 kl7Var3 = kl7VarArr3[i31];
                                if (kl7Var3.a.l == d7cVar3.a.a) {
                                    jq4 jq4Var3 = kl7Var3.h;
                                    jq4Var3.getClass();
                                    gj7 gj7Var = jq4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (gj7Var != null) {
                                        z = z4;
                                        lr5 p = or5.p();
                                        ej7[] ej7VarArr = gj7Var.a;
                                        int length2 = ej7VarArr.length;
                                        while (i5 < length2) {
                                            ej7 ej7Var2 = ej7VarArr[i5];
                                            kl7[] kl7VarArr4 = kl7VarArr3;
                                            int i32 = length;
                                            if (ej7.class.isAssignableFrom(ej7Var2.getClass())) {
                                                ej7Var = (ej7) ej7.class.cast(ej7Var2);
                                            }
                                            ej7Var = null;
                                            if (ej7Var != null) {
                                                p.c(ej7Var);
                                            }
                                            i5++;
                                            kl7VarArr3 = kl7VarArr4;
                                            length = i32;
                                        }
                                        kl7VarArr = kl7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        kl7VarArr = kl7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    iq4 a2 = jq4Var3.a();
                                    a2.l = new gj7(arrayList3);
                                    jq4 jq4Var4 = new jq4(a2);
                                    String str4 = jq4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || l9d.e(str4)) {
                                        kl7Var3.h = jq4Var4;
                                    } else {
                                        kl7Var3.c.g(jq4Var4);
                                        kl7Var3.h = null;
                                    }
                                } else {
                                    kl7VarArr = kl7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                kl7VarArr3 = kl7VarArr;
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
                        b4a b4aVar = this.i;
                        ArrayList arrayList4 = b4aVar.a;
                        byte b2 = b4aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = l94Var.getLength();
                                    int i33 = b4aVar.c - 20;
                                    n28 n28Var6 = new n28(i33);
                                    l94Var.readFully(n28Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        n28Var6.O(2);
                                        short q = n28Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            n28Var = n28Var6;
                                            arrayList4.add(new a4a((length3 - b4aVar.c) - n28Var6.o(), n28Var.o()));
                                        } else {
                                            n28Var6.O(8);
                                            n28Var = n28Var6;
                                        }
                                        i34++;
                                        n28Var6 = n28Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        h21Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        b4aVar.b = (byte) 3;
                                        j4 = ((a4a) arrayList4.get(0)).a;
                                        h21Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        rmb.c();
                                        return 0;
                                    }
                                    long position4 = l94Var.getPosition();
                                    int length4 = (int) ((l94Var.getLength() - l94Var.getPosition()) - b4aVar.c);
                                    n28 n28Var7 = new n28(length4);
                                    l94Var.readFully(n28Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        a4a a4aVar = (a4a) arrayList4.get(i35);
                                        n28Var7.N((int) (a4aVar.a - position4));
                                        n28Var7.O(i6);
                                        int o = n28Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = n28Var7.y(o, charset);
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
                                                throw q28.a("Invalid SEF name", null);
                                        }
                                        int i36 = a4aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List f0 = b4a.e.f0(n28Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < f0.size(); i37++) {
                                                List f02 = b4a.d.f0((CharSequence) f0.get(i37));
                                                if (f02.size() != 3) {
                                                    throw q28.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new msa(Long.parseLong((String) f02.get(0)), 1 << (Integer.parseInt((String) f02.get(2)) - 1), Long.parseLong((String) f02.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw q28.a(null, e);
                                                }
                                            }
                                            this.j.add(new nsa(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            rmb.c();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    h21Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                n28 n28Var8 = new n28(8);
                                l94Var.readFully(n28Var8.a, 0, 8);
                                b4aVar.c = n28Var8.o() + 8;
                                if (n28Var8.m() != 1397048916) {
                                    h21Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = l94Var.getPosition() - (b4aVar.c - 12);
                                    h21Var.a = position;
                                    b4aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = l94Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            h21Var.a = j19;
                            i3 = 1;
                            b4aVar.b = (byte) 1;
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
                    n28 n28Var9 = this.g;
                    if (i38 == 0) {
                        if (!l94Var.c(n28Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        n28Var9.N(0);
                        this.p = n28Var9.C();
                        this.o = n28Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        l94Var.readFully(n28Var9.a, 8, 8);
                        this.q += 8;
                        this.p = n28Var9.G();
                    } else if (j20 == 0) {
                        long length6 = l94Var.getLength();
                        if (length6 == -1 && (hl7Var = (hl7) arrayDeque.peek()) != null) {
                            length6 = hl7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - l94Var.getPosition()) + this.q;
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
                        long position5 = l94Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            n28Var2.K(8);
                            l94Var.b(0, 8, n28Var2.a);
                            lz0.a(n28Var2);
                            l94Var.n(n28Var2.b);
                            l94Var.k();
                        }
                        arrayDeque.push(new hl7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        y1f.p(i39 == 8);
                        y1f.p(this.p <= 2147483647L);
                        n28 n28Var10 = new n28((int) this.p);
                        System.arraycopy(n28Var9.a, 0, n28Var10.a, 0, 8);
                        this.r = n28Var10;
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

    @Override // k94
    public final boolean c(l94 l94Var) {
        de9 de9Var;
        usa a = mnd.a(l94Var, false);
        if (a != null) {
            de9Var = or5.u(a);
        } else {
            mr5 mr5Var = or5.b;
            de9Var = de9.e;
        }
        this.m = de9Var;
        return a == null;
    }

    @Override // k94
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
                b4a b4aVar = this.i;
                b4aVar.a.clear();
                b4aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (kl7 kl7Var : this.G) {
            d7c d7cVar = kl7Var.b;
            int a = d7cVar.a(j2);
            if (a == -1) {
                a = d7cVar.b(j2);
            }
            kl7Var.g = a;
            lbc lbcVar = kl7Var.d;
            if (lbcVar != null) {
                lbcVar.b = false;
                lbcVar.c = 0;
            }
        }
    }

    @Override // k94
    public final List e() {
        return this.m;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        if ((this.b & 16) == 0) {
            m94Var = new wj4(m94Var, this.a);
        }
        this.F = m94Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((cp6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((cp6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((cp6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        gj7 gj7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        gj7 gj7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        gj7 gj7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        kl7 kl7Var;
        long j2;
        int i4;
        gj7 gj7Var4;
        jq4 jq4Var;
        int i5;
        int i6;
        kl7 kl7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        ej7 ej7Var;
        ej7 ej7Var2;
        ej7 ej7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((hl7) arrayDeque2.peek()).e != j) {
                break;
            }
            hl7 hl7Var = (hl7) arrayDeque2.pop();
            if (hl7Var.b == 1836019574) {
                hl7 u = hl7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    gj7Var = lz0.f(u);
                    if (this.A) {
                        gj7Var.getClass();
                        ej7[] ej7VarArr = gj7Var.a;
                        int length = ej7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                ej7Var2 = null;
                                break;
                            }
                            ej7 ej7Var4 = ej7VarArr[i13];
                            if (cp6.class.isAssignableFrom(ej7Var4.getClass())) {
                                ej7Var2 = (ej7) cp6.class.cast(ej7Var4);
                            }
                            ej7Var2 = null;
                            if (ej7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        cp6 cp6Var = (cp6) ej7Var2;
                        if (cp6Var != null && cp6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = ej7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                ej7Var3 = null;
                                break;
                            }
                            ej7 ej7Var5 = ej7VarArr[i14];
                            if (cp6.class.isAssignableFrom(ej7Var5.getClass())) {
                                ej7Var3 = (ej7) cp6.class.cast(ej7Var5);
                            }
                            ej7Var3 = null;
                            if (ej7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        cp6 cp6Var2 = (cp6) ej7Var3;
                        cp6Var2.getClass();
                        ArrayList d = cp6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = nf4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (gj7Var != null && (i12 & 64) != 0) {
                            ej7[] ej7VarArr2 = gj7Var.a;
                            int length3 = ej7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    ej7Var = null;
                                    break;
                                }
                                ej7 ej7Var6 = ej7VarArr2[i16];
                                if (cp6.class.isAssignableFrom(ej7Var6.getClass())) {
                                    ej7Var = (ej7) cp6.class.cast(ej7Var6);
                                }
                                ej7Var = null;
                                if (ej7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            cp6 cp6Var3 = (cp6) ej7Var;
                            if (cp6Var3 != null) {
                                long G = new n28(cp6Var3.b).G();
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
                    gj7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                rw4 rw4Var = new rw4();
                il7 v = hl7Var.v(1969517665);
                if (v != null) {
                    gj7Var2 = lz0.k(v, (i12 & 512) != 0 ? 1 : i);
                    rw4Var.b(gj7Var2);
                } else {
                    gj7Var2 = null;
                }
                il7 v2 = hl7Var.v(1836476516);
                v2.getClass();
                ej7[] ej7VarArr3 = new ej7[1];
                ej7VarArr3[i] = lz0.g(v2.e);
                gj7 gj7Var5 = new gj7(ej7VarArr3);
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
                ArrayList j4 = lz0.j(hl7Var, rw4Var, -9223372036854775807L, null, z2, z4, new bt4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    y1f.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    d7c d7cVar = (d7c) obj;
                    int i19 = d7cVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(d7cVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    d7c d7cVar2 = (d7c) obj2;
                    if (arrayList10.contains(Integer.valueOf(d7cVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(d7cVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = wze.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    d7c d7cVar3 = (d7c) j4.get(i22);
                    gj7 gj7Var6 = gj7Var2;
                    int i24 = d7cVar3.b;
                    long[] jArr2 = d7cVar3.f;
                    ArrayList arrayList11 = j4;
                    u6c u6cVar = d7cVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        gj7Var3 = gj7Var5;
                    } else {
                        str = a;
                        boolean z6 = u6cVar.m;
                        jq4 jq4Var2 = u6cVar.g;
                        gj7Var3 = gj7Var5;
                        int i25 = u6cVar.l;
                        arrayList3 = arrayList8;
                        int i26 = u6cVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            c7c c0 = this.F.c0(i23, i26);
                            kl7 kl7Var3 = new kl7(u6cVar, d7cVar3, c0);
                            rw4 rw4Var2 = rw4Var;
                            long j6 = u6cVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = d7cVar3.i;
                            }
                            c0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = jq4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = d7cVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            iq4 a2 = jq4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = jq4Var2.f;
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
                            int[] iArr = d7cVar3.h;
                            boolean z7 = d7cVar3.j;
                            if (!pj7.m(jq4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                kl7Var = kl7Var3;
                            } else {
                                int min = Math.min(z7 ? d7cVar3.b : iArr.length, 20);
                                y1f.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                kl7Var = kl7Var3;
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
                                        int i36 = d7cVar3.d[i35];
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
                                        pwb pwbVar = new pwb(j2);
                                        i4 = 1;
                                        ej7[] ej7VarArr4 = new ej7[1];
                                        ej7VarArr4[i] = pwbVar;
                                        gj7Var4 = new gj7(ej7VarArr4);
                                    } else {
                                        i4 = 1;
                                        gj7Var4 = null;
                                    }
                                    rw4Var = rw4Var2;
                                    if (i26 == i4 && (i8 = rw4Var.a) != -1 && (i9 = rw4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    gj7 gj7Var7 = jq4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    gj7[] gj7VarArr = new gj7[4];
                                    gj7VarArr[i] = !arrayList13.isEmpty() ? null : new gj7(arrayList13);
                                    gj7VarArr[1] = gj7Var6;
                                    gj7VarArr[2] = gj7Var3;
                                    gj7VarArr[3] = gj7Var4;
                                    vze.f(i26, gj7Var, a2, gj7Var7, gj7VarArr);
                                    a2.r = pj7.n(str);
                                    jq4Var = new jq4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || l9d.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((d7c) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        kl7Var2 = kl7Var;
                                        kl7Var2.h = jq4Var;
                                    } else {
                                        kl7Var2 = kl7Var;
                                        kl7Var2.c.g(jq4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(kl7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    gj7Var2 = gj7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    gj7Var5 = gj7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            rw4Var = rw4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            gj7 gj7Var72 = jq4Var2.m;
                            ArrayList arrayList132 = this.j;
                            gj7[] gj7VarArr2 = new gj7[4];
                            gj7VarArr2[i] = !arrayList132.isEmpty() ? null : new gj7(arrayList132);
                            gj7VarArr2[1] = gj7Var6;
                            gj7VarArr2[2] = gj7Var3;
                            gj7VarArr2[3] = gj7Var4;
                            vze.f(i26, gj7Var, a2, gj7Var72, gj7VarArr2);
                            a2.r = pj7.n(str);
                            jq4Var = new jq4(a2);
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
                            kl7Var2 = kl7Var;
                            kl7Var2.h = jq4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(kl7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            gj7Var2 = gj7Var6;
                            a = str;
                            j4 = arrayList11;
                            gj7Var5 = gj7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    gj7Var2 = gj7Var6;
                    a = str;
                    j4 = arrayList11;
                    gj7Var5 = gj7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                kl7[] kl7VarArr = (kl7[]) arrayList8.toArray(new kl7[i]);
                this.G = kl7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[kl7VarArr.length][];
                    int[] iArr2 = new int[kl7VarArr.length];
                    long[] jArr3 = new long[kl7VarArr.length];
                    boolean[] zArr = new boolean[kl7VarArr.length];
                    for (int i38 = 0; i38 < kl7VarArr.length; i38++) {
                        jArr[i38] = new long[kl7VarArr[i38].b.b];
                        jArr3[i38] = kl7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < kl7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < kl7VarArr.length; i41++) {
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
                        d7c d7cVar4 = kl7VarArr[i40].b;
                        kl7[] kl7VarArr2 = kl7VarArr;
                        j3 += d7cVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = d7cVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        kl7VarArr = kl7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.B();
                this.F.f0(new jl7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((hl7) arrayDeque2.peek()).g.add(hl7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
