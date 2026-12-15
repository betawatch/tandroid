// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ok5 implements by3 {
    public final m8a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public dcc j;
    public nk5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final kq7 d = new kq7(7);
    public final kq7 e = new kq7(8);
    public final kq7 f = new kq7(6);
    public long m = -9223372036854775807L;
    public final s68 o = new s68();

    public ok5(m8a m8aVar, boolean z, boolean z2) {
        this.a = m8aVar;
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
        kq7 kq7Var;
        nk5 nk5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        qy4 qy4Var = this.a.d;
        if (!this.l || this.k.c) {
            kq7 kq7Var2 = this.d;
            kq7Var2.b(i2);
            kq7 kq7Var3 = this.e;
            kq7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = kq7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    sq7 k = tqd.k(3, kq7Var2.e, kq7Var2.d);
                    qy4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    kq7Var2.c();
                } else if (kq7Var3.c) {
                    ix4 ix4Var = new ix4(kq7Var3.d, 4, kq7Var3.e);
                    int g = ix4Var.g();
                    int g2 = ix4Var.g();
                    ix4Var.k();
                    this.k.e.append(g, new rq7(g, g2, ix4Var.e()));
                    kq7Var3.c();
                }
            } else if (z8 && kq7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(kq7Var2.d, kq7Var2.e));
                arrayList.add(Arrays.copyOf(kq7Var3.d, kq7Var3.e));
                sq7 k2 = tqd.k(3, kq7Var2.e, kq7Var2.d);
                int i6 = k2.s;
                ix4 ix4Var2 = new ix4(kq7Var3.d, 4, kq7Var3.e);
                int g3 = ix4Var2.g();
                int g4 = ix4Var2.g();
                ix4Var2.k();
                i3 = 2;
                rq7 rq7Var = new rq7(g3, g4, ix4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = dn2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                dcc dccVar = this.j;
                gs4 gs4Var = new gs4();
                gs4Var.a = this.i;
                gs4Var.r = tm7.n("video/mp2t");
                gs4Var.s = tm7.n("video/avc");
                gs4Var.k = format;
                gs4Var.z = k2.e;
                gs4Var.A = k2.f;
                gs4Var.K = new no2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                gs4Var.H = k2.g;
                gs4Var.v = arrayList;
                gs4Var.u = i6;
                j4c.v(gs4Var, dccVar);
                this.l = true;
                qy4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, rq7Var);
                kq7Var2.c();
                kq7Var3.c();
            }
            kq7Var = this.f;
            if (kq7Var.b(i2)) {
                int m = tqd.m(kq7Var.e, kq7Var.d);
                byte[] bArr2 = kq7Var.d;
                s68 s68Var = this.o;
                s68Var.L(m, bArr2);
                s68Var.N(4);
                qy4Var.a(j2, s68Var);
            }
            nk5Var = this.k;
            z2 = this.l;
            if (nk5Var.i != 9) {
                if (nk5Var.c) {
                    mk5 mk5Var = nk5Var.n;
                    mk5 mk5Var2 = nk5Var.m;
                    if (mk5Var.a) {
                        if (mk5Var2.a) {
                            sq7 sq7Var = mk5Var.c;
                            sq7Var.getClass();
                            sq7 sq7Var2 = mk5Var2.c;
                            sq7Var2.getClass();
                            int i10 = sq7Var2.m;
                            if (mk5Var.f == mk5Var2.f) {
                                if (mk5Var.g == mk5Var2.g) {
                                    if (mk5Var.h == mk5Var2.h) {
                                        if (mk5Var.i) {
                                            if (mk5Var2.i) {
                                            }
                                        }
                                        int i11 = mk5Var.d;
                                        int i12 = mk5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = sq7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (mk5Var.m == mk5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (mk5Var.o == mk5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = mk5Var.k;
                                        if (z9 == mk5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (nk5Var.b) {
                    mk5 mk5Var3 = nk5Var.n;
                    z3 = mk5Var3.b && ((i5 = mk5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = nk5Var.s;
                }
                boolean z10 = nk5Var.r;
                i4 = nk5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    nk5Var.r = z5;
                    nk5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                nk5Var.r = z5;
                nk5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && nk5Var.o) {
                long j4 = nk5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = nk5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = nk5Var.p;
                    if (j4 != j5) {
                        nk5Var.a.a(j3, nk5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            nk5Var.p = nk5Var.j;
            nk5Var.q = nk5Var.l;
            nk5Var.r = z;
            nk5Var.o = true;
            if (nk5Var.b) {
            }
            boolean z102 = nk5Var.r;
            i4 = nk5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            nk5Var.r = z5;
            nk5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        kq7Var = this.f;
        if (kq7Var.b(i2)) {
        }
        nk5Var = this.k;
        z2 = this.l;
        if (nk5Var.i != 9) {
        }
        if (z2) {
            long j42 = nk5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = nk5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        nk5Var.p = nk5Var.j;
        nk5Var.q = nk5Var.l;
        nk5Var.r = z;
        nk5Var.o = true;
        if (nk5Var.b) {
        }
        boolean z1022 = nk5Var.r;
        i4 = nk5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        nk5Var.r = z5;
        nk5Var.i = 24;
        if (z5) {
        }
    }

    @Override // by3
    public final void b(s68 s68Var) {
        int i;
        this.j.getClass();
        String str = nmc.a;
        int i2 = s68Var.b;
        int i3 = s68Var.c;
        byte[] bArr = s68Var.a;
        this.g += s68Var.a();
        this.j.e(s68Var.a(), s68Var);
        while (true) {
            int b = tqd.b(bArr, i2, i3, this.h);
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
        nk5 nk5Var = this.k;
        SparseArray sparseArray = nk5Var.e;
        ix4 ix4Var = nk5Var.f;
        if (nk5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = nk5Var.g;
            int length = bArr2.length;
            int i9 = nk5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                nk5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, nk5Var.h, i8);
            int i10 = nk5Var.h + i8;
            nk5Var.h = i10;
            ix4Var.e = nk5Var.g;
            ix4Var.b = 0;
            ix4Var.c = 0;
            ix4Var.a = i10;
            ix4Var.d = 0;
            ix4Var.b();
            if (ix4Var.c(8)) {
                ix4Var.k();
                int f = ix4Var.f(2);
                ix4Var.l(5);
                if (ix4Var.d()) {
                    ix4Var.g();
                    if (ix4Var.d()) {
                        int g = ix4Var.g();
                        if (!nk5Var.c) {
                            nk5Var.k = false;
                            mk5 mk5Var = nk5Var.n;
                            mk5Var.e = g;
                            mk5Var.b = true;
                            return;
                        }
                        if (ix4Var.d()) {
                            int g2 = ix4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                nk5Var.k = false;
                                return;
                            }
                            rq7 rq7Var = (rq7) sparseArray.get(g2);
                            SparseArray sparseArray2 = nk5Var.d;
                            int i11 = rq7Var.a;
                            boolean z5 = rq7Var.b;
                            sq7 sq7Var = (sq7) sparseArray2.get(i11);
                            boolean z6 = sq7Var.j;
                            int i12 = sq7Var.n;
                            int i13 = sq7Var.l;
                            if (z6) {
                                if (!ix4Var.c(2)) {
                                    return;
                                } else {
                                    ix4Var.l(2);
                                }
                            }
                            if (ix4Var.c(i13)) {
                                int f2 = ix4Var.f(i13);
                                if (sq7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!ix4Var.c(1)) {
                                        return;
                                    }
                                    z = ix4Var.e();
                                    if (z) {
                                        if (ix4Var.c(1)) {
                                            z2 = ix4Var.e();
                                            z3 = true;
                                            z4 = nk5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!ix4Var.d()) {
                                                return;
                                            } else {
                                                i3 = ix4Var.g();
                                            }
                                            i4 = sq7Var.m;
                                            if (i4 != 0) {
                                                if (!ix4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = ix4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (ix4Var.d()) {
                                                        i7 = ix4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        mk5 mk5Var2 = nk5Var.n;
                                                        mk5Var2.c = sq7Var;
                                                        mk5Var2.d = f;
                                                        mk5Var2.e = g;
                                                        mk5Var2.f = f2;
                                                        mk5Var2.g = g2;
                                                        mk5Var2.h = z;
                                                        mk5Var2.i = z3;
                                                        mk5Var2.j = z2;
                                                        mk5Var2.k = z4;
                                                        mk5Var2.l = i3;
                                                        mk5Var2.m = i5;
                                                        mk5Var2.n = i7;
                                                        mk5Var2.o = i6;
                                                        mk5Var2.p = h;
                                                        mk5Var2.a = true;
                                                        mk5Var2.b = true;
                                                        nk5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !sq7Var.o) {
                                                    if (ix4Var.d()) {
                                                        int h2 = ix4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            mk5 mk5Var22 = nk5Var.n;
                                                            mk5Var22.c = sq7Var;
                                                            mk5Var22.d = f;
                                                            mk5Var22.e = g;
                                                            mk5Var22.f = f2;
                                                            mk5Var22.g = g2;
                                                            mk5Var22.h = z;
                                                            mk5Var22.i = z3;
                                                            mk5Var22.j = z2;
                                                            mk5Var22.k = z4;
                                                            mk5Var22.l = i3;
                                                            mk5Var22.m = i5;
                                                            mk5Var22.n = i7;
                                                            mk5Var22.o = i6;
                                                            mk5Var22.p = h;
                                                            mk5Var22.a = true;
                                                            mk5Var22.b = true;
                                                            nk5Var.k = false;
                                                        }
                                                        if (ix4Var.d()) {
                                                            h = ix4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            mk5 mk5Var222 = nk5Var.n;
                                                            mk5Var222.c = sq7Var;
                                                            mk5Var222.d = f;
                                                            mk5Var222.e = g;
                                                            mk5Var222.f = f2;
                                                            mk5Var222.g = g2;
                                                            mk5Var222.h = z;
                                                            mk5Var222.i = z3;
                                                            mk5Var222.j = z2;
                                                            mk5Var222.k = z4;
                                                            mk5Var222.l = i3;
                                                            mk5Var222.m = i5;
                                                            mk5Var222.n = i7;
                                                            mk5Var222.o = i6;
                                                            mk5Var222.p = h;
                                                            mk5Var222.a = true;
                                                            mk5Var222.b = true;
                                                            nk5Var.k = false;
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
                                            mk5 mk5Var2222 = nk5Var.n;
                                            mk5Var2222.c = sq7Var;
                                            mk5Var2222.d = f;
                                            mk5Var2222.e = g;
                                            mk5Var2222.f = f2;
                                            mk5Var2222.g = g2;
                                            mk5Var2222.h = z;
                                            mk5Var2222.i = z3;
                                            mk5Var2222.j = z2;
                                            mk5Var2222.k = z4;
                                            mk5Var2222.l = i3;
                                            mk5Var2222.m = i5;
                                            mk5Var2222.n = i7;
                                            mk5Var2222.o = i6;
                                            mk5Var2222.p = h;
                                            mk5Var2222.a = true;
                                            mk5Var2222.b = true;
                                            nk5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (nk5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = sq7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                mk5 mk5Var22222 = nk5Var.n;
                                mk5Var22222.c = sq7Var;
                                mk5Var22222.d = f;
                                mk5Var22222.e = g;
                                mk5Var22222.f = f2;
                                mk5Var22222.g = g2;
                                mk5Var22222.h = z;
                                mk5Var22222.i = z3;
                                mk5Var22222.j = z2;
                                mk5Var22222.k = z4;
                                mk5Var22222.l = i3;
                                mk5Var22222.m = i5;
                                mk5Var22222.n = i7;
                                mk5Var22222.o = i6;
                                mk5Var22222.p = h;
                                mk5Var22222.a = true;
                                mk5Var22222.b = true;
                                nk5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // by3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        tqd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        nk5 nk5Var = this.k;
        if (nk5Var != null) {
            nk5Var.k = false;
            nk5Var.o = false;
            mk5 mk5Var = nk5Var.n;
            mk5Var.b = false;
            mk5Var.a = false;
        }
    }

    @Override // by3
    public final void f() {
        this.j.getClass();
        String str = nmc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // by3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // by3
    public final void h(db4 db4Var, tgc tgcVar) {
        tgcVar.a();
        tgcVar.b();
        this.i = tgcVar.e;
        tgcVar.b();
        dcc m0 = db4Var.m0(tgcVar.d, 2);
        this.j = m0;
        this.k = new nk5(m0, this.b, this.c);
        this.a.b(db4Var, tgcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        nk5 nk5Var = this.k;
        boolean z = this.n;
        nk5Var.i = i;
        nk5Var.l = j2;
        nk5Var.j = j;
        nk5Var.s = z;
        if (!nk5Var.b || i != 1) {
            if (!nk5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        mk5 mk5Var = nk5Var.m;
        nk5Var.m = nk5Var.n;
        nk5Var.n = mk5Var;
        mk5Var.b = false;
        mk5Var.a = false;
        nk5Var.h = 0;
        nk5Var.k = true;
    }

    @Override // by3
    public final void e() {
    }
}
