// default package

import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kf0 implements lf4 {
    public final td8 a;
    public final jf0 b;
    public final boolean c;
    public final nch d;
    public byte e;
    public nf4 f;
    public lf0 g;
    public long h;
    public bm2[] i;
    public long j;
    public bm2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public kf0(int i, nch nchVar) {
        this.d = nchVar;
        this.c = (i & 1) == 0;
        this.a = new td8(12);
        this.b = new jf0();
        this.f = new nch((byte) 23);
        this.i = new bm2[0];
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
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(mf4 mf4Var, p41 p41Var) {
        boolean z;
        bm2 bm2Var;
        int i;
        long j;
        int i2;
        int i3;
        bm2 bm2Var2;
        long j2 = this.j;
        int i4 = 0;
        if (j2 != -1) {
            long j3 = ((og3) mf4Var).d;
            if (j2 < j3 || j2 > 262144 + j3) {
                p41Var.a = j2;
                z = true;
                this.j = -1L;
                if (!z) {
                    return 1;
                }
                byte b = this.e;
                int i5 = 4;
                bm2 bm2Var3 = null;
                jf0 jf0Var = this.b;
                int i6 = 2;
                td8 td8Var = this.a;
                switch (b) {
                    case 0:
                        if (!c(mf4Var)) {
                            throw wd8.a("AVI Header List not found", null);
                        }
                        ((og3) mf4Var).j(12, false);
                        this.e = (byte) 1;
                        return 0;
                    case 1:
                        ((og3) mf4Var).d(td8Var.a, 0, 12, false);
                        td8Var.N(0);
                        jf0Var.a = td8Var.o();
                        jf0Var.b = td8Var.o();
                        jf0Var.c = 0;
                        if (jf0Var.a != 1414744396) {
                            throw wd8.a("LIST expected, found: " + jf0Var.a, null);
                        }
                        int o = td8Var.o();
                        jf0Var.c = o;
                        if (o == 1819436136) {
                            this.l = jf0Var.b;
                            this.e = (byte) 2;
                            return 0;
                        }
                        throw wd8.a("hdrl expected, found: " + jf0Var.c, null);
                    case 2:
                        int i7 = this.l - 4;
                        td8 td8Var2 = new td8(i7);
                        ((og3) mf4Var).d(td8Var2.a, 0, i7, false);
                        dk6 b2 = dk6.b(1819436136, td8Var2);
                        int i8 = b2.b;
                        if (i8 != 1819436136) {
                            throw wd8.a("Unexpected header list type " + i8, null);
                        }
                        lf0 lf0Var = (lf0) b2.a(lf0.class);
                        if (lf0Var == null) {
                            throw wd8.a("AviHeader not found", null);
                        }
                        this.g = lf0Var;
                        this.h = lf0Var.c * lf0Var.a;
                        ArrayList arrayList = new ArrayList();
                        uv4 listIterator = b2.a.listIterator(0);
                        int i9 = 0;
                        while (listIterator.hasNext()) {
                            hf0 hf0Var = (hf0) listIterator.next();
                            if (hf0Var.getType() == 1819440243) {
                                dk6 dk6Var = (dk6) hf0Var;
                                int i10 = i9 + 1;
                                mf0 mf0Var = (mf0) dk6Var.a(mf0.class);
                                mvb mvbVar = (mvb) dk6Var.a(mvb.class);
                                if (mf0Var == null) {
                                    flf.g("AviExtractor", "Missing Stream Header");
                                } else if (mvbVar == null) {
                                    flf.g("AviExtractor", "Missing Stream Format");
                                } else {
                                    long j4 = mf0Var.c;
                                    String str = ufe.a;
                                    long g0 = ufe.g0(mf0Var.d, mf0Var.b * 1000000, j4, RoundingMode.DOWN);
                                    bx4 bx4Var = mvbVar.a;
                                    ax4 a = bx4Var.a();
                                    a.a = Integer.toString(i9);
                                    int i11 = mf0Var.e;
                                    if (i11 != 0) {
                                        a.t = i11;
                                    }
                                    ovb ovbVar = (ovb) dk6Var.a(ovb.class);
                                    if (ovbVar != null) {
                                        a.b = ovbVar.a;
                                    }
                                    int h = ht7.h(bx4Var.t);
                                    if (h == 1 || h == i6) {
                                        m4e D0 = this.f.D0(i9, h);
                                        bx4 bx4Var2 = new bx4(a);
                                        D0.g(bx4Var2);
                                        D0.d(g0);
                                        this.h = Math.max(this.h, g0);
                                        bm2Var = new bm2(i9, mf0Var, D0, ht7.a(bx4Var2.t, bx4Var2.l));
                                        if (bm2Var != null) {
                                            arrayList.add(bm2Var);
                                        }
                                        i9 = i10;
                                    }
                                }
                                bm2Var = null;
                                if (bm2Var != null) {
                                }
                                i9 = i10;
                            }
                            i4 = 0;
                            i6 = 2;
                        }
                        int i12 = i4;
                        this.i = (bm2[]) arrayList.toArray(new bm2[i12]);
                        this.f.S();
                        this.e = (byte) 3;
                        return i12;
                    case 3:
                        long j5 = this.m;
                        if (j5 != -1) {
                            i = 16;
                            if (((og3) mf4Var).d != j5) {
                                this.j = j5;
                                return 0;
                            }
                        } else {
                            i = 16;
                        }
                        ((og3) mf4Var).e(td8Var.a, 0, 12, false);
                        og3 og3Var = (og3) mf4Var;
                        og3Var.f = 0;
                        td8Var.N(0);
                        jf0Var.a = td8Var.o();
                        jf0Var.b = td8Var.o();
                        jf0Var.c = 0;
                        int o2 = td8Var.o();
                        int i13 = jf0Var.a;
                        if (i13 == 1179011410) {
                            og3Var.j(12, false);
                            return 0;
                        }
                        if (i13 != 1414744396 || o2 != 1769369453) {
                            this.j = og3Var.d + jf0Var.b + 8;
                            return 0;
                        }
                        long j6 = og3Var.d;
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
                            this.f.E0(new if0(this.h));
                            this.p = true;
                        }
                        this.j = og3Var.d + 12;
                        this.e = (byte) 6;
                        return 0;
                    case 4:
                        ((og3) mf4Var).d(td8Var.a, 0, 8, false);
                        td8Var.N(0);
                        int o3 = td8Var.o();
                        int o4 = td8Var.o();
                        if (o3 != 829973609) {
                            this.j = ((og3) mf4Var).d + o4;
                            return 0;
                        }
                        this.e = (byte) 5;
                        this.o = o4;
                        return 0;
                    case 5:
                        td8 td8Var3 = new td8(this.o);
                        ((og3) mf4Var).d(td8Var3.a, 0, this.o, false);
                        if (td8Var3.a() < 16) {
                            j = 0;
                        } else {
                            int i14 = td8Var3.b;
                            td8Var3.O(8);
                            long o5 = td8Var3.o();
                            long j7 = this.m;
                            j = o5 > j7 ? 0L : j7 + 8;
                            td8Var3.N(i14);
                        }
                        while (td8Var3.a() >= 16) {
                            int o6 = td8Var3.o();
                            int o7 = td8Var3.o();
                            long o8 = td8Var3.o() + j;
                            td8Var3.O(i5);
                            bm2[] bm2VarArr = this.i;
                            int length = bm2VarArr.length;
                            while (true) {
                                if (i3 < length) {
                                    bm2Var2 = bm2VarArr[i3];
                                    i3 = (bm2Var2.c == o6 || bm2Var2.d == o6) ? 0 : i3 + 1;
                                } else {
                                    bm2Var2 = null;
                                }
                            }
                            if (bm2Var2 != null) {
                                boolean z2 = (o7 & 16) == 16;
                                if (bm2Var2.m == -1) {
                                    bm2Var2.m = o8;
                                }
                                if (z2 || bm2Var2.f) {
                                    int i15 = bm2Var2.l;
                                    int[] iArr = bm2Var2.o;
                                    if (i15 == iArr.length) {
                                        long[] jArr = bm2Var2.n;
                                        bm2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr2 = bm2Var2.o;
                                        iArr = Arrays.copyOf(iArr2, (iArr2.length * 3) / 2);
                                        bm2Var2.o = iArr;
                                    }
                                    long[] jArr2 = bm2Var2.n;
                                    int i16 = bm2Var2.l;
                                    jArr2[i16] = o8;
                                    iArr[i16] = bm2Var2.k;
                                    bm2Var2.l = i16 + 1;
                                }
                                bm2Var2.k++;
                            }
                            i5 = 4;
                        }
                        for (bm2 bm2Var4 : this.i) {
                            bm2Var4.n = Arrays.copyOf(bm2Var4.n, bm2Var4.l);
                            bm2Var4.o = Arrays.copyOf(bm2Var4.o, bm2Var4.l);
                            if (bm2Var4.f && bm2Var4.a.f != 0 && (i2 = bm2Var4.l) > 0) {
                                bm2Var4.g = i2;
                            }
                        }
                        this.p = true;
                        int length2 = this.i.length;
                        nf4 nf4Var = this.f;
                        long j8 = this.h;
                        if (length2 == 0) {
                            nf4Var.E0(new if0(j8));
                        } else {
                            nf4Var.E0(new if0(this, j8, (byte) 0));
                        }
                        this.e = (byte) 6;
                        this.j = this.m;
                        return 0;
                    case 6:
                        if (((og3) mf4Var).d >= this.n) {
                            return -1;
                        }
                        bm2 bm2Var5 = this.k;
                        if (bm2Var5 != null) {
                            m4e m4eVar = bm2Var5.b;
                            int i17 = bm2Var5.i;
                            int f = i17 - m4eVar.f(mf4Var, i17, false);
                            bm2Var5.i = f;
                            boolean z3 = f == 0;
                            if (z3) {
                                if (bm2Var5.h > 0) {
                                    int i18 = bm2Var5.j;
                                    m4eVar.a((bm2Var5.e * i18) / bm2Var5.g, (bm2Var5.f || Arrays.binarySearch(bm2Var5.o, i18) >= 0) ? 1 : 0, bm2Var5.h, 0, null);
                                }
                                bm2Var5.j++;
                            }
                            if (z3) {
                                this.k = null;
                            }
                            return 0;
                        }
                        og3 og3Var2 = (og3) mf4Var;
                        if ((og3Var2.d & 1) == 1) {
                            og3Var2.j(1, false);
                        }
                        og3Var2.e(td8Var.a, 0, 12, false);
                        td8Var.N(0);
                        int o9 = td8Var.o();
                        if (o9 == 1414744396) {
                            td8Var.N(8);
                            og3Var2.j(td8Var.o() == 1769369453 ? 12 : 8, false);
                            og3Var2.f = 0;
                            return 0;
                        }
                        int o10 = td8Var.o();
                        if (o9 == 1263424842) {
                            this.j = og3Var2.d + o10 + 8;
                            return 0;
                        }
                        og3Var2.j(8, false);
                        og3Var2.f = 0;
                        for (bm2 bm2Var6 : this.i) {
                            if (bm2Var6.c == o9 || bm2Var6.d == o9) {
                                bm2Var3 = bm2Var6;
                                if (bm2Var3 != null) {
                                    this.j = og3Var2.d + o10;
                                    return 0;
                                }
                                bm2Var3.h = o10;
                                bm2Var3.i = o10;
                                this.k = bm2Var3;
                                return 0;
                            }
                        }
                        if (bm2Var3 != null) {
                        }
                        break;
                    default:
                        we5.i();
                        return 0;
                }
            } else {
                ((og3) mf4Var).j((int) (j2 - j3), false);
            }
        }
        z = false;
        this.j = -1L;
        if (!z) {
        }
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        td8 td8Var = this.a;
        ((og3) mf4Var).e(td8Var.a, 0, 12, false);
        td8Var.N(0);
        if (td8Var.o() == 1179011410) {
            td8Var.O(4);
            if (td8Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // lf4
    public final void d(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (bm2 bm2Var : this.i) {
            if (bm2Var.l == 0) {
                bm2Var.j = 0;
            } else {
                bm2Var.j = bm2Var.o[ufe.f(bm2Var.n, j, true)];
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

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        this.e = (byte) 0;
        if (this.c) {
            nf4Var = new lq4(nf4Var, this.d);
        }
        this.f = nf4Var;
        this.j = -1L;
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
