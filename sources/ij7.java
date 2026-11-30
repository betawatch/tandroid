// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ij7 implements n84 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public p84 F;
    public hj7[] G;
    public long[][] H;
    public int I;
    public final ghb a;
    public final int b;
    public final boolean c;
    public final b08 d;
    public final b08 e;
    public final b08 f;
    public final b08 g;
    public final ArrayDeque h;
    public final r1a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public rb9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public b08 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public ij7(ghb ghbVar, int i) {
        this.a = ghbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        mp5 mp5Var = op5.b;
        this.m = rb9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new r1a();
        this.j = new ArrayList();
        this.g = new b08(16);
        this.h = new ArrayDeque();
        this.d = new b08(oid.a);
        this.e = new b08(6);
        this.f = new b08();
        this.s = -1;
        this.F = p84.v;
        this.G = new hj7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof tj1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw e08.d("Atom size less than header length (unsupported).");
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
    @Override // n84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o84 o84Var, w11 w11Var) {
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
        b08 b08Var;
        char c2;
        char c3;
        hj7[] hj7VarArr;
        int i4;
        boolean z;
        ah7 ah7Var;
        boolean z2;
        boolean z3;
        ej7 ej7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                b08 b08Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = o84Var.getPosition() + j5;
                        b08 b08Var3 = this.r;
                        if (b08Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                w11Var.a = o84Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    w11Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                o84Var.k((int) j5);
                            }
                        } else {
                            o84Var.readFully(b08Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                b08Var3.N(8);
                                int i7 = b08Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    b08Var3.O(4);
                                    while (true) {
                                        if (b08Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = b08Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((ej7) arrayDeque.peek()).f.add(new fj7(this.o, b08Var3));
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
                            long position3 = o84Var.getPosition();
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
                                    hj7[] hj7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= hj7VarArr2.length) {
                                        break;
                                    }
                                    hj7 hj7Var = hj7VarArr2[i9];
                                    int i13 = hj7Var.g;
                                    p4c p4cVar = hj7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == p4cVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = p4cVar.f[i13];
                                        if (hj7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (hj7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = p4cVar.c[i13];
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
                            hj7 hj7Var2 = this.G[i8];
                            o4c o4cVar = hj7Var2.c;
                            p4c p4cVar2 = hj7Var2.b;
                            g4c g4cVar = hj7Var2.a;
                            int i16 = hj7Var2.g;
                            long[] jArr2 = p4cVar2.c;
                            int[] iArr = p4cVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            w8c w8cVar = hj7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                w11Var.a = j15;
                                return 1;
                            }
                            boolean z9 = g4cVar.h;
                            int i18 = g4cVar.k;
                            ip4 ip4Var = g4cVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            o84Var.k((int) j16);
                            String str = ip4Var.t;
                            String str2 = ip4Var.t;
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
                                ip4 ip4Var2 = hj7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        zl7.b(i17, b08Var2);
                                        o4cVar.e(7, b08Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (ip4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            b08Var2.K(4);
                                            o84Var.b(0, 4, b08Var2.a);
                                            o84Var.h();
                                            mj7 mj7Var = new mj7();
                                            if (mj7Var.a(b08Var2.m()) && !Objects.equals(ip4Var2.t, mj7Var.b)) {
                                                hp4 a = ip4Var2.a();
                                                String str3 = mj7Var.b;
                                                str3.getClass();
                                                a.s = lh7.n(str3);
                                                ip4Var2 = new ip4(a);
                                            }
                                            o4cVar.g(ip4Var2);
                                            hj7Var2.h = null;
                                        } else if (p6d.e(str2)) {
                                            o4cVar.g(p6d.h(o84Var, i17, ip4Var2));
                                            hj7Var2.h = null;
                                        }
                                    }
                                    if (w8cVar != null) {
                                        w8cVar.c(o84Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = o4cVar.f(o84Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                b08 b08Var4 = this.e;
                                byte[] bArr = b08Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || oid.e(ip4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = oid.e(ip4Var);
                                            i = i18 + i2;
                                        }
                                        o84Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        b08Var4.N(0);
                                        int m = b08Var4.m();
                                        if (m < 0) {
                                            throw e08.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        b08 b08Var5 = this.d;
                                        b08Var5.N(0);
                                        o4cVar.e(4, b08Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            o4cVar.e(i2, b08Var4);
                                            this.u += i2;
                                            if (oid.d(bArr, i2, ip4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = o4cVar.f(o84Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = p4cVar2.f[i16];
                            int i24 = p4cVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (w8cVar != null) {
                                w8cVar.b(o4cVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == p4cVar2.b) {
                                    w8cVar.a(o4cVar, null);
                                }
                            } else {
                                o4cVar.a(j17, i25, i23, 0, null);
                            }
                            hj7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                wtb.g();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            p4c p4cVar3 = (p4c) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = p4cVar3.b;
                            long[] jArr3 = p4cVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = p4cVar3.c[i27];
                                if (o84Var.getPosition() != j18) {
                                    w11Var.a = j18;
                                    return 1;
                                }
                                int i29 = p4cVar3.d[this.D];
                                b08Var2.K(i29);
                                o84Var.readFully(b08Var2.a, 0, i29);
                                String y = b08Var2.y(Math.min(b08Var2.H(), b08Var2.a()), StandardCharsets.UTF_8);
                                long i0 = xec.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new vj1(i0, i30 < p4cVar3.b ? xec.i0(jArr3[i30]) : xec.i0(p4cVar3.i), false, new zz5(null, y)));
                                this.D++;
                                return 0;
                            }
                            hj7[] hj7VarArr3 = this.G;
                            int length = hj7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                hj7 hj7Var3 = hj7VarArr3[i31];
                                if (hj7Var3.a.l == p4cVar3.a.a) {
                                    ip4 ip4Var3 = hj7Var3.h;
                                    ip4Var3.getClass();
                                    ch7 ch7Var = ip4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (ch7Var != null) {
                                        z = z4;
                                        lp5 p = op5.p();
                                        ah7[] ah7VarArr = ch7Var.a;
                                        int length2 = ah7VarArr.length;
                                        while (i5 < length2) {
                                            ah7 ah7Var2 = ah7VarArr[i5];
                                            hj7[] hj7VarArr4 = hj7VarArr3;
                                            int i32 = length;
                                            if (ah7.class.isAssignableFrom(ah7Var2.getClass())) {
                                                ah7Var = (ah7) ah7.class.cast(ah7Var2);
                                            }
                                            ah7Var = null;
                                            if (ah7Var != null) {
                                                p.c(ah7Var);
                                            }
                                            i5++;
                                            hj7VarArr3 = hj7VarArr4;
                                            length = i32;
                                        }
                                        hj7VarArr = hj7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        hj7VarArr = hj7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    hp4 a2 = ip4Var3.a();
                                    a2.l = new ch7(arrayList3);
                                    ip4 ip4Var4 = new ip4(a2);
                                    String str4 = ip4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || p6d.e(str4)) {
                                        hj7Var3.h = ip4Var4;
                                    } else {
                                        hj7Var3.c.g(ip4Var4);
                                        hj7Var3.h = null;
                                    }
                                } else {
                                    hj7VarArr = hj7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                hj7VarArr3 = hj7VarArr;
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
                        r1a r1aVar = this.i;
                        ArrayList arrayList4 = r1aVar.a;
                        byte b2 = r1aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = o84Var.getLength();
                                    int i33 = r1aVar.c - 20;
                                    b08 b08Var6 = new b08(i33);
                                    o84Var.readFully(b08Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        b08Var6.O(2);
                                        short q = b08Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            b08Var = b08Var6;
                                            arrayList4.add(new q1a((length3 - r1aVar.c) - b08Var6.o(), b08Var.o()));
                                        } else {
                                            b08Var6.O(8);
                                            b08Var = b08Var6;
                                        }
                                        i34++;
                                        b08Var6 = b08Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        w11Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        r1aVar.b = (byte) 3;
                                        j4 = ((q1a) arrayList4.get(0)).a;
                                        w11Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        wtb.g();
                                        return 0;
                                    }
                                    long position4 = o84Var.getPosition();
                                    int length4 = (int) ((o84Var.getLength() - o84Var.getPosition()) - r1aVar.c);
                                    b08 b08Var7 = new b08(length4);
                                    o84Var.readFully(b08Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        q1a q1aVar = (q1a) arrayList4.get(i35);
                                        b08Var7.N((int) (q1aVar.a - position4));
                                        b08Var7.O(i6);
                                        int o = b08Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = b08Var7.y(o, charset);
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
                                                throw e08.a("Invalid SEF name", null);
                                        }
                                        int i36 = q1aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List d0 = r1a.e.d0(b08Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < d0.size(); i37++) {
                                                List d02 = r1a.d.d0((CharSequence) d0.get(i37));
                                                if (d02.size() != 3) {
                                                    throw e08.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new zpa(Long.parseLong((String) d02.get(0)), 1 << (Integer.parseInt((String) d02.get(2)) - 1), Long.parseLong((String) d02.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw e08.a(null, e);
                                                }
                                            }
                                            this.j.add(new aqa(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            wtb.g();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    w11Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                b08 b08Var8 = new b08(8);
                                o84Var.readFully(b08Var8.a, 0, 8);
                                r1aVar.c = b08Var8.o() + 8;
                                if (b08Var8.m() != 1397048916) {
                                    w11Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = o84Var.getPosition() - (r1aVar.c - 12);
                                    w11Var.a = position;
                                    r1aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = o84Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            w11Var.a = j19;
                            i3 = 1;
                            r1aVar.b = (byte) 1;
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
                    b08 b08Var9 = this.g;
                    if (i38 == 0) {
                        if (!o84Var.c(b08Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        b08Var9.N(0);
                        this.p = b08Var9.C();
                        this.o = b08Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        o84Var.readFully(b08Var9.a, 8, 8);
                        this.q += 8;
                        this.p = b08Var9.G();
                    } else if (j20 == 0) {
                        long length6 = o84Var.getLength();
                        if (length6 == -1 && (ej7Var = (ej7) arrayDeque.peek()) != null) {
                            length6 = ej7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - o84Var.getPosition()) + this.q;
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
                        long position5 = o84Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            b08Var2.K(8);
                            o84Var.b(0, 8, b08Var2.a);
                            az0.a(b08Var2);
                            o84Var.k(b08Var2.b);
                            o84Var.h();
                        }
                        arrayDeque.push(new ej7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        yye.p(i39 == 8);
                        yye.p(this.p <= 2147483647L);
                        b08 b08Var10 = new b08((int) this.p);
                        System.arraycopy(b08Var9.a, 0, b08Var10.a, 0, 8);
                        this.r = b08Var10;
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

    @Override // n84
    public final boolean c(o84 o84Var) {
        rb9 rb9Var;
        hqa a = nkd.a(o84Var, false);
        if (a != null) {
            rb9Var = op5.u(a);
        } else {
            mp5 mp5Var = op5.b;
            rb9Var = rb9.e;
        }
        this.m = rb9Var;
        return a == null;
    }

    @Override // n84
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
                r1a r1aVar = this.i;
                r1aVar.a.clear();
                r1aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (hj7 hj7Var : this.G) {
            p4c p4cVar = hj7Var.b;
            int a = p4cVar.a(j2);
            if (a == -1) {
                a = p4cVar.b(j2);
            }
            hj7Var.g = a;
            w8c w8cVar = hj7Var.d;
            if (w8cVar != null) {
                w8cVar.b = false;
                w8cVar.c = 0;
            }
        }
    }

    @Override // n84
    public final List e() {
        return this.m;
    }

    @Override // n84
    public final void f(p84 p84Var) {
        if ((this.b & 16) == 0) {
            p84Var = new si4(p84Var, this.a);
        }
        this.F = p84Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((cn6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((cn6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((cn6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        ch7 ch7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        ch7 ch7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        ch7 ch7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        hj7 hj7Var;
        long j2;
        int i4;
        ch7 ch7Var4;
        ip4 ip4Var;
        int i5;
        int i6;
        hj7 hj7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        ah7 ah7Var;
        ah7 ah7Var2;
        ah7 ah7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((ej7) arrayDeque2.peek()).e != j) {
                break;
            }
            ej7 ej7Var = (ej7) arrayDeque2.pop();
            if (ej7Var.b == 1836019574) {
                ej7 u = ej7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    ch7Var = az0.f(u);
                    if (this.A) {
                        ch7Var.getClass();
                        ah7[] ah7VarArr = ch7Var.a;
                        int length = ah7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                ah7Var2 = null;
                                break;
                            }
                            ah7 ah7Var4 = ah7VarArr[i13];
                            if (cn6.class.isAssignableFrom(ah7Var4.getClass())) {
                                ah7Var2 = (ah7) cn6.class.cast(ah7Var4);
                            }
                            ah7Var2 = null;
                            if (ah7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        cn6 cn6Var = (cn6) ah7Var2;
                        if (cn6Var != null && cn6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = ah7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                ah7Var3 = null;
                                break;
                            }
                            ah7 ah7Var5 = ah7VarArr[i14];
                            if (cn6.class.isAssignableFrom(ah7Var5.getClass())) {
                                ah7Var3 = (ah7) cn6.class.cast(ah7Var5);
                            }
                            ah7Var3 = null;
                            if (ah7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        cn6 cn6Var2 = (cn6) ah7Var3;
                        cn6Var2.getClass();
                        ArrayList d = cn6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = me4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (ch7Var != null && (i12 & 64) != 0) {
                            ah7[] ah7VarArr2 = ch7Var.a;
                            int length3 = ah7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    ah7Var = null;
                                    break;
                                }
                                ah7 ah7Var6 = ah7VarArr2[i16];
                                if (cn6.class.isAssignableFrom(ah7Var6.getClass())) {
                                    ah7Var = (ah7) cn6.class.cast(ah7Var6);
                                }
                                ah7Var = null;
                                if (ah7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            cn6 cn6Var3 = (cn6) ah7Var;
                            if (cn6Var3 != null) {
                                long G = new b08(cn6Var3.b).G();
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
                    ch7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                av4 av4Var = new av4();
                fj7 v = ej7Var.v(1969517665);
                if (v != null) {
                    ch7Var2 = az0.k(v, (i12 & 512) != 0 ? 1 : i);
                    av4Var.b(ch7Var2);
                } else {
                    ch7Var2 = null;
                }
                fj7 v2 = ej7Var.v(1836476516);
                v2.getClass();
                ah7[] ah7VarArr3 = new ah7[1];
                ah7VarArr3[i] = az0.g(v2.e);
                ch7 ch7Var5 = new ch7(ah7VarArr3);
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
                ArrayList j4 = az0.j(ej7Var, av4Var, -9223372036854775807L, null, z2, z4, new as4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    yye.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    p4c p4cVar = (p4c) obj;
                    int i19 = p4cVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(p4cVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    p4c p4cVar2 = (p4c) obj2;
                    if (arrayList10.contains(Integer.valueOf(p4cVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(p4cVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = rwe.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    p4c p4cVar3 = (p4c) j4.get(i22);
                    ch7 ch7Var6 = ch7Var2;
                    int i24 = p4cVar3.b;
                    long[] jArr2 = p4cVar3.f;
                    ArrayList arrayList11 = j4;
                    g4c g4cVar = p4cVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        ch7Var3 = ch7Var5;
                    } else {
                        str = a;
                        boolean z6 = g4cVar.m;
                        ip4 ip4Var2 = g4cVar.g;
                        ch7Var3 = ch7Var5;
                        int i25 = g4cVar.l;
                        arrayList3 = arrayList8;
                        int i26 = g4cVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            o4c e0 = this.F.e0(i23, i26);
                            hj7 hj7Var3 = new hj7(g4cVar, p4cVar3, e0);
                            av4 av4Var2 = av4Var;
                            long j6 = g4cVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = p4cVar3.i;
                            }
                            e0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = ip4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = p4cVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            hp4 a2 = ip4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = ip4Var2.f;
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
                            int[] iArr = p4cVar3.h;
                            boolean z7 = p4cVar3.j;
                            if (!lh7.m(ip4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                hj7Var = hj7Var3;
                            } else {
                                int min = Math.min(z7 ? p4cVar3.b : iArr.length, 20);
                                yye.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                hj7Var = hj7Var3;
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
                                        int i36 = p4cVar3.d[i35];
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
                                        bub bubVar = new bub(j2);
                                        i4 = 1;
                                        ah7[] ah7VarArr4 = new ah7[1];
                                        ah7VarArr4[i] = bubVar;
                                        ch7Var4 = new ch7(ah7VarArr4);
                                    } else {
                                        i4 = 1;
                                        ch7Var4 = null;
                                    }
                                    av4Var = av4Var2;
                                    if (i26 == i4 && (i8 = av4Var.a) != -1 && (i9 = av4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    ch7 ch7Var7 = ip4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    ch7[] ch7VarArr = new ch7[4];
                                    ch7VarArr[i] = !arrayList13.isEmpty() ? null : new ch7(arrayList13);
                                    ch7VarArr[1] = ch7Var6;
                                    ch7VarArr[2] = ch7Var3;
                                    ch7VarArr[3] = ch7Var4;
                                    qwe.f(i26, ch7Var, a2, ch7Var7, ch7VarArr);
                                    a2.r = lh7.n(str);
                                    ip4Var = new ip4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || p6d.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((p4c) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        hj7Var2 = hj7Var;
                                        hj7Var2.h = ip4Var;
                                    } else {
                                        hj7Var2 = hj7Var;
                                        hj7Var2.c.g(ip4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(hj7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    ch7Var2 = ch7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    ch7Var5 = ch7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            av4Var = av4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            ch7 ch7Var72 = ip4Var2.m;
                            ArrayList arrayList132 = this.j;
                            ch7[] ch7VarArr2 = new ch7[4];
                            ch7VarArr2[i] = !arrayList132.isEmpty() ? null : new ch7(arrayList132);
                            ch7VarArr2[1] = ch7Var6;
                            ch7VarArr2[2] = ch7Var3;
                            ch7VarArr2[3] = ch7Var4;
                            qwe.f(i26, ch7Var, a2, ch7Var72, ch7VarArr2);
                            a2.r = lh7.n(str);
                            ip4Var = new ip4(a2);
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
                            hj7Var2 = hj7Var;
                            hj7Var2.h = ip4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(hj7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            ch7Var2 = ch7Var6;
                            a = str;
                            j4 = arrayList11;
                            ch7Var5 = ch7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    ch7Var2 = ch7Var6;
                    a = str;
                    j4 = arrayList11;
                    ch7Var5 = ch7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                hj7[] hj7VarArr = (hj7[]) arrayList8.toArray(new hj7[i]);
                this.G = hj7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[hj7VarArr.length][];
                    int[] iArr2 = new int[hj7VarArr.length];
                    long[] jArr3 = new long[hj7VarArr.length];
                    boolean[] zArr = new boolean[hj7VarArr.length];
                    for (int i38 = 0; i38 < hj7VarArr.length; i38++) {
                        jArr[i38] = new long[hj7VarArr[i38].b.b];
                        jArr3[i38] = hj7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < hj7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < hj7VarArr.length; i41++) {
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
                        p4c p4cVar4 = hj7VarArr[i40].b;
                        hj7[] hj7VarArr2 = hj7VarArr;
                        j3 += p4cVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = p4cVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        hj7VarArr = hj7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.D();
                this.F.m0(new gj7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((ej7) arrayDeque2.peek()).g.add(ej7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // n84
    public final n84 a() {
        return this;
    }

    @Override // n84
    public final void release() {
    }
}
