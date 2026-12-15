// default package

import j$.util.Objects;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class mo7 implements cb4 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public long E;
    public eb4 F;
    public lo7[] G;
    public long[][] H;
    public int I;
    public final uob a;
    public final int b;
    public final boolean c;
    public final t68 d;
    public final t68 e;
    public final t68 f;
    public final t68 g;
    public final ArrayDeque h;
    public final f8a i;
    public final ArrayList j;
    public final ArrayList k;
    public final ArrayList l;
    public ji9 m;
    public byte n;
    public int o;
    public long p;
    public int q;
    public t68 r;
    public int s;
    public int t;
    public int u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public long z;

    public mo7(uob uobVar, int i) {
        this.a = uobVar;
        this.b = i;
        this.c = (i & 256) != 0;
        xu5 xu5Var = zu5.b;
        this.m = ji9.e;
        this.n = (i & 4) != 0 ? (byte) 3 : (byte) 0;
        this.i = new f8a();
        this.j = new ArrayList();
        this.g = new t68(16);
        this.h = new ArrayDeque();
        this.d = new t68(vqd.a);
        this.e = new t68(6);
        this.f = new t68();
        this.s = -1;
        this.F = eb4.v;
        this.G = new lo7[0];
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
    
        throw w68.d("Atom size less than header length (unsupported).");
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
        t68 t68Var;
        char c2;
        char c3;
        lo7[] lo7VarArr;
        int i4;
        boolean z;
        jm7 jm7Var;
        boolean z2;
        boolean z3;
        io7 io7Var;
        if (!this.c || !this.B) {
            while (true) {
                byte b = this.n;
                ArrayDeque arrayDeque = this.h;
                t68 t68Var2 = this.f;
                int i5 = 0;
                boolean z4 = true;
                if (b != 0) {
                    int i6 = 4;
                    if (b == 1) {
                        long j5 = this.p - this.q;
                        long position2 = db4Var.getPosition() + j5;
                        t68 t68Var3 = this.r;
                        if (t68Var3 == null) {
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
                            db4Var.readFully(t68Var3.a, this.q, (int) j5);
                            if (this.o == 1718909296) {
                                this.x = true;
                                t68Var3.N(8);
                                int i7 = t68Var3.m() != 1903435808 ? 0 : 1;
                                if (i7 == 0) {
                                    t68Var3.O(4);
                                    while (true) {
                                        if (t68Var3.a() <= 0) {
                                            i7 = 0;
                                            break;
                                        }
                                        i7 = t68Var3.m() != 1903435808 ? 0 : 1;
                                        if (i7 != 0) {
                                            break;
                                        }
                                    }
                                }
                                this.I = i7;
                            } else if (!arrayDeque.isEmpty()) {
                                ((io7) arrayDeque.peek()).f.add(new jo7(this.o, t68Var3));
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
                                    lo7[] lo7VarArr2 = this.G;
                                    j = position3;
                                    if (i9 >= lo7VarArr2.length) {
                                        break;
                                    }
                                    lo7 lo7Var = lo7VarArr2[i9];
                                    int i13 = lo7Var.g;
                                    gcc gccVar = lo7Var.b;
                                    boolean z7 = z5;
                                    if (i13 == gccVar.b) {
                                        z5 = z7;
                                    } else {
                                        int i14 = i11;
                                        int i15 = i12;
                                        long j11 = gccVar.f[i13];
                                        if (lo7Var.e) {
                                            j6 = Math.min(j6, j11);
                                        } else if (lo7Var.f && j11 < j7) {
                                            i10 = i9;
                                            j7 = j11;
                                        }
                                        long j12 = gccVar.c[i13];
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
                            lo7 lo7Var2 = this.G[i8];
                            fcc fccVar = lo7Var2.c;
                            gcc gccVar2 = lo7Var2.b;
                            xbc xbcVar = lo7Var2.a;
                            int i16 = lo7Var2.g;
                            long[] jArr2 = gccVar2.c;
                            int[] iArr = gccVar2.d;
                            long j15 = jArr2[i16] + this.E;
                            int i17 = iArr[i16];
                            pgc pgcVar = lo7Var2.d;
                            long j16 = (j15 - j) + this.t;
                            if (j16 < 0 || j16 >= 262144) {
                                e31Var.a = j15;
                                return 1;
                            }
                            boolean z9 = xbcVar.h;
                            int i18 = xbcVar.k;
                            is4 is4Var = xbcVar.g;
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
                                is4 is4Var2 = lo7Var2.h;
                                if ("audio/ac4".equals(str2)) {
                                    if (this.u == 0) {
                                        dr7.b(i17, t68Var2);
                                        fccVar.e(7, t68Var2);
                                        this.u += 7;
                                    }
                                    i17 += 7;
                                } else {
                                    if (is4Var2 != null) {
                                        if (Objects.equals(str2, "audio/mpeg")) {
                                            t68Var2.K(4);
                                            db4Var.b(0, 4, t68Var2.a);
                                            db4Var.i();
                                            qo7 qo7Var = new qo7();
                                            if (qo7Var.a(t68Var2.m()) && !Objects.equals(is4Var2.t, qo7Var.b)) {
                                                hs4 a = is4Var2.a();
                                                String str3 = qo7Var.b;
                                                str3.getClass();
                                                a.s = um7.n(str3);
                                                is4Var2 = new is4(a);
                                            }
                                            fccVar.g(is4Var2);
                                            lo7Var2.h = null;
                                        } else if (ted.e(str2)) {
                                            fccVar.g(ted.h(db4Var, i17, is4Var2));
                                            lo7Var2.h = null;
                                        }
                                    }
                                    if (pgcVar != null) {
                                        pgcVar.c(db4Var);
                                    }
                                }
                                while (true) {
                                    int i20 = this.u;
                                    if (i20 >= i17) {
                                        break;
                                    }
                                    int f = fccVar.f(db4Var, i17 - i20, false);
                                    this.t += f;
                                    this.u += f;
                                    this.v -= f;
                                }
                            } else {
                                t68 t68Var4 = this.e;
                                byte[] bArr = t68Var4.a;
                                bArr[0] = 0;
                                bArr[c] = 0;
                                bArr[2] = 0;
                                int i21 = 4 - i18;
                                i17 += i21;
                                while (this.u < i17) {
                                    int i22 = this.v;
                                    if (i22 == 0) {
                                        if (this.w || vqd.e(is4Var) + i18 > iArr[i16] - this.t) {
                                            i = i18;
                                            i2 = 0;
                                        } else {
                                            i2 = vqd.e(is4Var);
                                            i = i18 + i2;
                                        }
                                        db4Var.readFully(bArr, i21, i);
                                        this.t += i;
                                        t68Var4.N(0);
                                        int m = t68Var4.m();
                                        if (m < 0) {
                                            throw w68.a("Invalid NAL length", null);
                                        }
                                        this.v = m - i2;
                                        t68 t68Var5 = this.d;
                                        t68Var5.N(0);
                                        fccVar.e(4, t68Var5);
                                        this.u += 4;
                                        if (i2 > 0) {
                                            fccVar.e(i2, t68Var4);
                                            this.u += i2;
                                            if (vqd.d(bArr, i2, is4Var)) {
                                                this.w = true;
                                            }
                                        }
                                    } else {
                                        int f2 = fccVar.f(db4Var, i22, false);
                                        this.t += f2;
                                        this.u += f2;
                                        this.v -= f2;
                                    }
                                }
                            }
                            int i23 = i17;
                            long j17 = gccVar2.f[i16];
                            int i24 = gccVar2.g[i16];
                            if (!this.w) {
                                i24 |= 67108864;
                            }
                            int i25 = i24;
                            if (pgcVar != null) {
                                pgcVar.b(fccVar, j17, i25, i23, 0, null);
                                if (i16 + 1 == gccVar2.b) {
                                    pgcVar.a(fccVar, null);
                                }
                            } else {
                                fccVar.a(j17, i25, i23, 0, null);
                            }
                            lo7Var2.g++;
                            this.s = -1;
                            this.t = 0;
                            this.u = 0;
                            this.v = 0;
                            this.w = false;
                            return 0;
                        }
                        if (b != 3) {
                            if (b != 4) {
                                trb.a();
                                return 0;
                            }
                            int i26 = this.C;
                            ArrayList arrayList = this.k;
                            gcc gccVar3 = (gcc) arrayList.get(i26);
                            int i27 = this.D;
                            int i28 = gccVar3.b;
                            long[] jArr3 = gccVar3.f;
                            ArrayList arrayList2 = this.l;
                            if (i27 < i28) {
                                long j18 = gccVar3.c[i27];
                                if (db4Var.getPosition() != j18) {
                                    e31Var.a = j18;
                                    return 1;
                                }
                                int i29 = gccVar3.d[this.D];
                                t68Var2.K(i29);
                                db4Var.readFully(t68Var2.a, 0, i29);
                                String y = t68Var2.y(Math.min(t68Var2.H(), t68Var2.a()), StandardCharsets.UTF_8);
                                long i0 = pmc.i0(jArr3[this.D]);
                                int i30 = this.D + 1;
                                arrayList2.add(new fl1(i0, i30 < gccVar3.b ? pmc.i0(jArr3[i30]) : pmc.i0(gccVar3.i), false, new l56(null, y)));
                                this.D++;
                                return 0;
                            }
                            lo7[] lo7VarArr3 = this.G;
                            int length = lo7VarArr3.length;
                            int i31 = 0;
                            while (i31 < length) {
                                lo7 lo7Var3 = lo7VarArr3[i31];
                                if (lo7Var3.a.l == gccVar3.a.a) {
                                    is4 is4Var3 = lo7Var3.h;
                                    is4Var3.getClass();
                                    lm7 lm7Var = is4Var3.m;
                                    ArrayList arrayList3 = new ArrayList();
                                    if (lm7Var != null) {
                                        z = z4;
                                        wu5 p = zu5.p();
                                        jm7[] jm7VarArr = lm7Var.a;
                                        int length2 = jm7VarArr.length;
                                        while (i5 < length2) {
                                            jm7 jm7Var2 = jm7VarArr[i5];
                                            lo7[] lo7VarArr4 = lo7VarArr3;
                                            int i32 = length;
                                            if (jm7.class.isAssignableFrom(jm7Var2.getClass())) {
                                                jm7Var = (jm7) jm7.class.cast(jm7Var2);
                                            }
                                            jm7Var = null;
                                            if (jm7Var != null) {
                                                p.c(jm7Var);
                                            }
                                            i5++;
                                            lo7VarArr3 = lo7VarArr4;
                                            length = i32;
                                        }
                                        lo7VarArr = lo7VarArr3;
                                        i4 = length;
                                        arrayList3.addAll(p.f());
                                    } else {
                                        lo7VarArr = lo7VarArr3;
                                        i4 = length;
                                        z = z4;
                                    }
                                    arrayList3.addAll(arrayList2);
                                    hs4 a2 = is4Var3.a();
                                    a2.l = new lm7(arrayList3);
                                    is4 is4Var4 = new is4(a2);
                                    String str4 = is4Var4.t;
                                    if (Objects.equals(str4, "audio/mpeg") || ted.e(str4)) {
                                        lo7Var3.h = is4Var4;
                                    } else {
                                        lo7Var3.c.g(is4Var4);
                                        lo7Var3.h = null;
                                    }
                                } else {
                                    lo7VarArr = lo7VarArr3;
                                    i4 = length;
                                    z = z4;
                                }
                                i31++;
                                lo7VarArr3 = lo7VarArr;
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
                        f8a f8aVar = this.i;
                        ArrayList arrayList4 = f8aVar.a;
                        byte b2 = f8aVar.b;
                        if (b2 != 0) {
                            if (b2 != 1) {
                                short s = 2817;
                                short s2 = 2820;
                                if (b2 == 2) {
                                    long length3 = db4Var.getLength();
                                    int i33 = f8aVar.c - 20;
                                    t68 t68Var6 = new t68(i33);
                                    db4Var.readFully(t68Var6.a, 0, i33);
                                    int i34 = 0;
                                    while (i34 < i33 / 12) {
                                        t68Var6.O(2);
                                        short q = t68Var6.q();
                                        if (q == 2192 || q == 2816 || q == s || q == 2819 || q == s2) {
                                            t68Var = t68Var6;
                                            arrayList4.add(new e8a((length3 - f8aVar.c) - t68Var6.o(), t68Var.o()));
                                        } else {
                                            t68Var6.O(8);
                                            t68Var = t68Var6;
                                        }
                                        i34++;
                                        t68Var6 = t68Var;
                                        s = 2817;
                                        s2 = 2820;
                                    }
                                    if (arrayList4.isEmpty()) {
                                        e31Var.a = 0L;
                                        j4 = 0;
                                    } else {
                                        f8aVar.b = (byte) 3;
                                        j4 = ((e8a) arrayList4.get(0)).a;
                                        e31Var.a = j4;
                                    }
                                    j2 = j4;
                                } else {
                                    if (b2 != 3) {
                                        trb.a();
                                        return 0;
                                    }
                                    long position4 = db4Var.getPosition();
                                    int length4 = (int) ((db4Var.getLength() - db4Var.getPosition()) - f8aVar.c);
                                    t68 t68Var7 = new t68(length4);
                                    db4Var.readFully(t68Var7.a, 0, length4);
                                    int i35 = 0;
                                    while (i35 < arrayList4.size()) {
                                        e8a e8aVar = (e8a) arrayList4.get(i35);
                                        t68Var7.N((int) (e8aVar.a - position4));
                                        t68Var7.O(i6);
                                        int o = t68Var7.o();
                                        Charset charset = StandardCharsets.UTF_8;
                                        String y2 = t68Var7.y(o, charset);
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
                                                throw w68.a("Invalid SEF name", null);
                                        }
                                        int i36 = e8aVar.b - (o + 8);
                                        if (c3 == 2192) {
                                            ArrayList arrayList5 = new ArrayList();
                                            List H = f8a.e.H(t68Var7.y(i36, charset));
                                            for (int i37 = 0; i37 < H.size(); i37++) {
                                                List H2 = f8a.d.H((CharSequence) H.get(i37));
                                                if (H2.size() != 3) {
                                                    throw w68.a(null, null);
                                                }
                                                try {
                                                    arrayList5.add(new cxa(Long.parseLong((String) H2.get(0)), 1 << (Integer.parseInt((String) H2.get(2)) - 1), Long.parseLong((String) H2.get(1))));
                                                } catch (NumberFormatException e) {
                                                    throw w68.a(null, e);
                                                }
                                            }
                                            this.j.add(new dxa(arrayList5));
                                        } else if (c3 != 2816 && c3 != 2817 && c3 != 2819 && c3 != 2820) {
                                            trb.a();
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
                                t68 t68Var8 = new t68(8);
                                db4Var.readFully(t68Var8.a, 0, 8);
                                f8aVar.c = t68Var8.o() + 8;
                                if (t68Var8.m() != 1397048916) {
                                    e31Var.a = 0L;
                                    position = 0;
                                } else {
                                    position = db4Var.getPosition() - (f8aVar.c - 12);
                                    e31Var.a = position;
                                    f8aVar.b = (byte) 2;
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
                            f8aVar.b = (byte) 1;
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
                    t68 t68Var9 = this.g;
                    if (i38 == 0) {
                        if (!db4Var.d(t68Var9.a, 0, 8, true)) {
                            break;
                        }
                        this.q = 8;
                        t68Var9.N(0);
                        this.p = t68Var9.C();
                        this.o = t68Var9.m();
                    }
                    long j20 = this.p;
                    if (j20 == 1) {
                        db4Var.readFully(t68Var9.a, 8, 8);
                        this.q += 8;
                        this.p = t68Var9.G();
                    } else if (j20 == 0) {
                        long length6 = db4Var.getLength();
                        if (length6 == -1 && (io7Var = (io7) arrayDeque.peek()) != null) {
                            length6 = io7Var.e;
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
                            t68Var2.K(8);
                            db4Var.b(0, 8, t68Var2.a);
                            i01.a(t68Var2);
                            db4Var.o(t68Var2.b);
                            db4Var.i();
                        }
                        arrayDeque.push(new io7(this.o, j25));
                        if (this.p == this.q) {
                            g(j25);
                        } else {
                            this.n = (byte) 0;
                            this.q = 0;
                        }
                    } else if (i40 == 1835296868 || i40 == 1836476516 || i40 == 1751411826 || i40 == 1937011556 || i40 == 1937011827 || i40 == 1937011571 || i40 == 1668576371 || i40 == 1701606260 || i40 == 1937011555 || i40 == 1937011578 || i40 == 1937013298 || i40 == 1937007471 || i40 == 1668232756 || i40 == 1953196132 || i40 == 1718909296 || i40 == 1969517665 || i40 == 1801812339 || i40 == 1768715124 || i40 == 1667785072) {
                        m7f.p(i39 == 8);
                        m7f.p(this.p <= 2147483647L);
                        t68 t68Var10 = new t68((int) this.p);
                        System.arraycopy(t68Var9.a, 0, t68Var10.a, 0, 8);
                        this.r = t68Var10;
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
        ji9 ji9Var;
        lxa a = vsd.a(db4Var, false);
        if (a != null) {
            ji9Var = zu5.u(a);
        } else {
            xu5 xu5Var = zu5.b;
            ji9Var = ji9.e;
        }
        this.m = ji9Var;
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
                f8a f8aVar = this.i;
                f8aVar.a.clear();
                f8aVar.b = (byte) 0;
                this.j.clear();
                return;
            }
        }
        for (lo7 lo7Var : this.G) {
            gcc gccVar = lo7Var.b;
            int a = gccVar.a(j2);
            if (a == -1) {
                a = gccVar.b(j2);
            }
            lo7Var.g = a;
            pgc pgcVar = lo7Var.d;
            if (pgcVar != null) {
                pgcVar.b = false;
                pgcVar.c = 0;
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
    
        if (((qs6) r3).a.equals("auxiliary.tracks.interleaved") == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0122, code lost:
    
        if (((qs6) r14).a.equals("auxiliary.tracks.offset") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00af, code lost:
    
        if (((qs6) r12).a.equals("auxiliary.tracks.map") == false) goto L35;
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
        lm7 lm7Var;
        ArrayDeque arrayDeque;
        boolean z;
        ArrayList arrayList2;
        lm7 lm7Var2;
        int i2;
        boolean z2;
        long[][] jArr;
        String str;
        lm7 lm7Var3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        lo7 lo7Var;
        long j2;
        int i4;
        lm7 lm7Var4;
        is4 is4Var;
        int i5;
        int i6;
        lo7 lo7Var2;
        int size;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList5;
        jm7 jm7Var;
        jm7 jm7Var2;
        jm7 jm7Var3;
        while (true) {
            ArrayDeque arrayDeque2 = this.h;
            if (arrayDeque2.isEmpty() || ((io7) arrayDeque2.peek()).e != j) {
                break;
            }
            io7 io7Var = (io7) arrayDeque2.pop();
            if (io7Var.b == 1836019574) {
                io7 u = io7Var.u(1835365473);
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = this.k;
                boolean z3 = this.c;
                long j3 = 0;
                int i12 = this.b;
                if (u != null) {
                    lm7Var = i01.f(u);
                    if (this.A) {
                        lm7Var.getClass();
                        jm7[] jm7VarArr = lm7Var.a;
                        int length = jm7VarArr.length;
                        int i13 = 0;
                        while (true) {
                            i = 0;
                            if (i13 >= length) {
                                jm7Var2 = null;
                                break;
                            }
                            jm7 jm7Var4 = jm7VarArr[i13];
                            if (qs6.class.isAssignableFrom(jm7Var4.getClass())) {
                                jm7Var2 = (jm7) qs6.class.cast(jm7Var4);
                            }
                            jm7Var2 = null;
                            if (jm7Var2 != null) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                        qs6 qs6Var = (qs6) jm7Var2;
                        if (qs6Var != null && qs6Var.b[0] == 0) {
                            this.E = this.z + 16;
                        }
                        int length2 = jm7VarArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length2) {
                                jm7Var3 = null;
                                break;
                            }
                            jm7 jm7Var5 = jm7VarArr[i14];
                            if (qs6.class.isAssignableFrom(jm7Var5.getClass())) {
                                jm7Var3 = (jm7) qs6.class.cast(jm7Var5);
                            }
                            jm7Var3 = null;
                            if (jm7Var3 != null) {
                                break;
                            } else {
                                i14++;
                            }
                        }
                        qs6 qs6Var2 = (qs6) jm7Var3;
                        qs6Var2.getClass();
                        ArrayList d = qs6Var2.d();
                        arrayList6 = new ArrayList(d.size());
                        int i15 = 0;
                        while (i15 < d.size()) {
                            int intValue = ((Integer) d.get(i15)).intValue();
                            i15 = jo4.g(intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? 0 : 4 : 3 : 2 : 1, i15, 1, arrayList6);
                        }
                    } else {
                        i = 0;
                        if (lm7Var != null && (i12 & 64) != 0) {
                            jm7[] jm7VarArr2 = lm7Var.a;
                            int length3 = jm7VarArr2.length;
                            int i16 = 0;
                            while (true) {
                                if (i16 >= length3) {
                                    jm7Var = null;
                                    break;
                                }
                                jm7 jm7Var6 = jm7VarArr2[i16];
                                if (qs6.class.isAssignableFrom(jm7Var6.getClass())) {
                                    jm7Var = (jm7) qs6.class.cast(jm7Var6);
                                }
                                jm7Var = null;
                                if (jm7Var != null) {
                                    break;
                                } else {
                                    i16++;
                                }
                            }
                            qs6 qs6Var3 = (qs6) jm7Var;
                            if (qs6Var3 != null) {
                                long G = new t68(qs6Var3.b).G();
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
                    lm7Var = null;
                }
                ArrayList arrayList8 = new ArrayList();
                boolean z4 = this.I == 1 ? 1 : i;
                uy4 uy4Var = new uy4();
                jo7 v = io7Var.v(1969517665);
                if (v != null) {
                    lm7Var2 = i01.k(v, (i12 & 512) != 0 ? 1 : i);
                    uy4Var.b(lm7Var2);
                } else {
                    lm7Var2 = null;
                }
                jo7 v2 = io7Var.v(1836476516);
                v2.getClass();
                jm7[] jm7VarArr3 = new jm7[1];
                jm7VarArr3[i] = i01.g(v2.e);
                lm7 lm7Var5 = new lm7(jm7VarArr3);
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
                ArrayList j4 = i01.j(io7Var, uy4Var, -9223372036854775807L, null, z2, z4, new cv4(this, (byte) 1), this.c);
                if (this.A) {
                    boolean z5 = arrayList.size() == j4.size() ? 1 : i;
                    Locale locale = Locale.US;
                    m7f.o("The number of auxiliary track types from metadata (" + arrayList.size() + ") is not same as the number of auxiliary tracks (" + j4.size() + ")", z5);
                }
                ArrayList arrayList10 = new ArrayList();
                int size2 = j4.size();
                int i18 = i;
                while (i18 < size2) {
                    Object obj = j4.get(i18);
                    i18++;
                    gcc gccVar = (gcc) obj;
                    int i19 = gccVar.a.l;
                    if (i19 != -1 && !arrayList10.contains(Integer.valueOf(i19))) {
                        arrayList10.add(Integer.valueOf(gccVar.a.l));
                    }
                }
                arrayList9.clear();
                int size3 = j4.size();
                int i20 = i;
                while (i20 < size3) {
                    Object obj2 = j4.get(i20);
                    i20++;
                    gcc gccVar2 = (gcc) obj2;
                    if (arrayList10.contains(Integer.valueOf(gccVar2.a.a))) {
                        arrayList5 = arrayList9;
                        arrayList5.add(gccVar2);
                    } else {
                        arrayList5 = arrayList9;
                    }
                    arrayList9 = arrayList5;
                }
                arrayList2 = arrayList9;
                String a = j5f.a(j4);
                int i21 = -1;
                int i22 = i;
                int i23 = i22;
                long j5 = -9223372036854775807L;
                while (i22 < j4.size()) {
                    gcc gccVar3 = (gcc) j4.get(i22);
                    lm7 lm7Var6 = lm7Var2;
                    int i24 = gccVar3.b;
                    long[] jArr2 = gccVar3.f;
                    ArrayList arrayList11 = j4;
                    xbc xbcVar = gccVar3.a;
                    if (i24 == 0) {
                        arrayList3 = arrayList8;
                        str = a;
                        lm7Var3 = lm7Var5;
                    } else {
                        str = a;
                        boolean z6 = xbcVar.m;
                        is4 is4Var2 = xbcVar.g;
                        lm7Var3 = lm7Var5;
                        int i25 = xbcVar.l;
                        arrayList3 = arrayList8;
                        int i26 = xbcVar.b;
                        if (z6) {
                            ArrayList arrayList12 = arrayList2;
                            int i27 = i23 + 1;
                            fcc m0 = this.F.m0(i23, i26);
                            lo7 lo7Var3 = new lo7(xbcVar, gccVar3, m0);
                            uy4 uy4Var2 = uy4Var;
                            long j6 = xbcVar.e;
                            if (j6 == -9223372036854775807L) {
                                j6 = gccVar3.i;
                            }
                            m0.d(j6);
                            long max = Math.max(j5, j6);
                            String str2 = is4Var2.t;
                            boolean equals = "audio/true-hd".equals(str2);
                            int i28 = gccVar3.e;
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
                            int[] iArr = gccVar3.h;
                            boolean z7 = gccVar3.j;
                            if (!um7.m(is4Var2.t) || jArr2.length <= 0) {
                                i3 = i22;
                                lo7Var = lo7Var3;
                            } else {
                                int min = Math.min(z7 ? gccVar3.b : iArr.length, 20);
                                m7f.p(j6 != -9223372036854775807L ? 1 : i);
                                i3 = i22;
                                lo7Var = lo7Var3;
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
                                        int i36 = gccVar3.d[i35];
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
                                        u1c u1cVar = new u1c(j2);
                                        i4 = 1;
                                        jm7[] jm7VarArr4 = new jm7[1];
                                        jm7VarArr4[i] = u1cVar;
                                        lm7Var4 = new lm7(jm7VarArr4);
                                    } else {
                                        i4 = 1;
                                        lm7Var4 = null;
                                    }
                                    uy4Var = uy4Var2;
                                    if (i26 == i4 && (i8 = uy4Var.a) != -1 && (i9 = uy4Var.b) != -1) {
                                        a2.Q = i8;
                                        a2.R = i9;
                                    }
                                    lm7 lm7Var7 = is4Var2.m;
                                    ArrayList arrayList13 = this.j;
                                    lm7[] lm7VarArr = new lm7[4];
                                    lm7VarArr[i] = !arrayList13.isEmpty() ? null : new lm7(arrayList13);
                                    lm7VarArr[1] = lm7Var6;
                                    lm7VarArr[2] = lm7Var3;
                                    lm7VarArr[3] = lm7Var4;
                                    i5f.f(i26, lm7Var, a2, lm7Var7, lm7VarArr);
                                    a2.r = um7.n(str);
                                    is4Var = new is4(a2);
                                    i5 = (!Objects.equals(str2, "audio/mpeg") || ted.e(str2)) ? 1 : i;
                                    if (!z && i25 != -1) {
                                        size = arrayList12.size();
                                        i7 = i;
                                        while (i7 < size) {
                                            arrayList2 = arrayList12;
                                            Object obj3 = arrayList2.get(i7);
                                            i7++;
                                            if (((gcc) obj3).a.a == i25) {
                                                i6 = 1;
                                                break;
                                            }
                                            arrayList12 = arrayList2;
                                        }
                                    }
                                    arrayList2 = arrayList12;
                                    i6 = i;
                                    if (i5 == 0 || i6 != 0) {
                                        lo7Var2 = lo7Var;
                                        lo7Var2.h = is4Var;
                                    } else {
                                        lo7Var2 = lo7Var;
                                        lo7Var2.c.g(is4Var);
                                    }
                                    if (i26 == 2 && i21 == -1) {
                                        i21 = arrayList3.size();
                                    }
                                    arrayList8 = arrayList3;
                                    arrayList8.add(lo7Var2);
                                    i23 = i27;
                                    j5 = max;
                                    i22 = i3 + 1;
                                    lm7Var2 = lm7Var6;
                                    a = str;
                                    j4 = arrayList11;
                                    lm7Var5 = lm7Var3;
                                    arrayList = arrayList4;
                                }
                            }
                            j2 = -9223372036854775807L;
                            if (j2 == -9223372036854775807L) {
                            }
                            uy4Var = uy4Var2;
                            if (i26 == i4) {
                                a2.Q = i8;
                                a2.R = i9;
                            }
                            lm7 lm7Var72 = is4Var2.m;
                            ArrayList arrayList132 = this.j;
                            lm7[] lm7VarArr2 = new lm7[4];
                            lm7VarArr2[i] = !arrayList132.isEmpty() ? null : new lm7(arrayList132);
                            lm7VarArr2[1] = lm7Var6;
                            lm7VarArr2[2] = lm7Var3;
                            lm7VarArr2[3] = lm7Var4;
                            i5f.f(i26, lm7Var, a2, lm7Var72, lm7VarArr2);
                            a2.r = um7.n(str);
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
                            lo7Var2 = lo7Var;
                            lo7Var2.h = is4Var;
                            if (i26 == 2) {
                                i21 = arrayList3.size();
                            }
                            arrayList8 = arrayList3;
                            arrayList8.add(lo7Var2);
                            i23 = i27;
                            j5 = max;
                            i22 = i3 + 1;
                            lm7Var2 = lm7Var6;
                            a = str;
                            j4 = arrayList11;
                            lm7Var5 = lm7Var3;
                            arrayList = arrayList4;
                        }
                    }
                    arrayList4 = arrayList;
                    i3 = i22;
                    arrayList8 = arrayList3;
                    i22 = i3 + 1;
                    lm7Var2 = lm7Var6;
                    a = str;
                    j4 = arrayList11;
                    lm7Var5 = lm7Var3;
                    arrayList = arrayList4;
                }
                int i37 = -1;
                lo7[] lo7VarArr = (lo7[]) arrayList8.toArray(new lo7[i]);
                this.G = lo7VarArr;
                if (z) {
                    jArr = null;
                } else {
                    jArr = new long[lo7VarArr.length][];
                    int[] iArr2 = new int[lo7VarArr.length];
                    long[] jArr3 = new long[lo7VarArr.length];
                    boolean[] zArr = new boolean[lo7VarArr.length];
                    for (int i38 = 0; i38 < lo7VarArr.length; i38++) {
                        jArr[i38] = new long[lo7VarArr[i38].b.b];
                        jArr3[i38] = lo7VarArr[i38].b.f[0];
                    }
                    int i39 = 0;
                    while (i39 < lo7VarArr.length) {
                        long j8 = Long.MAX_VALUE;
                        int i40 = i37;
                        for (int i41 = 0; i41 < lo7VarArr.length; i41++) {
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
                        gcc gccVar4 = lo7VarArr[i40].b;
                        lo7[] lo7VarArr2 = lo7VarArr;
                        j3 += gccVar4.d[i42];
                        int i43 = i42 + 1;
                        iArr2[i40] = i43;
                        if (i43 < jArr4.length) {
                            jArr3[i40] = gccVar4.f[i43];
                        } else {
                            zArr[i40] = true;
                            i39++;
                        }
                        lo7VarArr = lo7VarArr2;
                        i37 = -1;
                    }
                }
                this.H = jArr;
                this.F.C();
                this.F.w0(new ko7(j5, this.G, i21));
                arrayDeque.clear();
                this.B = true;
                if (!this.y) {
                    this.n = arrayList2.isEmpty() ? (byte) 4 : (byte) 2;
                }
            } else if (!arrayDeque2.isEmpty()) {
                ((io7) arrayDeque2.peek()).g.add(io7Var);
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
