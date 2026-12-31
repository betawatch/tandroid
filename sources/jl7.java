// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jl7 implements w94 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public y94 F;
    public il7[] G;
    public long[][] H;
    public int I;
    public final shb a;
    public final int b;
    public final boolean c;
    public final h48 d;
    public final h48 e;
    public final h48 f;
    public final h48 g;
    public final ArrayDeque h;
    public final h3a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public wd9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public h48 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public jl7(shb shbVar, int i) {
        this.a = shbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        mp4 mp4Var = vr5.b;
        this.m = wd9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new h3a();
        this.j = new ArrayList();
        this.g = new h48(16);
        this.h = new ArrayDeque();
        this.d = new h48(jpg.a);
        this.e = new h48(6);
        this.f = new h48();
        this.s = -1;
        this.F = y94.v;
        this.G = new il7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof ok1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw k48.d("Atom size less than header length (unsupported).");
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
    @Override // w94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(x94 x94Var, d31 d31Var) {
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
        h48 h48Var;
        char c2;
        char c3;
        il7[] il7VarArr;
        int i4;
        boolean z;
        gj7 gj7Var;
        boolean z2;
        boolean z3;
        fl7 fl7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                h48 h48Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = x94Var.getPosition() + j5;
                        h48 h48Var3 = this.r;
                        if (h48Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                d31Var.a = x94Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    d31Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                x94Var.v((int) j5);
                            }
                        } else {
                            x94Var.readFully(h48Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                h48Var3.N(8);
                                int i7 = h48Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    h48Var3.O(4);
                                    while (true) {
                                        if (h48Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = h48Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((fl7) arrayDeque.peek()).f.add(new gl7(this.o, h48Var3));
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
                            long position3 = x94Var.getPosition();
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
                                    il7[] il7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= il7VarArr2.length) {
                                        break;
                                    }
                                    il7 il7Var = il7VarArr2[i9];
                                    int i13 = il7Var.g;
                                    n8f n8fVar = il7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == n8fVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = n8fVar.f[i13];
                                        if (il7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (il7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = n8fVar.c[i13];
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
                            il7 il7Var2 = this.G[i8];
                            m8f m8fVar = il7Var2.c;
                            n8f n8fVar2 = il7Var2.b;
                            e8f e8fVar = il7Var2.a;
                            int i16 = il7Var2.g;
                            long[] jArr2 = n8fVar2.c;
                            int[] iArr = n8fVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            hdf hdfVar = il7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                d31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = e8fVar.h;
                            int i18 = e8fVar.k;
                            qq4 qq4Var = e8fVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            x94Var.v((int) j16);
                            String str = qq4Var.t;
                            String str2 = qq4Var.t;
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
                                qq4 qq4Var2 = il7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        jo7.b(i17, h48Var2);
                                        m8fVar.e(7, h48Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (qq4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            h48Var2.K(4);
                                            x94Var.c(0, 4, h48Var2.a);
                                            x94Var.t();
                                            ql7 ql7Var = new ql7();
                                            if (ql7Var.a(h48Var2.m()) && !Objects.equals(qq4Var2.t, ql7Var.b)) {
                                                pq4 a = qq4Var2.a();
                                                String str3 = ql7Var.b;
                                                str3.getClass();
                                                a.s = rj7.n(str3);
                                                qq4Var2 = new qq4(a);
                                            }
                                            m8fVar.g(qq4Var2);
                                            il7Var2.h = null;
                                        } else if (vcg.e(str2)) {
                                            m8fVar.g(vcg.h(x94Var, i17, qq4Var2));
                                            il7Var2.h = null;
                                        }
                                    }
                                    if (hdfVar != null) {
                                        hdfVar.c(x94Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = m8fVar.f(x94Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                h48 h48Var4 = this.e;
                                byte[] bArr = h48Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || jpg.e(qq4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = jpg.e(qq4Var);
                                            i = i18 + i2;
                                        }
                                        x94Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        h48Var4.N(0);
                                        int m = h48Var4.m();
                                        if (m < 0) {
                                            throw k48.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        h48 h48Var5 = this.d;
                                        h48Var5.N(0);
                                        m8fVar.e(4, h48Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            m8fVar.e(i2, h48Var4);
                                            this.u += i2;
                                            if (jpg.d(bArr, i2, qq4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = m8fVar.f(x94Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = n8fVar2.f[i16];
                            int i24 = n8fVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (hdfVar != null) {
                                hdfVar.b(m8fVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == n8fVar2.b) {
                                    hdfVar.a(m8fVar, null);
                                }
                            } else {
                                m8fVar.a(j17, i25, i23, 0, null);
                            }
                            il7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                une.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            n8f n8fVar3 = (n8f) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = n8fVar3.b;
                            long[] jArr3 = n8fVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = n8fVar3.c[i27];
                                if (x94Var.getPosition() != j18) {
                                    d31Var.a = j18;
                                    return 1;
                                }
                                int i29 = n8fVar3.d[this.D];
                                h48Var2.K(i29);
                                x94Var.readFully(h48Var2.a, 0, i29);
                                String y = h48Var2.y(Math.min(h48Var2.H(), h48Var2.a()), StandardCharsets.UTF_8);
                                long n0 = pjf.n0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new qk1(n0, i30 < n8fVar3.b ? pjf.n0(jArr3[i30]) : pjf.n0(n8fVar3.i), false, new k26(null, y)));
                                this.D++;
                                return 0;
                            }
                            il7[] il7VarArr3 = this.G;
                            int length = il7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                il7 il7Var3 = il7VarArr3[i31];
                                if (il7Var3.a.l == n8fVar3.a.a) {
                                    qq4 qq4Var3 = il7Var3.h;
                                    qq4Var3.getClass();
                                    ij7 ij7Var = qq4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (ij7Var != null) {
                                        z = z4;
                                        tr5 p = vr5.p();
                                        gj7[] gj7VarArr = ij7Var.a;
                                        int length2 = gj7VarArr.length;
                                        while (i5 < length2) {
                                            gj7 gj7Var2 = gj7VarArr[i5];
                                            il7[] il7VarArr4 = il7VarArr3;
                                            int i32 = length;
                                            if (gj7.class.isAssignableFrom(gj7Var2.getClass())) {
                                                gj7Var = (gj7) gj7.class.cast(gj7Var2);
                                            }
                                            gj7Var = null;
                                            if (gj7Var != null) {
                                                p.c(gj7Var);
                                            }
                                            i5++;
                                            il7VarArr3 = il7VarArr4;
                                            length = i32;
                                        }
                                        il7VarArr = il7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.g());
                                    } else {
                                        il7VarArr = il7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    pq4 a2 = qq4Var3.a();
                                    a2.l = new ij7(arrayList3);
                                    qq4 qq4Var4 = new qq4(a2);
                                    String str4 = qq4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || vcg.e(str4)) {
                                        il7Var3.h = qq4Var4;
                                    } else {
                                        il7Var3.c.g(qq4Var4);
                                        il7Var3.h = null;
                                    }
                                } else {
                                    il7VarArr = il7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                il7VarArr3 = il7VarArr;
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
                        h3a h3aVar = this.i;
                        ArrayList arrayList4 = h3aVar.a;
                        byte b2 = h3aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = x94Var.getLength();
                                    int i33 = h3aVar.c - 20;
                                    h48 h48Var6 = new h48(i33);
                                    x94Var.readFully(h48Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        h48Var6.O(2);
                                        short q = h48Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            h48Var = h48Var6;
                                            arrayList4.add(new g3a((length3 - h3aVar.c) - h48Var6.o(), h48Var.o()));
                                        } else {
                                            h48Var6.O(8);
                                            h48Var = h48Var6;
                                        }
                                        i34++;
                                        h48Var6 = h48Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        d31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        h3aVar.b = (byte) 3;
                                        j4 = ((g3a) arrayList4.get(0)).a;
                                        d31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        une.a();
                                        return 0;
                                    }
                                    long position4 = x94Var.getPosition();
                                    int length4 = (int) ((x94Var.getLength() - x94Var.getPosition()) - h3aVar.c);
                                    h48 h48Var7 = new h48(length4);
                                    x94Var.readFully(h48Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        g3a g3aVar = (g3a) arrayList4.get(i35);
                                        h48Var7.N((int) (g3aVar.a - position4));
                                        h48Var7.O(i6);
                                        int o = h48Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = h48Var7.y(o, charset);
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
                                                throw k48.a("Invalid SEF name", null);
                                        }
                                        int i36 = g3aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List p0 = h3a.e.p0(h48Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < p0.size(); i37++) {
                                                List p02 = h3a.d.p0((CharSequence) p0.get(i37));
                                                if (p02.size() != 3) {
                                                    throw k48.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new rqa(Long.parseLong((String) p02.get(0)), 1 << (Integer.parseInt((String) p02.get(2)) - 1), Long.parseLong((String) p02.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw k48.a(null, e);
                                                }
                                            }
                                            this.j.add(new sqa(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            une.a();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    d31Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                h48 h48Var8 = new h48(8);
                                x94Var.readFully(h48Var8.a, 0, 8);
                                h3aVar.c = h48Var8.o() + 8;
                                if (h48Var8.m() != 1397048916) {
                                    d31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = x94Var.getPosition() - (h3aVar.c - 12);
                                    d31Var.a = position;
                                    h3aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = x94Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            d31Var.a = j19;
                            i3 = 1;
                            h3aVar.b = (byte) 1;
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
                    h48 h48Var9 = this.g;
                    if (i38 == 0) {
                        if (!x94Var.e(h48Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        h48Var9.N(0);
                        this.p = h48Var9.C();
                        this.o = h48Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        x94Var.readFully(h48Var9.a, 8, 8);
                        this.q += 8;
                        this.p = h48Var9.G();
                    } else if (j20 == 0) {
                        long length6 = x94Var.getLength();
                        if (length6 == -1 && (fl7Var = (fl7) arrayDeque.peek()) != null) {
                            length6 = fl7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - x94Var.getPosition()) + this.q;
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
                        long position5 = x94Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            h48Var2.K(8);
                            x94Var.c(0, 8, h48Var2.a);
                            f01.a(h48Var2);
                            x94Var.v(h48Var2.b);
                            x94Var.t();
                        }
                        arrayDeque.push(new fl7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        a7i.q(i39 == 8);
                        a7i.q(this.p <= 2147483647L);
                        h48 h48Var10 = new h48((int) this.p);
                        System.arraycopy(h48Var9.a, 0, h48Var10.a, 0, 8);
                        this.r = h48Var10;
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

    @Override // w94
    public final boolean c(x94 x94Var) {
        wd9 wd9Var;
        zqa a = arg.a(x94Var, false);
        if (a != null) {
            wd9Var = vr5.u(a);
        } else {
            mp4 mp4Var = vr5.b;
            wd9Var = wd9.e;
        }
        this.m = wd9Var;
        return a == null;
    }

    @Override // w94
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
                h3a h3aVar = this.i;
                h3aVar.a.clear();
                h3aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (il7 il7Var : this.G) {
            n8f n8fVar = il7Var.b;
            int a = n8fVar.a(j2);
            if (a == -1) {
                a = n8fVar.b(j2);
            }
            il7Var.g = a;
            hdf hdfVar = il7Var.d;
            if (hdfVar != null) {
                hdfVar.b = false;
                hdfVar.c = 0;
            }
        }
    }

    @Override // w94
    public final List e() {
        return this.m;
    }

    @Override // w94
    public final void f(y94 y94Var) {
        if ((this.b & 16) == 0) {
            y94Var = new gk4(y94Var, this.a);
        }
        this.F = y94Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((eq6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((eq6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((eq6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        ij7 ij7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        ij7 ij7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        ij7 ij7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        il7 il7Var;
        long j2;
        int i4;
        ij7 ij7Var4;
        qq4 qq4Var;
        int i5;
        int i6;
        il7 il7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        gj7 gj7Var;
        gj7 gj7Var2;
        gj7 gj7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((fl7) arrayDeque2.peek()).e != j) {
                break;
            }
            fl7 fl7Var = (fl7) arrayDeque2.pop();
            if (fl7Var.b == 1836019574) {
                fl7 u = fl7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    ij7Var = f01.f(u);
                    if (this.A) {
                        ij7Var.getClass();
                        gj7[] gj7VarArr = ij7Var.a;
                        int length = gj7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                gj7Var2 = null;
                                break;
                            }
                            gj7 gj7Var4 = gj7VarArr[i13];
                            if (eq6.class.isAssignableFrom(gj7Var4.getClass())) {
                                gj7Var2 = (gj7) eq6.class.cast(gj7Var4);
                            }
                            gj7Var2 = null;
                            if (gj7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        eq6 eq6Var = (eq6) gj7Var2;
                        if (eq6Var != null && eq6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = gj7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                gj7Var3 = null;
                                break;
                            }
                            gj7 gj7Var5 = gj7VarArr[i14];
                            if (eq6.class.isAssignableFrom(gj7Var5.getClass())) {
                                gj7Var3 = (gj7) eq6.class.cast(gj7Var5);
                            }
                            gj7Var3 = null;
                            if (gj7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        eq6 eq6Var2 = (eq6) gj7Var3;
                        eq6Var2.getClass();
                        ArrayList d = eq6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = zo6.h(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (ij7Var != null && (i12 & 64) != 0) {
                            gj7[] gj7VarArr2 = ij7Var.a;
                            int length3 = gj7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    gj7Var = null;
                                    break;
                                }
                                gj7 gj7Var6 = gj7VarArr2[i16];
                                if (eq6.class.isAssignableFrom(gj7Var6.getClass())) {
                                    gj7Var = (gj7) eq6.class.cast(gj7Var6);
                                }
                                gj7Var = null;
                                if (gj7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            eq6 eq6Var3 = (eq6) gj7Var;
                            if (eq6Var3 != null) {
                                long G = new h48(eq6Var3.b).G();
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
                    ij7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                gx4 gx4Var = new gx4();
                gl7 v = fl7Var.v(1969517665);
                if (v != null) {
                    ij7Var2 = f01.k(v, (i12 & 512) != 0 ? 1 : i);
                    gx4Var.b(ij7Var2);
                } else {
                    ij7Var2 = null;
                }
                gl7 v2 = fl7Var.v(1836476516);
                v2.getClass();
                gj7[] gj7VarArr3 = new gj7[1];
                gj7VarArr3[i] = f01.g(v2.e);
                ij7 ij7Var5 = new ij7(gj7VarArr3);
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
                ArrayList j4 = f01.j(fl7Var, gx4Var, -9223372036854775807L, null, z2, z4, new ot4(this, (byte) 2), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    a7i.p("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    n8f n8fVar = (n8f) obj;
                    int i19 = n8fVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(n8fVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    n8f n8fVar2 = (n8f) obj2;
                    if (arrayList10.contains(Integer.valueOf(n8fVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(n8fVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = g4i.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    n8f n8fVar3 = (n8f) j4.get(i22);
                    ij7 ij7Var6 = ij7Var2;
                    int i24 = n8fVar3.b;
                    long[] jArr2 = n8fVar3.f;
                    ArrayList arrayList11 = j4;
                    e8f e8fVar = n8fVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        ij7Var3 = ij7Var5;
                    } else {
                        str = a;
                        boolean z6 = e8fVar.m;
                        qq4 qq4Var2 = e8fVar.g;
                        ij7Var3 = ij7Var5;
                        int i25 = e8fVar.l;
                        arrayList3 = arrayList8;
                        int i26 = e8fVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            m8f D1 = this.F.D1(i23, i26);
                            il7 il7Var3 = new il7(e8fVar, n8fVar3, D1);
                            gx4 gx4Var2 = gx4Var;
                            long j6 = e8fVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = n8fVar3.i;
                            }
                            D1.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = qq4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = n8fVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            pq4 a2 = qq4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = qq4Var2.f;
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
                            int[] iArr = n8fVar3.h;
                            boolean z7 = n8fVar3.j;
                            if (!rj7.m(qq4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                il7Var = il7Var3;
                            } else {
                                int min = Math.min(z7 ? n8fVar3.b : iArr.length, 20);
                                a7i.q(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                il7Var = il7Var3;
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
                                        int i36 = n8fVar3.d[i35];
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
                                        gye gyeVar = new gye(j2);
                                        i4 = 1;
                                        gj7[] gj7VarArr4 = new gj7[1];
                                        gj7VarArr4[i] = gyeVar;
                                        ij7Var4 = new ij7(gj7VarArr4);
                                    } else {
                                        i4 = 1;
                                        ij7Var4 = null;
                                    }
                                    gx4Var = gx4Var2;
                                    if (i26 == i4 && (i8 = gx4Var.a) != -1 && (i9 = gx4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    ij7 ij7Var7 = qq4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    ij7[] ij7VarArr = new ij7[4];
                                    ij7VarArr[i] = !arrayList13.isEmpty() ? null : new ij7(arrayList13);
                                    ij7VarArr[1] = ij7Var6;
                                    ij7VarArr[2] = ij7Var3;
                                    ij7VarArr[3] = ij7Var4;
                                    f4i.f(i26, ij7Var, a2, ij7Var7, ij7VarArr);
                                    a2.r = rj7.n(str);
                                    qq4Var = new qq4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || vcg.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((n8f) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        il7Var2 = il7Var;
                                        il7Var2.h = qq4Var;
                                    } else {
                                        il7Var2 = il7Var;
                                        il7Var2.c.g(qq4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(il7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    ij7Var2 = ij7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    ij7Var5 = ij7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            gx4Var = gx4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            ij7 ij7Var72 = qq4Var2.m;
                            ArrayList arrayList132 = this.j;
                            ij7[] ij7VarArr2 = new ij7[4];
                            ij7VarArr2[i] = !arrayList132.isEmpty() ? null : new ij7(arrayList132);
                            ij7VarArr2[1] = ij7Var6;
                            ij7VarArr2[2] = ij7Var3;
                            ij7VarArr2[3] = ij7Var4;
                            f4i.f(i26, ij7Var, a2, ij7Var72, ij7VarArr2);
                            a2.r = rj7.n(str);
                            qq4Var = new qq4(a2);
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
                            il7Var2 = il7Var;
                            il7Var2.h = qq4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(il7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            ij7Var2 = ij7Var6;
                            a = str;
                            j4 = arrayList11;
                            ij7Var5 = ij7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    ij7Var2 = ij7Var6;
                    a = str;
                    j4 = arrayList11;
                    ij7Var5 = ij7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                il7[] il7VarArr = (il7[]) arrayList8.toArray(new il7[i]);
                this.G = il7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[il7VarArr.length][];
                    int[] iArr2 = new int[il7VarArr.length];
                    long[] jArr3 = new long[il7VarArr.length];
                    boolean[] zArr = new boolean[il7VarArr.length];
                    for (int i38 = 0; i38 < il7VarArr.length; i38++) {
                        jArr[i38] = new long[il7VarArr[i38].b.b];
                        jArr3[i38] = il7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < il7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < il7VarArr.length; i41++) {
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
                        n8f n8fVar4 = il7VarArr[i40].b;
                        il7[] il7VarArr2 = il7VarArr;
                        j3 += n8fVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = n8fVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        il7VarArr = il7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.O0();
                this.F.S1(new hl7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((fl7) arrayDeque2.peek()).g.add(fl7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // w94
    public final w94 a() {
        return this;
    }

    @Override // w94
    public final void release() {
    }
}
