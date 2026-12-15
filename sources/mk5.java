// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class mk5 implements zx3 {
    public final j8a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public wbc j;
    public lk5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final hq7 d = new hq7(7);
    public final hq7 e = new hq7(8);
    public final hq7 f = new hq7(6);
    public long m = -9223372036854775807L;
    public final p68 o = new p68();

    public mk5(j8a j8aVar, boolean z, boolean z2) {
        this.a = j8aVar;
        this.b = z;
        this.c = z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x01b4, code lost:
    
        if (r3.j == r4.j) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x01be, code lost:
    
        if (r8 != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x01d0, code lost:
    
        if (r3.n == r4.n) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01e1, code lost:
    
        if (r3.p == r4.p) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01ef, code lost:
    
        if (r3.l == r4.l) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x024b, code lost:
    
        if (r3 != 1) goto L90;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0158  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i, int i2, long j, long j2) {
        int i3;
        boolean z;
        hq7 hq7Var;
        lk5 lk5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        oy4 oy4Var = this.a.d;
        if (!this.l || this.k.c) {
            hq7 hq7Var2 = this.d;
            hq7Var2.b(i2);
            hq7 hq7Var3 = this.e;
            hq7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = hq7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    pq7 k = jqd.k(3, hq7Var2.e, hq7Var2.d);
                    oy4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    hq7Var2.c();
                } else if (hq7Var3.c) {
                    gx4 gx4Var = new gx4(hq7Var3.d, 4, hq7Var3.e);
                    int g = gx4Var.g();
                    int g2 = gx4Var.g();
                    gx4Var.k();
                    this.k.e.append(g, new oq7(g, g2, gx4Var.e()));
                    hq7Var3.c();
                }
            } else if (z8 && hq7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(hq7Var2.d, hq7Var2.e));
                arrayList.add(Arrays.copyOf(hq7Var3.d, hq7Var3.e));
                pq7 k2 = jqd.k(3, hq7Var2.e, hq7Var2.d);
                int i6 = k2.s;
                gx4 gx4Var2 = new gx4(hq7Var3.d, 4, hq7Var3.e);
                int g3 = gx4Var2.g();
                int g4 = gx4Var2.g();
                gx4Var2.k();
                i3 = 2;
                oq7 oq7Var = new oq7(g3, g4, gx4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = dn2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                wbc wbcVar = this.j;
                es4 es4Var = new es4();
                es4Var.a = this.i;
                es4Var.r = qm7.n("video/mp2t");
                es4Var.s = qm7.n("video/avc");
                es4Var.k = format;
                es4Var.z = k2.e;
                es4Var.A = k2.f;
                es4Var.K = new no2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                es4Var.H = k2.g;
                es4Var.v = arrayList;
                es4Var.u = i6;
                c4c.v(es4Var, wbcVar);
                this.l = true;
                oy4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, oq7Var);
                hq7Var2.c();
                hq7Var3.c();
            }
            hq7Var = this.f;
            if (hq7Var.b(i2)) {
                int m = jqd.m(hq7Var.e, hq7Var.d);
                byte[] bArr2 = hq7Var.d;
                p68 p68Var = this.o;
                p68Var.L(m, bArr2);
                p68Var.N(4);
                oy4Var.a(j2, p68Var);
            }
            lk5Var = this.k;
            z2 = this.l;
            if (lk5Var.i != 9) {
                if (lk5Var.c) {
                    kk5 kk5Var = lk5Var.n;
                    kk5 kk5Var2 = lk5Var.m;
                    if (kk5Var.a) {
                        if (kk5Var2.a) {
                            pq7 pq7Var = kk5Var.c;
                            pq7Var.getClass();
                            pq7 pq7Var2 = kk5Var2.c;
                            pq7Var2.getClass();
                            int i10 = pq7Var2.m;
                            if (kk5Var.f == kk5Var2.f) {
                                if (kk5Var.g == kk5Var2.g) {
                                    if (kk5Var.h == kk5Var2.h) {
                                        if (kk5Var.i) {
                                            if (kk5Var2.i) {
                                            }
                                        }
                                        int i11 = kk5Var.d;
                                        int i12 = kk5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = pq7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (kk5Var.m == kk5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (kk5Var.o == kk5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = kk5Var.k;
                                        if (z9 == kk5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (lk5Var.b) {
                    kk5 kk5Var3 = lk5Var.n;
                    z3 = kk5Var3.b && ((i5 = kk5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = lk5Var.s;
                }
                boolean z10 = lk5Var.r;
                i4 = lk5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    lk5Var.r = z5;
                    lk5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                lk5Var.r = z5;
                lk5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && lk5Var.o) {
                long j4 = lk5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = lk5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = lk5Var.p;
                    if (j4 != j5) {
                        lk5Var.a.a(j3, lk5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            lk5Var.p = lk5Var.j;
            lk5Var.q = lk5Var.l;
            lk5Var.r = z;
            lk5Var.o = true;
            if (lk5Var.b) {
            }
            boolean z102 = lk5Var.r;
            i4 = lk5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            lk5Var.r = z5;
            lk5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        hq7Var = this.f;
        if (hq7Var.b(i2)) {
        }
        lk5Var = this.k;
        z2 = this.l;
        if (lk5Var.i != 9) {
        }
        if (z2) {
            long j42 = lk5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = lk5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        lk5Var.p = lk5Var.j;
        lk5Var.q = lk5Var.l;
        lk5Var.r = z;
        lk5Var.o = true;
        if (lk5Var.b) {
        }
        boolean z1022 = lk5Var.r;
        i4 = lk5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        lk5Var.r = z5;
        lk5Var.i = 24;
        if (z5) {
        }
    }

    @Override // zx3
    public final void b(p68 p68Var) {
        int i;
        this.j.getClass();
        String str = gmc.a;
        int i2 = p68Var.b;
        int i3 = p68Var.c;
        byte[] bArr = p68Var.a;
        this.g += p68Var.a();
        this.j.e(p68Var.a(), p68Var);
        while (true) {
            int b = jqd.b(bArr, i2, i3, this.h);
            if (b == i3) {
                c(i2, i3, bArr);
                return;
            }
            int i4 = bArr[b + 3] & 31;
            if (b <= 0 || bArr[b - 1] != 0) {
                i = 3;
            } else {
                b--;
                i = 4;
            }
            int i5 = b;
            int i6 = i;
            int i7 = i5 - i2;
            if (i7 > 0) {
                c(i2, i5, bArr);
            }
            int i8 = i3 - i5;
            long j = this.g - i8;
            a(i8, i7 < 0 ? -i7 : 0, j, this.m);
            i(j, i4, this.m);
            i2 = i5 + i6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f2  */
    /* JADX WARN: Type inference failed for: r2v2, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, int i2, byte[] bArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int h;
        int i7;
        if (!this.l || this.k.c) {
            this.d.a(i, i2, bArr);
            this.e.a(i, i2, bArr);
        }
        this.f.a(i, i2, bArr);
        lk5 lk5Var = this.k;
        SparseArray sparseArray = lk5Var.e;
        gx4 gx4Var = lk5Var.f;
        if (lk5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = lk5Var.g;
            int length = bArr2.length;
            int i9 = lk5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                lk5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, lk5Var.h, i8);
            int i10 = lk5Var.h + i8;
            lk5Var.h = i10;
            gx4Var.e = lk5Var.g;
            gx4Var.b = 0;
            gx4Var.c = 0;
            gx4Var.a = i10;
            gx4Var.d = 0;
            gx4Var.b();
            if (gx4Var.c(8)) {
                gx4Var.k();
                int f = gx4Var.f(2);
                gx4Var.l(5);
                if (gx4Var.d()) {
                    gx4Var.g();
                    if (gx4Var.d()) {
                        int g = gx4Var.g();
                        if (!lk5Var.c) {
                            lk5Var.k = false;
                            kk5 kk5Var = lk5Var.n;
                            kk5Var.e = g;
                            kk5Var.b = true;
                            return;
                        }
                        if (gx4Var.d()) {
                            int g2 = gx4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                lk5Var.k = false;
                                return;
                            }
                            oq7 oq7Var = (oq7) sparseArray.get(g2);
                            SparseArray sparseArray2 = lk5Var.d;
                            int i11 = oq7Var.a;
                            boolean z5 = oq7Var.b;
                            pq7 pq7Var = (pq7) sparseArray2.get(i11);
                            boolean z6 = pq7Var.j;
                            int i12 = pq7Var.n;
                            int i13 = pq7Var.l;
                            if (z6) {
                                if (!gx4Var.c(2)) {
                                    return;
                                } else {
                                    gx4Var.l(2);
                                }
                            }
                            if (gx4Var.c(i13)) {
                                int f2 = gx4Var.f(i13);
                                if (pq7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!gx4Var.c(1)) {
                                        return;
                                    }
                                    z = gx4Var.e();
                                    if (z) {
                                        if (gx4Var.c(1)) {
                                            z2 = gx4Var.e();
                                            z3 = true;
                                            z4 = lk5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!gx4Var.d()) {
                                                return;
                                            } else {
                                                i3 = gx4Var.g();
                                            }
                                            i4 = pq7Var.m;
                                            if (i4 != 0) {
                                                if (!gx4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = gx4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (gx4Var.d()) {
                                                        i7 = gx4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        kk5 kk5Var2 = lk5Var.n;
                                                        kk5Var2.c = pq7Var;
                                                        kk5Var2.d = f;
                                                        kk5Var2.e = g;
                                                        kk5Var2.f = f2;
                                                        kk5Var2.g = g2;
                                                        kk5Var2.h = z;
                                                        kk5Var2.i = z3;
                                                        kk5Var2.j = z2;
                                                        kk5Var2.k = z4;
                                                        kk5Var2.l = i3;
                                                        kk5Var2.m = i5;
                                                        kk5Var2.n = i7;
                                                        kk5Var2.o = i6;
                                                        kk5Var2.p = h;
                                                        kk5Var2.a = true;
                                                        kk5Var2.b = true;
                                                        lk5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !pq7Var.o) {
                                                    if (gx4Var.d()) {
                                                        int h2 = gx4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            kk5 kk5Var22 = lk5Var.n;
                                                            kk5Var22.c = pq7Var;
                                                            kk5Var22.d = f;
                                                            kk5Var22.e = g;
                                                            kk5Var22.f = f2;
                                                            kk5Var22.g = g2;
                                                            kk5Var22.h = z;
                                                            kk5Var22.i = z3;
                                                            kk5Var22.j = z2;
                                                            kk5Var22.k = z4;
                                                            kk5Var22.l = i3;
                                                            kk5Var22.m = i5;
                                                            kk5Var22.n = i7;
                                                            kk5Var22.o = i6;
                                                            kk5Var22.p = h;
                                                            kk5Var22.a = true;
                                                            kk5Var22.b = true;
                                                            lk5Var.k = false;
                                                        }
                                                        if (gx4Var.d()) {
                                                            h = gx4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            kk5 kk5Var222 = lk5Var.n;
                                                            kk5Var222.c = pq7Var;
                                                            kk5Var222.d = f;
                                                            kk5Var222.e = g;
                                                            kk5Var222.f = f2;
                                                            kk5Var222.g = g2;
                                                            kk5Var222.h = z;
                                                            kk5Var222.i = z3;
                                                            kk5Var222.j = z2;
                                                            kk5Var222.k = z4;
                                                            kk5Var222.l = i3;
                                                            kk5Var222.m = i5;
                                                            kk5Var222.n = i7;
                                                            kk5Var222.o = i6;
                                                            kk5Var222.p = h;
                                                            kk5Var222.a = true;
                                                            kk5Var222.b = true;
                                                            lk5Var.k = false;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                i5 = 0;
                                            }
                                            i6 = 0;
                                            i7 = 0;
                                            h = 0;
                                            kk5 kk5Var2222 = lk5Var.n;
                                            kk5Var2222.c = pq7Var;
                                            kk5Var2222.d = f;
                                            kk5Var2222.e = g;
                                            kk5Var2222.f = f2;
                                            kk5Var2222.g = g2;
                                            kk5Var2222.h = z;
                                            kk5Var2222.i = z3;
                                            kk5Var2222.j = z2;
                                            kk5Var2222.k = z4;
                                            kk5Var2222.l = i3;
                                            kk5Var2222.m = i5;
                                            kk5Var2222.n = i7;
                                            kk5Var2222.o = i6;
                                            kk5Var2222.p = h;
                                            kk5Var2222.a = true;
                                            kk5Var2222.b = true;
                                            lk5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (lk5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = pq7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                kk5 kk5Var22222 = lk5Var.n;
                                kk5Var22222.c = pq7Var;
                                kk5Var22222.d = f;
                                kk5Var22222.e = g;
                                kk5Var22222.f = f2;
                                kk5Var22222.g = g2;
                                kk5Var22222.h = z;
                                kk5Var22222.i = z3;
                                kk5Var22222.j = z2;
                                kk5Var22222.k = z4;
                                kk5Var22222.l = i3;
                                kk5Var22222.m = i5;
                                kk5Var22222.n = i7;
                                kk5Var22222.o = i6;
                                kk5Var22222.p = h;
                                kk5Var22222.a = true;
                                kk5Var22222.b = true;
                                lk5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // zx3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        jqd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        lk5 lk5Var = this.k;
        if (lk5Var != null) {
            lk5Var.k = false;
            lk5Var.o = false;
            kk5 kk5Var = lk5Var.n;
            kk5Var.b = false;
            kk5Var.a = false;
        }
    }

    @Override // zx3
    public final void f() {
        this.j.getClass();
        String str = gmc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // zx3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // zx3
    public final void h(bb4 bb4Var, mgc mgcVar) {
        mgcVar.a();
        mgcVar.b();
        this.i = mgcVar.e;
        mgcVar.b();
        wbc m0 = bb4Var.m0(mgcVar.d, 2);
        this.j = m0;
        this.k = new lk5(m0, this.b, this.c);
        this.a.b(bb4Var, mgcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        lk5 lk5Var = this.k;
        boolean z = this.n;
        lk5Var.i = i;
        lk5Var.l = j2;
        lk5Var.j = j;
        lk5Var.s = z;
        if (!lk5Var.b || i != 1) {
            if (!lk5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        kk5 kk5Var = lk5Var.m;
        lk5Var.m = lk5Var.n;
        lk5Var.n = kk5Var;
        kk5Var.b = false;
        kk5Var.a = false;
        lk5Var.h = 0;
        lk5Var.k = true;
    }

    @Override // zx3
    public final void e() {
    }
}
