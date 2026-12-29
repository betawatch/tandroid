// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class re0 implements xb4 {
    public final r88 a;
    public final qe0 b;
    public final boolean c;
    public final yji d;
    public byte e;
    public zb4 f;
    public se0 g;
    public long h;
    public pj2[] i;
    public long j;
    public pj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public re0(int i, yji yjiVar) {
        this.d = yjiVar;
        this.c = (i & 1) == 0;
        this.a = new r88(12);
        this.b = new qe0();
        this.f = new wki((byte) 23);
        this.i = new pj2[0];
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
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(yb4 yb4Var, p31 p31Var) {
        boolean z;
        pj2 pj2Var;
        int i;
        long j;
        int i2;
        int i3;
        pj2 pj2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((td3) yb4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                p31Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                pj2 pj2Var3 = null;
                qe0 qe0Var = this.b;
                int i6 = 2;
                r88 r88Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(yb4Var)) {
                            throw u88.a("AVI Header List not found", null);
                        }
                        ((td3) yb4Var).h(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((td3) yb4Var).g(r88Var.a, 0, 12, false);
                        r88Var.N(0);
                        qe0Var.a = r88Var.o();
                        qe0Var.b = r88Var.o();
                        qe0Var.c = 0;
                        if (qe0Var.a != 1414744396) {
                            throw u88.a("LIST expected, found: " + qe0Var.a, null);
                        }
                        int o = r88Var.o();
                        qe0Var.c = o;
                        if (o == 1819436136) {
                            this.l = qe0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw u88.a("hdrl expected, found: " + qe0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        r88 r88Var2 = new r88(i7);
                        ((td3) yb4Var).g(r88Var2.a, 0, i7, false);
                        ee6 b2 = ee6.b(1819436136, r88Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw u88.a("Unexpected header list type " + i8, null);
                        }
                        se0 se0Var = (se0) b2.a(se0.class);
                        if (se0Var == null) {
                            throw u88.a("AviHeader not found", null);
                        }
                        this.g = se0Var;
                        this.h = se0Var.c * se0Var.a;
                        ArrayList arrayList = new ArrayList();
                        yr4 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            oe0 oe0Var = (oe0) listIterator.next();
                            if (oe0Var.getType() == 1819440243) {
                                ee6 ee6Var = (ee6) oe0Var;
                                int i10 = i9 + 1;
                                te0 te0Var = (te0) ee6Var.a(te0.class);
                                rmb rmbVar = (rmb) ee6Var.a(rmb.class);
                                if (te0Var == null) {
                                    tgg.g("AviExtractor", "Missing Stream Header");
                                } else if (rmbVar == null) {
                                    tgg.g("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = te0Var.c;
                                    String str = lbf.a;
                                    long g0 = lbf.g0(te0Var.d, te0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    et4 et4Var = rmbVar.a;
                                    dt4 a = et4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = te0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    tmb tmbVar = (tmb) ee6Var.a(tmb.class);
                                    if (tmbVar != null) {
                                        a.b = tmbVar.a;
                                    }
                                    int h = xn7.h(et4Var.t);
                                    if (h == 1 || h == i6) {
                                        e0f Z0 = this.f.Z0(i9, h);
                                        et4 et4Var2 = new et4(a);
                                        Z0.g(et4Var2);
                                        Z0.d(g0);
                                        this.h = Math.max(this.h, g0);
                                        pj2Var = new pj2(i9, te0Var, Z0, xn7.a(et4Var2.t, et4Var2.l));
                                        if (pj2Var != null) {
                                            arrayList.add(pj2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                pj2Var = null;
                                if (pj2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (pj2[]) arrayList.toArray(new pj2[i12]);
                        this.f.z0();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((td3) yb4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((td3) yb4Var).i(r88Var.a, 0, 12, false);
                        td3 td3Var = (td3) yb4Var;
                        td3Var.f = 0;
                        r88Var.N(0);
                        qe0Var.a = r88Var.o();
                        qe0Var.b = r88Var.o();
                        qe0Var.c = 0;
                        int o2 = r88Var.o();
                        int i13 = qe0Var.a;
                        if (i13 == 1179011410) {
                            td3Var.h(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = td3Var.d + qe0Var.b + 8;
                            return 0;
                        }
                        long j6 = td3Var.d;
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
                            this.f.h1(new pe0(this.h));
                            this.p = true;
                        }
                        this.j = td3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((td3) yb4Var).g(r88Var.a, 0, 8, false);
                        r88Var.N(0);
                        int o3 = r88Var.o();
                        int o4 = r88Var.o();
                        if (o3 != 829973609) {
                            this.j = ((td3) yb4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        r88 r88Var3 = new r88(this.o);
                        ((td3) yb4Var).g(r88Var3.a, 0, this.o, false);
                        if (r88Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = r88Var3.b;
                            r88Var3.O(8);
                            long o5 = r88Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            r88Var3.N(i14);
                        }
                        while (r88Var3.a() >= 16) {
                            int o6 = r88Var3.o();
                            int o7 = r88Var3.o();
                            long o8 = r88Var3.o() + j;
                            r88Var3.O(i5);
                            pj2[] pj2VarArr = this.i;
                            int length = pj2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    pj2Var2 = pj2VarArr[i3];
                                    i3 = (pj2Var2.c == o6 || pj2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    pj2Var2 = null;
                                }
                            }
                            if (pj2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (pj2Var2.m == -1) {
                                    pj2Var2.m = o8;
                                }
                                if (z2 || pj2Var2.f) {
                                    int i15 = pj2Var2.l;
                                    int[] iArr = pj2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = pj2Var2.n;
                                        pj2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = pj2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        pj2Var2.o = iArr;
                                    }
                                    long[] jArr2 = pj2Var2.n;
                                    int i16 = pj2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = pj2Var2.k;
                                    pj2Var2.l = i16 + 1;
                                }
                                pj2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (pj2 pj2Var4 : this.i) {
                            pj2Var4.n = Arrays.copyOf(pj2Var4.n, pj2Var4.l);
                            pj2Var4.o = Arrays.copyOf(pj2Var4.o, pj2Var4.l);
                            if (pj2Var4.f && pj2Var4.a.f != 0 && (i2 = pj2Var4.l) > 0) {
                                pj2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        zb4 zb4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            zb4Var.h1(new pe0(j8));
                        } else {
                            zb4Var.h1(new pe0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((td3) yb4Var).d >= this.n) {
                            return -1;
                        }
                        pj2 pj2Var5 = this.k;
                        if (pj2Var5 != null) {
                            e0f e0fVar = pj2Var5.b;
                            int i17 = pj2Var5.i;
                            int f = i17 - e0fVar.f(yb4Var, i17, false);
                            pj2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (pj2Var5.h > 0) {
                                    int i18 = pj2Var5.j;
                                    e0fVar.a((pj2Var5.e * i18) / pj2Var5.g, (pj2Var5.f || Arrays.binarySearch(pj2Var5.o, i18) >= 0) ? 1 : 0, pj2Var5.h, 0, null);
                                }
                                pj2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        td3 td3Var2 = (td3) yb4Var;
                        if ((td3Var2.d & 1) == 1) {
                            td3Var2.h(1, false);
                        }
                        td3Var2.i(r88Var.a, 0, 12, false);
                        r88Var.N(0);
                        int o9 = r88Var.o();
                        if (o9 == 1414744396) {
                            r88Var.N(8);
                            td3Var2.h(r88Var.o() == 1769369453 ? 12 : 8, false);
                            td3Var2.f = 0;
                            return 0;
                        }
                        int o10 = r88Var.o();
                        if (o9 == 1263424842) {
                            this.j = td3Var2.d + o10 + 8;
                            return 0;
                        }
                        td3Var2.h(8, false);
                        td3Var2.f = 0;
                        for (pj2 pj2Var6 : this.i) {
                            if (pj2Var6.c == o9 || pj2Var6.d == o9) {
                                pj2Var3 = pj2Var6;
                                if (pj2Var3 != null) {
                                    this.j = td3Var2.d + o10;
                                    return 0;
                                }
                                pj2Var3.h = o10;
                                pj2Var3.i = o10;
                                this.k = pj2Var3;
                                return 0;
                            }
                        }
                        if (pj2Var3 != null) {
                        }
                        break;
                    default:
                        wa5.i();
                        return 0;
                }
            } else {
                ((td3) yb4Var).h((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // xb4
    public final boolean c(yb4 yb4Var) {
        r88 r88Var = this.a;
        ((td3) yb4Var).i(r88Var.a, 0, 12, false);
        r88Var.N(0);
        if (r88Var.o() == 1179011410) {
            r88Var.O(4);
            if (r88Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // xb4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (pj2 pj2Var : this.i) {
            if (pj2Var.l == 0) {
                pj2Var.j = 0;
            } else {
                pj2Var.j = pj2Var.o[lbf.f(pj2Var.n, j, true)];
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

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        this.e = (byte) 0;
        if (this.c) {
            zb4Var = new tm4(zb4Var, this.d);
        }
        this.f = zb4Var;
        this.j = -1L;
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
