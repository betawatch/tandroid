// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qd0 implements ea4 {
    public final l48 a;
    public final pd0 b;
    public final boolean c;
    public final arf d;
    public byte e;
    public ga4 f;
    public rd0 g;
    public long h;
    public jj2[] i;
    public long j;
    public jj2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public qd0(int i, arf arfVar) {
        this.d = arfVar;
        this.c = (i & 1) == 0;
        this.a = new l48(12);
        this.b = new pd0();
        this.f = new lif((byte) 22);
        this.i = new jj2[0];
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
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(fa4 fa4Var, u21 u21Var) {
        boolean z;
        jj2 jj2Var;
        int i;
        long j;
        int i2;
        int i3;
        jj2 jj2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((bd3) fa4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                u21Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                jj2 jj2Var3 = null;
                pd0 pd0Var = this.b;
                int i6 = 2;
                l48 l48Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(fa4Var)) {
                            throw o48.a("AVI Header List not found", null);
                        }
                        ((bd3) fa4Var).l(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((bd3) fa4Var).c(l48Var.a, 0, 12, false);
                        l48Var.N(0);
                        pd0Var.a = l48Var.o();
                        pd0Var.b = l48Var.o();
                        pd0Var.c = 0;
                        if (pd0Var.a != 1414744396) {
                            throw o48.a("LIST expected, found: " + pd0Var.a, null);
                        }
                        int o = l48Var.o();
                        pd0Var.c = o;
                        if (o == 1819436136) {
                            this.l = pd0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw o48.a("hdrl expected, found: " + pd0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        l48 l48Var2 = new l48(i7);
                        ((bd3) fa4Var).c(l48Var2.a, 0, i7, false);
                        ob6 b2 = ob6.b(1819436136, l48Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw o48.a("Unexpected header list type " + i8, null);
                        }
                        rd0 rd0Var = (rd0) b2.a(rd0.class);
                        if (rd0Var == null) {
                            throw o48.a("AviHeader not found", null);
                        }
                        this.g = rd0Var;
                        this.h = rd0Var.c * rd0Var.a;
                        ArrayList arrayList = new ArrayList();
                        ps5 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            nd0 nd0Var = (nd0) listIterator.next();
                            if (nd0Var.getType() == 1819440243) {
                                ob6 ob6Var = (ob6) nd0Var;
                                int i10 = i9 + 1;
                                sd0 sd0Var = (sd0) ob6Var.a(sd0.class);
                                akb akbVar = (akb) ob6Var.a(akb.class);
                                if (sd0Var == null) {
                                    qnd.f("AviExtractor", "Missing Stream Header");
                                } else if (akbVar == null) {
                                    qnd.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = sd0Var.c;
                                    String str = wjc.a;
                                    long b0 = wjc.b0(sd0Var.d, sd0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    mr4 mr4Var = akbVar.a;
                                    lr4 a = mr4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = sd0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    ckb ckbVar = (ckb) ob6Var.a(ckb.class);
                                    if (ckbVar != null) {
                                        a.b = ckbVar.a;
                                    }
                                    int h = uk7.h(mr4Var.t);
                                    if (h == 1 || h == i6) {
                                        j9c e0 = this.f.e0(i9, h);
                                        mr4 mr4Var2 = new mr4(a);
                                        e0.g(mr4Var2);
                                        e0.d(b0);
                                        this.h = Math.max(this.h, b0);
                                        jj2Var = new jj2(i9, sd0Var, e0, uk7.a(mr4Var2.t, mr4Var2.l));
                                        if (jj2Var != null) {
                                            arrayList.add(jj2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                jj2Var = null;
                                if (jj2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (jj2[]) arrayList.toArray(new jj2[i12]);
                        this.f.B();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((bd3) fa4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((bd3) fa4Var).d(l48Var.a, 0, 12, false);
                        bd3 bd3Var = (bd3) fa4Var;
                        bd3Var.f = 0;
                        l48Var.N(0);
                        pd0Var.a = l48Var.o();
                        pd0Var.b = l48Var.o();
                        pd0Var.c = 0;
                        int o2 = l48Var.o();
                        int i13 = pd0Var.a;
                        if (i13 == 1179011410) {
                            bd3Var.l(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = bd3Var.d + pd0Var.b + 8;
                            return 0;
                        }
                        long j6 = bd3Var.d;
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
                        this.j = bd3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((bd3) fa4Var).c(l48Var.a, 0, 8, false);
                        l48Var.N(0);
                        int o3 = l48Var.o();
                        int o4 = l48Var.o();
                        if (o3 != 829973609) {
                            this.j = ((bd3) fa4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        l48 l48Var3 = new l48(this.o);
                        ((bd3) fa4Var).c(l48Var3.a, 0, this.o, false);
                        if (l48Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = l48Var3.b;
                            l48Var3.O(8);
                            long o5 = l48Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            l48Var3.N(i14);
                        }
                        while (l48Var3.a() >= 16) {
                            int o6 = l48Var3.o();
                            int o7 = l48Var3.o();
                            long o8 = l48Var3.o() + j;
                            l48Var3.O(i5);
                            jj2[] jj2VarArr = this.i;
                            int length = jj2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    jj2Var2 = jj2VarArr[i3];
                                    i3 = (jj2Var2.c == o6 || jj2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    jj2Var2 = null;
                                }
                            }
                            if (jj2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (jj2Var2.m == -1) {
                                    jj2Var2.m = o8;
                                }
                                if (z2 || jj2Var2.f) {
                                    int i15 = jj2Var2.l;
                                    int[] iArr = jj2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = jj2Var2.n;
                                        jj2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = jj2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        jj2Var2.o = iArr;
                                    }
                                    long[] jArr2 = jj2Var2.n;
                                    int i16 = jj2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = jj2Var2.k;
                                    jj2Var2.l = i16 + 1;
                                }
                                jj2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (jj2 jj2Var4 : this.i) {
                            jj2Var4.n = Arrays.copyOf(jj2Var4.n, jj2Var4.l);
                            jj2Var4.o = Arrays.copyOf(jj2Var4.o, jj2Var4.l);
                            if (jj2Var4.f && jj2Var4.a.f != 0 && (i2 = jj2Var4.l) > 0) {
                                jj2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        ga4 ga4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            ga4Var.m0(new od0(j8));
                        } else {
                            ga4Var.m0(new od0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((bd3) fa4Var).d >= this.n) {
                            return -1;
                        }
                        jj2 jj2Var5 = this.k;
                        if (jj2Var5 != null) {
                            j9c j9cVar = jj2Var5.b;
                            int i17 = jj2Var5.i;
                            int f = i17 - j9cVar.f(fa4Var, i17, false);
                            jj2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (jj2Var5.h > 0) {
                                    int i18 = jj2Var5.j;
                                    j9cVar.a((jj2Var5.e * i18) / jj2Var5.g, (jj2Var5.f || Arrays.binarySearch(jj2Var5.o, i18) >= 0) ? 1 : 0, jj2Var5.h, 0, null);
                                }
                                jj2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        bd3 bd3Var2 = (bd3) fa4Var;
                        if ((bd3Var2.d & 1) == 1) {
                            bd3Var2.l(1, false);
                        }
                        bd3Var2.d(l48Var.a, 0, 12, false);
                        l48Var.N(0);
                        int o9 = l48Var.o();
                        if (o9 == 1414744396) {
                            l48Var.N(8);
                            bd3Var2.l(l48Var.o() == 1769369453 ? 12 : 8, false);
                            bd3Var2.f = 0;
                            return 0;
                        }
                        int o10 = l48Var.o();
                        if (o9 == 1263424842) {
                            this.j = bd3Var2.d + o10 + 8;
                            return 0;
                        }
                        bd3Var2.l(8, false);
                        bd3Var2.f = 0;
                        for (jj2 jj2Var6 : this.i) {
                            if (jj2Var6.c == o9 || jj2Var6.d == o9) {
                                jj2Var3 = jj2Var6;
                                if (jj2Var3 != null) {
                                    this.j = bd3Var2.d + o10;
                                    return 0;
                                }
                                jj2Var3.h = o10;
                                jj2Var3.i = o10;
                                this.k = jj2Var3;
                                return 0;
                            }
                        }
                        if (jj2Var3 != null) {
                        }
                        break;
                    default:
                        ea5.h();
                        return 0;
                }
            } else {
                ((bd3) fa4Var).l((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        l48 l48Var = this.a;
        ((bd3) fa4Var).d(l48Var.a, 0, 12, false);
        l48Var.N(0);
        if (l48Var.o() == 1179011410) {
            l48Var.O(4);
            if (l48Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // ea4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (jj2 jj2Var : this.i) {
            if (jj2Var.l == 0) {
                jj2Var.j = 0;
            } else {
                jj2Var.j = jj2Var.o[wjc.f(jj2Var.n, j, true)];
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

    @Override // ea4
    public final List e() {
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        this.e = (byte) 0;
        if (this.c) {
            ga4Var = new bl4(ga4Var, this.d);
        }
        this.f = ga4Var;
        this.j = -1L;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
