// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sj5 implements nx3 {
    public final l7a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public jac j;
    public rj5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final yp7 d = new yp7(7);
    public final yp7 e = new yp7(8);
    public final yp7 f = new yp7(6);
    public long m = -9223372036854775807L;
    public final z58 o = new z58();

    public sj5(l7a l7aVar, boolean z, boolean z2) {
        this.a = l7aVar;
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
        yp7 yp7Var;
        rj5 rj5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        cy4 cy4Var = this.a.d;
        if (!this.l || this.k.c) {
            yp7 yp7Var2 = this.d;
            yp7Var2.b(i2);
            yp7 yp7Var3 = this.e;
            yp7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = yp7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    gq7 k = yod.k(3, yp7Var2.e, yp7Var2.d);
                    cy4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    yp7Var2.c();
                } else if (yp7Var3.c) {
                    vw4 vw4Var = new vw4(yp7Var3.d, 4, yp7Var3.e);
                    int g = vw4Var.g();
                    int g2 = vw4Var.g();
                    vw4Var.k();
                    this.k.e.append(g, new fq7(g, g2, vw4Var.e()));
                    yp7Var3.c();
                }
            } else if (z8 && yp7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(yp7Var2.d, yp7Var2.e));
                arrayList.add(Arrays.copyOf(yp7Var3.d, yp7Var3.e));
                gq7 k2 = yod.k(3, yp7Var2.e, yp7Var2.d);
                int i6 = k2.s;
                vw4 vw4Var2 = new vw4(yp7Var3.d, 4, yp7Var3.e);
                int g3 = vw4Var2.g();
                int g4 = vw4Var2.g();
                vw4Var2.k();
                i3 = 2;
                fq7 fq7Var = new fq7(g3, g4, vw4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = rm2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                jac jacVar = this.j;
                tr4 tr4Var = new tr4();
                tr4Var.a = this.i;
                tr4Var.r = gm7.n("video/mp2t");
                tr4Var.s = gm7.n("video/avc");
                tr4Var.k = format;
                tr4Var.z = k2.e;
                tr4Var.A = k2.f;
                tr4Var.K = new bo2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                tr4Var.H = k2.g;
                tr4Var.v = arrayList;
                tr4Var.u = i6;
                kwb.v(tr4Var, jacVar);
                this.l = true;
                cy4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, fq7Var);
                yp7Var2.c();
                yp7Var3.c();
            }
            yp7Var = this.f;
            if (yp7Var.b(i2)) {
                int m = yod.m(yp7Var.e, yp7Var.d);
                byte[] bArr2 = yp7Var.d;
                z58 z58Var = this.o;
                z58Var.L(m, bArr2);
                z58Var.N(4);
                cy4Var.a(j2, z58Var);
            }
            rj5Var = this.k;
            z2 = this.l;
            if (rj5Var.i != 9) {
                if (rj5Var.c) {
                    qj5 qj5Var = rj5Var.n;
                    qj5 qj5Var2 = rj5Var.m;
                    if (qj5Var.a) {
                        if (qj5Var2.a) {
                            gq7 gq7Var = qj5Var.c;
                            gq7Var.getClass();
                            gq7 gq7Var2 = qj5Var2.c;
                            gq7Var2.getClass();
                            int i10 = gq7Var2.m;
                            if (qj5Var.f == qj5Var2.f) {
                                if (qj5Var.g == qj5Var2.g) {
                                    if (qj5Var.h == qj5Var2.h) {
                                        if (qj5Var.i) {
                                            if (qj5Var2.i) {
                                            }
                                        }
                                        int i11 = qj5Var.d;
                                        int i12 = qj5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = gq7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (qj5Var.m == qj5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (qj5Var.o == qj5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = qj5Var.k;
                                        if (z9 == qj5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (rj5Var.b) {
                    qj5 qj5Var3 = rj5Var.n;
                    z3 = qj5Var3.b && ((i5 = qj5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = rj5Var.s;
                }
                boolean z10 = rj5Var.r;
                i4 = rj5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    rj5Var.r = z5;
                    rj5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                rj5Var.r = z5;
                rj5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && rj5Var.o) {
                long j4 = rj5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = rj5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = rj5Var.p;
                    if (j4 != j5) {
                        rj5Var.a.a(j3, rj5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            rj5Var.p = rj5Var.j;
            rj5Var.q = rj5Var.l;
            rj5Var.r = z;
            rj5Var.o = true;
            if (rj5Var.b) {
            }
            boolean z102 = rj5Var.r;
            i4 = rj5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            rj5Var.r = z5;
            rj5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        yp7Var = this.f;
        if (yp7Var.b(i2)) {
        }
        rj5Var = this.k;
        z2 = this.l;
        if (rj5Var.i != 9) {
        }
        if (z2) {
            long j42 = rj5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = rj5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        rj5Var.p = rj5Var.j;
        rj5Var.q = rj5Var.l;
        rj5Var.r = z;
        rj5Var.o = true;
        if (rj5Var.b) {
        }
        boolean z1022 = rj5Var.r;
        i4 = rj5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        rj5Var.r = z5;
        rj5Var.i = 24;
        if (z5) {
        }
    }

    @Override // nx3
    public final void b(z58 z58Var) {
        int i;
        this.j.getClass();
        String str = wkc.a;
        int i2 = z58Var.b;
        int i3 = z58Var.c;
        byte[] bArr = z58Var.a;
        this.g += z58Var.a();
        this.j.e(z58Var.a(), z58Var);
        while (true) {
            int b = yod.b(bArr, i2, i3, this.h);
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
        rj5 rj5Var = this.k;
        SparseArray sparseArray = rj5Var.e;
        vw4 vw4Var = rj5Var.f;
        if (rj5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = rj5Var.g;
            int length = bArr2.length;
            int i9 = rj5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                rj5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, rj5Var.h, i8);
            int i10 = rj5Var.h + i8;
            rj5Var.h = i10;
            vw4Var.e = rj5Var.g;
            vw4Var.b = 0;
            vw4Var.c = 0;
            vw4Var.a = i10;
            vw4Var.d = 0;
            vw4Var.b();
            if (vw4Var.c(8)) {
                vw4Var.k();
                int f = vw4Var.f(2);
                vw4Var.l(5);
                if (vw4Var.d()) {
                    vw4Var.g();
                    if (vw4Var.d()) {
                        int g = vw4Var.g();
                        if (!rj5Var.c) {
                            rj5Var.k = false;
                            qj5 qj5Var = rj5Var.n;
                            qj5Var.e = g;
                            qj5Var.b = true;
                            return;
                        }
                        if (vw4Var.d()) {
                            int g2 = vw4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                rj5Var.k = false;
                                return;
                            }
                            fq7 fq7Var = (fq7) sparseArray.get(g2);
                            SparseArray sparseArray2 = rj5Var.d;
                            int i11 = fq7Var.a;
                            boolean z5 = fq7Var.b;
                            gq7 gq7Var = (gq7) sparseArray2.get(i11);
                            boolean z6 = gq7Var.j;
                            int i12 = gq7Var.n;
                            int i13 = gq7Var.l;
                            if (z6) {
                                if (!vw4Var.c(2)) {
                                    return;
                                } else {
                                    vw4Var.l(2);
                                }
                            }
                            if (vw4Var.c(i13)) {
                                int f2 = vw4Var.f(i13);
                                if (gq7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!vw4Var.c(1)) {
                                        return;
                                    }
                                    z = vw4Var.e();
                                    if (z) {
                                        if (vw4Var.c(1)) {
                                            z2 = vw4Var.e();
                                            z3 = true;
                                            z4 = rj5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!vw4Var.d()) {
                                                return;
                                            } else {
                                                i3 = vw4Var.g();
                                            }
                                            i4 = gq7Var.m;
                                            if (i4 != 0) {
                                                if (!vw4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = vw4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (vw4Var.d()) {
                                                        i7 = vw4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        qj5 qj5Var2 = rj5Var.n;
                                                        qj5Var2.c = gq7Var;
                                                        qj5Var2.d = f;
                                                        qj5Var2.e = g;
                                                        qj5Var2.f = f2;
                                                        qj5Var2.g = g2;
                                                        qj5Var2.h = z;
                                                        qj5Var2.i = z3;
                                                        qj5Var2.j = z2;
                                                        qj5Var2.k = z4;
                                                        qj5Var2.l = i3;
                                                        qj5Var2.m = i5;
                                                        qj5Var2.n = i7;
                                                        qj5Var2.o = i6;
                                                        qj5Var2.p = h;
                                                        qj5Var2.a = true;
                                                        qj5Var2.b = true;
                                                        rj5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !gq7Var.o) {
                                                    if (vw4Var.d()) {
                                                        int h2 = vw4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            qj5 qj5Var22 = rj5Var.n;
                                                            qj5Var22.c = gq7Var;
                                                            qj5Var22.d = f;
                                                            qj5Var22.e = g;
                                                            qj5Var22.f = f2;
                                                            qj5Var22.g = g2;
                                                            qj5Var22.h = z;
                                                            qj5Var22.i = z3;
                                                            qj5Var22.j = z2;
                                                            qj5Var22.k = z4;
                                                            qj5Var22.l = i3;
                                                            qj5Var22.m = i5;
                                                            qj5Var22.n = i7;
                                                            qj5Var22.o = i6;
                                                            qj5Var22.p = h;
                                                            qj5Var22.a = true;
                                                            qj5Var22.b = true;
                                                            rj5Var.k = false;
                                                        }
                                                        if (vw4Var.d()) {
                                                            h = vw4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            qj5 qj5Var222 = rj5Var.n;
                                                            qj5Var222.c = gq7Var;
                                                            qj5Var222.d = f;
                                                            qj5Var222.e = g;
                                                            qj5Var222.f = f2;
                                                            qj5Var222.g = g2;
                                                            qj5Var222.h = z;
                                                            qj5Var222.i = z3;
                                                            qj5Var222.j = z2;
                                                            qj5Var222.k = z4;
                                                            qj5Var222.l = i3;
                                                            qj5Var222.m = i5;
                                                            qj5Var222.n = i7;
                                                            qj5Var222.o = i6;
                                                            qj5Var222.p = h;
                                                            qj5Var222.a = true;
                                                            qj5Var222.b = true;
                                                            rj5Var.k = false;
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
                                            qj5 qj5Var2222 = rj5Var.n;
                                            qj5Var2222.c = gq7Var;
                                            qj5Var2222.d = f;
                                            qj5Var2222.e = g;
                                            qj5Var2222.f = f2;
                                            qj5Var2222.g = g2;
                                            qj5Var2222.h = z;
                                            qj5Var2222.i = z3;
                                            qj5Var2222.j = z2;
                                            qj5Var2222.k = z4;
                                            qj5Var2222.l = i3;
                                            qj5Var2222.m = i5;
                                            qj5Var2222.n = i7;
                                            qj5Var2222.o = i6;
                                            qj5Var2222.p = h;
                                            qj5Var2222.a = true;
                                            qj5Var2222.b = true;
                                            rj5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (rj5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = gq7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                qj5 qj5Var22222 = rj5Var.n;
                                qj5Var22222.c = gq7Var;
                                qj5Var22222.d = f;
                                qj5Var22222.e = g;
                                qj5Var22222.f = f2;
                                qj5Var22222.g = g2;
                                qj5Var22222.h = z;
                                qj5Var22222.i = z3;
                                qj5Var22222.j = z2;
                                qj5Var22222.k = z4;
                                qj5Var22222.l = i3;
                                qj5Var22222.m = i5;
                                qj5Var22222.n = i7;
                                qj5Var22222.o = i6;
                                qj5Var22222.p = h;
                                qj5Var22222.a = true;
                                qj5Var22222.b = true;
                                rj5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // nx3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        yod.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        rj5 rj5Var = this.k;
        if (rj5Var != null) {
            rj5Var.k = false;
            rj5Var.o = false;
            qj5 qj5Var = rj5Var.n;
            qj5Var.b = false;
            qj5Var.a = false;
        }
    }

    @Override // nx3
    public final void f() {
        this.j.getClass();
        String str = wkc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // nx3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // nx3
    public final void h(oa4 oa4Var, yec yecVar) {
        yecVar.a();
        yecVar.b();
        this.i = yecVar.e;
        yecVar.b();
        jac m0 = oa4Var.m0(yecVar.d, 2);
        this.j = m0;
        this.k = new rj5(m0, this.b, this.c);
        this.a.b(oa4Var, yecVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        rj5 rj5Var = this.k;
        boolean z = this.n;
        rj5Var.i = i;
        rj5Var.l = j2;
        rj5Var.j = j;
        rj5Var.s = z;
        if (!rj5Var.b || i != 1) {
            if (!rj5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        qj5 qj5Var = rj5Var.m;
        rj5Var.m = rj5Var.n;
        rj5Var.n = qj5Var;
        qj5Var.b = false;
        qj5Var.a = false;
        rj5Var.h = 0;
        rj5Var.k = true;
    }

    @Override // nx3
    public final void e() {
    }
}
