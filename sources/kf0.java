// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class kf0 implements mf4 {
    public final te8 a;
    public final jf0 b;
    public final boolean c;
    public final ceh d;
    public byte e;
    public of4 f;
    public lf0 g;
    public long h;
    public cm2[] i;
    public long j;
    public cm2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public kf0(int i, ceh cehVar) {
        this.d = cehVar;
        this.c = (i & 1) == 0;
        this.a = new te8(12);
        this.b = new jf0();
        this.f = new ceh((byte) 23);
        this.i = new cm2[0];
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
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(nf4 nf4Var, q41 q41Var) {
        boolean z;
        cm2 cm2Var;
        int i;
        long j;
        int i2;
        int i3;
        cm2 cm2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((pg3) nf4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                q41Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                cm2 cm2Var3 = null;
                jf0 jf0Var = this.b;
                int i6 = 2;
                te8 te8Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(nf4Var)) {
                            throw we8.a("AVI Header List not found", null);
                        }
                        ((pg3) nf4Var).j(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((pg3) nf4Var).d(te8Var.a, 0, 12, false);
                        te8Var.N(0);
                        jf0Var.a = te8Var.o();
                        jf0Var.b = te8Var.o();
                        jf0Var.c = 0;
                        if (jf0Var.a != 1414744396) {
                            throw we8.a("LIST expected, found: " + jf0Var.a, null);
                        }
                        int o = te8Var.o();
                        jf0Var.c = o;
                        if (o == 1819436136) {
                            this.l = jf0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw we8.a("hdrl expected, found: " + jf0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        te8 te8Var2 = new te8(i7);
                        ((pg3) nf4Var).d(te8Var2.a, 0, i7, false);
                        fk6 b2 = fk6.b(1819436136, te8Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw we8.a("Unexpected header list type " + i8, null);
                        }
                        lf0 lf0Var = (lf0) b2.a(lf0.class);
                        if (lf0Var == null) {
                            throw we8.a("AviHeader not found", null);
                        }
                        this.g = lf0Var;
                        this.h = lf0Var.c * lf0Var.a;
                        ArrayList arrayList = new ArrayList();
                        vv4 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            hf0 hf0Var = (hf0) listIterator.next();
                            if (hf0Var.getType() == 1819440243) {
                                fk6 fk6Var = (fk6) hf0Var;
                                int i10 = i9 + 1;
                                mf0 mf0Var = (mf0) fk6Var.a(mf0.class);
                                kwb kwbVar = (kwb) fk6Var.a(kwb.class);
                                if (mf0Var == null) {
                                    rmf.g("AviExtractor", "Missing Stream Header");
                                } else if (kwbVar == null) {
                                    rmf.g("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = mf0Var.c;
                                    String str = ghe.a;
                                    long g0 = ghe.g0(mf0Var.d, mf0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    cx4 cx4Var = kwbVar.a;
                                    bx4 a = cx4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = mf0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    mwb mwbVar = (mwb) fk6Var.a(mwb.class);
                                    if (mwbVar != null) {
                                        a.b = mwbVar.a;
                                    }
                                    int h = vt7.h(cx4Var.t);
                                    if (h == 1 || h == i6) {
                                        z5e E0 = this.f.E0(i9, h);
                                        cx4 cx4Var2 = new cx4(a);
                                        E0.g(cx4Var2);
                                        E0.d(g0);
                                        this.h = Math.max(this.h, g0);
                                        cm2Var = new cm2(i9, mf0Var, E0, vt7.a(cx4Var2.t, cx4Var2.l));
                                        if (cm2Var != null) {
                                            arrayList.add(cm2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                cm2Var = null;
                                if (cm2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (cm2[]) arrayList.toArray(new cm2[i12]);
                        this.f.S();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((pg3) nf4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((pg3) nf4Var).e(te8Var.a, 0, 12, false);
                        pg3 pg3Var = (pg3) nf4Var;
                        pg3Var.f = 0;
                        te8Var.N(0);
                        jf0Var.a = te8Var.o();
                        jf0Var.b = te8Var.o();
                        jf0Var.c = 0;
                        int o2 = te8Var.o();
                        int i13 = jf0Var.a;
                        if (i13 == 1179011410) {
                            pg3Var.j(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = pg3Var.d + jf0Var.b + 8;
                            return 0;
                        }
                        long j6 = pg3Var.d;
                        this.m = j6;
                        this.n = j6 + jf0Var.b + 8;
                        if (!this.p) {
                            lf0 lf0Var2 = this.g;
                            lf0Var2.getClass();
                            if ((lf0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.F0(new if0(this.h));
                            this.p = true;
                        }
                        this.j = pg3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((pg3) nf4Var).d(te8Var.a, 0, 8, false);
                        te8Var.N(0);
                        int o3 = te8Var.o();
                        int o4 = te8Var.o();
                        if (o3 != 829973609) {
                            this.j = ((pg3) nf4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        te8 te8Var3 = new te8(this.o);
                        ((pg3) nf4Var).d(te8Var3.a, 0, this.o, false);
                        if (te8Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = te8Var3.b;
                            te8Var3.O(8);
                            long o5 = te8Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            te8Var3.N(i14);
                        }
                        while (te8Var3.a() >= 16) {
                            int o6 = te8Var3.o();
                            int o7 = te8Var3.o();
                            long o8 = te8Var3.o() + j;
                            te8Var3.O(i5);
                            cm2[] cm2VarArr = this.i;
                            int length = cm2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    cm2Var2 = cm2VarArr[i3];
                                    i3 = (cm2Var2.c == o6 || cm2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    cm2Var2 = null;
                                }
                            }
                            if (cm2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (cm2Var2.m == -1) {
                                    cm2Var2.m = o8;
                                }
                                if (z2 || cm2Var2.f) {
                                    int i15 = cm2Var2.l;
                                    int[] iArr = cm2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = cm2Var2.n;
                                        cm2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = cm2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        cm2Var2.o = iArr;
                                    }
                                    long[] jArr2 = cm2Var2.n;
                                    int i16 = cm2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = cm2Var2.k;
                                    cm2Var2.l = i16 + 1;
                                }
                                cm2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (cm2 cm2Var4 : this.i) {
                            cm2Var4.n = Arrays.copyOf(cm2Var4.n, cm2Var4.l);
                            cm2Var4.o = Arrays.copyOf(cm2Var4.o, cm2Var4.l);
                            if (cm2Var4.f && cm2Var4.a.f != 0 && (i2 = cm2Var4.l) > 0) {
                                cm2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        of4 of4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            of4Var.F0(new if0(j8));
                        } else {
                            of4Var.F0(new if0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((pg3) nf4Var).d >= this.n) {
                            return -1;
                        }
                        cm2 cm2Var5 = this.k;
                        if (cm2Var5 != null) {
                            z5e z5eVar = cm2Var5.b;
                            int i17 = cm2Var5.i;
                            int f = i17 - z5eVar.f(nf4Var, i17, false);
                            cm2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (cm2Var5.h > 0) {
                                    int i18 = cm2Var5.j;
                                    z5eVar.a((cm2Var5.e * i18) / cm2Var5.g, (cm2Var5.f || Arrays.binarySearch(cm2Var5.o, i18) >= 0) ? 1 : 0, cm2Var5.h, 0, null);
                                }
                                cm2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        pg3 pg3Var2 = (pg3) nf4Var;
                        if ((pg3Var2.d & 1) == 1) {
                            pg3Var2.j(1, false);
                        }
                        pg3Var2.e(te8Var.a, 0, 12, false);
                        te8Var.N(0);
                        int o9 = te8Var.o();
                        if (o9 == 1414744396) {
                            te8Var.N(8);
                            pg3Var2.j(te8Var.o() == 1769369453 ? 12 : 8, false);
                            pg3Var2.f = 0;
                            return 0;
                        }
                        int o10 = te8Var.o();
                        if (o9 == 1263424842) {
                            this.j = pg3Var2.d + o10 + 8;
                            return 0;
                        }
                        pg3Var2.j(8, false);
                        pg3Var2.f = 0;
                        for (cm2 cm2Var6 : this.i) {
                            if (cm2Var6.c == o9 || cm2Var6.d == o9) {
                                cm2Var3 = cm2Var6;
                                if (cm2Var3 != null) {
                                    this.j = pg3Var2.d + o10;
                                    return 0;
                                }
                                cm2Var3.h = o10;
                                cm2Var3.i = o10;
                                this.k = cm2Var3;
                                return 0;
                            }
                        }
                        if (cm2Var3 != null) {
                        }
                        break;
                    default:
                        ye5.i();
                        return 0;
                }
            } else {
                ((pg3) nf4Var).j((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        te8 te8Var = this.a;
        ((pg3) nf4Var).e(te8Var.a, 0, 12, false);
        te8Var.N(0);
        if (te8Var.o() == 1179011410) {
            te8Var.O(4);
            if (te8Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // mf4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (cm2 cm2Var : this.i) {
            if (cm2Var.l == 0) {
                cm2Var.j = 0;
            } else {
                cm2Var.j = cm2Var.o[ghe.f(cm2Var.n, j, true)];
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

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        this.e = (byte) 0;
        if (this.c) {
            of4Var = new mq4(of4Var, this.d);
        }
        this.f = of4Var;
        this.j = -1L;
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }
}
