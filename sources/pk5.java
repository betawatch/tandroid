// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pk5 implements cy3 {
    public final n8a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public fcc j;
    public ok5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final lq7 d = new lq7(7);
    public final lq7 e = new lq7(8);
    public final lq7 f = new lq7(6);
    public long m = -9223372036854775807L;
    public final t68 o = new t68();

    public pk5(n8a n8aVar, boolean z, boolean z2) {
        this.a = n8aVar;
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
        lq7 lq7Var;
        ok5 ok5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        ry4 ry4Var = this.a.d;
        if (!this.l || this.k.c) {
            lq7 lq7Var2 = this.d;
            lq7Var2.b(i2);
            lq7 lq7Var3 = this.e;
            lq7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = lq7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    tq7 k = vqd.k(3, lq7Var2.e, lq7Var2.d);
                    ry4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    lq7Var2.c();
                } else if (lq7Var3.c) {
                    jx4 jx4Var = new jx4(lq7Var3.d, 4, lq7Var3.e);
                    int g = jx4Var.g();
                    int g2 = jx4Var.g();
                    jx4Var.k();
                    this.k.e.append(g, new sq7(g, g2, jx4Var.e()));
                    lq7Var3.c();
                }
            } else if (z8 && lq7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(lq7Var2.d, lq7Var2.e));
                arrayList.add(Arrays.copyOf(lq7Var3.d, lq7Var3.e));
                tq7 k2 = vqd.k(3, lq7Var2.e, lq7Var2.d);
                int i6 = k2.s;
                jx4 jx4Var2 = new jx4(lq7Var3.d, 4, lq7Var3.e);
                int g3 = jx4Var2.g();
                int g4 = jx4Var2.g();
                jx4Var2.k();
                i3 = 2;
                sq7 sq7Var = new sq7(g3, g4, jx4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = dn2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                fcc fccVar = this.j;
                hs4 hs4Var = new hs4();
                hs4Var.a = this.i;
                hs4Var.r = um7.n("video/mp2t");
                hs4Var.s = um7.n("video/avc");
                hs4Var.k = format;
                hs4Var.z = k2.e;
                hs4Var.A = k2.f;
                hs4Var.K = new no2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                hs4Var.H = k2.g;
                hs4Var.v = arrayList;
                hs4Var.u = i6;
                l4c.v(hs4Var, fccVar);
                this.l = true;
                ry4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, sq7Var);
                lq7Var2.c();
                lq7Var3.c();
            }
            lq7Var = this.f;
            if (lq7Var.b(i2)) {
                int m = vqd.m(lq7Var.e, lq7Var.d);
                byte[] bArr2 = lq7Var.d;
                t68 t68Var = this.o;
                t68Var.L(m, bArr2);
                t68Var.N(4);
                ry4Var.a(j2, t68Var);
            }
            ok5Var = this.k;
            z2 = this.l;
            if (ok5Var.i != 9) {
                if (ok5Var.c) {
                    nk5 nk5Var = ok5Var.n;
                    nk5 nk5Var2 = ok5Var.m;
                    if (nk5Var.a) {
                        if (nk5Var2.a) {
                            tq7 tq7Var = nk5Var.c;
                            tq7Var.getClass();
                            tq7 tq7Var2 = nk5Var2.c;
                            tq7Var2.getClass();
                            int i10 = tq7Var2.m;
                            if (nk5Var.f == nk5Var2.f) {
                                if (nk5Var.g == nk5Var2.g) {
                                    if (nk5Var.h == nk5Var2.h) {
                                        if (nk5Var.i) {
                                            if (nk5Var2.i) {
                                            }
                                        }
                                        int i11 = nk5Var.d;
                                        int i12 = nk5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = tq7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (nk5Var.m == nk5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (nk5Var.o == nk5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = nk5Var.k;
                                        if (z9 == nk5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (ok5Var.b) {
                    nk5 nk5Var3 = ok5Var.n;
                    z3 = nk5Var3.b && ((i5 = nk5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = ok5Var.s;
                }
                boolean z10 = ok5Var.r;
                i4 = ok5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    ok5Var.r = z5;
                    ok5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                ok5Var.r = z5;
                ok5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && ok5Var.o) {
                long j4 = ok5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = ok5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = ok5Var.p;
                    if (j4 != j5) {
                        ok5Var.a.a(j3, ok5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            ok5Var.p = ok5Var.j;
            ok5Var.q = ok5Var.l;
            ok5Var.r = z;
            ok5Var.o = true;
            if (ok5Var.b) {
            }
            boolean z102 = ok5Var.r;
            i4 = ok5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            ok5Var.r = z5;
            ok5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        lq7Var = this.f;
        if (lq7Var.b(i2)) {
        }
        ok5Var = this.k;
        z2 = this.l;
        if (ok5Var.i != 9) {
        }
        if (z2) {
            long j42 = ok5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = ok5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        ok5Var.p = ok5Var.j;
        ok5Var.q = ok5Var.l;
        ok5Var.r = z;
        ok5Var.o = true;
        if (ok5Var.b) {
        }
        boolean z1022 = ok5Var.r;
        i4 = ok5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        ok5Var.r = z5;
        ok5Var.i = 24;
        if (z5) {
        }
    }

    @Override // cy3
    public final void b(t68 t68Var) {
        int i;
        this.j.getClass();
        String str = pmc.a;
        int i2 = t68Var.b;
        int i3 = t68Var.c;
        byte[] bArr = t68Var.a;
        this.g += t68Var.a();
        this.j.e(t68Var.a(), t68Var);
        while (true) {
            int b = vqd.b(bArr, i2, i3, this.h);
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
        ok5 ok5Var = this.k;
        SparseArray sparseArray = ok5Var.e;
        jx4 jx4Var = ok5Var.f;
        if (ok5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = ok5Var.g;
            int length = bArr2.length;
            int i9 = ok5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                ok5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, ok5Var.h, i8);
            int i10 = ok5Var.h + i8;
            ok5Var.h = i10;
            jx4Var.e = ok5Var.g;
            jx4Var.b = 0;
            jx4Var.c = 0;
            jx4Var.a = i10;
            jx4Var.d = 0;
            jx4Var.b();
            if (jx4Var.c(8)) {
                jx4Var.k();
                int f = jx4Var.f(2);
                jx4Var.l(5);
                if (jx4Var.d()) {
                    jx4Var.g();
                    if (jx4Var.d()) {
                        int g = jx4Var.g();
                        if (!ok5Var.c) {
                            ok5Var.k = false;
                            nk5 nk5Var = ok5Var.n;
                            nk5Var.e = g;
                            nk5Var.b = true;
                            return;
                        }
                        if (jx4Var.d()) {
                            int g2 = jx4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                ok5Var.k = false;
                                return;
                            }
                            sq7 sq7Var = (sq7) sparseArray.get(g2);
                            SparseArray sparseArray2 = ok5Var.d;
                            int i11 = sq7Var.a;
                            boolean z5 = sq7Var.b;
                            tq7 tq7Var = (tq7) sparseArray2.get(i11);
                            boolean z6 = tq7Var.j;
                            int i12 = tq7Var.n;
                            int i13 = tq7Var.l;
                            if (z6) {
                                if (!jx4Var.c(2)) {
                                    return;
                                } else {
                                    jx4Var.l(2);
                                }
                            }
                            if (jx4Var.c(i13)) {
                                int f2 = jx4Var.f(i13);
                                if (tq7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!jx4Var.c(1)) {
                                        return;
                                    }
                                    z = jx4Var.e();
                                    if (z) {
                                        if (jx4Var.c(1)) {
                                            z2 = jx4Var.e();
                                            z3 = true;
                                            z4 = ok5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!jx4Var.d()) {
                                                return;
                                            } else {
                                                i3 = jx4Var.g();
                                            }
                                            i4 = tq7Var.m;
                                            if (i4 != 0) {
                                                if (!jx4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = jx4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (jx4Var.d()) {
                                                        i7 = jx4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        nk5 nk5Var2 = ok5Var.n;
                                                        nk5Var2.c = tq7Var;
                                                        nk5Var2.d = f;
                                                        nk5Var2.e = g;
                                                        nk5Var2.f = f2;
                                                        nk5Var2.g = g2;
                                                        nk5Var2.h = z;
                                                        nk5Var2.i = z3;
                                                        nk5Var2.j = z2;
                                                        nk5Var2.k = z4;
                                                        nk5Var2.l = i3;
                                                        nk5Var2.m = i5;
                                                        nk5Var2.n = i7;
                                                        nk5Var2.o = i6;
                                                        nk5Var2.p = h;
                                                        nk5Var2.a = true;
                                                        nk5Var2.b = true;
                                                        ok5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !tq7Var.o) {
                                                    if (jx4Var.d()) {
                                                        int h2 = jx4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            nk5 nk5Var22 = ok5Var.n;
                                                            nk5Var22.c = tq7Var;
                                                            nk5Var22.d = f;
                                                            nk5Var22.e = g;
                                                            nk5Var22.f = f2;
                                                            nk5Var22.g = g2;
                                                            nk5Var22.h = z;
                                                            nk5Var22.i = z3;
                                                            nk5Var22.j = z2;
                                                            nk5Var22.k = z4;
                                                            nk5Var22.l = i3;
                                                            nk5Var22.m = i5;
                                                            nk5Var22.n = i7;
                                                            nk5Var22.o = i6;
                                                            nk5Var22.p = h;
                                                            nk5Var22.a = true;
                                                            nk5Var22.b = true;
                                                            ok5Var.k = false;
                                                        }
                                                        if (jx4Var.d()) {
                                                            h = jx4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            nk5 nk5Var222 = ok5Var.n;
                                                            nk5Var222.c = tq7Var;
                                                            nk5Var222.d = f;
                                                            nk5Var222.e = g;
                                                            nk5Var222.f = f2;
                                                            nk5Var222.g = g2;
                                                            nk5Var222.h = z;
                                                            nk5Var222.i = z3;
                                                            nk5Var222.j = z2;
                                                            nk5Var222.k = z4;
                                                            nk5Var222.l = i3;
                                                            nk5Var222.m = i5;
                                                            nk5Var222.n = i7;
                                                            nk5Var222.o = i6;
                                                            nk5Var222.p = h;
                                                            nk5Var222.a = true;
                                                            nk5Var222.b = true;
                                                            ok5Var.k = false;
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
                                            nk5 nk5Var2222 = ok5Var.n;
                                            nk5Var2222.c = tq7Var;
                                            nk5Var2222.d = f;
                                            nk5Var2222.e = g;
                                            nk5Var2222.f = f2;
                                            nk5Var2222.g = g2;
                                            nk5Var2222.h = z;
                                            nk5Var2222.i = z3;
                                            nk5Var2222.j = z2;
                                            nk5Var2222.k = z4;
                                            nk5Var2222.l = i3;
                                            nk5Var2222.m = i5;
                                            nk5Var2222.n = i7;
                                            nk5Var2222.o = i6;
                                            nk5Var2222.p = h;
                                            nk5Var2222.a = true;
                                            nk5Var2222.b = true;
                                            ok5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (ok5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = tq7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                nk5 nk5Var22222 = ok5Var.n;
                                nk5Var22222.c = tq7Var;
                                nk5Var22222.d = f;
                                nk5Var22222.e = g;
                                nk5Var22222.f = f2;
                                nk5Var22222.g = g2;
                                nk5Var22222.h = z;
                                nk5Var22222.i = z3;
                                nk5Var22222.j = z2;
                                nk5Var22222.k = z4;
                                nk5Var22222.l = i3;
                                nk5Var22222.m = i5;
                                nk5Var22222.n = i7;
                                nk5Var22222.o = i6;
                                nk5Var22222.p = h;
                                nk5Var22222.a = true;
                                nk5Var22222.b = true;
                                ok5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // cy3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        vqd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        ok5 ok5Var = this.k;
        if (ok5Var != null) {
            ok5Var.k = false;
            ok5Var.o = false;
            nk5 nk5Var = ok5Var.n;
            nk5Var.b = false;
            nk5Var.a = false;
        }
    }

    @Override // cy3
    public final void f() {
        this.j.getClass();
        String str = pmc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // cy3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // cy3
    public final void h(eb4 eb4Var, vgc vgcVar) {
        vgcVar.a();
        vgcVar.b();
        this.i = vgcVar.e;
        vgcVar.b();
        fcc m0 = eb4Var.m0(vgcVar.d, 2);
        this.j = m0;
        this.k = new ok5(m0, this.b, this.c);
        this.a.b(eb4Var, vgcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        ok5 ok5Var = this.k;
        boolean z = this.n;
        ok5Var.i = i;
        ok5Var.l = j2;
        ok5Var.j = j;
        ok5Var.s = z;
        if (!ok5Var.b || i != 1) {
            if (!ok5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        nk5 nk5Var = ok5Var.m;
        ok5Var.m = ok5Var.n;
        ok5Var.n = nk5Var;
        nk5Var.b = false;
        nk5Var.a = false;
        ok5Var.h = 0;
        ok5Var.k = true;
    }

    @Override // cy3
    public final void e() {
    }
}
