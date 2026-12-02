// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class cd0 implements k94 {
    public final n28 a;
    public final bd0 b;
    public final boolean c;
    public final mof d;
    public byte e;
    public m94 f;
    public dd0 g;
    public long h;
    public wi2[] i;
    public long j;
    public wi2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public cd0(int i, mof mofVar) {
        this.d = mofVar;
        this.c = (i & 1) == 0;
        this.a = new n28(12);
        this.b = new bd0();
        this.f = new xff((byte) 22);
        this.i = new wi2[0];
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
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(l94 l94Var, h21 h21Var) {
        boolean z;
        wi2 wi2Var;
        int i;
        long j;
        int i2;
        int i3;
        wi2 wi2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((ic3) l94Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                h21Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                wi2 wi2Var3 = null;
                bd0 bd0Var = this.b;
                int i6 = 2;
                n28 n28Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(l94Var)) {
                            throw q28.a("AVI Header List not found", null);
                        }
                        ((ic3) l94Var).l(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((ic3) l94Var).c(n28Var.a, 0, 12, false);
                        n28Var.N(0);
                        bd0Var.a = n28Var.o();
                        bd0Var.b = n28Var.o();
                        bd0Var.c = 0;
                        if (bd0Var.a != 1414744396) {
                            throw q28.a("LIST expected, found: " + bd0Var.a, null);
                        }
                        int o = n28Var.o();
                        bd0Var.c = o;
                        if (o == 1819436136) {
                            this.l = bd0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw q28.a("hdrl expected, found: " + bd0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        n28 n28Var2 = new n28(i7);
                        ((ic3) l94Var).c(n28Var2.a, 0, i7, false);
                        ja6 b2 = ja6.b(1819436136, n28Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw q28.a("Unexpected header list type " + i8, null);
                        }
                        dd0 dd0Var = (dd0) b2.a(dd0.class);
                        if (dd0Var == null) {
                            throw q28.a("AviHeader not found", null);
                        }
                        this.g = dd0Var;
                        this.h = dd0Var.c * dd0Var.a;
                        ArrayList arrayList = new ArrayList();
                        mr5 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            zc0 zc0Var = (zc0) listIterator.next();
                            if (zc0Var.getType() == 1819440243) {
                                ja6 ja6Var = (ja6) zc0Var;
                                int i10 = i9 + 1;
                                ed0 ed0Var = (ed0) ja6Var.a(ed0.class);
                                uhb uhbVar = (uhb) ja6Var.a(uhb.class);
                                if (ed0Var == null) {
                                    bld.f("AviExtractor", "Missing Stream Header");
                                } else if (uhbVar == null) {
                                    bld.f("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = ed0Var.c;
                                    String str = mhc.a;
                                    long b0 = mhc.b0(ed0Var.d, ed0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    jq4 jq4Var = uhbVar.a;
                                    iq4 a = jq4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = ed0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    whb whbVar = (whb) ja6Var.a(whb.class);
                                    if (whbVar != null) {
                                        a.b = whbVar.a;
                                    }
                                    int h = pj7.h(jq4Var.t);
                                    if (h == 1 || h == i6) {
                                        c7c c0 = this.f.c0(i9, h);
                                        jq4 jq4Var2 = new jq4(a);
                                        c0.g(jq4Var2);
                                        c0.d(b0);
                                        this.h = Math.max(this.h, b0);
                                        wi2Var = new wi2(i9, ed0Var, c0, pj7.a(jq4Var2.t, jq4Var2.l));
                                        if (wi2Var != null) {
                                            arrayList.add(wi2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                wi2Var = null;
                                if (wi2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (wi2[]) arrayList.toArray(new wi2[i12]);
                        this.f.B();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((ic3) l94Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((ic3) l94Var).d(n28Var.a, 0, 12, false);
                        ic3 ic3Var = (ic3) l94Var;
                        ic3Var.f = 0;
                        n28Var.N(0);
                        bd0Var.a = n28Var.o();
                        bd0Var.b = n28Var.o();
                        bd0Var.c = 0;
                        int o2 = n28Var.o();
                        int i13 = bd0Var.a;
                        if (i13 == 1179011410) {
                            ic3Var.l(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = ic3Var.d + bd0Var.b + 8;
                            return 0;
                        }
                        long j6 = ic3Var.d;
                        this.m = j6;
                        this.n = j6 + bd0Var.b + 8;
                        if (!this.p) {
                            dd0 dd0Var2 = this.g;
                            dd0Var2.getClass();
                            if ((dd0Var2.b & i) == i) {
                                this.e = (byte) 4;
                                this.j = this.n;
                                return 0;
                            }
                            this.f.f0(new ad0(this.h));
                            this.p = true;
                        }
                        this.j = ic3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((ic3) l94Var).c(n28Var.a, 0, 8, false);
                        n28Var.N(0);
                        int o3 = n28Var.o();
                        int o4 = n28Var.o();
                        if (o3 != 829973609) {
                            this.j = ((ic3) l94Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        n28 n28Var3 = new n28(this.o);
                        ((ic3) l94Var).c(n28Var3.a, 0, this.o, false);
                        if (n28Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = n28Var3.b;
                            n28Var3.O(8);
                            long o5 = n28Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            n28Var3.N(i14);
                        }
                        while (n28Var3.a() >= 16) {
                            int o6 = n28Var3.o();
                            int o7 = n28Var3.o();
                            long o8 = n28Var3.o() + j;
                            n28Var3.O(i5);
                            wi2[] wi2VarArr = this.i;
                            int length = wi2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    wi2Var2 = wi2VarArr[i3];
                                    i3 = (wi2Var2.c == o6 || wi2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    wi2Var2 = null;
                                }
                            }
                            if (wi2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (wi2Var2.m == -1) {
                                    wi2Var2.m = o8;
                                }
                                if (z2 || wi2Var2.f) {
                                    int i15 = wi2Var2.l;
                                    int[] iArr = wi2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = wi2Var2.n;
                                        wi2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = wi2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        wi2Var2.o = iArr;
                                    }
                                    long[] jArr2 = wi2Var2.n;
                                    int i16 = wi2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = wi2Var2.k;
                                    wi2Var2.l = i16 + 1;
                                }
                                wi2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (wi2 wi2Var4 : this.i) {
                            wi2Var4.n = Arrays.copyOf(wi2Var4.n, wi2Var4.l);
                            wi2Var4.o = Arrays.copyOf(wi2Var4.o, wi2Var4.l);
                            if (wi2Var4.f && wi2Var4.a.f != 0 && (i2 = wi2Var4.l) > 0) {
                                wi2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        m94 m94Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            m94Var.f0(new ad0(j8));
                        } else {
                            m94Var.f0(new ad0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((ic3) l94Var).d >= this.n) {
                            return -1;
                        }
                        wi2 wi2Var5 = this.k;
                        if (wi2Var5 != null) {
                            c7c c7cVar = wi2Var5.b;
                            int i17 = wi2Var5.i;
                            int f = i17 - c7cVar.f(l94Var, i17, false);
                            wi2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (wi2Var5.h > 0) {
                                    int i18 = wi2Var5.j;
                                    c7cVar.a((wi2Var5.e * i18) / wi2Var5.g, (wi2Var5.f || Arrays.binarySearch(wi2Var5.o, i18) >= 0) ? 1 : 0, wi2Var5.h, 0, null);
                                }
                                wi2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        ic3 ic3Var2 = (ic3) l94Var;
                        if ((ic3Var2.d & 1) == 1) {
                            ic3Var2.l(1, false);
                        }
                        ic3Var2.d(n28Var.a, 0, 12, false);
                        n28Var.N(0);
                        int o9 = n28Var.o();
                        if (o9 == 1414744396) {
                            n28Var.N(8);
                            ic3Var2.l(n28Var.o() == 1769369453 ? 12 : 8, false);
                            ic3Var2.f = 0;
                            return 0;
                        }
                        int o10 = n28Var.o();
                        if (o9 == 1263424842) {
                            this.j = ic3Var2.d + o10 + 8;
                            return 0;
                        }
                        ic3Var2.l(8, false);
                        ic3Var2.f = 0;
                        for (wi2 wi2Var6 : this.i) {
                            if (wi2Var6.c == o9 || wi2Var6.d == o9) {
                                wi2Var3 = wi2Var6;
                                if (wi2Var3 != null) {
                                    this.j = ic3Var2.d + o10;
                                    return 0;
                                }
                                wi2Var3.h = o10;
                                wi2Var3.i = o10;
                                this.k = wi2Var3;
                                return 0;
                            }
                        }
                        if (wi2Var3 != null) {
                        }
                        break;
                    default:
                        a95.g();
                        return 0;
                }
            } else {
                ((ic3) l94Var).l((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        n28 n28Var = this.a;
        ((ic3) l94Var).d(n28Var.a, 0, 12, false);
        n28Var.N(0);
        if (n28Var.o() == 1179011410) {
            n28Var.O(4);
            if (n28Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // k94
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (wi2 wi2Var : this.i) {
            if (wi2Var.l == 0) {
                wi2Var.j = 0;
            } else {
                wi2Var.j = wi2Var.o[mhc.f(wi2Var.n, j, true)];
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

    @Override // k94
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        this.e = (byte) 0;
        if (this.c) {
            m94Var = new wj4(m94Var, this.d);
        }
        this.f = m94Var;
        this.j = -1L;
    }

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
