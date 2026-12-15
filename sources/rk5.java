// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class rk5 implements cy3 {
    public final p8a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public hcc j;
    public qk5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final nq7 d = new nq7(7);
    public final nq7 e = new nq7(8);
    public final nq7 f = new nq7(6);
    public long m = -9223372036854775807L;
    public final v68 o = new v68();

    public rk5(p8a p8aVar, boolean z, boolean z2) {
        this.a = p8aVar;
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
        nq7 nq7Var;
        qk5 qk5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        ty4 ty4Var = this.a.d;
        if (!this.l || this.k.c) {
            nq7 nq7Var2 = this.d;
            nq7Var2.b(i2);
            nq7 nq7Var3 = this.e;
            nq7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = nq7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    vq7 k = xqd.k(3, nq7Var2.e, nq7Var2.d);
                    ty4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    nq7Var2.c();
                } else if (nq7Var3.c) {
                    lx4 lx4Var = new lx4(nq7Var3.d, 4, nq7Var3.e);
                    int g = lx4Var.g();
                    int g2 = lx4Var.g();
                    lx4Var.k();
                    this.k.e.append(g, new uq7(g, g2, lx4Var.e()));
                    nq7Var3.c();
                }
            } else if (z8 && nq7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(nq7Var2.d, nq7Var2.e));
                arrayList.add(Arrays.copyOf(nq7Var3.d, nq7Var3.e));
                vq7 k2 = xqd.k(3, nq7Var2.e, nq7Var2.d);
                int i6 = k2.s;
                lx4 lx4Var2 = new lx4(nq7Var3.d, 4, nq7Var3.e);
                int g3 = lx4Var2.g();
                int g4 = lx4Var2.g();
                lx4Var2.k();
                i3 = 2;
                uq7 uq7Var = new uq7(g3, g4, lx4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = dn2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                hcc hccVar = this.j;
                hs4 hs4Var = new hs4();
                hs4Var.a = this.i;
                hs4Var.r = wm7.n("video/mp2t");
                hs4Var.s = wm7.n("video/avc");
                hs4Var.k = format;
                hs4Var.z = k2.e;
                hs4Var.A = k2.f;
                hs4Var.K = new no2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                hs4Var.H = k2.g;
                hs4Var.v = arrayList;
                hs4Var.u = i6;
                n4c.v(hs4Var, hccVar);
                this.l = true;
                ty4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, uq7Var);
                nq7Var2.c();
                nq7Var3.c();
            }
            nq7Var = this.f;
            if (nq7Var.b(i2)) {
                int m = xqd.m(nq7Var.e, nq7Var.d);
                byte[] bArr2 = nq7Var.d;
                v68 v68Var = this.o;
                v68Var.L(m, bArr2);
                v68Var.N(4);
                ty4Var.a(j2, v68Var);
            }
            qk5Var = this.k;
            z2 = this.l;
            if (qk5Var.i != 9) {
                if (qk5Var.c) {
                    pk5 pk5Var = qk5Var.n;
                    pk5 pk5Var2 = qk5Var.m;
                    if (pk5Var.a) {
                        if (pk5Var2.a) {
                            vq7 vq7Var = pk5Var.c;
                            vq7Var.getClass();
                            vq7 vq7Var2 = pk5Var2.c;
                            vq7Var2.getClass();
                            int i10 = vq7Var2.m;
                            if (pk5Var.f == pk5Var2.f) {
                                if (pk5Var.g == pk5Var2.g) {
                                    if (pk5Var.h == pk5Var2.h) {
                                        if (pk5Var.i) {
                                            if (pk5Var2.i) {
                                            }
                                        }
                                        int i11 = pk5Var.d;
                                        int i12 = pk5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = vq7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (pk5Var.m == pk5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (pk5Var.o == pk5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = pk5Var.k;
                                        if (z9 == pk5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (qk5Var.b) {
                    pk5 pk5Var3 = qk5Var.n;
                    z3 = pk5Var3.b && ((i5 = pk5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = qk5Var.s;
                }
                boolean z10 = qk5Var.r;
                i4 = qk5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    qk5Var.r = z5;
                    qk5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                qk5Var.r = z5;
                qk5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && qk5Var.o) {
                long j4 = qk5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = qk5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = qk5Var.p;
                    if (j4 != j5) {
                        qk5Var.a.a(j3, qk5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            qk5Var.p = qk5Var.j;
            qk5Var.q = qk5Var.l;
            qk5Var.r = z;
            qk5Var.o = true;
            if (qk5Var.b) {
            }
            boolean z102 = qk5Var.r;
            i4 = qk5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            qk5Var.r = z5;
            qk5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        nq7Var = this.f;
        if (nq7Var.b(i2)) {
        }
        qk5Var = this.k;
        z2 = this.l;
        if (qk5Var.i != 9) {
        }
        if (z2) {
            long j42 = qk5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = qk5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        qk5Var.p = qk5Var.j;
        qk5Var.q = qk5Var.l;
        qk5Var.r = z;
        qk5Var.o = true;
        if (qk5Var.b) {
        }
        boolean z1022 = qk5Var.r;
        i4 = qk5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        qk5Var.r = z5;
        qk5Var.i = 24;
        if (z5) {
        }
    }

    @Override // cy3
    public final void b(v68 v68Var) {
        int i;
        this.j.getClass();
        String str = smc.a;
        int i2 = v68Var.b;
        int i3 = v68Var.c;
        byte[] bArr = v68Var.a;
        this.g += v68Var.a();
        this.j.e(v68Var.a(), v68Var);
        while (true) {
            int b = xqd.b(bArr, i2, i3, this.h);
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
        qk5 qk5Var = this.k;
        SparseArray sparseArray = qk5Var.e;
        lx4 lx4Var = qk5Var.f;
        if (qk5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = qk5Var.g;
            int length = bArr2.length;
            int i9 = qk5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                qk5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, qk5Var.h, i8);
            int i10 = qk5Var.h + i8;
            qk5Var.h = i10;
            lx4Var.e = qk5Var.g;
            lx4Var.b = 0;
            lx4Var.c = 0;
            lx4Var.a = i10;
            lx4Var.d = 0;
            lx4Var.b();
            if (lx4Var.c(8)) {
                lx4Var.k();
                int f = lx4Var.f(2);
                lx4Var.l(5);
                if (lx4Var.d()) {
                    lx4Var.g();
                    if (lx4Var.d()) {
                        int g = lx4Var.g();
                        if (!qk5Var.c) {
                            qk5Var.k = false;
                            pk5 pk5Var = qk5Var.n;
                            pk5Var.e = g;
                            pk5Var.b = true;
                            return;
                        }
                        if (lx4Var.d()) {
                            int g2 = lx4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                qk5Var.k = false;
                                return;
                            }
                            uq7 uq7Var = (uq7) sparseArray.get(g2);
                            SparseArray sparseArray2 = qk5Var.d;
                            int i11 = uq7Var.a;
                            boolean z5 = uq7Var.b;
                            vq7 vq7Var = (vq7) sparseArray2.get(i11);
                            boolean z6 = vq7Var.j;
                            int i12 = vq7Var.n;
                            int i13 = vq7Var.l;
                            if (z6) {
                                if (!lx4Var.c(2)) {
                                    return;
                                } else {
                                    lx4Var.l(2);
                                }
                            }
                            if (lx4Var.c(i13)) {
                                int f2 = lx4Var.f(i13);
                                if (vq7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!lx4Var.c(1)) {
                                        return;
                                    }
                                    z = lx4Var.e();
                                    if (z) {
                                        if (lx4Var.c(1)) {
                                            z2 = lx4Var.e();
                                            z3 = true;
                                            z4 = qk5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!lx4Var.d()) {
                                                return;
                                            } else {
                                                i3 = lx4Var.g();
                                            }
                                            i4 = vq7Var.m;
                                            if (i4 != 0) {
                                                if (!lx4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = lx4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (lx4Var.d()) {
                                                        i7 = lx4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        pk5 pk5Var2 = qk5Var.n;
                                                        pk5Var2.c = vq7Var;
                                                        pk5Var2.d = f;
                                                        pk5Var2.e = g;
                                                        pk5Var2.f = f2;
                                                        pk5Var2.g = g2;
                                                        pk5Var2.h = z;
                                                        pk5Var2.i = z3;
                                                        pk5Var2.j = z2;
                                                        pk5Var2.k = z4;
                                                        pk5Var2.l = i3;
                                                        pk5Var2.m = i5;
                                                        pk5Var2.n = i7;
                                                        pk5Var2.o = i6;
                                                        pk5Var2.p = h;
                                                        pk5Var2.a = true;
                                                        pk5Var2.b = true;
                                                        qk5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !vq7Var.o) {
                                                    if (lx4Var.d()) {
                                                        int h2 = lx4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            pk5 pk5Var22 = qk5Var.n;
                                                            pk5Var22.c = vq7Var;
                                                            pk5Var22.d = f;
                                                            pk5Var22.e = g;
                                                            pk5Var22.f = f2;
                                                            pk5Var22.g = g2;
                                                            pk5Var22.h = z;
                                                            pk5Var22.i = z3;
                                                            pk5Var22.j = z2;
                                                            pk5Var22.k = z4;
                                                            pk5Var22.l = i3;
                                                            pk5Var22.m = i5;
                                                            pk5Var22.n = i7;
                                                            pk5Var22.o = i6;
                                                            pk5Var22.p = h;
                                                            pk5Var22.a = true;
                                                            pk5Var22.b = true;
                                                            qk5Var.k = false;
                                                        }
                                                        if (lx4Var.d()) {
                                                            h = lx4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            pk5 pk5Var222 = qk5Var.n;
                                                            pk5Var222.c = vq7Var;
                                                            pk5Var222.d = f;
                                                            pk5Var222.e = g;
                                                            pk5Var222.f = f2;
                                                            pk5Var222.g = g2;
                                                            pk5Var222.h = z;
                                                            pk5Var222.i = z3;
                                                            pk5Var222.j = z2;
                                                            pk5Var222.k = z4;
                                                            pk5Var222.l = i3;
                                                            pk5Var222.m = i5;
                                                            pk5Var222.n = i7;
                                                            pk5Var222.o = i6;
                                                            pk5Var222.p = h;
                                                            pk5Var222.a = true;
                                                            pk5Var222.b = true;
                                                            qk5Var.k = false;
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
                                            pk5 pk5Var2222 = qk5Var.n;
                                            pk5Var2222.c = vq7Var;
                                            pk5Var2222.d = f;
                                            pk5Var2222.e = g;
                                            pk5Var2222.f = f2;
                                            pk5Var2222.g = g2;
                                            pk5Var2222.h = z;
                                            pk5Var2222.i = z3;
                                            pk5Var2222.j = z2;
                                            pk5Var2222.k = z4;
                                            pk5Var2222.l = i3;
                                            pk5Var2222.m = i5;
                                            pk5Var2222.n = i7;
                                            pk5Var2222.o = i6;
                                            pk5Var2222.p = h;
                                            pk5Var2222.a = true;
                                            pk5Var2222.b = true;
                                            qk5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (qk5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = vq7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                pk5 pk5Var22222 = qk5Var.n;
                                pk5Var22222.c = vq7Var;
                                pk5Var22222.d = f;
                                pk5Var22222.e = g;
                                pk5Var22222.f = f2;
                                pk5Var22222.g = g2;
                                pk5Var22222.h = z;
                                pk5Var22222.i = z3;
                                pk5Var22222.j = z2;
                                pk5Var22222.k = z4;
                                pk5Var22222.l = i3;
                                pk5Var22222.m = i5;
                                pk5Var22222.n = i7;
                                pk5Var22222.o = i6;
                                pk5Var22222.p = h;
                                pk5Var22222.a = true;
                                pk5Var22222.b = true;
                                qk5Var.k = false;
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
        xqd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        qk5 qk5Var = this.k;
        if (qk5Var != null) {
            qk5Var.k = false;
            qk5Var.o = false;
            pk5 pk5Var = qk5Var.n;
            pk5Var.b = false;
            pk5Var.a = false;
        }
    }

    @Override // cy3
    public final void f() {
        this.j.getClass();
        String str = smc.a;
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
    public final void h(eb4 eb4Var, xgc xgcVar) {
        xgcVar.a();
        xgcVar.b();
        this.i = xgcVar.e;
        xgcVar.b();
        hcc m0 = eb4Var.m0(xgcVar.d, 2);
        this.j = m0;
        this.k = new qk5(m0, this.b, this.c);
        this.a.b(eb4Var, xgcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        qk5 qk5Var = this.k;
        boolean z = this.n;
        qk5Var.i = i;
        qk5Var.l = j2;
        qk5Var.j = j;
        qk5Var.s = z;
        if (!qk5Var.b || i != 1) {
            if (!qk5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        pk5 pk5Var = qk5Var.m;
        qk5Var.m = qk5Var.n;
        qk5Var.n = pk5Var;
        pk5Var.b = false;
        pk5Var.a = false;
        qk5Var.h = 0;
        qk5Var.k = true;
    }

    @Override // cy3
    public final void e() {
    }
}
