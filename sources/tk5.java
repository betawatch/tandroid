// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class tk5 implements yy3 {
    public final w7a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public axe j;
    public sk5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final uq7 d = new uq7(7);
    public final uq7 e = new uq7(8);
    public final uq7 f = new uq7(6);
    public long m = -9223372036854775807L;
    public final z68 o = new z68();

    public tk5(w7a w7aVar, boolean z, boolean z2) {
        this.a = w7aVar;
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
        uq7 uq7Var;
        sk5 sk5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        sz4 sz4Var = this.a.d;
        if (!this.l || this.k.c) {
            uq7 uq7Var2 = this.d;
            uq7Var2.b(i2);
            uq7 uq7Var3 = this.e;
            uq7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = uq7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    cr7 k = aeg.k(3, uq7Var2.e, uq7Var2.d);
                    sz4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    uq7Var2.c();
                } else if (uq7Var3.c) {
                    my4 my4Var = new my4(uq7Var3.d, 4, uq7Var3.e);
                    int i6 = my4Var.i();
                    int i7 = my4Var.i();
                    my4Var.m();
                    this.k.e.append(i6, new br7(i6, i7, my4Var.g()));
                    uq7Var3.c();
                }
            } else if (z8 && uq7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(uq7Var2.d, uq7Var2.e));
                arrayList.add(Arrays.copyOf(uq7Var3.d, uq7Var3.e));
                cr7 k2 = aeg.k(3, uq7Var2.e, uq7Var2.d);
                int i8 = k2.s;
                my4 my4Var2 = new my4(uq7Var3.d, 4, uq7Var3.e);
                int i9 = my4Var2.i();
                int i10 = my4Var2.i();
                my4Var2.m();
                i3 = 2;
                br7 br7Var = new br7(i9, i10, my4Var2.g());
                int i11 = k2.a;
                int i12 = k2.b;
                z = false;
                int i13 = k2.c;
                byte[] bArr = lm2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                axe axeVar = this.j;
                ct4 ct4Var = new ct4();
                ct4Var.a = this.i;
                ct4Var.r = sm7.n("video/mp2t");
                ct4Var.s = sm7.n("video/avc");
                ct4Var.k = format;
                ct4Var.z = k2.e;
                ct4Var.A = k2.f;
                ct4Var.K = new wn2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                ct4Var.H = k2.g;
                ct4Var.v = arrayList;
                ct4Var.u = i8;
                emb.u(ct4Var, axeVar);
                this.l = true;
                sz4Var.o(i8);
                this.k.d.append(k2.d, k2);
                this.k.e.append(i9, br7Var);
                uq7Var2.c();
                uq7Var3.c();
            }
            uq7Var = this.f;
            if (uq7Var.b(i2)) {
                int m = aeg.m(uq7Var.e, uq7Var.d);
                byte[] bArr2 = uq7Var.d;
                z68 z68Var = this.o;
                z68Var.L(m, bArr2);
                z68Var.N(4);
                sz4Var.a(j2, z68Var);
            }
            sk5Var = this.k;
            z2 = this.l;
            if (sk5Var.i != 9) {
                if (sk5Var.c) {
                    rk5 rk5Var = sk5Var.n;
                    rk5 rk5Var2 = sk5Var.m;
                    if (rk5Var.a) {
                        if (rk5Var2.a) {
                            cr7 cr7Var = rk5Var.c;
                            cr7Var.getClass();
                            cr7 cr7Var2 = rk5Var2.c;
                            cr7Var2.getClass();
                            int i14 = cr7Var2.m;
                            if (rk5Var.f == rk5Var2.f) {
                                if (rk5Var.g == rk5Var2.g) {
                                    if (rk5Var.h == rk5Var2.h) {
                                        if (rk5Var.i) {
                                            if (rk5Var2.i) {
                                            }
                                        }
                                        int i15 = rk5Var.d;
                                        int i16 = rk5Var2.d;
                                        if (i15 != i16) {
                                            if (i15 != 0) {
                                            }
                                        }
                                        int i17 = cr7Var.m;
                                        if (i17 == 0) {
                                            if (i14 == 0) {
                                                if (rk5Var.m == rk5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i17 == 1) {
                                            if (i14 == 1) {
                                                if (rk5Var.o == rk5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = rk5Var.k;
                                        if (z9 == rk5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (sk5Var.b) {
                    rk5 rk5Var3 = sk5Var.n;
                    z3 = rk5Var3.b && ((i5 = rk5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = sk5Var.s;
                }
                boolean z10 = sk5Var.r;
                i4 = sk5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    sk5Var.r = z5;
                    sk5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                sk5Var.r = z5;
                sk5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && sk5Var.o) {
                long j4 = sk5Var.j;
                int i18 = i + ((int) (j - j4));
                j3 = sk5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = sk5Var.p;
                    if (j4 != j5) {
                        sk5Var.a.a(j3, sk5Var.r ? 1 : 0, (int) (j4 - j5), i18, null);
                    }
                }
            }
            sk5Var.p = sk5Var.j;
            sk5Var.q = sk5Var.l;
            sk5Var.r = z;
            sk5Var.o = true;
            if (sk5Var.b) {
            }
            boolean z102 = sk5Var.r;
            i4 = sk5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            sk5Var.r = z5;
            sk5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        uq7Var = this.f;
        if (uq7Var.b(i2)) {
        }
        sk5Var = this.k;
        z2 = this.l;
        if (sk5Var.i != 9) {
        }
        if (z2) {
            long j42 = sk5Var.j;
            int i182 = i + ((int) (j - j42));
            j3 = sk5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        sk5Var.p = sk5Var.j;
        sk5Var.q = sk5Var.l;
        sk5Var.r = z;
        sk5Var.o = true;
        if (sk5Var.b) {
        }
        boolean z1022 = sk5Var.r;
        i4 = sk5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        sk5Var.r = z5;
        sk5Var.i = 24;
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
        sk5 sk5Var = this.k;
        SparseArray sparseArray = sk5Var.e;
        my4 my4Var = sk5Var.f;
        if (sk5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = sk5Var.g;
            int length = bArr2.length;
            int i9 = sk5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                sk5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, sk5Var.h, i8);
            int i10 = sk5Var.h + i8;
            sk5Var.h = i10;
            my4Var.e = sk5Var.g;
            my4Var.b = 0;
            my4Var.c = 0;
            my4Var.a = i10;
            my4Var.d = 0;
            my4Var.c();
            if (my4Var.d(8)) {
                my4Var.m();
                int h = my4Var.h(2);
                my4Var.n(5);
                if (my4Var.e()) {
                    my4Var.i();
                    if (my4Var.e()) {
                        int i11 = my4Var.i();
                        if (!sk5Var.c) {
                            sk5Var.k = false;
                            rk5 rk5Var = sk5Var.n;
                            rk5Var.e = i11;
                            rk5Var.b = true;
                            return;
                        }
                        if (my4Var.e()) {
                            int i12 = my4Var.i();
                            if (sparseArray.indexOfKey(i12) < 0) {
                                sk5Var.k = false;
                                return;
                            }
                            br7 br7Var = (br7) sparseArray.get(i12);
                            SparseArray sparseArray2 = sk5Var.d;
                            int i13 = br7Var.a;
                            boolean z5 = br7Var.b;
                            cr7 cr7Var = (cr7) sparseArray2.get(i13);
                            boolean z6 = cr7Var.j;
                            int i14 = cr7Var.n;
                            int i15 = cr7Var.l;
                            if (z6) {
                                if (!my4Var.d(2)) {
                                    return;
                                } else {
                                    my4Var.n(2);
                                }
                            }
                            if (my4Var.d(i15)) {
                                int h2 = my4Var.h(i15);
                                if (cr7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!my4Var.d(1)) {
                                        return;
                                    }
                                    z = my4Var.g();
                                    if (z) {
                                        if (my4Var.d(1)) {
                                            z2 = my4Var.g();
                                            z3 = true;
                                            z4 = sk5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!my4Var.e()) {
                                                return;
                                            } else {
                                                i3 = my4Var.i();
                                            }
                                            i4 = cr7Var.m;
                                            if (i4 != 0) {
                                                if (!my4Var.d(i14)) {
                                                    return;
                                                }
                                                i5 = my4Var.h(i14);
                                                if (z5 && !z) {
                                                    if (my4Var.e()) {
                                                        i7 = my4Var.j();
                                                        i6 = 0;
                                                        j = 0;
                                                        rk5 rk5Var2 = sk5Var.n;
                                                        rk5Var2.c = cr7Var;
                                                        rk5Var2.d = h;
                                                        rk5Var2.e = i11;
                                                        rk5Var2.f = h2;
                                                        rk5Var2.g = i12;
                                                        rk5Var2.h = z;
                                                        rk5Var2.i = z3;
                                                        rk5Var2.j = z2;
                                                        rk5Var2.k = z4;
                                                        rk5Var2.l = i3;
                                                        rk5Var2.m = i5;
                                                        rk5Var2.n = i7;
                                                        rk5Var2.o = i6;
                                                        rk5Var2.p = j;
                                                        rk5Var2.a = true;
                                                        rk5Var2.b = true;
                                                        sk5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !cr7Var.o) {
                                                    if (my4Var.e()) {
                                                        int j2 = my4Var.j();
                                                        if (!z5 || z) {
                                                            i6 = j2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            j = 0;
                                                            rk5 rk5Var22 = sk5Var.n;
                                                            rk5Var22.c = cr7Var;
                                                            rk5Var22.d = h;
                                                            rk5Var22.e = i11;
                                                            rk5Var22.f = h2;
                                                            rk5Var22.g = i12;
                                                            rk5Var22.h = z;
                                                            rk5Var22.i = z3;
                                                            rk5Var22.j = z2;
                                                            rk5Var22.k = z4;
                                                            rk5Var22.l = i3;
                                                            rk5Var22.m = i5;
                                                            rk5Var22.n = i7;
                                                            rk5Var22.o = i6;
                                                            rk5Var22.p = j;
                                                            rk5Var22.a = true;
                                                            rk5Var22.b = true;
                                                            sk5Var.k = false;
                                                        }
                                                        if (my4Var.e()) {
                                                            j = my4Var.j();
                                                            i7 = 0;
                                                            i6 = j2;
                                                            i5 = 0;
                                                            rk5 rk5Var222 = sk5Var.n;
                                                            rk5Var222.c = cr7Var;
                                                            rk5Var222.d = h;
                                                            rk5Var222.e = i11;
                                                            rk5Var222.f = h2;
                                                            rk5Var222.g = i12;
                                                            rk5Var222.h = z;
                                                            rk5Var222.i = z3;
                                                            rk5Var222.j = z2;
                                                            rk5Var222.k = z4;
                                                            rk5Var222.l = i3;
                                                            rk5Var222.m = i5;
                                                            rk5Var222.n = i7;
                                                            rk5Var222.o = i6;
                                                            rk5Var222.p = j;
                                                            rk5Var222.a = true;
                                                            rk5Var222.b = true;
                                                            sk5Var.k = false;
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
                                            rk5 rk5Var2222 = sk5Var.n;
                                            rk5Var2222.c = cr7Var;
                                            rk5Var2222.d = h;
                                            rk5Var2222.e = i11;
                                            rk5Var2222.f = h2;
                                            rk5Var2222.g = i12;
                                            rk5Var2222.h = z;
                                            rk5Var2222.i = z3;
                                            rk5Var2222.j = z2;
                                            rk5Var2222.k = z4;
                                            rk5Var2222.l = i3;
                                            rk5Var2222.m = i5;
                                            rk5Var2222.n = i7;
                                            rk5Var2222.o = i6;
                                            rk5Var2222.p = j;
                                            rk5Var2222.a = true;
                                            rk5Var2222.b = true;
                                            sk5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (sk5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = cr7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                j = 0;
                                rk5 rk5Var22222 = sk5Var.n;
                                rk5Var22222.c = cr7Var;
                                rk5Var22222.d = h;
                                rk5Var22222.e = i11;
                                rk5Var22222.f = h2;
                                rk5Var22222.g = i12;
                                rk5Var22222.h = z;
                                rk5Var22222.i = z3;
                                rk5Var22222.j = z2;
                                rk5Var22222.k = z4;
                                rk5Var22222.l = i3;
                                rk5Var22222.m = i5;
                                rk5Var22222.n = i7;
                                rk5Var22222.o = i6;
                                rk5Var22222.p = j;
                                rk5Var22222.a = true;
                                rk5Var22222.b = true;
                                sk5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void c(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        sk5 sk5Var = this.k;
        boolean z = this.n;
        sk5Var.i = i;
        sk5Var.l = j2;
        sk5Var.j = j;
        sk5Var.s = z;
        if (!sk5Var.b || i != 1) {
            if (!sk5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        rk5 rk5Var = sk5Var.m;
        sk5Var.m = sk5Var.n;
        sk5Var.n = rk5Var;
        rk5Var.b = false;
        rk5Var.a = false;
        sk5Var.h = 0;
        sk5Var.k = true;
    }

    @Override // yy3
    public final void e(z68 z68Var) {
        int i;
        this.j.getClass();
        String str = t7f.a;
        int i2 = z68Var.b;
        int i3 = z68Var.c;
        byte[] bArr = z68Var.a;
        this.g += z68Var.a();
        this.j.e(z68Var.a(), z68Var);
        while (true) {
            int b = aeg.b(bArr, i2, i3, this.h);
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
            c(j, i4, this.m);
            i2 = i5 + i6;
        }
    }

    @Override // yy3
    public final void g() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        aeg.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        sk5 sk5Var = this.k;
        if (sk5Var != null) {
            sk5Var.k = false;
            sk5Var.o = false;
            rk5 rk5Var = sk5Var.n;
            rk5Var.b = false;
            rk5Var.a = false;
        }
    }

    @Override // yy3
    public final void i() {
        this.j.getClass();
        String str = t7f.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        c(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // yy3
    public final void j(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // yy3
    public final void k(yb4 yb4Var, o1f o1fVar) {
        o1fVar.a();
        o1fVar.b();
        this.i = o1fVar.e;
        o1fVar.b();
        axe X0 = yb4Var.X0(o1fVar.d, 2);
        this.j = X0;
        this.k = new sk5(X0, this.b, this.c);
        this.a.b(yb4Var, o1fVar);
    }

    @Override // yy3
    public final void h() {
    }
}
