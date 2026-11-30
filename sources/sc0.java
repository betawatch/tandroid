// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sc0 implements p84 {
    public final i18 a;
    public final rc0 b;
    public final boolean c;
    public final jnf d;
    public byte e;
    public r84 f;
    public tc0 g;
    public long h;
    public di2[] i;
    public long j;
    public di2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public sc0(int i, jnf jnfVar) {
        this.d = jnfVar;
        this.c = (i & 1) == 0;
        this.a = new i18(12);
        this.b = new rc0();
        this.f = new uef((byte) 22);
        this.i = new di2[0];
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
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(q84 q84Var, w11 w11Var) {
        boolean z;
        di2 di2Var;
        int i;
        long j;
        int i2;
        int i3;
        di2 di2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((ob3) q84Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                w11Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                di2 di2Var3 = null;
                rc0 rc0Var = this.b;
                int i6 = 2;
                i18 i18Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(q84Var)) {
                            throw l18.a("AVI Header List not found", null);
                        }
                        ((ob3) q84Var).m(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((ob3) q84Var).c(i18Var.a, 0, 12, false);
                        i18Var.N(0);
                        rc0Var.a = i18Var.o();
                        rc0Var.b = i18Var.o();
                        rc0Var.c = 0;
                        if (rc0Var.a != 1414744396) {
                            throw l18.a("LIST expected, found: " + rc0Var.a, null);
                        }
                        int o = i18Var.o();
                        rc0Var.c = o;
                        if (o == 1819436136) {
                            this.l = rc0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw l18.a("hdrl expected, found: " + rc0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        i18 i18Var2 = new i18(i7);
                        ((ob3) q84Var).c(i18Var2.a, 0, i7, false);
                        l96 b2 = l96.b(1819436136, i18Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw l18.a("Unexpected header list type " + i8, null);
                        }
                        tc0 tc0Var = (tc0) b2.a(tc0.class);
                        if (tc0Var == null) {
                            throw l18.a("AviHeader not found", null);
                        }
                        this.g = tc0Var;
                        this.h = tc0Var.c * tc0Var.a;
                        ArrayList arrayList = new ArrayList();
                        qq5 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            pc0 pc0Var = (pc0) listIterator.next();
                            if (pc0Var.getType() == 1819440243) {
                                l96 l96Var = (l96) pc0Var;
                                int i10 = i9 + 1;
                                uc0 uc0Var = (uc0) l96Var.a(uc0.class);
                                pgb pgbVar = (pgb) l96Var.a(pgb.class);
                                if (uc0Var == null) {
                                    xjd.f("AviExtractor", "Missing Stream Header");
                                } else if (pgbVar == null) {
                                    xjd.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = uc0Var.c;
                                    String str = egc.a;
                                    long b0 = egc.b0(uc0Var.d, uc0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    np4 np4Var = pgbVar.a;
                                    mp4 a = np4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = uc0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    rgb rgbVar = (rgb) l96Var.a(rgb.class);
                                    if (rgbVar != null) {
                                        a.b = rgbVar.a;
                                    }
                                    int h = oi7.h(np4Var.t);
                                    if (h == 1 || h == i6) {
                                        v5c e0 = this.f.e0(i9, h);
                                        np4 np4Var2 = new np4(a);
                                        e0.g(np4Var2);
                                        e0.d(b0);
                                        this.h = Math.max(this.h, b0);
                                        di2Var = new di2(i9, uc0Var, e0, oi7.a(np4Var2.t, np4Var2.l));
                                        if (di2Var != null) {
                                            arrayList.add(di2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                di2Var = null;
                                if (di2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (di2[]) arrayList.toArray(new di2[i12]);
                        this.f.C();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((ob3) q84Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((ob3) q84Var).d(i18Var.a, 0, 12, false);
                        ob3 ob3Var = (ob3) q84Var;
                        ob3Var.f = 0;
                        i18Var.N(0);
                        rc0Var.a = i18Var.o();
                        rc0Var.b = i18Var.o();
                        rc0Var.c = 0;
                        int o2 = i18Var.o();
                        int i13 = rc0Var.a;
                        if (i13 == 1179011410) {
                            ob3Var.m(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = ob3Var.d + rc0Var.b + 8;
                            return 0;
                        }
                        long j6 = ob3Var.d;
                        this.m = j6;
                        this.n = j6 + rc0Var.b + 8;
                        if (!this.p) {
                            tc0 tc0Var2 = this.g;
                            tc0Var2.getClass();
                            if ((tc0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.m0(new qc0(this.h));
                            this.p = true;
                        }
                        this.j = ob3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((ob3) q84Var).c(i18Var.a, 0, 8, false);
                        i18Var.N(0);
                        int o3 = i18Var.o();
                        int o4 = i18Var.o();
                        if (o3 != 829973609) {
                            this.j = ((ob3) q84Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        i18 i18Var3 = new i18(this.o);
                        ((ob3) q84Var).c(i18Var3.a, 0, this.o, false);
                        if (i18Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = i18Var3.b;
                            i18Var3.O(8);
                            long o5 = i18Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            i18Var3.N(i14);
                        }
                        while (i18Var3.a() >= 16) {
                            int o6 = i18Var3.o();
                            int o7 = i18Var3.o();
                            long o8 = i18Var3.o() + j;
                            i18Var3.O(i5);
                            di2[] di2VarArr = this.i;
                            int length = di2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    di2Var2 = di2VarArr[i3];
                                    i3 = (di2Var2.c == o6 || di2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    di2Var2 = null;
                                }
                            }
                            if (di2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (di2Var2.m == -1) {
                                    di2Var2.m = o8;
                                }
                                if (z2 || di2Var2.f) {
                                    int i15 = di2Var2.l;
                                    int[] iArr = di2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = di2Var2.n;
                                        di2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = di2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        di2Var2.o = iArr;
                                    }
                                    long[] jArr2 = di2Var2.n;
                                    int i16 = di2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = di2Var2.k;
                                    di2Var2.l = i16 + 1;
                                }
                                di2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (di2 di2Var4 : this.i) {
                            di2Var4.n = Arrays.copyOf(di2Var4.n, di2Var4.l);
                            di2Var4.o = Arrays.copyOf(di2Var4.o, di2Var4.l);
                            if (di2Var4.f && di2Var4.a.f != 0 && (i2 = di2Var4.l) > 0) {
                                di2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        r84 r84Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            r84Var.m0(new qc0(j8));
                        } else {
                            r84Var.m0(new qc0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((ob3) q84Var).d >= this.n) {
                            return -1;
                        }
                        di2 di2Var5 = this.k;
                        if (di2Var5 != null) {
                            v5c v5cVar = di2Var5.b;
                            int i17 = di2Var5.i;
                            int f = i17 - v5cVar.f(q84Var, i17, false);
                            di2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (di2Var5.h > 0) {
                                    int i18 = di2Var5.j;
                                    v5cVar.a((di2Var5.e * i18) / di2Var5.g, (di2Var5.f || Arrays.binarySearch(di2Var5.o, i18) >= 0) ? 1 : 0, di2Var5.h, 0, null);
                                }
                                di2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        ob3 ob3Var2 = (ob3) q84Var;
                        if ((ob3Var2.d & 1) == 1) {
                            ob3Var2.m(1, false);
                        }
                        ob3Var2.d(i18Var.a, 0, 12, false);
                        i18Var.N(0);
                        int o9 = i18Var.o();
                        if (o9 == 1414744396) {
                            i18Var.N(8);
                            ob3Var2.m(i18Var.o() == 1769369453 ? 12 : 8, false);
                            ob3Var2.f = 0;
                            return 0;
                        }
                        int o10 = i18Var.o();
                        if (o9 == 1263424842) {
                            this.j = ob3Var2.d + o10 + 8;
                            return 0;
                        }
                        ob3Var2.m(8, false);
                        ob3Var2.f = 0;
                        for (di2 di2Var6 : this.i) {
                            if (di2Var6.c == o9 || di2Var6.d == o9) {
                                di2Var3 = di2Var6;
                                if (di2Var3 != null) {
                                    this.j = ob3Var2.d + o10;
                                    return 0;
                                }
                                di2Var3.h = o10;
                                di2Var3.i = o10;
                                this.k = di2Var3;
                                return 0;
                            }
                        }
                        if (di2Var3 != null) {
                        }
                        break;
                    default:
                        d85.g();
                        return 0;
                }
            } else {
                ((ob3) q84Var).m((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        i18 i18Var = this.a;
        ((ob3) q84Var).d(i18Var.a, 0, 12, false);
        i18Var.N(0);
        if (i18Var.o() == 1179011410) {
            i18Var.O(4);
            if (i18Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // p84
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (di2 di2Var : this.i) {
            if (di2Var.l == 0) {
                di2Var.j = 0;
            } else {
                di2Var.j = di2Var.o[egc.f(di2Var.n, j, true)];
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

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        this.e = (byte) 0;
        if (this.c) {
            r84Var = new zi4(r84Var, this.d);
        }
        this.f = r84Var;
        this.j = -1L;
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
