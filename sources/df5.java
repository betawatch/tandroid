// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class df5 implements jv3 {
    public final z1a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public o4c j;
    public cf5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final il7 d = new il7(7);
    public final il7 e = new il7(8);
    public final il7 f = new il7(6);
    public long m = -9223372036854775807L;
    public final b08 o = new b08();

    public df5(z1a z1aVar, boolean z, boolean z2) {
        this.a = z1aVar;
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
        il7 il7Var;
        cf5 cf5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        ko koVar = this.a.d;
        if (!this.l || this.k.c) {
            il7 il7Var2 = this.d;
            il7Var2.b(i2);
            il7 il7Var3 = this.e;
            il7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = il7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    ql7 k = oid.k(3, il7Var2.e, il7Var2.d);
                    koVar.l(k.s);
                    this.k.d.append(k.d, k);
                    il7Var2.c();
                } else if (il7Var3.c) {
                    aj6 aj6Var = new aj6(il7Var3.d, 4, il7Var3.e);
                    int f = aj6Var.f();
                    int f2 = aj6Var.f();
                    aj6Var.j();
                    this.k.e.append(f, new pl7(f, f2, aj6Var.d()));
                    il7Var3.c();
                }
            } else if (z8 && il7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(il7Var2.d, il7Var2.e));
                arrayList.add(Arrays.copyOf(il7Var3.d, il7Var3.e));
                ql7 k2 = oid.k(3, il7Var2.e, il7Var2.d);
                int i6 = k2.s;
                aj6 aj6Var2 = new aj6(il7Var3.d, 4, il7Var3.e);
                int f3 = aj6Var2.f();
                int f4 = aj6Var2.f();
                aj6Var2.j();
                i3 = 2;
                pl7 pl7Var = new pl7(f3, f4, aj6Var2.d());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = al2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                o4c o4cVar = this.j;
                hp4 hp4Var = new hp4();
                hp4Var.a = this.i;
                hp4Var.r = lh7.n("video/mp2t");
                hp4Var.s = lh7.n("video/avc");
                hp4Var.k = format;
                hp4Var.z = k2.e;
                hp4Var.A = k2.f;
                hp4Var.K = new km2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                hp4Var.H = k2.g;
                hp4Var.v = arrayList;
                hp4Var.u = i6;
                mqb.v(hp4Var, o4cVar);
                this.l = true;
                koVar.l(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(f3, pl7Var);
                il7Var2.c();
                il7Var3.c();
            }
            il7Var = this.f;
            if (il7Var.b(i2)) {
                int m = oid.m(il7Var.e, il7Var.d);
                byte[] bArr2 = il7Var.d;
                b08 b08Var = this.o;
                b08Var.L(m, bArr2);
                b08Var.N(4);
                koVar.a(j2, b08Var);
            }
            cf5Var = this.k;
            z2 = this.l;
            if (cf5Var.i != 9) {
                if (cf5Var.c) {
                    bf5 bf5Var = cf5Var.n;
                    bf5 bf5Var2 = cf5Var.m;
                    if (bf5Var.a) {
                        if (bf5Var2.a) {
                            ql7 ql7Var = bf5Var.c;
                            ql7Var.getClass();
                            ql7 ql7Var2 = bf5Var2.c;
                            ql7Var2.getClass();
                            int i10 = ql7Var2.m;
                            if (bf5Var.f == bf5Var2.f) {
                                if (bf5Var.g == bf5Var2.g) {
                                    if (bf5Var.h == bf5Var2.h) {
                                        if (bf5Var.i) {
                                            if (bf5Var2.i) {
                                            }
                                        }
                                        int i11 = bf5Var.d;
                                        int i12 = bf5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = ql7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (bf5Var.m == bf5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (bf5Var.o == bf5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = bf5Var.k;
                                        if (z9 == bf5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (cf5Var.b) {
                    bf5 bf5Var3 = cf5Var.n;
                    z3 = bf5Var3.b && ((i5 = bf5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = cf5Var.s;
                }
                boolean z10 = cf5Var.r;
                i4 = cf5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    cf5Var.r = z5;
                    cf5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                cf5Var.r = z5;
                cf5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && cf5Var.o) {
                long j4 = cf5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = cf5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = cf5Var.p;
                    if (j4 != j5) {
                        cf5Var.a.a(j3, cf5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            cf5Var.p = cf5Var.j;
            cf5Var.q = cf5Var.l;
            cf5Var.r = z;
            cf5Var.o = true;
            if (cf5Var.b) {
            }
            boolean z102 = cf5Var.r;
            i4 = cf5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            cf5Var.r = z5;
            cf5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        il7Var = this.f;
        if (il7Var.b(i2)) {
        }
        cf5Var = this.k;
        z2 = this.l;
        if (cf5Var.i != 9) {
        }
        if (z2) {
            long j42 = cf5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = cf5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        cf5Var.p = cf5Var.j;
        cf5Var.q = cf5Var.l;
        cf5Var.r = z;
        cf5Var.o = true;
        if (cf5Var.b) {
        }
        boolean z1022 = cf5Var.r;
        i4 = cf5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        cf5Var.r = z5;
        cf5Var.i = 24;
        if (z5) {
        }
    }

    @Override // jv3
    public final void b(b08 b08Var) {
        int i;
        this.j.getClass();
        String str = xec.a;
        int i2 = b08Var.b;
        int i3 = b08Var.c;
        byte[] bArr = b08Var.a;
        this.g += b08Var.a();
        this.j.e(b08Var.a(), b08Var);
        while (true) {
            int b = oid.b(bArr, i2, i3, this.h);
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
        int g;
        int i7;
        if (!this.l || this.k.c) {
            this.d.a(i, i2, bArr);
            this.e.a(i, i2, bArr);
        }
        this.f.a(i, i2, bArr);
        cf5 cf5Var = this.k;
        SparseArray sparseArray = cf5Var.e;
        aj6 aj6Var = cf5Var.f;
        if (cf5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = cf5Var.g;
            int length = bArr2.length;
            int i9 = cf5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                cf5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, cf5Var.h, i8);
            int i10 = cf5Var.h + i8;
            cf5Var.h = i10;
            aj6Var.e = cf5Var.g;
            aj6Var.b = 0;
            aj6Var.c = 0;
            aj6Var.a = i10;
            aj6Var.d = 0;
            aj6Var.a();
            if (aj6Var.b(8)) {
                aj6Var.j();
                int e = aj6Var.e(2);
                aj6Var.k(5);
                if (aj6Var.c()) {
                    aj6Var.f();
                    if (aj6Var.c()) {
                        int f = aj6Var.f();
                        if (!cf5Var.c) {
                            cf5Var.k = false;
                            bf5 bf5Var = cf5Var.n;
                            bf5Var.e = f;
                            bf5Var.b = true;
                            return;
                        }
                        if (aj6Var.c()) {
                            int f2 = aj6Var.f();
                            if (sparseArray.indexOfKey(f2) < 0) {
                                cf5Var.k = false;
                                return;
                            }
                            pl7 pl7Var = (pl7) sparseArray.get(f2);
                            SparseArray sparseArray2 = cf5Var.d;
                            int i11 = pl7Var.a;
                            boolean z5 = pl7Var.b;
                            ql7 ql7Var = (ql7) sparseArray2.get(i11);
                            boolean z6 = ql7Var.j;
                            int i12 = ql7Var.n;
                            int i13 = ql7Var.l;
                            if (z6) {
                                if (!aj6Var.b(2)) {
                                    return;
                                } else {
                                    aj6Var.k(2);
                                }
                            }
                            if (aj6Var.b(i13)) {
                                int e2 = aj6Var.e(i13);
                                if (ql7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!aj6Var.b(1)) {
                                        return;
                                    }
                                    z = aj6Var.d();
                                    if (z) {
                                        if (aj6Var.b(1)) {
                                            z2 = aj6Var.d();
                                            z3 = true;
                                            z4 = cf5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!aj6Var.c()) {
                                                return;
                                            } else {
                                                i3 = aj6Var.f();
                                            }
                                            i4 = ql7Var.m;
                                            if (i4 != 0) {
                                                if (!aj6Var.b(i12)) {
                                                    return;
                                                }
                                                i5 = aj6Var.e(i12);
                                                if (z5 && !z) {
                                                    if (aj6Var.c()) {
                                                        i7 = aj6Var.g();
                                                        i6 = 0;
                                                        g = 0;
                                                        bf5 bf5Var2 = cf5Var.n;
                                                        bf5Var2.c = ql7Var;
                                                        bf5Var2.d = e;
                                                        bf5Var2.e = f;
                                                        bf5Var2.f = e2;
                                                        bf5Var2.g = f2;
                                                        bf5Var2.h = z;
                                                        bf5Var2.i = z3;
                                                        bf5Var2.j = z2;
                                                        bf5Var2.k = z4;
                                                        bf5Var2.l = i3;
                                                        bf5Var2.m = i5;
                                                        bf5Var2.n = i7;
                                                        bf5Var2.o = i6;
                                                        bf5Var2.p = g;
                                                        bf5Var2.a = true;
                                                        bf5Var2.b = true;
                                                        cf5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !ql7Var.o) {
                                                    if (aj6Var.c()) {
                                                        int g2 = aj6Var.g();
                                                        if (!z5 || z) {
                                                            i6 = g2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            g = 0;
                                                            bf5 bf5Var22 = cf5Var.n;
                                                            bf5Var22.c = ql7Var;
                                                            bf5Var22.d = e;
                                                            bf5Var22.e = f;
                                                            bf5Var22.f = e2;
                                                            bf5Var22.g = f2;
                                                            bf5Var22.h = z;
                                                            bf5Var22.i = z3;
                                                            bf5Var22.j = z2;
                                                            bf5Var22.k = z4;
                                                            bf5Var22.l = i3;
                                                            bf5Var22.m = i5;
                                                            bf5Var22.n = i7;
                                                            bf5Var22.o = i6;
                                                            bf5Var22.p = g;
                                                            bf5Var22.a = true;
                                                            bf5Var22.b = true;
                                                            cf5Var.k = false;
                                                        }
                                                        if (aj6Var.c()) {
                                                            g = aj6Var.g();
                                                            i7 = 0;
                                                            i6 = g2;
                                                            i5 = 0;
                                                            bf5 bf5Var222 = cf5Var.n;
                                                            bf5Var222.c = ql7Var;
                                                            bf5Var222.d = e;
                                                            bf5Var222.e = f;
                                                            bf5Var222.f = e2;
                                                            bf5Var222.g = f2;
                                                            bf5Var222.h = z;
                                                            bf5Var222.i = z3;
                                                            bf5Var222.j = z2;
                                                            bf5Var222.k = z4;
                                                            bf5Var222.l = i3;
                                                            bf5Var222.m = i5;
                                                            bf5Var222.n = i7;
                                                            bf5Var222.o = i6;
                                                            bf5Var222.p = g;
                                                            bf5Var222.a = true;
                                                            bf5Var222.b = true;
                                                            cf5Var.k = false;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                i5 = 0;
                                            }
                                            i6 = 0;
                                            i7 = 0;
                                            g = 0;
                                            bf5 bf5Var2222 = cf5Var.n;
                                            bf5Var2222.c = ql7Var;
                                            bf5Var2222.d = e;
                                            bf5Var2222.e = f;
                                            bf5Var2222.f = e2;
                                            bf5Var2222.g = f2;
                                            bf5Var2222.h = z;
                                            bf5Var2222.i = z3;
                                            bf5Var2222.j = z2;
                                            bf5Var2222.k = z4;
                                            bf5Var2222.l = i3;
                                            bf5Var2222.m = i5;
                                            bf5Var2222.n = i7;
                                            bf5Var2222.o = i6;
                                            bf5Var2222.p = g;
                                            bf5Var2222.a = true;
                                            bf5Var2222.b = true;
                                            cf5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (cf5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = ql7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                g = 0;
                                bf5 bf5Var22222 = cf5Var.n;
                                bf5Var22222.c = ql7Var;
                                bf5Var22222.d = e;
                                bf5Var22222.e = f;
                                bf5Var22222.f = e2;
                                bf5Var22222.g = f2;
                                bf5Var22222.h = z;
                                bf5Var22222.i = z3;
                                bf5Var22222.j = z2;
                                bf5Var22222.k = z4;
                                bf5Var22222.l = i3;
                                bf5Var22222.m = i5;
                                bf5Var22222.n = i7;
                                bf5Var22222.o = i6;
                                bf5Var22222.p = g;
                                bf5Var22222.a = true;
                                bf5Var22222.b = true;
                                cf5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // jv3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        oid.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        cf5 cf5Var = this.k;
        if (cf5Var != null) {
            cf5Var.k = false;
            cf5Var.o = false;
            bf5 bf5Var = cf5Var.n;
            bf5Var.b = false;
            bf5Var.a = false;
        }
    }

    @Override // jv3
    public final void f() {
        this.j.getClass();
        String str = xec.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // jv3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // jv3
    public final void h(p84 p84Var, b9c b9cVar) {
        b9cVar.a();
        b9cVar.b();
        this.i = b9cVar.e;
        b9cVar.b();
        o4c e0 = p84Var.e0(b9cVar.d, 2);
        this.j = e0;
        this.k = new cf5(e0, this.b, this.c);
        this.a.b(p84Var, b9cVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        cf5 cf5Var = this.k;
        boolean z = this.n;
        cf5Var.i = i;
        cf5Var.l = j2;
        cf5Var.j = j;
        cf5Var.s = z;
        if (!cf5Var.b || i != 1) {
            if (!cf5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        bf5 bf5Var = cf5Var.m;
        cf5Var.m = cf5Var.n;
        cf5Var.n = bf5Var;
        bf5Var.b = false;
        bf5Var.a = false;
        cf5Var.h = 0;
        cf5Var.k = true;
    }

    @Override // jv3
    public final void e() {
    }
}
