// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ae0 implements ma4 {
    public final z58 a;
    public final zd0 b;
    public final boolean c;
    public final zrf d;
    public byte e;
    public oa4 f;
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

    public ae0(int i, zrf zrfVar) {
        this.d = zrfVar;
        this.c = (i & 1) == 0;
        this.a = new z58(12);
        this.b = new zd0();
        this.f = new kjf((byte) 22);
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
    @Override // ma4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(na4 na4Var, e31 e31Var) {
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
            long j3 = ((md3) na4Var).d;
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
                z58 z58Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(na4Var)) {
                            throw c68.a("AVI Header List not found", null);
                        }
                        ((md3) na4Var).l(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((md3) na4Var).c(z58Var.a, 0, 12, false);
                        z58Var.N(0);
                        zd0Var.a = z58Var.o();
                        zd0Var.b = z58Var.o();
                        zd0Var.c = 0;
                        if (zd0Var.a != 1414744396) {
                            throw c68.a("LIST expected, found: " + zd0Var.a, null);
                        }
                        int o = z58Var.o();
                        zd0Var.c = o;
                        if (o == 1819436136) {
                            this.l = zd0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw c68.a("hdrl expected, found: " + zd0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        z58 z58Var2 = new z58(i7);
                        ((md3) na4Var).c(z58Var2.a, 0, i7, false);
                        yc6 b2 = yc6.b(1819436136, z58Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw c68.a("Unexpected header list type " + i8, null);
                        }
                        be0 be0Var = (be0) b2.a(be0.class);
                        if (be0Var == null) {
                            throw c68.a("AviHeader not found", null);
                        }
                        this.g = be0Var;
                        this.h = be0Var.c * be0Var.a;
                        ArrayList arrayList = new ArrayList();
                        au5 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            xd0 xd0Var = (xd0) listIterator.next();
                            if (xd0Var.getType() == 1819440243) {
                                yc6 yc6Var = (yc6) xd0Var;
                                int i10 = i9 + 1;
                                ce0 ce0Var = (ce0) yc6Var.a(ce0.class);
                                flb flbVar = (flb) yc6Var.a(flb.class);
                                if (ce0Var == null) {
                                    ood.f("AviExtractor", "Missing Stream Header");
                                } else if (flbVar == null) {
                                    ood.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = ce0Var.c;
                                    String str = wkc.a;
                                    long b0 = wkc.b0(ce0Var.d, ce0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    ur4 ur4Var = flbVar.a;
                                    tr4 a = ur4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = ce0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    hlb hlbVar = (hlb) yc6Var.a(hlb.class);
                                    if (hlbVar != null) {
                                        a.b = hlbVar.a;
                                    }
                                    int h = gm7.h(ur4Var.t);
                                    if (h == 1 || h == i6) {
                                        jac m0 = this.f.m0(i9, h);
                                        ur4 ur4Var2 = new ur4(a);
                                        m0.g(ur4Var2);
                                        m0.d(b0);
                                        this.h = Math.max(this.h, b0);
                                        sj2Var = new sj2(i9, ce0Var, m0, gm7.a(ur4Var2.t, ur4Var2.l));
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
                        this.f.A();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((md3) na4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((md3) na4Var).d(z58Var.a, 0, 12, false);
                        md3 md3Var = (md3) na4Var;
                        md3Var.f = 0;
                        z58Var.N(0);
                        zd0Var.a = z58Var.o();
                        zd0Var.b = z58Var.o();
                        zd0Var.c = 0;
                        int o2 = z58Var.o();
                        int i13 = zd0Var.a;
                        if (i13 == 1179011410) {
                            md3Var.l(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = md3Var.d + zd0Var.b + 8;
                            return 0;
                        }
                        long j6 = md3Var.d;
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
                            this.f.x0(new yd0(this.h));
                            this.p = true;
                        }
                        this.j = md3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((md3) na4Var).c(z58Var.a, 0, 8, false);
                        z58Var.N(0);
                        int o3 = z58Var.o();
                        int o4 = z58Var.o();
                        if (o3 != 829973609) {
                            this.j = ((md3) na4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        z58 z58Var3 = new z58(this.o);
                        ((md3) na4Var).c(z58Var3.a, 0, this.o, false);
                        if (z58Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = z58Var3.b;
                            z58Var3.O(8);
                            long o5 = z58Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            z58Var3.N(i14);
                        }
                        while (z58Var3.a() >= 16) {
                            int o6 = z58Var3.o();
                            int o7 = z58Var3.o();
                            long o8 = z58Var3.o() + j;
                            z58Var3.O(i5);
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
                        oa4 oa4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            oa4Var.x0(new yd0(j8));
                        } else {
                            oa4Var.x0(new yd0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((md3) na4Var).d >= this.n) {
                            return -1;
                        }
                        sj2 sj2Var5 = this.k;
                        if (sj2Var5 != null) {
                            jac jacVar = sj2Var5.b;
                            int i17 = sj2Var5.i;
                            int f = i17 - jacVar.f(na4Var, i17, false);
                            sj2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (sj2Var5.h > 0) {
                                    int i18 = sj2Var5.j;
                                    jacVar.a((sj2Var5.e * i18) / sj2Var5.g, (sj2Var5.f || Arrays.binarySearch(sj2Var5.o, i18) >= 0) ? 1 : 0, sj2Var5.h, 0, null);
                                }
                                sj2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        md3 md3Var2 = (md3) na4Var;
                        if ((md3Var2.d & 1) == 1) {
                            md3Var2.l(1, false);
                        }
                        md3Var2.d(z58Var.a, 0, 12, false);
                        z58Var.N(0);
                        int o9 = z58Var.o();
                        if (o9 == 1414744396) {
                            z58Var.N(8);
                            md3Var2.l(z58Var.o() == 1769369453 ? 12 : 8, false);
                            md3Var2.f = 0;
                            return 0;
                        }
                        int o10 = z58Var.o();
                        if (o9 == 1263424842) {
                            this.j = md3Var2.d + o10 + 8;
                            return 0;
                        }
                        md3Var2.l(8, false);
                        md3Var2.f = 0;
                        for (sj2 sj2Var6 : this.i) {
                            if (sj2Var6.c == o9 || sj2Var6.d == o9) {
                                sj2Var3 = sj2Var6;
                                if (sj2Var3 != null) {
                                    this.j = md3Var2.d + o10;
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
                        pb5.i();
                        return 0;
                }
            } else {
                ((md3) na4Var).l((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        z58 z58Var = this.a;
        ((md3) na4Var).d(z58Var.a, 0, 12, false);
        z58Var.N(0);
        if (z58Var.o() == 1179011410) {
            z58Var.O(4);
            if (z58Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // ma4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (sj2 sj2Var : this.i) {
            if (sj2Var.l == 0) {
                sj2Var.j = 0;
            } else {
                sj2Var.j = sj2Var.o[wkc.f(sj2Var.n, j, true)];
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

    @Override // ma4
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        this.e = (byte) 0;
        if (this.c) {
            oa4Var = new hl4(oa4Var, this.d);
        }
        this.f = oa4Var;
        this.j = -1L;
    }

    @Override // ma4
    public final ma4 a() {
        return this;
    }

    @Override // ma4
    public final void release() {
    }
}
