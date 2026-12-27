// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hq5 implements z14 {
    public final rha a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public z5e j;
    public gq5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final yx7 d = new yx7(7);
    public final yx7 e = new yx7(8);
    public final yx7 f = new yx7(6);
    public long m = -9223372036854775807L;
    public final te8 o = new te8();

    public hq5(rha rhaVar, boolean z, boolean z2) {
        this.a = rhaVar;
        this.b = z;
        this.c = z2;
    }

    @Override // z14
    public final void a(te8 te8Var) {
        int i;
        this.j.getClass();
        String str = ghe.a;
        int i2 = te8Var.b;
        int i3 = te8Var.c;
        byte[] bArr = te8Var.a;
        this.g += te8Var.a();
        this.j.e(te8Var.a(), te8Var);
        while (true) {
            int b = rnf.b(bArr, i2, i3, this.h);
            if (b == i3) {
                h(i2, i3, bArr);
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
                h(i2, i5, bArr);
            }
            int i8 = i3 - i5;
            long j = this.g - i8;
            b(i8, i7 < 0 ? -i7 : 0, j, this.m);
            i(j, i4, this.m);
            i2 = i5 + i6;
        }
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
    public final void b(int i, int i2, long j, long j2) {
        int i3;
        boolean z;
        yx7 yx7Var;
        gq5 gq5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        t35 t35Var = this.a.d;
        if (!this.l || this.k.c) {
            yx7 yx7Var2 = this.d;
            yx7Var2.b(i2);
            yx7 yx7Var3 = this.e;
            yx7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = yx7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    gy7 k = rnf.k(3, yx7Var2.e, yx7Var2.d);
                    t35Var.o(k.s);
                    this.k.d.append(k.d, k);
                    yx7Var2.c();
                } else if (yx7Var3.c) {
                    m25 m25Var = new m25(yx7Var3.d, 4, yx7Var3.e);
                    int i6 = m25Var.i();
                    int i7 = m25Var.i();
                    m25Var.m();
                    this.k.e.append(i6, new fy7(i6, i7, m25Var.g()));
                    yx7Var3.c();
                }
            } else if (z8 && yx7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(yx7Var2.d, yx7Var2.e));
                arrayList.add(Arrays.copyOf(yx7Var3.d, yx7Var3.e));
                gy7 k2 = rnf.k(3, yx7Var2.e, yx7Var2.d);
                int i8 = k2.s;
                m25 m25Var2 = new m25(yx7Var3.d, 4, yx7Var3.e);
                int i9 = m25Var2.i();
                int i10 = m25Var2.i();
                m25Var2.m();
                i3 = 2;
                fy7 fy7Var = new fy7(i9, i10, m25Var2.g());
                int i11 = k2.a;
                int i12 = k2.b;
                z = false;
                int i13 = k2.c;
                byte[] bArr = ap2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                z5e z5eVar = this.j;
                bx4 bx4Var = new bx4();
                bx4Var.a = this.i;
                bx4Var.r = vt7.n("video/mp2t");
                bx4Var.s = vt7.n("video/avc");
                bx4Var.k = format;
                bx4Var.z = k2.e;
                bx4Var.A = k2.f;
                bx4Var.K = new lq2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                bx4Var.H = k2.g;
                bx4Var.v = arrayList;
                bx4Var.u = i8;
                ayb.t(bx4Var, z5eVar);
                this.l = true;
                t35Var.o(i8);
                this.k.d.append(k2.d, k2);
                this.k.e.append(i9, fy7Var);
                yx7Var2.c();
                yx7Var3.c();
            }
            yx7Var = this.f;
            if (yx7Var.b(i2)) {
                int m = rnf.m(yx7Var.e, yx7Var.d);
                byte[] bArr2 = yx7Var.d;
                te8 te8Var = this.o;
                te8Var.L(m, bArr2);
                te8Var.N(4);
                t35Var.a(j2, te8Var);
            }
            gq5Var = this.k;
            z2 = this.l;
            if (gq5Var.i != 9) {
                if (gq5Var.c) {
                    fq5 fq5Var = gq5Var.n;
                    fq5 fq5Var2 = gq5Var.m;
                    if (fq5Var.a) {
                        if (fq5Var2.a) {
                            gy7 gy7Var = fq5Var.c;
                            gy7Var.getClass();
                            gy7 gy7Var2 = fq5Var2.c;
                            gy7Var2.getClass();
                            int i14 = gy7Var2.m;
                            if (fq5Var.f == fq5Var2.f) {
                                if (fq5Var.g == fq5Var2.g) {
                                    if (fq5Var.h == fq5Var2.h) {
                                        if (fq5Var.i) {
                                            if (fq5Var2.i) {
                                            }
                                        }
                                        int i15 = fq5Var.d;
                                        int i16 = fq5Var2.d;
                                        if (i15 != i16) {
                                            if (i15 != 0) {
                                            }
                                        }
                                        int i17 = gy7Var.m;
                                        if (i17 == 0) {
                                            if (i14 == 0) {
                                                if (fq5Var.m == fq5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i17 == 1) {
                                            if (i14 == 1) {
                                                if (fq5Var.o == fq5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = fq5Var.k;
                                        if (z9 == fq5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (gq5Var.b) {
                    fq5 fq5Var3 = gq5Var.n;
                    z3 = fq5Var3.b && ((i5 = fq5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = gq5Var.s;
                }
                boolean z10 = gq5Var.r;
                i4 = gq5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    gq5Var.r = z5;
                    gq5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                gq5Var.r = z5;
                gq5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && gq5Var.o) {
                long j4 = gq5Var.j;
                int i18 = i + ((int) (j - j4));
                j3 = gq5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = gq5Var.p;
                    if (j4 != j5) {
                        gq5Var.a.a(j3, gq5Var.r ? 1 : 0, (int) (j4 - j5), i18, null);
                    }
                }
            }
            gq5Var.p = gq5Var.j;
            gq5Var.q = gq5Var.l;
            gq5Var.r = z;
            gq5Var.o = true;
            if (gq5Var.b) {
            }
            boolean z102 = gq5Var.r;
            i4 = gq5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            gq5Var.r = z5;
            gq5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        yx7Var = this.f;
        if (yx7Var.b(i2)) {
        }
        gq5Var = this.k;
        z2 = this.l;
        if (gq5Var.i != 9) {
        }
        if (z2) {
            long j42 = gq5Var.j;
            int i182 = i + ((int) (j - j42));
            j3 = gq5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        gq5Var.p = gq5Var.j;
        gq5Var.q = gq5Var.l;
        gq5Var.r = z;
        gq5Var.o = true;
        if (gq5Var.b) {
        }
        boolean z1022 = gq5Var.r;
        i4 = gq5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        gq5Var.r = z5;
        gq5Var.i = 24;
        if (z5) {
        }
    }

    @Override // z14
    public final void c() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        rnf.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        gq5 gq5Var = this.k;
        if (gq5Var != null) {
            gq5Var.k = false;
            gq5Var.o = false;
            fq5 fq5Var = gq5Var.n;
            fq5Var.b = false;
            fq5Var.a = false;
        }
    }

    @Override // z14
    public final void e() {
        this.j.getClass();
        String str = ghe.a;
        this.a.d.d(0);
        b(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        b(0, 0, this.g, this.m);
    }

    @Override // z14
    public final void f(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // z14
    public final void g(of4 of4Var, vae vaeVar) {
        vaeVar.a();
        vaeVar.b();
        this.i = vaeVar.e;
        vaeVar.b();
        z5e E0 = of4Var.E0(vaeVar.d, 2);
        this.j = E0;
        this.k = new gq5(E0, this.b, this.c);
        this.a.b(of4Var, vaeVar);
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
    public final void h(int i, int i2, byte[] bArr) {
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
        gq5 gq5Var = this.k;
        SparseArray sparseArray = gq5Var.e;
        m25 m25Var = gq5Var.f;
        if (gq5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = gq5Var.g;
            int length = bArr2.length;
            int i9 = gq5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                gq5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, gq5Var.h, i8);
            int i10 = gq5Var.h + i8;
            gq5Var.h = i10;
            m25Var.e = gq5Var.g;
            m25Var.b = 0;
            m25Var.c = 0;
            m25Var.a = i10;
            m25Var.d = 0;
            m25Var.c();
            if (m25Var.d(8)) {
                m25Var.m();
                int h = m25Var.h(2);
                m25Var.n(5);
                if (m25Var.e()) {
                    m25Var.i();
                    if (m25Var.e()) {
                        int i11 = m25Var.i();
                        if (!gq5Var.c) {
                            gq5Var.k = false;
                            fq5 fq5Var = gq5Var.n;
                            fq5Var.e = i11;
                            fq5Var.b = true;
                            return;
                        }
                        if (m25Var.e()) {
                            int i12 = m25Var.i();
                            if (sparseArray.indexOfKey(i12) < 0) {
                                gq5Var.k = false;
                                return;
                            }
                            fy7 fy7Var = (fy7) sparseArray.get(i12);
                            SparseArray sparseArray2 = gq5Var.d;
                            int i13 = fy7Var.a;
                            boolean z5 = fy7Var.b;
                            gy7 gy7Var = (gy7) sparseArray2.get(i13);
                            boolean z6 = gy7Var.j;
                            int i14 = gy7Var.n;
                            int i15 = gy7Var.l;
                            if (z6) {
                                if (!m25Var.d(2)) {
                                    return;
                                } else {
                                    m25Var.n(2);
                                }
                            }
                            if (m25Var.d(i15)) {
                                int h2 = m25Var.h(i15);
                                if (gy7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!m25Var.d(1)) {
                                        return;
                                    }
                                    z = m25Var.g();
                                    if (z) {
                                        if (m25Var.d(1)) {
                                            z2 = m25Var.g();
                                            z3 = true;
                                            z4 = gq5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!m25Var.e()) {
                                                return;
                                            } else {
                                                i3 = m25Var.i();
                                            }
                                            i4 = gy7Var.m;
                                            if (i4 != 0) {
                                                if (!m25Var.d(i14)) {
                                                    return;
                                                }
                                                i5 = m25Var.h(i14);
                                                if (z5 && !z) {
                                                    if (m25Var.e()) {
                                                        i7 = m25Var.j();
                                                        i6 = 0;
                                                        j = 0;
                                                        fq5 fq5Var2 = gq5Var.n;
                                                        fq5Var2.c = gy7Var;
                                                        fq5Var2.d = h;
                                                        fq5Var2.e = i11;
                                                        fq5Var2.f = h2;
                                                        fq5Var2.g = i12;
                                                        fq5Var2.h = z;
                                                        fq5Var2.i = z3;
                                                        fq5Var2.j = z2;
                                                        fq5Var2.k = z4;
                                                        fq5Var2.l = i3;
                                                        fq5Var2.m = i5;
                                                        fq5Var2.n = i7;
                                                        fq5Var2.o = i6;
                                                        fq5Var2.p = j;
                                                        fq5Var2.a = true;
                                                        fq5Var2.b = true;
                                                        gq5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !gy7Var.o) {
                                                    if (m25Var.e()) {
                                                        int j2 = m25Var.j();
                                                        if (!z5 || z) {
                                                            i6 = j2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            j = 0;
                                                            fq5 fq5Var22 = gq5Var.n;
                                                            fq5Var22.c = gy7Var;
                                                            fq5Var22.d = h;
                                                            fq5Var22.e = i11;
                                                            fq5Var22.f = h2;
                                                            fq5Var22.g = i12;
                                                            fq5Var22.h = z;
                                                            fq5Var22.i = z3;
                                                            fq5Var22.j = z2;
                                                            fq5Var22.k = z4;
                                                            fq5Var22.l = i3;
                                                            fq5Var22.m = i5;
                                                            fq5Var22.n = i7;
                                                            fq5Var22.o = i6;
                                                            fq5Var22.p = j;
                                                            fq5Var22.a = true;
                                                            fq5Var22.b = true;
                                                            gq5Var.k = false;
                                                        }
                                                        if (m25Var.e()) {
                                                            j = m25Var.j();
                                                            i7 = 0;
                                                            i6 = j2;
                                                            i5 = 0;
                                                            fq5 fq5Var222 = gq5Var.n;
                                                            fq5Var222.c = gy7Var;
                                                            fq5Var222.d = h;
                                                            fq5Var222.e = i11;
                                                            fq5Var222.f = h2;
                                                            fq5Var222.g = i12;
                                                            fq5Var222.h = z;
                                                            fq5Var222.i = z3;
                                                            fq5Var222.j = z2;
                                                            fq5Var222.k = z4;
                                                            fq5Var222.l = i3;
                                                            fq5Var222.m = i5;
                                                            fq5Var222.n = i7;
                                                            fq5Var222.o = i6;
                                                            fq5Var222.p = j;
                                                            fq5Var222.a = true;
                                                            fq5Var222.b = true;
                                                            gq5Var.k = false;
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
                                            fq5 fq5Var2222 = gq5Var.n;
                                            fq5Var2222.c = gy7Var;
                                            fq5Var2222.d = h;
                                            fq5Var2222.e = i11;
                                            fq5Var2222.f = h2;
                                            fq5Var2222.g = i12;
                                            fq5Var2222.h = z;
                                            fq5Var2222.i = z3;
                                            fq5Var2222.j = z2;
                                            fq5Var2222.k = z4;
                                            fq5Var2222.l = i3;
                                            fq5Var2222.m = i5;
                                            fq5Var2222.n = i7;
                                            fq5Var2222.o = i6;
                                            fq5Var2222.p = j;
                                            fq5Var2222.a = true;
                                            fq5Var2222.b = true;
                                            gq5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (gq5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = gy7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                j = 0;
                                fq5 fq5Var22222 = gq5Var.n;
                                fq5Var22222.c = gy7Var;
                                fq5Var22222.d = h;
                                fq5Var22222.e = i11;
                                fq5Var22222.f = h2;
                                fq5Var22222.g = i12;
                                fq5Var22222.h = z;
                                fq5Var22222.i = z3;
                                fq5Var22222.j = z2;
                                fq5Var22222.k = z4;
                                fq5Var22222.l = i3;
                                fq5Var22222.m = i5;
                                fq5Var22222.n = i7;
                                fq5Var22222.o = i6;
                                fq5Var22222.p = j;
                                fq5Var22222.a = true;
                                fq5Var22222.b = true;
                                gq5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        gq5 gq5Var = this.k;
        boolean z = this.n;
        gq5Var.i = i;
        gq5Var.l = j2;
        gq5Var.j = j;
        gq5Var.s = z;
        if (!gq5Var.b || i != 1) {
            if (!gq5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        fq5 fq5Var = gq5Var.m;
        gq5Var.m = gq5Var.n;
        gq5Var.n = fq5Var;
        fq5Var.b = false;
        fq5Var.a = false;
        gq5Var.h = 0;
        gq5Var.k = true;
    }

    @Override // z14
    public final void d() {
    }
}
