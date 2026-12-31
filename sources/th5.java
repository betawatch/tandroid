// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class th5 implements hx3 {
    public final q3a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public m8f j;
    public sh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final un7 d = new un7(7);
    public final un7 e = new un7(8);
    public final un7 f = new un7(6);
    public long m = -9223372036854775807L;
    public final h48 o = new h48();

    public th5(q3a q3aVar, boolean z, boolean z2) {
        this.a = q3aVar;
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
        un7 un7Var;
        sh5 sh5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        dx4 dx4Var = this.a.d;
        if (!this.l || this.k.c) {
            un7 un7Var2 = this.d;
            un7Var2.b(i2);
            un7 un7Var3 = this.e;
            un7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = un7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    co7 k = jpg.k(3, un7Var2.e, un7Var2.d);
                    dx4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    un7Var2.c();
                } else if (un7Var3.c) {
                    xv4 xv4Var = new xv4(un7Var3.d, 4, un7Var3.e);
                    int i6 = xv4Var.i();
                    int i7 = xv4Var.i();
                    xv4Var.m();
                    this.k.e.append(i6, new bo7(i6, i7, xv4Var.g()));
                    un7Var3.c();
                }
            } else if (z8 && un7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(un7Var2.d, un7Var2.e));
                arrayList.add(Arrays.copyOf(un7Var3.d, un7Var3.e));
                co7 k2 = jpg.k(3, un7Var2.e, un7Var2.d);
                int i8 = k2.s;
                xv4 xv4Var2 = new xv4(un7Var3.d, 4, un7Var3.e);
                int i9 = xv4Var2.i();
                int i10 = xv4Var2.i();
                xv4Var2.m();
                i3 = 2;
                bo7 bo7Var = new bo7(i9, i10, xv4Var2.g());
                int i11 = k2.a;
                int i12 = k2.b;
                z = false;
                int i13 = k2.c;
                byte[] bArr = zk2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                m8f m8fVar = this.j;
                pq4 pq4Var = new pq4();
                pq4Var.a = this.i;
                pq4Var.r = rj7.n("video/mp2t");
                pq4Var.s = rj7.n("video/avc");
                pq4Var.k = format;
                pq4Var.z = k2.e;
                pq4Var.A = k2.f;
                pq4Var.K = new jm2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                pq4Var.H = k2.g;
                pq4Var.v = arrayList;
                pq4Var.u = i8;
                loa.t(pq4Var, m8fVar);
                this.l = true;
                dx4Var.o(i8);
                this.k.d.append(k2.d, k2);
                this.k.e.append(i9, bo7Var);
                un7Var2.c();
                un7Var3.c();
            }
            un7Var = this.f;
            if (un7Var.b(i2)) {
                int m = jpg.m(un7Var.e, un7Var.d);
                byte[] bArr2 = un7Var.d;
                h48 h48Var = this.o;
                h48Var.L(m, bArr2);
                h48Var.N(4);
                dx4Var.a(j2, h48Var);
            }
            sh5Var = this.k;
            z2 = this.l;
            if (sh5Var.i != 9) {
                if (sh5Var.c) {
                    rh5 rh5Var = sh5Var.n;
                    rh5 rh5Var2 = sh5Var.m;
                    if (rh5Var.a) {
                        if (rh5Var2.a) {
                            co7 co7Var = rh5Var.c;
                            co7Var.getClass();
                            co7 co7Var2 = rh5Var2.c;
                            co7Var2.getClass();
                            int i14 = co7Var2.m;
                            if (rh5Var.f == rh5Var2.f) {
                                if (rh5Var.g == rh5Var2.g) {
                                    if (rh5Var.h == rh5Var2.h) {
                                        if (rh5Var.i) {
                                            if (rh5Var2.i) {
                                            }
                                        }
                                        int i15 = rh5Var.d;
                                        int i16 = rh5Var2.d;
                                        if (i15 != i16) {
                                            if (i15 != 0) {
                                            }
                                        }
                                        int i17 = co7Var.m;
                                        if (i17 == 0) {
                                            if (i14 == 0) {
                                                if (rh5Var.m == rh5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i17 == 1) {
                                            if (i14 == 1) {
                                                if (rh5Var.o == rh5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = rh5Var.k;
                                        if (z9 == rh5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (sh5Var.b) {
                    rh5 rh5Var3 = sh5Var.n;
                    z3 = rh5Var3.b && ((i5 = rh5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = sh5Var.s;
                }
                boolean z10 = sh5Var.r;
                i4 = sh5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    sh5Var.r = z5;
                    sh5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                sh5Var.r = z5;
                sh5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && sh5Var.o) {
                long j4 = sh5Var.j;
                int i18 = i + ((int) (j - j4));
                j3 = sh5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = sh5Var.p;
                    if (j4 != j5) {
                        sh5Var.a.a(j3, sh5Var.r ? 1 : 0, (int) (j4 - j5), i18, null);
                    }
                }
            }
            sh5Var.p = sh5Var.j;
            sh5Var.q = sh5Var.l;
            sh5Var.r = z;
            sh5Var.o = true;
            if (sh5Var.b) {
            }
            boolean z102 = sh5Var.r;
            i4 = sh5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            sh5Var.r = z5;
            sh5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        un7Var = this.f;
        if (un7Var.b(i2)) {
        }
        sh5Var = this.k;
        z2 = this.l;
        if (sh5Var.i != 9) {
        }
        if (z2) {
            long j42 = sh5Var.j;
            int i182 = i + ((int) (j - j42));
            j3 = sh5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        sh5Var.p = sh5Var.j;
        sh5Var.q = sh5Var.l;
        sh5Var.r = z;
        sh5Var.o = true;
        if (sh5Var.b) {
        }
        boolean z1022 = sh5Var.r;
        i4 = sh5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        sh5Var.r = z5;
        sh5Var.i = 24;
        if (z5) {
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
    public final void b(int i, int i2, byte[] bArr) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int j;
        int i7;
        if (!this.l || this.k.c) {
            this.d.a(i, i2, bArr);
            this.e.a(i, i2, bArr);
        }
        this.f.a(i, i2, bArr);
        sh5 sh5Var = this.k;
        SparseArray sparseArray = sh5Var.e;
        xv4 xv4Var = sh5Var.f;
        if (sh5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = sh5Var.g;
            int length = bArr2.length;
            int i9 = sh5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                sh5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, sh5Var.h, i8);
            int i10 = sh5Var.h + i8;
            sh5Var.h = i10;
            xv4Var.e = sh5Var.g;
            xv4Var.b = 0;
            xv4Var.c = 0;
            xv4Var.a = i10;
            xv4Var.d = 0;
            xv4Var.c();
            if (xv4Var.d(8)) {
                xv4Var.m();
                int h = xv4Var.h(2);
                xv4Var.n(5);
                if (xv4Var.e()) {
                    xv4Var.i();
                    if (xv4Var.e()) {
                        int i11 = xv4Var.i();
                        if (!sh5Var.c) {
                            sh5Var.k = false;
                            rh5 rh5Var = sh5Var.n;
                            rh5Var.e = i11;
                            rh5Var.b = true;
                            return;
                        }
                        if (xv4Var.e()) {
                            int i12 = xv4Var.i();
                            if (sparseArray.indexOfKey(i12) < 0) {
                                sh5Var.k = false;
                                return;
                            }
                            bo7 bo7Var = (bo7) sparseArray.get(i12);
                            SparseArray sparseArray2 = sh5Var.d;
                            int i13 = bo7Var.a;
                            boolean z5 = bo7Var.b;
                            co7 co7Var = (co7) sparseArray2.get(i13);
                            boolean z6 = co7Var.j;
                            int i14 = co7Var.n;
                            int i15 = co7Var.l;
                            if (z6) {
                                if (!xv4Var.d(2)) {
                                    return;
                                } else {
                                    xv4Var.n(2);
                                }
                            }
                            if (xv4Var.d(i15)) {
                                int h2 = xv4Var.h(i15);
                                if (co7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!xv4Var.d(1)) {
                                        return;
                                    }
                                    z = xv4Var.g();
                                    if (z) {
                                        if (xv4Var.d(1)) {
                                            z2 = xv4Var.g();
                                            z3 = true;
                                            z4 = sh5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!xv4Var.e()) {
                                                return;
                                            } else {
                                                i3 = xv4Var.i();
                                            }
                                            i4 = co7Var.m;
                                            if (i4 != 0) {
                                                if (!xv4Var.d(i14)) {
                                                    return;
                                                }
                                                i5 = xv4Var.h(i14);
                                                if (z5 && !z) {
                                                    if (xv4Var.e()) {
                                                        i7 = xv4Var.j();
                                                        i6 = 0;
                                                        j = 0;
                                                        rh5 rh5Var2 = sh5Var.n;
                                                        rh5Var2.c = co7Var;
                                                        rh5Var2.d = h;
                                                        rh5Var2.e = i11;
                                                        rh5Var2.f = h2;
                                                        rh5Var2.g = i12;
                                                        rh5Var2.h = z;
                                                        rh5Var2.i = z3;
                                                        rh5Var2.j = z2;
                                                        rh5Var2.k = z4;
                                                        rh5Var2.l = i3;
                                                        rh5Var2.m = i5;
                                                        rh5Var2.n = i7;
                                                        rh5Var2.o = i6;
                                                        rh5Var2.p = j;
                                                        rh5Var2.a = true;
                                                        rh5Var2.b = true;
                                                        sh5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !co7Var.o) {
                                                    if (xv4Var.e()) {
                                                        int j2 = xv4Var.j();
                                                        if (!z5 || z) {
                                                            i6 = j2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            j = 0;
                                                            rh5 rh5Var22 = sh5Var.n;
                                                            rh5Var22.c = co7Var;
                                                            rh5Var22.d = h;
                                                            rh5Var22.e = i11;
                                                            rh5Var22.f = h2;
                                                            rh5Var22.g = i12;
                                                            rh5Var22.h = z;
                                                            rh5Var22.i = z3;
                                                            rh5Var22.j = z2;
                                                            rh5Var22.k = z4;
                                                            rh5Var22.l = i3;
                                                            rh5Var22.m = i5;
                                                            rh5Var22.n = i7;
                                                            rh5Var22.o = i6;
                                                            rh5Var22.p = j;
                                                            rh5Var22.a = true;
                                                            rh5Var22.b = true;
                                                            sh5Var.k = false;
                                                        }
                                                        if (xv4Var.e()) {
                                                            j = xv4Var.j();
                                                            i7 = 0;
                                                            i6 = j2;
                                                            i5 = 0;
                                                            rh5 rh5Var222 = sh5Var.n;
                                                            rh5Var222.c = co7Var;
                                                            rh5Var222.d = h;
                                                            rh5Var222.e = i11;
                                                            rh5Var222.f = h2;
                                                            rh5Var222.g = i12;
                                                            rh5Var222.h = z;
                                                            rh5Var222.i = z3;
                                                            rh5Var222.j = z2;
                                                            rh5Var222.k = z4;
                                                            rh5Var222.l = i3;
                                                            rh5Var222.m = i5;
                                                            rh5Var222.n = i7;
                                                            rh5Var222.o = i6;
                                                            rh5Var222.p = j;
                                                            rh5Var222.a = true;
                                                            rh5Var222.b = true;
                                                            sh5Var.k = false;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                i5 = 0;
                                            }
                                            i6 = 0;
                                            i7 = 0;
                                            j = 0;
                                            rh5 rh5Var2222 = sh5Var.n;
                                            rh5Var2222.c = co7Var;
                                            rh5Var2222.d = h;
                                            rh5Var2222.e = i11;
                                            rh5Var2222.f = h2;
                                            rh5Var2222.g = i12;
                                            rh5Var2222.h = z;
                                            rh5Var2222.i = z3;
                                            rh5Var2222.j = z2;
                                            rh5Var2222.k = z4;
                                            rh5Var2222.l = i3;
                                            rh5Var2222.m = i5;
                                            rh5Var2222.n = i7;
                                            rh5Var2222.o = i6;
                                            rh5Var2222.p = j;
                                            rh5Var2222.a = true;
                                            rh5Var2222.b = true;
                                            sh5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (sh5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = co7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                j = 0;
                                rh5 rh5Var22222 = sh5Var.n;
                                rh5Var22222.c = co7Var;
                                rh5Var22222.d = h;
                                rh5Var22222.e = i11;
                                rh5Var22222.f = h2;
                                rh5Var22222.g = i12;
                                rh5Var22222.h = z;
                                rh5Var22222.i = z3;
                                rh5Var22222.j = z2;
                                rh5Var22222.k = z4;
                                rh5Var22222.l = i3;
                                rh5Var22222.m = i5;
                                rh5Var22222.n = i7;
                                rh5Var22222.o = i6;
                                rh5Var22222.p = j;
                                rh5Var22222.a = true;
                                rh5Var22222.b = true;
                                sh5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // hx3
    public final void c(h48 h48Var) {
        int i;
        this.j.getClass();
        String str = pjf.a;
        int i2 = h48Var.b;
        int i3 = h48Var.c;
        byte[] bArr = h48Var.a;
        this.g += h48Var.a();
        this.j.e(h48Var.a(), h48Var);
        while (true) {
            int b = jpg.b(bArr, i2, i3, this.h);
            if (b == i3) {
                b(i2, i3, bArr);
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
                b(i2, i5, bArr);
            }
            int i8 = i3 - i5;
            long j = this.g - i8;
            a(i8, i7 < 0 ? -i7 : 0, j, this.m);
            i(j, i4, this.m);
            i2 = i5 + i6;
        }
    }

    @Override // hx3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        jpg.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        sh5 sh5Var = this.k;
        if (sh5Var != null) {
            sh5Var.k = false;
            sh5Var.o = false;
            rh5 rh5Var = sh5Var.n;
            rh5Var.b = false;
            rh5Var.a = false;
        }
    }

    @Override // hx3
    public final void f() {
        this.j.getClass();
        String str = pjf.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // hx3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // hx3
    public final void h(y94 y94Var, mdf mdfVar) {
        mdfVar.a();
        mdfVar.b();
        this.i = mdfVar.e;
        mdfVar.b();
        m8f D1 = y94Var.D1(mdfVar.d, 2);
        this.j = D1;
        this.k = new sh5(D1, this.b, this.c);
        this.a.b(y94Var, mdfVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        sh5 sh5Var = this.k;
        boolean z = this.n;
        sh5Var.i = i;
        sh5Var.l = j2;
        sh5Var.j = j;
        sh5Var.s = z;
        if (!sh5Var.b || i != 1) {
            if (!sh5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        rh5 rh5Var = sh5Var.m;
        sh5Var.m = sh5Var.n;
        sh5Var.n = rh5Var;
        rh5Var.b = false;
        rh5Var.a = false;
        sh5Var.h = 0;
        sh5Var.k = true;
    }

    @Override // hx3
    public final void e() {
    }
}
