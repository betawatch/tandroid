// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fq5 implements y14 {
    public final rga a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public m4e j;
    public eq5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final kx7 d = new kx7(7);
    public final kx7 e = new kx7(8);
    public final kx7 f = new kx7(6);
    public long m = -9223372036854775807L;
    public final td8 o = new td8();

    public fq5(rga rgaVar, boolean z, boolean z2) {
        this.a = rgaVar;
        this.b = z;
        this.c = z2;
    }

    @Override // y14
    public final void a(td8 td8Var) {
        int i;
        this.j.getClass();
        String str = ufe.a;
        int i2 = td8Var.b;
        int i3 = td8Var.c;
        byte[] bArr = td8Var.a;
        this.g += td8Var.a();
        this.j.e(td8Var.a(), td8Var);
        while (true) {
            int b = dmf.b(bArr, i2, i3, this.h);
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
        kx7 kx7Var;
        eq5 eq5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        s35 s35Var = this.a.d;
        if (!this.l || this.k.c) {
            kx7 kx7Var2 = this.d;
            kx7Var2.b(i2);
            kx7 kx7Var3 = this.e;
            kx7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = kx7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    sx7 k = dmf.k(3, kx7Var2.e, kx7Var2.d);
                    s35Var.o(k.s);
                    this.k.d.append(k.d, k);
                    kx7Var2.c();
                } else if (kx7Var3.c) {
                    l25 l25Var = new l25(kx7Var3.d, 4, kx7Var3.e);
                    int i6 = l25Var.i();
                    int i7 = l25Var.i();
                    l25Var.m();
                    this.k.e.append(i6, new rx7(i6, i7, l25Var.g()));
                    kx7Var3.c();
                }
            } else if (z8 && kx7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(kx7Var2.d, kx7Var2.e));
                arrayList.add(Arrays.copyOf(kx7Var3.d, kx7Var3.e));
                sx7 k2 = dmf.k(3, kx7Var2.e, kx7Var2.d);
                int i8 = k2.s;
                l25 l25Var2 = new l25(kx7Var3.d, 4, kx7Var3.e);
                int i9 = l25Var2.i();
                int i10 = l25Var2.i();
                l25Var2.m();
                i3 = 2;
                rx7 rx7Var = new rx7(i9, i10, l25Var2.g());
                int i11 = k2.a;
                int i12 = k2.b;
                z = false;
                int i13 = k2.c;
                byte[] bArr = zo2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                m4e m4eVar = this.j;
                ax4 ax4Var = new ax4();
                ax4Var.a = this.i;
                ax4Var.r = ht7.n("video/mp2t");
                ax4Var.s = ht7.n("video/avc");
                ax4Var.k = format;
                ax4Var.z = k2.e;
                ax4Var.A = k2.f;
                ax4Var.K = new kq2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                ax4Var.H = k2.g;
                ax4Var.v = arrayList;
                ax4Var.u = i8;
                uwb.t(ax4Var, m4eVar);
                this.l = true;
                s35Var.o(i8);
                this.k.d.append(k2.d, k2);
                this.k.e.append(i9, rx7Var);
                kx7Var2.c();
                kx7Var3.c();
            }
            kx7Var = this.f;
            if (kx7Var.b(i2)) {
                int m = dmf.m(kx7Var.e, kx7Var.d);
                byte[] bArr2 = kx7Var.d;
                td8 td8Var = this.o;
                td8Var.L(m, bArr2);
                td8Var.N(4);
                s35Var.a(j2, td8Var);
            }
            eq5Var = this.k;
            z2 = this.l;
            if (eq5Var.i != 9) {
                if (eq5Var.c) {
                    dq5 dq5Var = eq5Var.n;
                    dq5 dq5Var2 = eq5Var.m;
                    if (dq5Var.a) {
                        if (dq5Var2.a) {
                            sx7 sx7Var = dq5Var.c;
                            sx7Var.getClass();
                            sx7 sx7Var2 = dq5Var2.c;
                            sx7Var2.getClass();
                            int i14 = sx7Var2.m;
                            if (dq5Var.f == dq5Var2.f) {
                                if (dq5Var.g == dq5Var2.g) {
                                    if (dq5Var.h == dq5Var2.h) {
                                        if (dq5Var.i) {
                                            if (dq5Var2.i) {
                                            }
                                        }
                                        int i15 = dq5Var.d;
                                        int i16 = dq5Var2.d;
                                        if (i15 != i16) {
                                            if (i15 != 0) {
                                            }
                                        }
                                        int i17 = sx7Var.m;
                                        if (i17 == 0) {
                                            if (i14 == 0) {
                                                if (dq5Var.m == dq5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i17 == 1) {
                                            if (i14 == 1) {
                                                if (dq5Var.o == dq5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = dq5Var.k;
                                        if (z9 == dq5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (eq5Var.b) {
                    dq5 dq5Var3 = eq5Var.n;
                    z3 = dq5Var3.b && ((i5 = dq5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = eq5Var.s;
                }
                boolean z10 = eq5Var.r;
                i4 = eq5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    eq5Var.r = z5;
                    eq5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                eq5Var.r = z5;
                eq5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && eq5Var.o) {
                long j4 = eq5Var.j;
                int i18 = i + ((int) (j - j4));
                j3 = eq5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = eq5Var.p;
                    if (j4 != j5) {
                        eq5Var.a.a(j3, eq5Var.r ? 1 : 0, (int) (j4 - j5), i18, null);
                    }
                }
            }
            eq5Var.p = eq5Var.j;
            eq5Var.q = eq5Var.l;
            eq5Var.r = z;
            eq5Var.o = true;
            if (eq5Var.b) {
            }
            boolean z102 = eq5Var.r;
            i4 = eq5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            eq5Var.r = z5;
            eq5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        kx7Var = this.f;
        if (kx7Var.b(i2)) {
        }
        eq5Var = this.k;
        z2 = this.l;
        if (eq5Var.i != 9) {
        }
        if (z2) {
            long j42 = eq5Var.j;
            int i182 = i + ((int) (j - j42));
            j3 = eq5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        eq5Var.p = eq5Var.j;
        eq5Var.q = eq5Var.l;
        eq5Var.r = z;
        eq5Var.o = true;
        if (eq5Var.b) {
        }
        boolean z1022 = eq5Var.r;
        i4 = eq5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        eq5Var.r = z5;
        eq5Var.i = 24;
        if (z5) {
        }
    }

    @Override // y14
    public final void c() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        dmf.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        eq5 eq5Var = this.k;
        if (eq5Var != null) {
            eq5Var.k = false;
            eq5Var.o = false;
            dq5 dq5Var = eq5Var.n;
            dq5Var.b = false;
            dq5Var.a = false;
        }
    }

    @Override // y14
    public final void e() {
        this.j.getClass();
        String str = ufe.a;
        this.a.d.d(0);
        b(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        b(0, 0, this.g, this.m);
    }

    @Override // y14
    public final void f(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // y14
    public final void g(nf4 nf4Var, j9e j9eVar) {
        j9eVar.a();
        j9eVar.b();
        this.i = j9eVar.e;
        j9eVar.b();
        m4e D0 = nf4Var.D0(j9eVar.d, 2);
        this.j = D0;
        this.k = new eq5(D0, this.b, this.c);
        this.a.b(nf4Var, j9eVar);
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
        eq5 eq5Var = this.k;
        SparseArray sparseArray = eq5Var.e;
        l25 l25Var = eq5Var.f;
        if (eq5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = eq5Var.g;
            int length = bArr2.length;
            int i9 = eq5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                eq5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, eq5Var.h, i8);
            int i10 = eq5Var.h + i8;
            eq5Var.h = i10;
            l25Var.e = eq5Var.g;
            l25Var.b = 0;
            l25Var.c = 0;
            l25Var.a = i10;
            l25Var.d = 0;
            l25Var.c();
            if (l25Var.d(8)) {
                l25Var.m();
                int h = l25Var.h(2);
                l25Var.n(5);
                if (l25Var.e()) {
                    l25Var.i();
                    if (l25Var.e()) {
                        int i11 = l25Var.i();
                        if (!eq5Var.c) {
                            eq5Var.k = false;
                            dq5 dq5Var = eq5Var.n;
                            dq5Var.e = i11;
                            dq5Var.b = true;
                            return;
                        }
                        if (l25Var.e()) {
                            int i12 = l25Var.i();
                            if (sparseArray.indexOfKey(i12) < 0) {
                                eq5Var.k = false;
                                return;
                            }
                            rx7 rx7Var = (rx7) sparseArray.get(i12);
                            SparseArray sparseArray2 = eq5Var.d;
                            int i13 = rx7Var.a;
                            boolean z5 = rx7Var.b;
                            sx7 sx7Var = (sx7) sparseArray2.get(i13);
                            boolean z6 = sx7Var.j;
                            int i14 = sx7Var.n;
                            int i15 = sx7Var.l;
                            if (z6) {
                                if (!l25Var.d(2)) {
                                    return;
                                } else {
                                    l25Var.n(2);
                                }
                            }
                            if (l25Var.d(i15)) {
                                int h2 = l25Var.h(i15);
                                if (sx7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!l25Var.d(1)) {
                                        return;
                                    }
                                    z = l25Var.g();
                                    if (z) {
                                        if (l25Var.d(1)) {
                                            z2 = l25Var.g();
                                            z3 = true;
                                            z4 = eq5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!l25Var.e()) {
                                                return;
                                            } else {
                                                i3 = l25Var.i();
                                            }
                                            i4 = sx7Var.m;
                                            if (i4 != 0) {
                                                if (!l25Var.d(i14)) {
                                                    return;
                                                }
                                                i5 = l25Var.h(i14);
                                                if (z5 && !z) {
                                                    if (l25Var.e()) {
                                                        i7 = l25Var.j();
                                                        i6 = 0;
                                                        j = 0;
                                                        dq5 dq5Var2 = eq5Var.n;
                                                        dq5Var2.c = sx7Var;
                                                        dq5Var2.d = h;
                                                        dq5Var2.e = i11;
                                                        dq5Var2.f = h2;
                                                        dq5Var2.g = i12;
                                                        dq5Var2.h = z;
                                                        dq5Var2.i = z3;
                                                        dq5Var2.j = z2;
                                                        dq5Var2.k = z4;
                                                        dq5Var2.l = i3;
                                                        dq5Var2.m = i5;
                                                        dq5Var2.n = i7;
                                                        dq5Var2.o = i6;
                                                        dq5Var2.p = j;
                                                        dq5Var2.a = true;
                                                        dq5Var2.b = true;
                                                        eq5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !sx7Var.o) {
                                                    if (l25Var.e()) {
                                                        int j2 = l25Var.j();
                                                        if (!z5 || z) {
                                                            i6 = j2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            j = 0;
                                                            dq5 dq5Var22 = eq5Var.n;
                                                            dq5Var22.c = sx7Var;
                                                            dq5Var22.d = h;
                                                            dq5Var22.e = i11;
                                                            dq5Var22.f = h2;
                                                            dq5Var22.g = i12;
                                                            dq5Var22.h = z;
                                                            dq5Var22.i = z3;
                                                            dq5Var22.j = z2;
                                                            dq5Var22.k = z4;
                                                            dq5Var22.l = i3;
                                                            dq5Var22.m = i5;
                                                            dq5Var22.n = i7;
                                                            dq5Var22.o = i6;
                                                            dq5Var22.p = j;
                                                            dq5Var22.a = true;
                                                            dq5Var22.b = true;
                                                            eq5Var.k = false;
                                                        }
                                                        if (l25Var.e()) {
                                                            j = l25Var.j();
                                                            i7 = 0;
                                                            i6 = j2;
                                                            i5 = 0;
                                                            dq5 dq5Var222 = eq5Var.n;
                                                            dq5Var222.c = sx7Var;
                                                            dq5Var222.d = h;
                                                            dq5Var222.e = i11;
                                                            dq5Var222.f = h2;
                                                            dq5Var222.g = i12;
                                                            dq5Var222.h = z;
                                                            dq5Var222.i = z3;
                                                            dq5Var222.j = z2;
                                                            dq5Var222.k = z4;
                                                            dq5Var222.l = i3;
                                                            dq5Var222.m = i5;
                                                            dq5Var222.n = i7;
                                                            dq5Var222.o = i6;
                                                            dq5Var222.p = j;
                                                            dq5Var222.a = true;
                                                            dq5Var222.b = true;
                                                            eq5Var.k = false;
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
                                            dq5 dq5Var2222 = eq5Var.n;
                                            dq5Var2222.c = sx7Var;
                                            dq5Var2222.d = h;
                                            dq5Var2222.e = i11;
                                            dq5Var2222.f = h2;
                                            dq5Var2222.g = i12;
                                            dq5Var2222.h = z;
                                            dq5Var2222.i = z3;
                                            dq5Var2222.j = z2;
                                            dq5Var2222.k = z4;
                                            dq5Var2222.l = i3;
                                            dq5Var2222.m = i5;
                                            dq5Var2222.n = i7;
                                            dq5Var2222.o = i6;
                                            dq5Var2222.p = j;
                                            dq5Var2222.a = true;
                                            dq5Var2222.b = true;
                                            eq5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (eq5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = sx7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                j = 0;
                                dq5 dq5Var22222 = eq5Var.n;
                                dq5Var22222.c = sx7Var;
                                dq5Var22222.d = h;
                                dq5Var22222.e = i11;
                                dq5Var22222.f = h2;
                                dq5Var22222.g = i12;
                                dq5Var22222.h = z;
                                dq5Var22222.i = z3;
                                dq5Var22222.j = z2;
                                dq5Var22222.k = z4;
                                dq5Var22222.l = i3;
                                dq5Var22222.m = i5;
                                dq5Var22222.n = i7;
                                dq5Var22222.o = i6;
                                dq5Var22222.p = j;
                                dq5Var22222.a = true;
                                dq5Var22222.b = true;
                                eq5Var.k = false;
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
        eq5 eq5Var = this.k;
        boolean z = this.n;
        eq5Var.i = i;
        eq5Var.l = j2;
        eq5Var.j = j;
        eq5Var.s = z;
        if (!eq5Var.b || i != 1) {
            if (!eq5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        dq5 dq5Var = eq5Var.m;
        eq5Var.m = eq5Var.n;
        eq5Var.n = dq5Var;
        dq5Var.b = false;
        dq5Var.a = false;
        eq5Var.h = 0;
        eq5Var.k = true;
    }

    @Override // y14
    public final void d() {
    }
}
