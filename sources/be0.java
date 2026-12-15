// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class be0 implements cb4 {
    public final t68 a;
    public final ae0 b;
    public final boolean c;
    public final wtf d;
    public byte e;
    public eb4 f;
    public ce0 g;
    public long h;
    public ek2[] i;
    public long j;
    public ek2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public be0(int i, wtf wtfVar) {
        this.d = wtfVar;
        this.c = (i & 1) == 0;
        this.a = new t68(12);
        this.b = new ae0();
        this.f = new glf((byte) 22);
        this.i = new ek2[0];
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
    @Override // cb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(db4 db4Var, e31 e31Var) {
        boolean z;
        ek2 ek2Var;
        int i;
        long j;
        int i2;
        int i3;
        ek2 ek2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((yd3) db4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                e31Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                ek2 ek2Var3 = null;
                ae0 ae0Var = this.b;
                int i6 = 2;
                t68 t68Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(db4Var)) {
                            throw w68.a("AVI Header List not found", null);
                        }
                        ((yd3) db4Var).l(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((yd3) db4Var).d(t68Var.a, 0, 12, false);
                        t68Var.N(0);
                        ae0Var.a = t68Var.o();
                        ae0Var.b = t68Var.o();
                        ae0Var.c = 0;
                        if (ae0Var.a != 1414744396) {
                            throw w68.a("LIST expected, found: " + ae0Var.a, null);
                        }
                        int o = t68Var.o();
                        ae0Var.c = o;
                        if (o == 1819436136) {
                            this.l = ae0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw w68.a("hdrl expected, found: " + ae0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        t68 t68Var2 = new t68(i7);
                        ((yd3) db4Var).d(t68Var2.a, 0, i7, false);
                        wd6 b2 = wd6.b(1819436136, t68Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw w68.a("Unexpected header list type " + i8, null);
                        }
                        ce0 ce0Var = (ce0) b2.a(ce0.class);
                        if (ce0Var == null) {
                            throw w68.a("AviHeader not found", null);
                        }
                        this.g = ce0Var;
                        this.h = ce0Var.c * ce0Var.a;
                        ArrayList arrayList = new ArrayList();
                        xu5 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            yd0 yd0Var = (yd0) listIterator.next();
                            if (yd0Var.getType() == 1819440243) {
                                wd6 wd6Var = (wd6) yd0Var;
                                int i10 = i9 + 1;
                                de0 de0Var = (de0) wd6Var.a(de0.class);
                                wmb wmbVar = (wmb) wd6Var.a(wmb.class);
                                if (de0Var == null) {
                                    lqd.f("AviExtractor", "Missing Stream Header");
                                } else if (wmbVar == null) {
                                    lqd.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = de0Var.c;
                                    String str = pmc.a;
                                    long b0 = pmc.b0(de0Var.d, de0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    is4 is4Var = wmbVar.a;
                                    hs4 a = is4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = de0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    ymb ymbVar = (ymb) wd6Var.a(ymb.class);
                                    if (ymbVar != null) {
                                        a.b = ymbVar.a;
                                    }
                                    int h = um7.h(is4Var.t);
                                    if (h == 1 || h == i6) {
                                        fcc m0 = this.f.m0(i9, h);
                                        is4 is4Var2 = new is4(a);
                                        m0.g(is4Var2);
                                        m0.d(b0);
                                        this.h = Math.max(this.h, b0);
                                        ek2Var = new ek2(i9, de0Var, m0, um7.a(is4Var2.t, is4Var2.l));
                                        if (ek2Var != null) {
                                            arrayList.add(ek2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                ek2Var = null;
                                if (ek2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (ek2[]) arrayList.toArray(new ek2[i12]);
                        this.f.C();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((yd3) db4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((yd3) db4Var).f(t68Var.a, 0, 12, false);
                        yd3 yd3Var = (yd3) db4Var;
                        yd3Var.f = 0;
                        t68Var.N(0);
                        ae0Var.a = t68Var.o();
                        ae0Var.b = t68Var.o();
                        ae0Var.c = 0;
                        int o2 = t68Var.o();
                        int i13 = ae0Var.a;
                        if (i13 == 1179011410) {
                            yd3Var.l(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = yd3Var.d + ae0Var.b + 8;
                            return 0;
                        }
                        long j6 = yd3Var.d;
                        this.m = j6;
                        this.n = j6 + ae0Var.b + 8;
                        if (!this.p) {
                            ce0 ce0Var2 = this.g;
                            ce0Var2.getClass();
                            if ((ce0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.w0(new zd0(this.h));
                            this.p = true;
                        }
                        this.j = yd3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((yd3) db4Var).d(t68Var.a, 0, 8, false);
                        t68Var.N(0);
                        int o3 = t68Var.o();
                        int o4 = t68Var.o();
                        if (o3 != 829973609) {
                            this.j = ((yd3) db4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        t68 t68Var3 = new t68(this.o);
                        ((yd3) db4Var).d(t68Var3.a, 0, this.o, false);
                        if (t68Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = t68Var3.b;
                            t68Var3.O(8);
                            long o5 = t68Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            t68Var3.N(i14);
                        }
                        while (t68Var3.a() >= 16) {
                            int o6 = t68Var3.o();
                            int o7 = t68Var3.o();
                            long o8 = t68Var3.o() + j;
                            t68Var3.O(i5);
                            ek2[] ek2VarArr = this.i;
                            int length = ek2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    ek2Var2 = ek2VarArr[i3];
                                    i3 = (ek2Var2.c == o6 || ek2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    ek2Var2 = null;
                                }
                            }
                            if (ek2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (ek2Var2.m == -1) {
                                    ek2Var2.m = o8;
                                }
                                if (z2 || ek2Var2.f) {
                                    int i15 = ek2Var2.l;
                                    int[] iArr = ek2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = ek2Var2.n;
                                        ek2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = ek2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        ek2Var2.o = iArr;
                                    }
                                    long[] jArr2 = ek2Var2.n;
                                    int i16 = ek2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = ek2Var2.k;
                                    ek2Var2.l = i16 + 1;
                                }
                                ek2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (ek2 ek2Var4 : this.i) {
                            ek2Var4.n = Arrays.copyOf(ek2Var4.n, ek2Var4.l);
                            ek2Var4.o = Arrays.copyOf(ek2Var4.o, ek2Var4.l);
                            if (ek2Var4.f && ek2Var4.a.f != 0 && (i2 = ek2Var4.l) > 0) {
                                ek2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        eb4 eb4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            eb4Var.w0(new zd0(j8));
                        } else {
                            eb4Var.w0(new zd0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((yd3) db4Var).d >= this.n) {
                            return -1;
                        }
                        ek2 ek2Var5 = this.k;
                        if (ek2Var5 != null) {
                            fcc fccVar = ek2Var5.b;
                            int i17 = ek2Var5.i;
                            int f = i17 - fccVar.f(db4Var, i17, false);
                            ek2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (ek2Var5.h > 0) {
                                    int i18 = ek2Var5.j;
                                    fccVar.a((ek2Var5.e * i18) / ek2Var5.g, (ek2Var5.f || Arrays.binarySearch(ek2Var5.o, i18) >= 0) ? 1 : 0, ek2Var5.h, 0, null);
                                }
                                ek2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        yd3 yd3Var2 = (yd3) db4Var;
                        if ((yd3Var2.d & 1) == 1) {
                            yd3Var2.l(1, false);
                        }
                        yd3Var2.f(t68Var.a, 0, 12, false);
                        t68Var.N(0);
                        int o9 = t68Var.o();
                        if (o9 == 1414744396) {
                            t68Var.N(8);
                            yd3Var2.l(t68Var.o() == 1769369453 ? 12 : 8, false);
                            yd3Var2.f = 0;
                            return 0;
                        }
                        int o10 = t68Var.o();
                        if (o9 == 1263424842) {
                            this.j = yd3Var2.d + o10 + 8;
                            return 0;
                        }
                        yd3Var2.l(8, false);
                        yd3Var2.f = 0;
                        for (ek2 ek2Var6 : this.i) {
                            if (ek2Var6.c == o9 || ek2Var6.d == o9) {
                                ek2Var3 = ek2Var6;
                                if (ek2Var3 != null) {
                                    this.j = yd3Var2.d + o10;
                                    return 0;
                                }
                                ek2Var3.h = o10;
                                ek2Var3.i = o10;
                                this.k = ek2Var3;
                                return 0;
                            }
                        }
                        if (ek2Var3 != null) {
                        }
                        break;
                    default:
                        h95.i();
                        return 0;
                }
            } else {
                ((yd3) db4Var).l((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        t68 t68Var = this.a;
        ((yd3) db4Var).f(t68Var.a, 0, 12, false);
        t68Var.N(0);
        if (t68Var.o() == 1179011410) {
            t68Var.O(4);
            if (t68Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // cb4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (ek2 ek2Var : this.i) {
            if (ek2Var.l == 0) {
                ek2Var.j = 0;
            } else {
                ek2Var.j = ek2Var.o[pmc.f(ek2Var.n, j, true)];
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

    @Override // cb4
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        this.e = (byte) 0;
        if (this.c) {
            eb4Var = new wl4(eb4Var, this.d);
        }
        this.f = eb4Var;
        this.j = -1L;
    }

    @Override // cb4
    public final cb4 a() {
        return this;
    }

    @Override // cb4
    public final void release() {
    }
}
