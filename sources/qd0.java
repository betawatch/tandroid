// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qd0 implements fa4 {
    public final d38 a;
    public final pd0 b;
    public final boolean c;
    public final lpf d;
    public byte e;
    public ha4 f;
    public rd0 g;
    public long h;
    public kj2[] i;
    public long j;
    public kj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public qd0(int i, lpf lpfVar) {
        this.d = lpfVar;
        this.c = (i & 1) == 0;
        this.a = new d38(12);
        this.b = new pd0();
        this.f = new wgf((byte) 22);
        this.i = new kj2[0];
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
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(ga4 ga4Var, u21 u21Var) {
        boolean z;
        kj2 kj2Var;
        int i;
        long j;
        int i2;
        int i3;
        kj2 kj2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((cd3) ga4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                u21Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                kj2 kj2Var3 = null;
                pd0 pd0Var = this.b;
                int i6 = 2;
                d38 d38Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(ga4Var)) {
                            throw g38.a("AVI Header List not found", null);
                        }
                        ((cd3) ga4Var).l(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((cd3) ga4Var).c(d38Var.a, 0, 12, false);
                        d38Var.N(0);
                        pd0Var.a = d38Var.o();
                        pd0Var.b = d38Var.o();
                        pd0Var.c = 0;
                        if (pd0Var.a != 1414744396) {
                            throw g38.a("LIST expected, found: " + pd0Var.a, null);
                        }
                        int o = d38Var.o();
                        pd0Var.c = o;
                        if (o == 1819436136) {
                            this.l = pd0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw g38.a("hdrl expected, found: " + pd0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        d38 d38Var2 = new d38(i7);
                        ((cd3) ga4Var).c(d38Var2.a, 0, i7, false);
                        eb6 b2 = eb6.b(1819436136, d38Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw g38.a("Unexpected header list type " + i8, null);
                        }
                        rd0 rd0Var = (rd0) b2.a(rd0.class);
                        if (rd0Var == null) {
                            throw g38.a("AviHeader not found", null);
                        }
                        this.g = rd0Var;
                        this.h = rd0Var.c * rd0Var.a;
                        ArrayList arrayList = new ArrayList();
                        is5 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            nd0 nd0Var = (nd0) listIterator.next();
                            if (nd0Var.getType() == 1819440243) {
                                eb6 eb6Var = (eb6) nd0Var;
                                int i10 = i9 + 1;
                                sd0 sd0Var = (sd0) eb6Var.a(sd0.class);
                                nib nibVar = (nib) eb6Var.a(nib.class);
                                if (sd0Var == null) {
                                    amd.f("AviExtractor", "Missing Stream Header");
                                } else if (nibVar == null) {
                                    amd.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = sd0Var.c;
                                    String str = hic.a;
                                    long b0 = hic.b0(sd0Var.d, sd0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    er4 er4Var = nibVar.a;
                                    dr4 a = er4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = sd0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    pib pibVar = (pib) eb6Var.a(pib.class);
                                    if (pibVar != null) {
                                        a.b = pibVar.a;
                                    }
                                    int h = jk7.h(er4Var.t);
                                    if (h == 1 || h == i6) {
                                        v7c e0 = this.f.e0(i9, h);
                                        er4 er4Var2 = new er4(a);
                                        e0.g(er4Var2);
                                        e0.d(b0);
                                        this.h = Math.max(this.h, b0);
                                        kj2Var = new kj2(i9, sd0Var, e0, jk7.a(er4Var2.t, er4Var2.l));
                                        if (kj2Var != null) {
                                            arrayList.add(kj2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                kj2Var = null;
                                if (kj2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (kj2[]) arrayList.toArray(new kj2[i12]);
                        this.f.B();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((cd3) ga4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((cd3) ga4Var).d(d38Var.a, 0, 12, false);
                        cd3 cd3Var = (cd3) ga4Var;
                        cd3Var.f = 0;
                        d38Var.N(0);
                        pd0Var.a = d38Var.o();
                        pd0Var.b = d38Var.o();
                        pd0Var.c = 0;
                        int o2 = d38Var.o();
                        int i13 = pd0Var.a;
                        if (i13 == 1179011410) {
                            cd3Var.l(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = cd3Var.d + pd0Var.b + 8;
                            return 0;
                        }
                        long j6 = cd3Var.d;
                        this.m = j6;
                        this.n = j6 + pd0Var.b + 8;
                        if (!this.p) {
                            rd0 rd0Var2 = this.g;
                            rd0Var2.getClass();
                            if ((rd0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.m0(new od0(this.h));
                            this.p = true;
                        }
                        this.j = cd3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((cd3) ga4Var).c(d38Var.a, 0, 8, false);
                        d38Var.N(0);
                        int o3 = d38Var.o();
                        int o4 = d38Var.o();
                        if (o3 != 829973609) {
                            this.j = ((cd3) ga4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        d38 d38Var3 = new d38(this.o);
                        ((cd3) ga4Var).c(d38Var3.a, 0, this.o, false);
                        if (d38Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = d38Var3.b;
                            d38Var3.O(8);
                            long o5 = d38Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            d38Var3.N(i14);
                        }
                        while (d38Var3.a() >= 16) {
                            int o6 = d38Var3.o();
                            int o7 = d38Var3.o();
                            long o8 = d38Var3.o() + j;
                            d38Var3.O(i5);
                            kj2[] kj2VarArr = this.i;
                            int length = kj2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    kj2Var2 = kj2VarArr[i3];
                                    i3 = (kj2Var2.c == o6 || kj2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    kj2Var2 = null;
                                }
                            }
                            if (kj2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (kj2Var2.m == -1) {
                                    kj2Var2.m = o8;
                                }
                                if (z2 || kj2Var2.f) {
                                    int i15 = kj2Var2.l;
                                    int[] iArr = kj2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = kj2Var2.n;
                                        kj2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = kj2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        kj2Var2.o = iArr;
                                    }
                                    long[] jArr2 = kj2Var2.n;
                                    int i16 = kj2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = kj2Var2.k;
                                    kj2Var2.l = i16 + 1;
                                }
                                kj2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (kj2 kj2Var4 : this.i) {
                            kj2Var4.n = Arrays.copyOf(kj2Var4.n, kj2Var4.l);
                            kj2Var4.o = Arrays.copyOf(kj2Var4.o, kj2Var4.l);
                            if (kj2Var4.f && kj2Var4.a.f != 0 && (i2 = kj2Var4.l) > 0) {
                                kj2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        ha4 ha4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            ha4Var.m0(new od0(j8));
                        } else {
                            ha4Var.m0(new od0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((cd3) ga4Var).d >= this.n) {
                            return -1;
                        }
                        kj2 kj2Var5 = this.k;
                        if (kj2Var5 != null) {
                            v7c v7cVar = kj2Var5.b;
                            int i17 = kj2Var5.i;
                            int f = i17 - v7cVar.f(ga4Var, i17, false);
                            kj2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (kj2Var5.h > 0) {
                                    int i18 = kj2Var5.j;
                                    v7cVar.a((kj2Var5.e * i18) / kj2Var5.g, (kj2Var5.f || Arrays.binarySearch(kj2Var5.o, i18) >= 0) ? 1 : 0, kj2Var5.h, 0, null);
                                }
                                kj2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        cd3 cd3Var2 = (cd3) ga4Var;
                        if ((cd3Var2.d & 1) == 1) {
                            cd3Var2.l(1, false);
                        }
                        cd3Var2.d(d38Var.a, 0, 12, false);
                        d38Var.N(0);
                        int o9 = d38Var.o();
                        if (o9 == 1414744396) {
                            d38Var.N(8);
                            cd3Var2.l(d38Var.o() == 1769369453 ? 12 : 8, false);
                            cd3Var2.f = 0;
                            return 0;
                        }
                        int o10 = d38Var.o();
                        if (o9 == 1263424842) {
                            this.j = cd3Var2.d + o10 + 8;
                            return 0;
                        }
                        cd3Var2.l(8, false);
                        cd3Var2.f = 0;
                        for (kj2 kj2Var6 : this.i) {
                            if (kj2Var6.c == o9 || kj2Var6.d == o9) {
                                kj2Var3 = kj2Var6;
                                if (kj2Var3 != null) {
                                    this.j = cd3Var2.d + o10;
                                    return 0;
                                }
                                kj2Var3.h = o10;
                                kj2Var3.i = o10;
                                this.k = kj2Var3;
                                return 0;
                            }
                        }
                        if (kj2Var3 != null) {
                        }
                        break;
                    default:
                        w95.h();
                        return 0;
                }
            } else {
                ((cd3) ga4Var).l((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        d38 d38Var = this.a;
        ((cd3) ga4Var).d(d38Var.a, 0, 12, false);
        d38Var.N(0);
        if (d38Var.o() == 1179011410) {
            d38Var.O(4);
            if (d38Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // fa4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (kj2 kj2Var : this.i) {
            if (kj2Var.l == 0) {
                kj2Var.j = 0;
            } else {
                kj2Var.j = kj2Var.o[hic.f(kj2Var.n, j, true)];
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

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        this.e = (byte) 0;
        if (this.c) {
            ha4Var = new qk4(ha4Var, this.d);
        }
        this.f = ha4Var;
        this.j = -1L;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
