// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mf0 implements tf4 {
    public final ye8 a;
    public final lf0 b;
    public final boolean c;
    public final wuf d;
    public byte e;
    public vf4 f;
    public nf0 g;
    public long h;
    public km2[] i;
    public long j;
    public km2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public mf0(int i, wuf wufVar) {
        this.d = wufVar;
        this.c = (i & 1) == 0;
        this.a = new ye8(12);
        this.b = new lf0();
        this.f = new wuf((byte) 23);
        this.i = new km2[0];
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
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(uf4 uf4Var, w41 w41Var) {
        boolean z;
        km2 km2Var;
        int i;
        long j;
        int i2;
        int i3;
        km2 km2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((xg3) uf4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                w41Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                km2 km2Var3 = null;
                lf0 lf0Var = this.b;
                int i6 = 2;
                ye8 ye8Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(uf4Var)) {
                            throw bf8.a("AVI Header List not found", null);
                        }
                        ((xg3) uf4Var).i(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((xg3) uf4Var).f(ye8Var.a, 0, 12, false);
                        ye8Var.N(0);
                        lf0Var.a = ye8Var.o();
                        lf0Var.b = ye8Var.o();
                        lf0Var.c = 0;
                        if (lf0Var.a != 1414744396) {
                            throw bf8.a("LIST expected, found: " + lf0Var.a, null);
                        }
                        int o = ye8Var.o();
                        lf0Var.c = o;
                        if (o == 1819436136) {
                            this.l = lf0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw bf8.a("hdrl expected, found: " + lf0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        ye8 ye8Var2 = new ye8(i7);
                        ((xg3) uf4Var).f(ye8Var2.a, 0, i7, false);
                        lk6 b2 = lk6.b(1819436136, ye8Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw bf8.a("Unexpected header list type " + i8, null);
                        }
                        nf0 nf0Var = (nf0) b2.a(nf0.class);
                        if (nf0Var == null) {
                            throw bf8.a("AviHeader not found", null);
                        }
                        this.g = nf0Var;
                        this.h = nf0Var.c * nf0Var.a;
                        ArrayList arrayList = new ArrayList();
                        bw4 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            jf0 jf0Var = (jf0) listIterator.next();
                            if (jf0Var.getType() == 1819440243) {
                                lk6 lk6Var = (lk6) jf0Var;
                                int i10 = i9 + 1;
                                of0 of0Var = (of0) lk6Var.a(of0.class);
                                rwb rwbVar = (rwb) lk6Var.a(rwb.class);
                                if (of0Var == null) {
                                    j3e.g("AviExtractor", "Missing Stream Header");
                                } else if (rwbVar == null) {
                                    j3e.g("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = of0Var.c;
                                    String str = ayc.a;
                                    long g0 = ayc.g0(of0Var.d, of0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    ix4 ix4Var = rwbVar.a;
                                    hx4 a = ix4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = of0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    twb twbVar = (twb) lk6Var.a(twb.class);
                                    if (twbVar != null) {
                                        a.b = twbVar.a;
                                    }
                                    int h = zt7.h(ix4Var.t);
                                    if (h == 1 || h == i6) {
                                        vmc n1 = this.f.n1(i9, h);
                                        ix4 ix4Var2 = new ix4(a);
                                        n1.g(ix4Var2);
                                        n1.d(g0);
                                        this.h = Math.max(this.h, g0);
                                        km2Var = new km2(i9, of0Var, n1, zt7.a(ix4Var2.t, ix4Var2.l));
                                        if (km2Var != null) {
                                            arrayList.add(km2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                km2Var = null;
                                if (km2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (km2[]) arrayList.toArray(new km2[i12]);
                        this.f.a0();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((xg3) uf4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((xg3) uf4Var).h(ye8Var.a, 0, 12, false);
                        xg3 xg3Var = (xg3) uf4Var;
                        xg3Var.f = 0;
                        ye8Var.N(0);
                        lf0Var.a = ye8Var.o();
                        lf0Var.b = ye8Var.o();
                        lf0Var.c = 0;
                        int o2 = ye8Var.o();
                        int i13 = lf0Var.a;
                        if (i13 == 1179011410) {
                            xg3Var.i(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = xg3Var.d + lf0Var.b + 8;
                            return 0;
                        }
                        long j6 = xg3Var.d;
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
                            this.f.A1(new kf0(this.h));
                            this.p = true;
                        }
                        this.j = xg3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((xg3) uf4Var).f(ye8Var.a, 0, 8, false);
                        ye8Var.N(0);
                        int o3 = ye8Var.o();
                        int o4 = ye8Var.o();
                        if (o3 != 829973609) {
                            this.j = ((xg3) uf4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        ye8 ye8Var3 = new ye8(this.o);
                        ((xg3) uf4Var).f(ye8Var3.a, 0, this.o, false);
                        if (ye8Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = ye8Var3.b;
                            ye8Var3.O(8);
                            long o5 = ye8Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            ye8Var3.N(i14);
                        }
                        while (ye8Var3.a() >= 16) {
                            int o6 = ye8Var3.o();
                            int o7 = ye8Var3.o();
                            long o8 = ye8Var3.o() + j;
                            ye8Var3.O(i5);
                            km2[] km2VarArr = this.i;
                            int length = km2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    km2Var2 = km2VarArr[i3];
                                    i3 = (km2Var2.c == o6 || km2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    km2Var2 = null;
                                }
                            }
                            if (km2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (km2Var2.m == -1) {
                                    km2Var2.m = o8;
                                }
                                if (z2 || km2Var2.f) {
                                    int i15 = km2Var2.l;
                                    int[] iArr = km2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = km2Var2.n;
                                        km2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = km2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        km2Var2.o = iArr;
                                    }
                                    long[] jArr2 = km2Var2.n;
                                    int i16 = km2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = km2Var2.k;
                                    km2Var2.l = i16 + 1;
                                }
                                km2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (km2 km2Var4 : this.i) {
                            km2Var4.n = Arrays.copyOf(km2Var4.n, km2Var4.l);
                            km2Var4.o = Arrays.copyOf(km2Var4.o, km2Var4.l);
                            if (km2Var4.f && km2Var4.a.f != 0 && (i2 = km2Var4.l) > 0) {
                                km2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        vf4 vf4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            vf4Var.A1(new kf0(j8));
                        } else {
                            vf4Var.A1(new kf0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((xg3) uf4Var).d >= this.n) {
                            return -1;
                        }
                        km2 km2Var5 = this.k;
                        if (km2Var5 != null) {
                            vmc vmcVar = km2Var5.b;
                            int i17 = km2Var5.i;
                            int f = i17 - vmcVar.f(uf4Var, i17, false);
                            km2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (km2Var5.h > 0) {
                                    int i18 = km2Var5.j;
                                    vmcVar.a((km2Var5.e * i18) / km2Var5.g, (km2Var5.f || Arrays.binarySearch(km2Var5.o, i18) >= 0) ? 1 : 0, km2Var5.h, 0, null);
                                }
                                km2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        xg3 xg3Var2 = (xg3) uf4Var;
                        if ((xg3Var2.d & 1) == 1) {
                            xg3Var2.i(1, false);
                        }
                        xg3Var2.h(ye8Var.a, 0, 12, false);
                        ye8Var.N(0);
                        int o9 = ye8Var.o();
                        if (o9 == 1414744396) {
                            ye8Var.N(8);
                            xg3Var2.i(ye8Var.o() == 1769369453 ? 12 : 8, false);
                            xg3Var2.f = 0;
                            return 0;
                        }
                        int o10 = ye8Var.o();
                        if (o9 == 1263424842) {
                            this.j = xg3Var2.d + o10 + 8;
                            return 0;
                        }
                        xg3Var2.i(8, false);
                        xg3Var2.f = 0;
                        for (km2 km2Var6 : this.i) {
                            if (km2Var6.c == o9 || km2Var6.d == o9) {
                                km2Var3 = km2Var6;
                                if (km2Var3 != null) {
                                    this.j = xg3Var2.d + o10;
                                    return 0;
                                }
                                km2Var3.h = o10;
                                km2Var3.i = o10;
                                this.k = km2Var3;
                                return 0;
                            }
                        }
                        if (km2Var3 != null) {
                        }
                        break;
                    default:
                        ff5.i();
                        return 0;
                }
            } else {
                ((xg3) uf4Var).i((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // tf4
    public final boolean c(uf4 uf4Var) {
        ye8 ye8Var = this.a;
        ((xg3) uf4Var).h(ye8Var.a, 0, 12, false);
        ye8Var.N(0);
        if (ye8Var.o() == 1179011410) {
            ye8Var.O(4);
            if (ye8Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // tf4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (km2 km2Var : this.i) {
            if (km2Var.l == 0) {
                km2Var.j = 0;
            } else {
                km2Var.j = km2Var.o[ayc.f(km2Var.n, j, true)];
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

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        this.e = (byte) 0;
        if (this.c) {
            vf4Var = new vq4(vf4Var, this.d);
        }
        this.f = vf4Var;
        this.j = -1L;
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
