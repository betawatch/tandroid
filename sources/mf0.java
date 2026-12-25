// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mf0 implements rf4 {
    public final yd8 a;
    public final lf0 b;
    public final boolean c;
    public final ntf d;
    public byte e;
    public tf4 f;
    public nf0 g;
    public long h;
    public im2[] i;
    public long j;
    public im2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public mf0(int i, ntf ntfVar) {
        this.d = ntfVar;
        this.c = (i & 1) == 0;
        this.a = new yd8(12);
        this.b = new lf0();
        this.f = new ntf((byte) 23);
        this.i = new im2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114  */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(sf4 sf4Var, u41 u41Var) {
        boolean z;
        im2 im2Var;
        int i;
        long j;
        int i2;
        int i3;
        im2 im2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((vg3) sf4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                u41Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                im2 im2Var3 = null;
                lf0 lf0Var = this.b;
                int i6 = 2;
                yd8 yd8Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(sf4Var)) {
                            throw be8.a("AVI Header List not found", null);
                        }
                        ((vg3) sf4Var).i(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((vg3) sf4Var).f(yd8Var.a, 0, 12, false);
                        yd8Var.N(0);
                        lf0Var.a = yd8Var.o();
                        lf0Var.b = yd8Var.o();
                        lf0Var.c = 0;
                        if (lf0Var.a != 1414744396) {
                            throw be8.a("LIST expected, found: " + lf0Var.a, null);
                        }
                        int o = yd8Var.o();
                        lf0Var.c = o;
                        if (o == 1819436136) {
                            this.l = lf0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw be8.a("hdrl expected, found: " + lf0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        yd8 yd8Var2 = new yd8(i7);
                        ((vg3) sf4Var).f(yd8Var2.a, 0, i7, false);
                        jk6 b2 = jk6.b(1819436136, yd8Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw be8.a("Unexpected header list type " + i8, null);
                        }
                        nf0 nf0Var = (nf0) b2.a(nf0.class);
                        if (nf0Var == null) {
                            throw be8.a("AviHeader not found", null);
                        }
                        this.g = nf0Var;
                        this.h = nf0Var.c * nf0Var.a;
                        ArrayList arrayList = new ArrayList();
                        zv4 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            jf0 jf0Var = (jf0) listIterator.next();
                            if (jf0Var.getType() == 1819440243) {
                                jk6 jk6Var = (jk6) jf0Var;
                                int i10 = i9 + 1;
                                of0 of0Var = (of0) jk6Var.a(of0.class);
                                tvb tvbVar = (tvb) jk6Var.a(tvb.class);
                                if (of0Var == null) {
                                    b2e.g("AviExtractor", "Missing Stream Header");
                                } else if (tvbVar == null) {
                                    b2e.g("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = of0Var.c;
                                    String str = swc.a;
                                    long g0 = swc.g0(of0Var.d, of0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    gx4 gx4Var = tvbVar.a;
                                    fx4 a = gx4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = of0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    vvb vvbVar = (vvb) jk6Var.a(vvb.class);
                                    if (vvbVar != null) {
                                        a.b = vvbVar.a;
                                    }
                                    int h = lt7.h(gx4Var.t);
                                    if (h == 1 || h == i6) {
                                        llc m1 = this.f.m1(i9, h);
                                        gx4 gx4Var2 = new gx4(a);
                                        m1.g(gx4Var2);
                                        m1.d(g0);
                                        this.h = Math.max(this.h, g0);
                                        im2Var = new im2(i9, of0Var, m1, lt7.a(gx4Var2.t, gx4Var2.l));
                                        if (im2Var != null) {
                                            arrayList.add(im2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                im2Var = null;
                                if (im2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (im2[]) arrayList.toArray(new im2[i12]);
                        this.f.Z();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((vg3) sf4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((vg3) sf4Var).h(yd8Var.a, 0, 12, false);
                        vg3 vg3Var = (vg3) sf4Var;
                        vg3Var.f = 0;
                        yd8Var.N(0);
                        lf0Var.a = yd8Var.o();
                        lf0Var.b = yd8Var.o();
                        lf0Var.c = 0;
                        int o2 = yd8Var.o();
                        int i13 = lf0Var.a;
                        if (i13 == 1179011410) {
                            vg3Var.i(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = vg3Var.d + lf0Var.b + 8;
                            return 0;
                        }
                        long j6 = vg3Var.d;
                        this.m = j6;
                        this.n = j6 + lf0Var.b + 8;
                        if (!this.p) {
                            nf0 nf0Var2 = this.g;
                            nf0Var2.getClass();
                            if ((nf0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.z1(new kf0(this.h));
                            this.p = true;
                        }
                        this.j = vg3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((vg3) sf4Var).f(yd8Var.a, 0, 8, false);
                        yd8Var.N(0);
                        int o3 = yd8Var.o();
                        int o4 = yd8Var.o();
                        if (o3 != 829973609) {
                            this.j = ((vg3) sf4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        yd8 yd8Var3 = new yd8(this.o);
                        ((vg3) sf4Var).f(yd8Var3.a, 0, this.o, false);
                        if (yd8Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = yd8Var3.b;
                            yd8Var3.O(8);
                            long o5 = yd8Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            yd8Var3.N(i14);
                        }
                        while (yd8Var3.a() >= 16) {
                            int o6 = yd8Var3.o();
                            int o7 = yd8Var3.o();
                            long o8 = yd8Var3.o() + j;
                            yd8Var3.O(i5);
                            im2[] im2VarArr = this.i;
                            int length = im2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    im2Var2 = im2VarArr[i3];
                                    i3 = (im2Var2.c == o6 || im2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    im2Var2 = null;
                                }
                            }
                            if (im2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (im2Var2.m == -1) {
                                    im2Var2.m = o8;
                                }
                                if (z2 || im2Var2.f) {
                                    int i15 = im2Var2.l;
                                    int[] iArr = im2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = im2Var2.n;
                                        im2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = im2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        im2Var2.o = iArr;
                                    }
                                    long[] jArr2 = im2Var2.n;
                                    int i16 = im2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = im2Var2.k;
                                    im2Var2.l = i16 + 1;
                                }
                                im2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (im2 im2Var4 : this.i) {
                            im2Var4.n = Arrays.copyOf(im2Var4.n, im2Var4.l);
                            im2Var4.o = Arrays.copyOf(im2Var4.o, im2Var4.l);
                            if (im2Var4.f && im2Var4.a.f != 0 && (i2 = im2Var4.l) > 0) {
                                im2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        tf4 tf4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            tf4Var.z1(new kf0(j8));
                        } else {
                            tf4Var.z1(new kf0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((vg3) sf4Var).d >= this.n) {
                            return -1;
                        }
                        im2 im2Var5 = this.k;
                        if (im2Var5 != null) {
                            llc llcVar = im2Var5.b;
                            int i17 = im2Var5.i;
                            int f = i17 - llcVar.f(sf4Var, i17, false);
                            im2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (im2Var5.h > 0) {
                                    int i18 = im2Var5.j;
                                    llcVar.a((im2Var5.e * i18) / im2Var5.g, (im2Var5.f || Arrays.binarySearch(im2Var5.o, i18) >= 0) ? 1 : 0, im2Var5.h, 0, null);
                                }
                                im2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        vg3 vg3Var2 = (vg3) sf4Var;
                        if ((vg3Var2.d & 1) == 1) {
                            vg3Var2.i(1, false);
                        }
                        vg3Var2.h(yd8Var.a, 0, 12, false);
                        yd8Var.N(0);
                        int o9 = yd8Var.o();
                        if (o9 == 1414744396) {
                            yd8Var.N(8);
                            vg3Var2.i(yd8Var.o() == 1769369453 ? 12 : 8, false);
                            vg3Var2.f = 0;
                            return 0;
                        }
                        int o10 = yd8Var.o();
                        if (o9 == 1263424842) {
                            this.j = vg3Var2.d + o10 + 8;
                            return 0;
                        }
                        vg3Var2.i(8, false);
                        vg3Var2.f = 0;
                        for (im2 im2Var6 : this.i) {
                            if (im2Var6.c == o9 || im2Var6.d == o9) {
                                im2Var3 = im2Var6;
                                if (im2Var3 != null) {
                                    this.j = vg3Var2.d + o10;
                                    return 0;
                                }
                                im2Var3.h = o10;
                                im2Var3.i = o10;
                                this.k = im2Var3;
                                return 0;
                            }
                        }
                        if (im2Var3 != null) {
                        }
                        break;
                    default:
                        bf5.i();
                        return 0;
                }
            } else {
                ((vg3) sf4Var).i((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // rf4
    public final boolean c(sf4 sf4Var) {
        yd8 yd8Var = this.a;
        ((vg3) sf4Var).h(yd8Var.a, 0, 12, false);
        yd8Var.N(0);
        if (yd8Var.o() == 1179011410) {
            yd8Var.O(4);
            if (yd8Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // rf4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (im2 im2Var : this.i) {
            if (im2Var.l == 0) {
                im2Var.j = 0;
            } else {
                im2Var.j = im2Var.o[swc.f(im2Var.n, j, true)];
            }
        }
        if (j != 0) {
            this.e = (byte) 6;
        } else if (this.i.length == 0) {
            this.e = (byte) 0;
        } else {
            this.e = (byte) 3;
        }
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        this.e = (byte) 0;
        if (this.c) {
            tf4Var = new tq4(tf4Var, this.d);
        }
        this.f = tf4Var;
        this.j = -1L;
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
