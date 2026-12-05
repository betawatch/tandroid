// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ii5 implements fx3 {
    public final h6a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public j9c j;
    public hi5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final lo7 d = new lo7(7);
    public final lo7 e = new lo7(8);
    public final lo7 f = new lo7(6);
    public long m = -9223372036854775807L;
    public final l48 o = new l48();

    public ii5(h6a h6aVar, boolean z, boolean z2) {
        this.a = h6aVar;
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
        lo7 lo7Var;
        hi5 hi5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        sx4 sx4Var = this.a.d;
        if (!this.l || this.k.c) {
            lo7 lo7Var2 = this.d;
            lo7Var2.b(i2);
            lo7 lo7Var3 = this.e;
            lo7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = lo7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    to7 k = aod.k(3, lo7Var2.e, lo7Var2.d);
                    sx4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    lo7Var2.c();
                } else if (lo7Var3.c) {
                    lw4 lw4Var = new lw4(lo7Var3.d, 4, lo7Var3.e);
                    int g = lw4Var.g();
                    int g2 = lw4Var.g();
                    lw4Var.k();
                    this.k.e.append(g, new so7(g, g2, lw4Var.e()));
                    lo7Var3.c();
                }
            } else if (z8 && lo7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(lo7Var2.d, lo7Var2.e));
                arrayList.add(Arrays.copyOf(lo7Var3.d, lo7Var3.e));
                to7 k2 = aod.k(3, lo7Var2.e, lo7Var2.d);
                int i6 = k2.s;
                lw4 lw4Var2 = new lw4(lo7Var3.d, 4, lo7Var3.e);
                int g3 = lw4Var2.g();
                int g4 = lw4Var2.g();
                lw4Var2.k();
                i3 = 2;
                so7 so7Var = new so7(g3, g4, lw4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = im2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                j9c j9cVar = this.j;
                lr4 lr4Var = new lr4();
                lr4Var.a = this.i;
                lr4Var.r = uk7.n("video/mp2t");
                lr4Var.s = uk7.n("video/avc");
                lr4Var.k = format;
                lr4Var.z = k2.e;
                lr4Var.A = k2.f;
                lr4Var.K = new sn2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                lr4Var.H = k2.g;
                lr4Var.v = arrayList;
                lr4Var.u = i6;
                wub.w(lr4Var, j9cVar);
                this.l = true;
                sx4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, so7Var);
                lo7Var2.c();
                lo7Var3.c();
            }
            lo7Var = this.f;
            if (lo7Var.b(i2)) {
                int m = aod.m(lo7Var.e, lo7Var.d);
                byte[] bArr2 = lo7Var.d;
                l48 l48Var = this.o;
                l48Var.L(m, bArr2);
                l48Var.N(4);
                sx4Var.a(j2, l48Var);
            }
            hi5Var = this.k;
            z2 = this.l;
            if (hi5Var.i != 9) {
                if (hi5Var.c) {
                    gi5 gi5Var = hi5Var.n;
                    gi5 gi5Var2 = hi5Var.m;
                    if (gi5Var.a) {
                        if (gi5Var2.a) {
                            to7 to7Var = gi5Var.c;
                            to7Var.getClass();
                            to7 to7Var2 = gi5Var2.c;
                            to7Var2.getClass();
                            int i10 = to7Var2.m;
                            if (gi5Var.f == gi5Var2.f) {
                                if (gi5Var.g == gi5Var2.g) {
                                    if (gi5Var.h == gi5Var2.h) {
                                        if (gi5Var.i) {
                                            if (gi5Var2.i) {
                                            }
                                        }
                                        int i11 = gi5Var.d;
                                        int i12 = gi5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = to7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (gi5Var.m == gi5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (gi5Var.o == gi5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = gi5Var.k;
                                        if (z9 == gi5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (hi5Var.b) {
                    gi5 gi5Var3 = hi5Var.n;
                    z3 = gi5Var3.b && ((i5 = gi5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = hi5Var.s;
                }
                boolean z10 = hi5Var.r;
                i4 = hi5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    hi5Var.r = z5;
                    hi5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                hi5Var.r = z5;
                hi5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && hi5Var.o) {
                long j4 = hi5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = hi5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = hi5Var.p;
                    if (j4 != j5) {
                        hi5Var.a.a(j3, hi5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            hi5Var.p = hi5Var.j;
            hi5Var.q = hi5Var.l;
            hi5Var.r = z;
            hi5Var.o = true;
            if (hi5Var.b) {
            }
            boolean z102 = hi5Var.r;
            i4 = hi5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            hi5Var.r = z5;
            hi5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        lo7Var = this.f;
        if (lo7Var.b(i2)) {
        }
        hi5Var = this.k;
        z2 = this.l;
        if (hi5Var.i != 9) {
        }
        if (z2) {
            long j42 = hi5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = hi5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        hi5Var.p = hi5Var.j;
        hi5Var.q = hi5Var.l;
        hi5Var.r = z;
        hi5Var.o = true;
        if (hi5Var.b) {
        }
        boolean z1022 = hi5Var.r;
        i4 = hi5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        hi5Var.r = z5;
        hi5Var.i = 24;
        if (z5) {
        }
    }

    @Override // fx3
    public final void b(l48 l48Var) {
        int i;
        this.j.getClass();
        String str = wjc.a;
        int i2 = l48Var.b;
        int i3 = l48Var.c;
        byte[] bArr = l48Var.a;
        this.g += l48Var.a();
        this.j.e(l48Var.a(), l48Var);
        while (true) {
            int b = aod.b(bArr, i2, i3, this.h);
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
        hi5 hi5Var = this.k;
        SparseArray sparseArray = hi5Var.e;
        lw4 lw4Var = hi5Var.f;
        if (hi5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = hi5Var.g;
            int length = bArr2.length;
            int i9 = hi5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                hi5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, hi5Var.h, i8);
            int i10 = hi5Var.h + i8;
            hi5Var.h = i10;
            lw4Var.e = hi5Var.g;
            lw4Var.b = 0;
            lw4Var.c = 0;
            lw4Var.a = i10;
            lw4Var.d = 0;
            lw4Var.b();
            if (lw4Var.c(8)) {
                lw4Var.k();
                int f = lw4Var.f(2);
                lw4Var.l(5);
                if (lw4Var.d()) {
                    lw4Var.g();
                    if (lw4Var.d()) {
                        int g = lw4Var.g();
                        if (!hi5Var.c) {
                            hi5Var.k = false;
                            gi5 gi5Var = hi5Var.n;
                            gi5Var.e = g;
                            gi5Var.b = true;
                            return;
                        }
                        if (lw4Var.d()) {
                            int g2 = lw4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                hi5Var.k = false;
                                return;
                            }
                            so7 so7Var = (so7) sparseArray.get(g2);
                            SparseArray sparseArray2 = hi5Var.d;
                            int i11 = so7Var.a;
                            boolean z5 = so7Var.b;
                            to7 to7Var = (to7) sparseArray2.get(i11);
                            boolean z6 = to7Var.j;
                            int i12 = to7Var.n;
                            int i13 = to7Var.l;
                            if (z6) {
                                if (!lw4Var.c(2)) {
                                    return;
                                } else {
                                    lw4Var.l(2);
                                }
                            }
                            if (lw4Var.c(i13)) {
                                int f2 = lw4Var.f(i13);
                                if (to7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!lw4Var.c(1)) {
                                        return;
                                    }
                                    z = lw4Var.e();
                                    if (z) {
                                        if (lw4Var.c(1)) {
                                            z2 = lw4Var.e();
                                            z3 = true;
                                            z4 = hi5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!lw4Var.d()) {
                                                return;
                                            } else {
                                                i3 = lw4Var.g();
                                            }
                                            i4 = to7Var.m;
                                            if (i4 != 0) {
                                                if (!lw4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = lw4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (lw4Var.d()) {
                                                        i7 = lw4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        gi5 gi5Var2 = hi5Var.n;
                                                        gi5Var2.c = to7Var;
                                                        gi5Var2.d = f;
                                                        gi5Var2.e = g;
                                                        gi5Var2.f = f2;
                                                        gi5Var2.g = g2;
                                                        gi5Var2.h = z;
                                                        gi5Var2.i = z3;
                                                        gi5Var2.j = z2;
                                                        gi5Var2.k = z4;
                                                        gi5Var2.l = i3;
                                                        gi5Var2.m = i5;
                                                        gi5Var2.n = i7;
                                                        gi5Var2.o = i6;
                                                        gi5Var2.p = h;
                                                        gi5Var2.a = true;
                                                        gi5Var2.b = true;
                                                        hi5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !to7Var.o) {
                                                    if (lw4Var.d()) {
                                                        int h2 = lw4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            gi5 gi5Var22 = hi5Var.n;
                                                            gi5Var22.c = to7Var;
                                                            gi5Var22.d = f;
                                                            gi5Var22.e = g;
                                                            gi5Var22.f = f2;
                                                            gi5Var22.g = g2;
                                                            gi5Var22.h = z;
                                                            gi5Var22.i = z3;
                                                            gi5Var22.j = z2;
                                                            gi5Var22.k = z4;
                                                            gi5Var22.l = i3;
                                                            gi5Var22.m = i5;
                                                            gi5Var22.n = i7;
                                                            gi5Var22.o = i6;
                                                            gi5Var22.p = h;
                                                            gi5Var22.a = true;
                                                            gi5Var22.b = true;
                                                            hi5Var.k = false;
                                                        }
                                                        if (lw4Var.d()) {
                                                            h = lw4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            gi5 gi5Var222 = hi5Var.n;
                                                            gi5Var222.c = to7Var;
                                                            gi5Var222.d = f;
                                                            gi5Var222.e = g;
                                                            gi5Var222.f = f2;
                                                            gi5Var222.g = g2;
                                                            gi5Var222.h = z;
                                                            gi5Var222.i = z3;
                                                            gi5Var222.j = z2;
                                                            gi5Var222.k = z4;
                                                            gi5Var222.l = i3;
                                                            gi5Var222.m = i5;
                                                            gi5Var222.n = i7;
                                                            gi5Var222.o = i6;
                                                            gi5Var222.p = h;
                                                            gi5Var222.a = true;
                                                            gi5Var222.b = true;
                                                            hi5Var.k = false;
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
                                            gi5 gi5Var2222 = hi5Var.n;
                                            gi5Var2222.c = to7Var;
                                            gi5Var2222.d = f;
                                            gi5Var2222.e = g;
                                            gi5Var2222.f = f2;
                                            gi5Var2222.g = g2;
                                            gi5Var2222.h = z;
                                            gi5Var2222.i = z3;
                                            gi5Var2222.j = z2;
                                            gi5Var2222.k = z4;
                                            gi5Var2222.l = i3;
                                            gi5Var2222.m = i5;
                                            gi5Var2222.n = i7;
                                            gi5Var2222.o = i6;
                                            gi5Var2222.p = h;
                                            gi5Var2222.a = true;
                                            gi5Var2222.b = true;
                                            hi5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (hi5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = to7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                gi5 gi5Var22222 = hi5Var.n;
                                gi5Var22222.c = to7Var;
                                gi5Var22222.d = f;
                                gi5Var22222.e = g;
                                gi5Var22222.f = f2;
                                gi5Var22222.g = g2;
                                gi5Var22222.h = z;
                                gi5Var22222.i = z3;
                                gi5Var22222.j = z2;
                                gi5Var22222.k = z4;
                                gi5Var22222.l = i3;
                                gi5Var22222.m = i5;
                                gi5Var22222.n = i7;
                                gi5Var22222.o = i6;
                                gi5Var22222.p = h;
                                gi5Var22222.a = true;
                                gi5Var22222.b = true;
                                hi5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // fx3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        aod.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        hi5 hi5Var = this.k;
        if (hi5Var != null) {
            hi5Var.k = false;
            hi5Var.o = false;
            gi5 gi5Var = hi5Var.n;
            gi5Var.b = false;
            gi5Var.a = false;
        }
    }

    @Override // fx3
    public final void f() {
        this.j.getClass();
        String str = wjc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // fx3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // fx3
    public final void h(ga4 ga4Var, ydc ydcVar) {
        ydcVar.a();
        ydcVar.b();
        this.i = ydcVar.e;
        ydcVar.b();
        j9c e0 = ga4Var.e0(ydcVar.d, 2);
        this.j = e0;
        this.k = new hi5(e0, this.b, this.c);
        this.a.b(ga4Var, ydcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        hi5 hi5Var = this.k;
        boolean z = this.n;
        hi5Var.i = i;
        hi5Var.l = j2;
        hi5Var.j = j;
        hi5Var.s = z;
        if (!hi5Var.b || i != 1) {
            if (!hi5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        gi5 gi5Var = hi5Var.m;
        hi5Var.m = hi5Var.n;
        hi5Var.n = gi5Var;
        gi5Var.b = false;
        gi5Var.a = false;
        hi5Var.h = 0;
        hi5Var.k = true;
    }

    @Override // fx3
    public final void e() {
    }
}
