// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sm7 implements ia4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public ka4 F;
    public rm7[] G;
    public long[][] H;
    public int I;
    public final hmb a;
    public final int b;
    public final boolean c;
    public final r48 d;
    public final r48 e;
    public final r48 f;
    public final r48 g;
    public final ArrayDeque h;
    public final j6a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public ig9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public r48 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public sm7(hmb hmbVar, int i) {
        this.a = hmbVar;
        this.b = i;
        this.c = (i & 256) != 0;
        ws5 ws5Var = ys5.b;
        this.m = ig9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new j6a();
        this.j = new ArrayList();
        this.g = new r48(16);
        this.h = new ArrayDeque();
        this.d = new r48(fod.a);
        this.e = new r48(6);
        this.f = new r48();
        this.s = -1;
        this.F = ka4.v;
        this.G = new rm7[0];
        this.k = new ArrayList();
        this.l = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x06e8, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00f0, code lost:
    
        if ((r1 instanceof yk1) != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0770, code lost:
    
        throw u48.d("Atom size less than header length (unsupported).");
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
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ja4 ja4Var, z21 z21Var) {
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
        r48 r48Var;
        char c2;
        char c3;
        rm7[] rm7VarArr;
        int i4;
        boolean z;
        pk7 pk7Var;
        boolean z2;
        boolean z3;
        om7 om7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                r48 r48Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = ja4Var.getPosition() + j5;
                        r48 r48Var3 = this.r;
                        if (r48Var3 == null) {
                            if (!this.x && this.o == 1835295092) {
                                this.I = 1;
                            }
                            if (j5 >= 262144) {
                                z21Var.a = ja4Var.getPosition() + j5;
                                z2 = true;
                                g(position2);
                                i3 = 1;
                                if (this.y) {
                                    z3 = z2;
                                } else {
                                    this.A = true;
                                    z21Var.a = this.z;
                                    this.y = false;
                                    z3 = true;
                                }
                                if (z3 && this.n != 2) {
                                    break;
                                }
                            } else {
                                ja4Var.n((int) j5);
                            }
                        } else {
                            ja4Var.readFully(r48Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                r48Var3.N(8);
                                int i7 = r48Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    r48Var3.O(4);
                                    while (true) {
                                        if (r48Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = r48Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((om7) arrayDeque.peek()).f.add(new pm7(this.o, r48Var3));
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
                            long position3 = ja4Var.getPosition();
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
                                    rm7[] rm7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= rm7VarArr2.length) {
                                        break;
                                    }
                                    rm7 rm7Var = rm7VarArr2[i9];
                                    int i13 = rm7Var.g;
                                    q9c q9cVar = rm7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == q9cVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = q9cVar.f[i13];
                                        if (rm7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (rm7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = q9cVar.c[i13];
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
                            rm7 rm7Var2 = this.G[i8];
                            p9c p9cVar = rm7Var2.c;
                            q9c q9cVar2 = rm7Var2.b;
                            h9c h9cVar = rm7Var2.a;
                            int i16 = rm7Var2.g;
                            long[] jArr2 = q9cVar2.c;
                            int[] iArr = q9cVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            ydc ydcVar = rm7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                z21Var.a = j15;
                                return 1;
                            }
                            boolean z9 = h9cVar.h;
                            int i18 = h9cVar.k;
                            or4 or4Var = h9cVar.g;
                            if (z9) {
                                j16 += 8;
                                i17 -= 8;
                            }
                            ja4Var.n((int) j16);
                            String str = or4Var.t;
                            String str2 = or4Var.t;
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
                                or4 or4Var2 = rm7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        ip7.b(i17, r48Var2);
                                        p9cVar.e(7, r48Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (or4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            r48Var2.K(4);
                                            ja4Var.b(0, 4, r48Var2.a);
                                            ja4Var.j();
                                            wm7 wm7Var = new wm7();
                                            if (wm7Var.a(r48Var2.m()) && !Objects.equals(or4Var2.t, wm7Var.b)) {
                                                nr4 a = or4Var2.a();
                                                String str3 = wm7Var.b;
                                                str3.getClass();
                                                a.s = al7.n(str3);
                                                or4Var2 = new or4(a);
                                            }
                                            p9cVar.g(or4Var2);
                                            rm7Var2.h = null;
                                        } else if (ecd.e(str2)) {
                                            p9cVar.g(ecd.h(ja4Var, i17, or4Var2));
                                            rm7Var2.h = null;
                                        }
                                    }
                                    if (ydcVar != null) {
                                        ydcVar.c(ja4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = p9cVar.f(ja4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                r48 r48Var4 = this.e;
                                byte[] bArr = r48Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || fod.e(or4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = fod.e(or4Var);
                                            i = i18 + i2;
                                        }
                                        ja4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        r48Var4.N(0);
                                        int m = r48Var4.m();
                                        if (m < 0) {
                                            throw u48.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        r48 r48Var5 = this.d;
                                        r48Var5.N(0);
                                        p9cVar.e(4, r48Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            p9cVar.e(i2, r48Var4);
                                            this.u += i2;
                                            if (fod.d(bArr, i2, or4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = p9cVar.f(ja4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = q9cVar2.f[i16];
                            int i24 = q9cVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (ydcVar != null) {
                                ydcVar.b(p9cVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == q9cVar2.b) {
                                    ydcVar.a(p9cVar, null);
                                }
                            } else {
                                p9cVar.a(j17, i25, i23, 0, null);
                            }
                            rm7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                fpb.b();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            q9c q9cVar3 = (q9c) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = q9cVar3.b;
                            long[] jArr3 = q9cVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = q9cVar3.c[i27];
                                if (ja4Var.getPosition() != j18) {
                                    z21Var.a = j18;
                                    return 1;
                                }
                                int i29 = q9cVar3.d[this.D];
                                r48Var2.K(i29);
                                ja4Var.readFully(r48Var2.a, 0, i29);
                                String y = r48Var2.y(Math.min(r48Var2.H(), r48Var2.a()), StandardCharsets.UTF_8);
                                long i0 = dkc.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new al1(i0, i30 < q9cVar3.b ? dkc.i0(jArr3[i30]) : dkc.i0(q9cVar3.i), false, new j36(null, y)));
                                this.D++;
                                return 0;
                            }
                            rm7[] rm7VarArr3 = this.G;
                            int length = rm7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                rm7 rm7Var3 = rm7VarArr3[i31];
                                if (rm7Var3.a.l == q9cVar3.a.a) {
                                    or4 or4Var3 = rm7Var3.h;
                                    or4Var3.getClass();
                                    rk7 rk7Var = or4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (rk7Var != null) {
                                        z = z4;
                                        vs5 p = ys5.p();
                                        pk7[] pk7VarArr = rk7Var.a;
                                        int length2 = pk7VarArr.length;
                                        while (i5 < length2) {
                                            pk7 pk7Var2 = pk7VarArr[i5];
                                            rm7[] rm7VarArr4 = rm7VarArr3;
                                            int i32 = length;
                                            if (pk7.class.isAssignableFrom(pk7Var2.getClass())) {
                                                pk7Var = (pk7) pk7.class.cast(pk7Var2);
                                            }
                                            pk7Var = null;
                                            if (pk7Var != null) {
                                                p.c(pk7Var);
                                            }
                                            i5++;
                                            rm7VarArr3 = rm7VarArr4;
                                            length = i32;
                                        }
                                        rm7VarArr = rm7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        rm7VarArr = rm7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    nr4 a2 = or4Var3.a();
                                    a2.l = new rk7(arrayList3);
                                    or4 or4Var4 = new or4(a2);
                                    String str4 = or4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || ecd.e(str4)) {
                                        rm7Var3.h = or4Var4;
                                    } else {
                                        rm7Var3.c.g(or4Var4);
                                        rm7Var3.h = null;
                                    }
                                } else {
                                    rm7VarArr = rm7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                rm7VarArr3 = rm7VarArr;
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
                        j6a j6aVar = this.i;
                        ArrayList arrayList4 = j6aVar.a;
                        byte b2 = j6aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = ja4Var.getLength();
                                    int i33 = j6aVar.c - 20;
                                    r48 r48Var6 = new r48(i33);
                                    ja4Var.readFully(r48Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        r48Var6.O(2);
                                        short q = r48Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            r48Var = r48Var6;
                                            arrayList4.add(new i6a((length3 - j6aVar.c) - r48Var6.o(), r48Var.o()));
                                        } else {
                                            r48Var6.O(8);
                                            r48Var = r48Var6;
                                        }
                                        i34++;
                                        r48Var6 = r48Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        z21Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        j6aVar.b = (byte) 3;
                                        j4 = ((i6a) arrayList4.get(0)).a;
                                        z21Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        fpb.b();
                                        return 0;
                                    }
                                    long position4 = ja4Var.getPosition();
                                    int length4 = (int) ((ja4Var.getLength() - ja4Var.getPosition()) - j6aVar.c);
                                    r48 r48Var7 = new r48(length4);
                                    ja4Var.readFully(r48Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        i6a i6aVar = (i6a) arrayList4.get(i35);
                                        r48Var7.N((int) (i6aVar.a - position4));
                                        r48Var7.O(i6);
                                        int o = r48Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = r48Var7.y(o, charset);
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
                                                throw u48.a("Invalid SEF name", null);
                                        }
                                        int i36 = i6aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List L = j6a.e.L(r48Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < L.size(); i37++) {
                                                List L2 = j6a.d.L((CharSequence) L.get(i37));
                                                if (L2.size() != 3) {
                                                    throw u48.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new zua(Long.parseLong((String) L2.get(0)), 1 << (Integer.parseInt((String) L2.get(2)) - 1), Long.parseLong((String) L2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw u48.a(null, e);
                                                }
                                            }
                                            this.j.add(new ava(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            fpb.b();
                                            return 0;
                                        }
                                        i35++;
                                        i6 = 4;
                                    }
                                    z21Var.a = 0L;
                                    j3 = 0;
                                    i3 = 1;
                                    j2 = 0;
                                }
                            } else {
                                r48 r48Var8 = new r48(8);
                                ja4Var.readFully(r48Var8.a, 0, 8);
                                j6aVar.c = r48Var8.o() + 8;
                                if (r48Var8.m() != 1397048916) {
                                    z21Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = ja4Var.getPosition() - (j6aVar.c - 12);
                                    z21Var.a = position;
                                    j6aVar.b = (byte) 2;
                                }
                                j2 = position;
                            }
                            j3 = 0;
                            i3 = 1;
                        } else {
                            long length5 = ja4Var.getLength();
                            long j19 = (length5 == -1 || length5 < 8) ? 0L : length5 - 8;
                            z21Var.a = j19;
                            i3 = 1;
                            j6aVar.b = (byte) 1;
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
                    r48 r48Var9 = this.g;
                    if (i38 == 0) {
                        if (!ja4Var.c(r48Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        r48Var9.N(0);
                        this.p = r48Var9.C();
                        this.o = r48Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        ja4Var.readFully(r48Var9.a, 8, 8);
                        this.q += 8;
                        this.p = r48Var9.G();
                    } else if (j20 == 0) {
                        long length6 = ja4Var.getLength();
                        if (length6 == -1 && (om7Var = (om7) arrayDeque.peek()) != null) {
                            length6 = om7Var.e;
                        }
                        if (length6 != -1) {
                            this.p = (length6 - ja4Var.getPosition()) + this.q;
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
                        long position5 = ja4Var.getPosition();
                        long j23 = this.p;
                        long j24 = this.q;
                        long j25 = (position5 + j23) - j24;
                        if (j23 != j24 && this.o == 1835365473) {
                            r48Var2.K(8);
                            ja4Var.b(0, 8, r48Var2.a);
                            d01.a(r48Var2);
                            ja4Var.n(r48Var2.b);
                            ja4Var.j();
                        }
                        arrayDeque.push(new om7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        u4f.p(i39 == 8);
                        u4f.p(this.p <= 2147483647L);
                        r48 r48Var10 = new r48((int) this.p);
                        System.arraycopy(r48Var9.a, 0, r48Var10.a, 0, 8);
                        this.r = r48Var10;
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

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        ig9 ig9Var;
        iva a = fqd.a(ja4Var, false);
        if (a != null) {
            ig9Var = ys5.u(a);
        } else {
            ws5 ws5Var = ys5.b;
            ig9Var = ig9.e;
        }
        this.m = ig9Var;
        return a == null;
    }

    @Override // ia4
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
                j6a j6aVar = this.i;
                j6aVar.a.clear();
                j6aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (rm7 rm7Var : this.G) {
            q9c q9cVar = rm7Var.b;
            int a = q9cVar.a(j2);
            if (a == -1) {
                a = q9cVar.b(j2);
            }
            rm7Var.g = a;
            ydc ydcVar = rm7Var.d;
            if (ydcVar != null) {
                ydcVar.b = false;
                ydcVar.c = 0;
            }
        }
    }

    @Override // ia4
    public final List e() {
        return this.m;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        if ((this.b & 16) == 0) {
            ka4Var = new dl4(ka4Var, this.a);
        }
        this.F = ka4Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (((nq6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((nq6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((nq6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        rk7 rk7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        rk7 rk7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        rk7 rk7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        rm7 rm7Var;
        long j2;
        int i4;
        rk7 rk7Var4;
        or4 or4Var;
        int i5;
        int i6;
        rm7 rm7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        pk7 pk7Var;
        pk7 pk7Var2;
        pk7 pk7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((om7) arrayDeque2.peek()).e != j) {
                break;
            }
            om7 om7Var = (om7) arrayDeque2.pop();
            if (om7Var.b == 1836019574) {
                om7 u = om7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    rk7Var = d01.f(u);
                    if (this.A) {
                        rk7Var.getClass();
                        pk7[] pk7VarArr = rk7Var.a;
                        int length = pk7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                pk7Var2 = null;
                                break;
                            }
                            pk7 pk7Var4 = pk7VarArr[i13];
                            if (nq6.class.isAssignableFrom(pk7Var4.getClass())) {
                                pk7Var2 = (pk7) nq6.class.cast(pk7Var4);
                            }
                            pk7Var2 = null;
                            if (pk7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        nq6 nq6Var = (nq6) pk7Var2;
                        if (nq6Var != null && nq6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = pk7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                pk7Var3 = null;
                                break;
                            }
                            pk7 pk7Var5 = pk7VarArr[i14];
                            if (nq6.class.isAssignableFrom(pk7Var5.getClass())) {
                                pk7Var3 = (pk7) nq6.class.cast(pk7Var5);
                            }
                            pk7Var3 = null;
                            if (pk7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        nq6 nq6Var2 = (nq6) pk7Var3;
                        nq6Var2.getClass();
                        ArrayList d = nq6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = xg4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (rk7Var != null && (i12 & 64) != 0) {
                            pk7[] pk7VarArr2 = rk7Var.a;
                            int length3 = pk7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    pk7Var = null;
                                    break;
                                }
                                pk7 pk7Var6 = pk7VarArr2[i16];
                                if (nq6.class.isAssignableFrom(pk7Var6.getClass())) {
                                    pk7Var = (pk7) nq6.class.cast(pk7Var6);
                                }
                                pk7Var = null;
                                if (pk7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            nq6 nq6Var3 = (nq6) pk7Var;
                            if (nq6Var3 != null) {
                                long G = new r48(nq6Var3.b).G();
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
                    rk7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                by4 by4Var = new by4();
                pm7 v = om7Var.v(1969517665);
                if (v != null) {
                    rk7Var2 = d01.k(v, (i12 & 512) != 0 ? 1 : i);
                    by4Var.b(rk7Var2);
                } else {
                    rk7Var2 = null;
                }
                pm7 v2 = om7Var.v(1836476516);
                v2.getClass();
                pk7[] pk7VarArr3 = new pk7[1];
                pk7VarArr3[i] = d01.g(v2.e);
                rk7 rk7Var5 = new rk7(pk7VarArr3);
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
                ArrayList j4 = d01.j(om7Var, by4Var, -9223372036854775807L, null, z2, z4, new iu4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    u4f.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    q9c q9cVar = (q9c) obj;
                    int i19 = q9cVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(q9cVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    q9c q9cVar2 = (q9c) obj2;
                    if (arrayList10.contains(Integer.valueOf(q9cVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(q9cVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = o2f.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    q9c q9cVar3 = (q9c) j4.get(i22);
                    rk7 rk7Var6 = rk7Var2;
                    int i24 = q9cVar3.b;
                    long[] jArr2 = q9cVar3.f;
                    ArrayList arrayList11 = j4;
                    h9c h9cVar = q9cVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        rk7Var3 = rk7Var5;
                    } else {
                        str = a;
                        boolean z6 = h9cVar.m;
                        or4 or4Var2 = h9cVar.g;
                        rk7Var3 = rk7Var5;
                        int i25 = h9cVar.l;
                        arrayList3 = arrayList8;
                        int i26 = h9cVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            p9c a0 = this.F.a0(i23, i26);
                            rm7 rm7Var3 = new rm7(h9cVar, q9cVar3, a0);
                            by4 by4Var2 = by4Var;
                            long j6 = h9cVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = q9cVar3.i;
                            }
                            a0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = or4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = q9cVar3.e;
                            int i29 = equals ? i28 << 4 : i28 + 30;
                            nr4 a2 = or4Var2.a();
                            a2.t = i29;
                            if (i26 == 2) {
                                int i30 = or4Var2.f;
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
                            int[] iArr = q9cVar3.h;
                            boolean z7 = q9cVar3.j;
                            if (!al7.m(or4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                rm7Var = rm7Var3;
                            } else {
                                int min = Math.min(z7 ? q9cVar3.b : iArr.length, 20);
                                u4f.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                rm7Var = rm7Var3;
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
                                        int i36 = q9cVar3.d[i35];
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
                                        fzb fzbVar = new fzb(j2);
                                        i4 = 1;
                                        pk7[] pk7VarArr4 = new pk7[1];
                                        pk7VarArr4[i] = fzbVar;
                                        rk7Var4 = new rk7(pk7VarArr4);
                                    } else {
                                        i4 = 1;
                                        rk7Var4 = null;
                                    }
                                    by4Var = by4Var2;
                                    if (i26 == i4 && (i8 = by4Var.a) != -1 && (i9 = by4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    rk7 rk7Var7 = or4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    rk7[] rk7VarArr = new rk7[4];
                                    rk7VarArr[i] = !arrayList13.isEmpty() ? null : new rk7(arrayList13);
                                    rk7VarArr[1] = rk7Var6;
                                    rk7VarArr[2] = rk7Var3;
                                    rk7VarArr[3] = rk7Var4;
                                    n2f.f(i26, rk7Var, a2, rk7Var7, rk7VarArr);
                                    a2.r = al7.n(str);
                                    or4Var = new or4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || ecd.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((q9c) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        rm7Var2 = rm7Var;
                                        rm7Var2.h = or4Var;
                                    } else {
                                        rm7Var2 = rm7Var;
                                        rm7Var2.c.g(or4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(rm7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    rk7Var2 = rk7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    rk7Var5 = rk7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            by4Var = by4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            rk7 rk7Var72 = or4Var2.m;
                            ArrayList arrayList132 = this.j;
                            rk7[] rk7VarArr2 = new rk7[4];
                            rk7VarArr2[i] = !arrayList132.isEmpty() ? null : new rk7(arrayList132);
                            rk7VarArr2[1] = rk7Var6;
                            rk7VarArr2[2] = rk7Var3;
                            rk7VarArr2[3] = rk7Var4;
                            n2f.f(i26, rk7Var, a2, rk7Var72, rk7VarArr2);
                            a2.r = al7.n(str);
                            or4Var = new or4(a2);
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
                            rm7Var2 = rm7Var;
                            rm7Var2.h = or4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(rm7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            rk7Var2 = rk7Var6;
                            a = str;
                            j4 = arrayList11;
                            rk7Var5 = rk7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    rk7Var2 = rk7Var6;
                    a = str;
                    j4 = arrayList11;
                    rk7Var5 = rk7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                rm7[] rm7VarArr = (rm7[]) arrayList8.toArray(new rm7[i]);
                this.G = rm7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[rm7VarArr.length][];
                    int[] iArr2 = new int[rm7VarArr.length];
                    long[] jArr3 = new long[rm7VarArr.length];
                    boolean[] zArr = new boolean[rm7VarArr.length];
                    for (int i38 = 0; i38 < rm7VarArr.length; i38++) {
                        jArr[i38] = new long[rm7VarArr[i38].b.b];
                        jArr3[i38] = rm7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < rm7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < rm7VarArr.length; i41++) {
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
                        q9c q9cVar4 = rm7VarArr[i40].b;
                        rm7[] rm7VarArr2 = rm7VarArr;
                        j3 += q9cVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = q9cVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        rm7VarArr = rm7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.B();
                this.F.l0(new qm7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((om7) arrayDeque2.peek()).g.add(om7Var);
            }
        }
        byte b = this.n;
        if (b == 4 || b == 2) {
            return;
        }
        this.n = (byte) 0;
        this.q = 0;
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
