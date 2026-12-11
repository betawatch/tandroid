// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ae0 implements la4 {
    public final o58 a;
    public final zd0 b;
    public final boolean c;
    public final rrf d;
    public byte e;
    public na4 f;
    public be0 g;
    public long h;
    public sj2[] i;
    public long j;
    public sj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public ae0(int i, rrf rrfVar) {
        this.d = rrfVar;
        this.c = (i & 1) == 0;
        this.a = new o58(12);
        this.b = new zd0();
        this.f = new cjf((byte) 22);
        this.i = new sj2[0];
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
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ma4 ma4Var, e31 e31Var) {
        boolean z;
        sj2 sj2Var;
        int i;
        long j;
        int i2;
        int i3;
        sj2 sj2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((kd3) ma4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                e31Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                sj2 sj2Var3 = null;
                zd0 zd0Var = this.b;
                int i6 = 2;
                o58 o58Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(ma4Var)) {
                            throw r58.a("AVI Header List not found", null);
                        }
                        ((kd3) ma4Var).l(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((kd3) ma4Var).c(o58Var.a, 0, 12, false);
                        o58Var.N(0);
                        zd0Var.a = o58Var.o();
                        zd0Var.b = o58Var.o();
                        zd0Var.c = 0;
                        if (zd0Var.a != 1414744396) {
                            throw r58.a("LIST expected, found: " + zd0Var.a, null);
                        }
                        int o = o58Var.o();
                        zd0Var.c = o;
                        if (o == 1819436136) {
                            this.l = zd0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw r58.a("hdrl expected, found: " + zd0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        o58 o58Var2 = new o58(i7);
                        ((kd3) ma4Var).c(o58Var2.a, 0, i7, false);
                        xc6 b2 = xc6.b(1819436136, o58Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw r58.a("Unexpected header list type " + i8, null);
                        }
                        be0 be0Var = (be0) b2.a(be0.class);
                        if (be0Var == null) {
                            throw r58.a("AviHeader not found", null);
                        }
                        this.g = be0Var;
                        this.h = be0Var.c * be0Var.a;
                        ArrayList arrayList = new ArrayList();
                        zt5 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            xd0 xd0Var = (xd0) listIterator.next();
                            if (xd0Var.getType() == 1819440243) {
                                xc6 xc6Var = (xc6) xd0Var;
                                int i10 = i9 + 1;
                                ce0 ce0Var = (ce0) xc6Var.a(ce0.class);
                                alb albVar = (alb) xc6Var.a(alb.class);
                                if (ce0Var == null) {
                                    hod.f("AviExtractor", "Missing Stream Header");
                                } else if (albVar == null) {
                                    hod.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = ce0Var.c;
                                    String str = nkc.a;
                                    long b0 = nkc.b0(ce0Var.d, ce0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    sr4 sr4Var = albVar.a;
                                    rr4 a = sr4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = ce0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    clb clbVar = (clb) xc6Var.a(clb.class);
                                    if (clbVar != null) {
                                        a.b = clbVar.a;
                                    }
                                    int h = tl7.h(sr4Var.t);
                                    if (h == 1 || h == i6) {
                                        dac o0 = this.f.o0(i9, h);
                                        sr4 sr4Var2 = new sr4(a);
                                        o0.g(sr4Var2);
                                        o0.d(b0);
                                        this.h = Math.max(this.h, b0);
                                        sj2Var = new sj2(i9, ce0Var, o0, tl7.a(sr4Var2.t, sr4Var2.l));
                                        if (sj2Var != null) {
                                            arrayList.add(sj2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                sj2Var = null;
                                if (sj2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (sj2[]) arrayList.toArray(new sj2[i12]);
                        this.f.B();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((kd3) ma4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((kd3) ma4Var).d(o58Var.a, 0, 12, false);
                        kd3 kd3Var = (kd3) ma4Var;
                        kd3Var.f = 0;
                        o58Var.N(0);
                        zd0Var.a = o58Var.o();
                        zd0Var.b = o58Var.o();
                        zd0Var.c = 0;
                        int o2 = o58Var.o();
                        int i13 = zd0Var.a;
                        if (i13 == 1179011410) {
                            kd3Var.l(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = kd3Var.d + zd0Var.b + 8;
                            return 0;
                        }
                        long j6 = kd3Var.d;
                        this.m = j6;
                        this.n = j6 + zd0Var.b + 8;
                        if (!this.p) {
                            be0 be0Var2 = this.g;
                            be0Var2.getClass();
                            if ((be0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.Q0(new yd0(this.h));
                            this.p = true;
                        }
                        this.j = kd3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((kd3) ma4Var).c(o58Var.a, 0, 8, false);
                        o58Var.N(0);
                        int o3 = o58Var.o();
                        int o4 = o58Var.o();
                        if (o3 != 829973609) {
                            this.j = ((kd3) ma4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        o58 o58Var3 = new o58(this.o);
                        ((kd3) ma4Var).c(o58Var3.a, 0, this.o, false);
                        if (o58Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = o58Var3.b;
                            o58Var3.O(8);
                            long o5 = o58Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            o58Var3.N(i14);
                        }
                        while (o58Var3.a() >= 16) {
                            int o6 = o58Var3.o();
                            int o7 = o58Var3.o();
                            long o8 = o58Var3.o() + j;
                            o58Var3.O(i5);
                            sj2[] sj2VarArr = this.i;
                            int length = sj2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    sj2Var2 = sj2VarArr[i3];
                                    i3 = (sj2Var2.c == o6 || sj2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    sj2Var2 = null;
                                }
                            }
                            if (sj2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (sj2Var2.m == -1) {
                                    sj2Var2.m = o8;
                                }
                                if (z2 || sj2Var2.f) {
                                    int i15 = sj2Var2.l;
                                    int[] iArr = sj2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = sj2Var2.n;
                                        sj2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = sj2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        sj2Var2.o = iArr;
                                    }
                                    long[] jArr2 = sj2Var2.n;
                                    int i16 = sj2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = sj2Var2.k;
                                    sj2Var2.l = i16 + 1;
                                }
                                sj2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (sj2 sj2Var4 : this.i) {
                            sj2Var4.n = Arrays.copyOf(sj2Var4.n, sj2Var4.l);
                            sj2Var4.o = Arrays.copyOf(sj2Var4.o, sj2Var4.l);
                            if (sj2Var4.f && sj2Var4.a.f != 0 && (i2 = sj2Var4.l) > 0) {
                                sj2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        na4 na4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            na4Var.Q0(new yd0(j8));
                        } else {
                            na4Var.Q0(new yd0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((kd3) ma4Var).d >= this.n) {
                            return -1;
                        }
                        sj2 sj2Var5 = this.k;
                        if (sj2Var5 != null) {
                            dac dacVar = sj2Var5.b;
                            int i17 = sj2Var5.i;
                            int f = i17 - dacVar.f(ma4Var, i17, false);
                            sj2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (sj2Var5.h > 0) {
                                    int i18 = sj2Var5.j;
                                    dacVar.a((sj2Var5.e * i18) / sj2Var5.g, (sj2Var5.f || Arrays.binarySearch(sj2Var5.o, i18) >= 0) ? 1 : 0, sj2Var5.h, 0, null);
                                }
                                sj2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        kd3 kd3Var2 = (kd3) ma4Var;
                        if ((kd3Var2.d & 1) == 1) {
                            kd3Var2.l(1, false);
                        }
                        kd3Var2.d(o58Var.a, 0, 12, false);
                        o58Var.N(0);
                        int o9 = o58Var.o();
                        if (o9 == 1414744396) {
                            o58Var.N(8);
                            kd3Var2.l(o58Var.o() == 1769369453 ? 12 : 8, false);
                            kd3Var2.f = 0;
                            return 0;
                        }
                        int o10 = o58Var.o();
                        if (o9 == 1263424842) {
                            this.j = kd3Var2.d + o10 + 8;
                            return 0;
                        }
                        kd3Var2.l(8, false);
                        kd3Var2.f = 0;
                        for (sj2 sj2Var6 : this.i) {
                            if (sj2Var6.c == o9 || sj2Var6.d == o9) {
                                sj2Var3 = sj2Var6;
                                if (sj2Var3 != null) {
                                    this.j = kd3Var2.d + o10;
                                    return 0;
                                }
                                sj2Var3.h = o10;
                                sj2Var3.i = o10;
                                this.k = sj2Var3;
                                return 0;
                            }
                        }
                        if (sj2Var3 != null) {
                        }
                        break;
                    default:
                        pb5.h();
                        return 0;
                }
            } else {
                ((kd3) ma4Var).l((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // la4
    public final boolean c(ma4 ma4Var) {
        o58 o58Var = this.a;
        ((kd3) ma4Var).d(o58Var.a, 0, 12, false);
        o58Var.N(0);
        if (o58Var.o() == 1179011410) {
            o58Var.O(4);
            if (o58Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // la4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (sj2 sj2Var : this.i) {
            if (sj2Var.l == 0) {
                sj2Var.j = 0;
            } else {
                sj2Var.j = sj2Var.o[nkc.f(sj2Var.n, j, true)];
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

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        this.e = (byte) 0;
        if (this.c) {
            na4Var = new hl4(na4Var, this.d);
        }
        this.f = na4Var;
        this.j = -1L;
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
