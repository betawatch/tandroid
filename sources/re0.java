// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class re0 implements wb4 {
    public final z68 a;
    public final qe0 b;
    public final boolean c;
    public final egi d;
    public byte e;
    public yb4 f;
    public se0 g;
    public long h;
    public oj2[] i;
    public long j;
    public oj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public re0(int i, egi egiVar) {
        this.d = egiVar;
        this.c = (i & 1) == 0;
        this.a = new z68(12);
        this.b = new qe0();
        this.f = new chi((byte) 23);
        this.i = new oj2[0];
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
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(xb4 xb4Var, o31 o31Var) {
        boolean z;
        oj2 oj2Var;
        int i;
        long j;
        int i2;
        int i3;
        oj2 oj2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((sd3) xb4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                o31Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                oj2 oj2Var3 = null;
                qe0 qe0Var = this.b;
                int i6 = 2;
                z68 z68Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(xb4Var)) {
                            throw c78.a("AVI Header List not found", null);
                        }
                        ((sd3) xb4Var).h(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((sd3) xb4Var).g(z68Var.a, 0, 12, false);
                        z68Var.N(0);
                        qe0Var.a = z68Var.o();
                        qe0Var.b = z68Var.o();
                        qe0Var.c = 0;
                        if (qe0Var.a != 1414744396) {
                            throw c78.a("LIST expected, found: " + qe0Var.a, null);
                        }
                        int o = z68Var.o();
                        qe0Var.c = o;
                        if (o == 1819436136) {
                            this.l = qe0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw c78.a("hdrl expected, found: " + qe0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        z68 z68Var2 = new z68(i7);
                        ((sd3) xb4Var).g(z68Var2.a, 0, i7, false);
                        ae6 b2 = ae6.b(1819436136, z68Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw c78.a("Unexpected header list type " + i8, null);
                        }
                        se0 se0Var = (se0) b2.a(se0.class);
                        if (se0Var == null) {
                            throw c78.a("AviHeader not found", null);
                        }
                        this.g = se0Var;
                        this.h = se0Var.c * se0Var.a;
                        ArrayList arrayList = new ArrayList();
                        xr4 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            oe0 oe0Var = (oe0) listIterator.next();
                            if (oe0Var.getType() == 1819440243) {
                                ae6 ae6Var = (ae6) oe0Var;
                                int i10 = i9 + 1;
                                te0 te0Var = (te0) ae6Var.a(te0.class);
                                wkb wkbVar = (wkb) ae6Var.a(wkb.class);
                                if (te0Var == null) {
                                    cdg.g("AviExtractor", "Missing Stream Header");
                                } else if (wkbVar == null) {
                                    cdg.g("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = te0Var.c;
                                    String str = t7f.a;
                                    long g0 = t7f.g0(te0Var.d, te0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    dt4 dt4Var = wkbVar.a;
                                    ct4 a = dt4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = te0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    ykb ykbVar = (ykb) ae6Var.a(ykb.class);
                                    if (ykbVar != null) {
                                        a.b = ykbVar.a;
                                    }
                                    int h = sm7.h(dt4Var.t);
                                    if (h == 1 || h == i6) {
                                        axe X0 = this.f.X0(i9, h);
                                        dt4 dt4Var2 = new dt4(a);
                                        X0.g(dt4Var2);
                                        X0.d(g0);
                                        this.h = Math.max(this.h, g0);
                                        oj2Var = new oj2(i9, te0Var, X0, sm7.a(dt4Var2.t, dt4Var2.l));
                                        if (oj2Var != null) {
                                            arrayList.add(oj2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                oj2Var = null;
                                if (oj2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (oj2[]) arrayList.toArray(new oj2[i12]);
                        this.f.n0();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((sd3) xb4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((sd3) xb4Var).i(z68Var.a, 0, 12, false);
                        sd3 sd3Var = (sd3) xb4Var;
                        sd3Var.f = 0;
                        z68Var.N(0);
                        qe0Var.a = z68Var.o();
                        qe0Var.b = z68Var.o();
                        qe0Var.c = 0;
                        int o2 = z68Var.o();
                        int i13 = qe0Var.a;
                        if (i13 == 1179011410) {
                            sd3Var.h(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = sd3Var.d + qe0Var.b + 8;
                            return 0;
                        }
                        long j6 = sd3Var.d;
                        this.m = j6;
                        this.n = j6 + qe0Var.b + 8;
                        if (!this.p) {
                            se0 se0Var2 = this.g;
                            se0Var2.getClass();
                            if ((se0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.Z0(new pe0(this.h));
                            this.p = true;
                        }
                        this.j = sd3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((sd3) xb4Var).g(z68Var.a, 0, 8, false);
                        z68Var.N(0);
                        int o3 = z68Var.o();
                        int o4 = z68Var.o();
                        if (o3 != 829973609) {
                            this.j = ((sd3) xb4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        z68 z68Var3 = new z68(this.o);
                        ((sd3) xb4Var).g(z68Var3.a, 0, this.o, false);
                        if (z68Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = z68Var3.b;
                            z68Var3.O(8);
                            long o5 = z68Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            z68Var3.N(i14);
                        }
                        while (z68Var3.a() >= 16) {
                            int o6 = z68Var3.o();
                            int o7 = z68Var3.o();
                            long o8 = z68Var3.o() + j;
                            z68Var3.O(i5);
                            oj2[] oj2VarArr = this.i;
                            int length = oj2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    oj2Var2 = oj2VarArr[i3];
                                    i3 = (oj2Var2.c == o6 || oj2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    oj2Var2 = null;
                                }
                            }
                            if (oj2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (oj2Var2.m == -1) {
                                    oj2Var2.m = o8;
                                }
                                if (z2 || oj2Var2.f) {
                                    int i15 = oj2Var2.l;
                                    int[] iArr = oj2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = oj2Var2.n;
                                        oj2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = oj2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        oj2Var2.o = iArr;
                                    }
                                    long[] jArr2 = oj2Var2.n;
                                    int i16 = oj2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = oj2Var2.k;
                                    oj2Var2.l = i16 + 1;
                                }
                                oj2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (oj2 oj2Var4 : this.i) {
                            oj2Var4.n = Arrays.copyOf(oj2Var4.n, oj2Var4.l);
                            oj2Var4.o = Arrays.copyOf(oj2Var4.o, oj2Var4.l);
                            if (oj2Var4.f && oj2Var4.a.f != 0 && (i2 = oj2Var4.l) > 0) {
                                oj2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        yb4 yb4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            yb4Var.Z0(new pe0(j8));
                        } else {
                            yb4Var.Z0(new pe0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((sd3) xb4Var).d >= this.n) {
                            return -1;
                        }
                        oj2 oj2Var5 = this.k;
                        if (oj2Var5 != null) {
                            axe axeVar = oj2Var5.b;
                            int i17 = oj2Var5.i;
                            int f = i17 - axeVar.f(xb4Var, i17, false);
                            oj2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (oj2Var5.h > 0) {
                                    int i18 = oj2Var5.j;
                                    axeVar.a((oj2Var5.e * i18) / oj2Var5.g, (oj2Var5.f || Arrays.binarySearch(oj2Var5.o, i18) >= 0) ? 1 : 0, oj2Var5.h, 0, null);
                                }
                                oj2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        sd3 sd3Var2 = (sd3) xb4Var;
                        if ((sd3Var2.d & 1) == 1) {
                            sd3Var2.h(1, false);
                        }
                        sd3Var2.i(z68Var.a, 0, 12, false);
                        z68Var.N(0);
                        int o9 = z68Var.o();
                        if (o9 == 1414744396) {
                            z68Var.N(8);
                            sd3Var2.h(z68Var.o() == 1769369453 ? 12 : 8, false);
                            sd3Var2.f = 0;
                            return 0;
                        }
                        int o10 = z68Var.o();
                        if (o9 == 1263424842) {
                            this.j = sd3Var2.d + o10 + 8;
                            return 0;
                        }
                        sd3Var2.h(8, false);
                        sd3Var2.f = 0;
                        for (oj2 oj2Var6 : this.i) {
                            if (oj2Var6.c == o9 || oj2Var6.d == o9) {
                                oj2Var3 = oj2Var6;
                                if (oj2Var3 != null) {
                                    this.j = sd3Var2.d + o10;
                                    return 0;
                                }
                                oj2Var3.h = o10;
                                oj2Var3.i = o10;
                                this.k = oj2Var3;
                                return 0;
                            }
                        }
                        if (oj2Var3 != null) {
                        }
                        break;
                    default:
                        ua5.i();
                        return 0;
                }
            } else {
                ((sd3) xb4Var).h((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // wb4
    public final boolean c(xb4 xb4Var) {
        z68 z68Var = this.a;
        ((sd3) xb4Var).i(z68Var.a, 0, 12, false);
        z68Var.N(0);
        if (z68Var.o() == 1179011410) {
            z68Var.O(4);
            if (z68Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // wb4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (oj2 oj2Var : this.i) {
            if (oj2Var.l == 0) {
                oj2Var.j = 0;
            } else {
                oj2Var.j = oj2Var.o[t7f.f(oj2Var.n, j, true)];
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

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        this.e = (byte) 0;
        if (this.c) {
            yb4Var = new sm4(yb4Var, this.d);
        }
        this.f = yb4Var;
        this.j = -1L;
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
