// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class mq5 implements d24 {
    public final yga a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public llc j;
    public lq5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final ox7 d = new ox7(7);
    public final ox7 e = new ox7(8);
    public final ox7 f = new ox7(6);
    public long m = -9223372036854775807L;
    public final yd8 o = new yd8();

    public mq5(yga ygaVar, boolean z, boolean z2) {
        this.a = ygaVar;
        this.b = z;
        this.c = z2;
    }

    @Override // d24
    public final void a(yd8 yd8Var) {
        int i;
        this.j.getClass();
        String str = swc.a;
        int i2 = yd8Var.b;
        int i3 = yd8Var.c;
        byte[] bArr = yd8Var.a;
        this.g += yd8Var.a();
        this.j.e(yd8Var.a(), yd8Var);
        while (true) {
            int b = b3e.b(bArr, i2, i3, this.h);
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
        ox7 ox7Var;
        lq5 lq5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        w35 w35Var = this.a.d;
        if (!this.l || this.k.c) {
            ox7 ox7Var2 = this.d;
            ox7Var2.b(i2);
            ox7 ox7Var3 = this.e;
            ox7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = ox7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    wx7 k = b3e.k(3, ox7Var2.e, ox7Var2.d);
                    w35Var.o(k.s);
                    this.k.d.append(k.d, k);
                    ox7Var2.c();
                } else if (ox7Var3.c) {
                    q25 q25Var = new q25(ox7Var3.d, 4, ox7Var3.e);
                    int i6 = q25Var.i();
                    int i7 = q25Var.i();
                    q25Var.m();
                    this.k.e.append(i6, new vx7(i6, i7, q25Var.g()));
                    ox7Var3.c();
                }
            } else if (z8 && ox7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(ox7Var2.d, ox7Var2.e));
                arrayList.add(Arrays.copyOf(ox7Var3.d, ox7Var3.e));
                wx7 k2 = b3e.k(3, ox7Var2.e, ox7Var2.d);
                int i8 = k2.s;
                q25 q25Var2 = new q25(ox7Var3.d, 4, ox7Var3.e);
                int i9 = q25Var2.i();
                int i10 = q25Var2.i();
                q25Var2.m();
                i3 = 2;
                vx7 vx7Var = new vx7(i9, i10, q25Var2.g());
                int i11 = k2.a;
                int i12 = k2.b;
                z = false;
                int i13 = k2.c;
                byte[] bArr = gp2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13));
                llc llcVar = this.j;
                fx4 fx4Var = new fx4();
                fx4Var.a = this.i;
                fx4Var.r = lt7.n("video/mp2t");
                fx4Var.s = lt7.n("video/avc");
                fx4Var.k = format;
                fx4Var.z = k2.e;
                fx4Var.A = k2.f;
                fx4Var.K = new rq2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                fx4Var.H = k2.g;
                fx4Var.v = arrayList;
                fx4Var.u = i8;
                bxb.t(fx4Var, llcVar);
                this.l = true;
                w35Var.o(i8);
                this.k.d.append(k2.d, k2);
                this.k.e.append(i9, vx7Var);
                ox7Var2.c();
                ox7Var3.c();
            }
            ox7Var = this.f;
            if (ox7Var.b(i2)) {
                int m = b3e.m(ox7Var.e, ox7Var.d);
                byte[] bArr2 = ox7Var.d;
                yd8 yd8Var = this.o;
                yd8Var.L(m, bArr2);
                yd8Var.N(4);
                w35Var.a(j2, yd8Var);
            }
            lq5Var = this.k;
            z2 = this.l;
            if (lq5Var.i != 9) {
                if (lq5Var.c) {
                    kq5 kq5Var = lq5Var.n;
                    kq5 kq5Var2 = lq5Var.m;
                    if (kq5Var.a) {
                        if (kq5Var2.a) {
                            wx7 wx7Var = kq5Var.c;
                            wx7Var.getClass();
                            wx7 wx7Var2 = kq5Var2.c;
                            wx7Var2.getClass();
                            int i14 = wx7Var2.m;
                            if (kq5Var.f == kq5Var2.f) {
                                if (kq5Var.g == kq5Var2.g) {
                                    if (kq5Var.h == kq5Var2.h) {
                                        if (kq5Var.i) {
                                            if (kq5Var2.i) {
                                            }
                                        }
                                        int i15 = kq5Var.d;
                                        int i16 = kq5Var2.d;
                                        if (i15 != i16) {
                                            if (i15 != 0) {
                                            }
                                        }
                                        int i17 = wx7Var.m;
                                        if (i17 == 0) {
                                            if (i14 == 0) {
                                                if (kq5Var.m == kq5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i17 == 1) {
                                            if (i14 == 1) {
                                                if (kq5Var.o == kq5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = kq5Var.k;
                                        if (z9 == kq5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (lq5Var.b) {
                    kq5 kq5Var3 = lq5Var.n;
                    z3 = kq5Var3.b && ((i5 = kq5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = lq5Var.s;
                }
                boolean z10 = lq5Var.r;
                i4 = lq5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    lq5Var.r = z5;
                    lq5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                lq5Var.r = z5;
                lq5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && lq5Var.o) {
                long j4 = lq5Var.j;
                int i18 = i + ((int) (j - j4));
                j3 = lq5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = lq5Var.p;
                    if (j4 != j5) {
                        lq5Var.a.a(j3, lq5Var.r ? 1 : 0, (int) (j4 - j5), i18, null);
                    }
                }
            }
            lq5Var.p = lq5Var.j;
            lq5Var.q = lq5Var.l;
            lq5Var.r = z;
            lq5Var.o = true;
            if (lq5Var.b) {
            }
            boolean z102 = lq5Var.r;
            i4 = lq5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            lq5Var.r = z5;
            lq5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        ox7Var = this.f;
        if (ox7Var.b(i2)) {
        }
        lq5Var = this.k;
        z2 = this.l;
        if (lq5Var.i != 9) {
        }
        if (z2) {
            long j42 = lq5Var.j;
            int i182 = i + ((int) (j - j42));
            j3 = lq5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        lq5Var.p = lq5Var.j;
        lq5Var.q = lq5Var.l;
        lq5Var.r = z;
        lq5Var.o = true;
        if (lq5Var.b) {
        }
        boolean z1022 = lq5Var.r;
        i4 = lq5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        lq5Var.r = z5;
        lq5Var.i = 24;
        if (z5) {
        }
    }

    @Override // d24
    public final void c() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        b3e.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        lq5 lq5Var = this.k;
        if (lq5Var != null) {
            lq5Var.k = false;
            lq5Var.o = false;
            kq5 kq5Var = lq5Var.n;
            kq5Var.b = false;
            kq5Var.a = false;
        }
    }

    @Override // d24
    public final void e() {
        this.j.getClass();
        String str = swc.a;
        this.a.d.d(0);
        b(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        b(0, 0, this.g, this.m);
    }

    @Override // d24
    public final void f(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // d24
    public final void g(tf4 tf4Var, iqc iqcVar) {
        iqcVar.a();
        iqcVar.b();
        this.i = iqcVar.e;
        iqcVar.b();
        llc m1 = tf4Var.m1(iqcVar.d, 2);
        this.j = m1;
        this.k = new lq5(m1, this.b, this.c);
        this.a.b(tf4Var, iqcVar);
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
        lq5 lq5Var = this.k;
        SparseArray sparseArray = lq5Var.e;
        q25 q25Var = lq5Var.f;
        if (lq5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = lq5Var.g;
            int length = bArr2.length;
            int i9 = lq5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                lq5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, lq5Var.h, i8);
            int i10 = lq5Var.h + i8;
            lq5Var.h = i10;
            q25Var.e = lq5Var.g;
            q25Var.b = 0;
            q25Var.c = 0;
            q25Var.a = i10;
            q25Var.d = 0;
            q25Var.c();
            if (q25Var.d(8)) {
                q25Var.m();
                int h = q25Var.h(2);
                q25Var.n(5);
                if (q25Var.e()) {
                    q25Var.i();
                    if (q25Var.e()) {
                        int i11 = q25Var.i();
                        if (!lq5Var.c) {
                            lq5Var.k = false;
                            kq5 kq5Var = lq5Var.n;
                            kq5Var.e = i11;
                            kq5Var.b = true;
                            return;
                        }
                        if (q25Var.e()) {
                            int i12 = q25Var.i();
                            if (sparseArray.indexOfKey(i12) < 0) {
                                lq5Var.k = false;
                                return;
                            }
                            vx7 vx7Var = (vx7) sparseArray.get(i12);
                            SparseArray sparseArray2 = lq5Var.d;
                            int i13 = vx7Var.a;
                            boolean z5 = vx7Var.b;
                            wx7 wx7Var = (wx7) sparseArray2.get(i13);
                            boolean z6 = wx7Var.j;
                            int i14 = wx7Var.n;
                            int i15 = wx7Var.l;
                            if (z6) {
                                if (!q25Var.d(2)) {
                                    return;
                                } else {
                                    q25Var.n(2);
                                }
                            }
                            if (q25Var.d(i15)) {
                                int h2 = q25Var.h(i15);
                                if (wx7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!q25Var.d(1)) {
                                        return;
                                    }
                                    z = q25Var.g();
                                    if (z) {
                                        if (q25Var.d(1)) {
                                            z2 = q25Var.g();
                                            z3 = true;
                                            z4 = lq5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!q25Var.e()) {
                                                return;
                                            } else {
                                                i3 = q25Var.i();
                                            }
                                            i4 = wx7Var.m;
                                            if (i4 != 0) {
                                                if (!q25Var.d(i14)) {
                                                    return;
                                                }
                                                i5 = q25Var.h(i14);
                                                if (z5 && !z) {
                                                    if (q25Var.e()) {
                                                        i7 = q25Var.j();
                                                        i6 = 0;
                                                        j = 0;
                                                        kq5 kq5Var2 = lq5Var.n;
                                                        kq5Var2.c = wx7Var;
                                                        kq5Var2.d = h;
                                                        kq5Var2.e = i11;
                                                        kq5Var2.f = h2;
                                                        kq5Var2.g = i12;
                                                        kq5Var2.h = z;
                                                        kq5Var2.i = z3;
                                                        kq5Var2.j = z2;
                                                        kq5Var2.k = z4;
                                                        kq5Var2.l = i3;
                                                        kq5Var2.m = i5;
                                                        kq5Var2.n = i7;
                                                        kq5Var2.o = i6;
                                                        kq5Var2.p = j;
                                                        kq5Var2.a = true;
                                                        kq5Var2.b = true;
                                                        lq5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !wx7Var.o) {
                                                    if (q25Var.e()) {
                                                        int j2 = q25Var.j();
                                                        if (!z5 || z) {
                                                            i6 = j2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            j = 0;
                                                            kq5 kq5Var22 = lq5Var.n;
                                                            kq5Var22.c = wx7Var;
                                                            kq5Var22.d = h;
                                                            kq5Var22.e = i11;
                                                            kq5Var22.f = h2;
                                                            kq5Var22.g = i12;
                                                            kq5Var22.h = z;
                                                            kq5Var22.i = z3;
                                                            kq5Var22.j = z2;
                                                            kq5Var22.k = z4;
                                                            kq5Var22.l = i3;
                                                            kq5Var22.m = i5;
                                                            kq5Var22.n = i7;
                                                            kq5Var22.o = i6;
                                                            kq5Var22.p = j;
                                                            kq5Var22.a = true;
                                                            kq5Var22.b = true;
                                                            lq5Var.k = false;
                                                        }
                                                        if (q25Var.e()) {
                                                            j = q25Var.j();
                                                            i7 = 0;
                                                            i6 = j2;
                                                            i5 = 0;
                                                            kq5 kq5Var222 = lq5Var.n;
                                                            kq5Var222.c = wx7Var;
                                                            kq5Var222.d = h;
                                                            kq5Var222.e = i11;
                                                            kq5Var222.f = h2;
                                                            kq5Var222.g = i12;
                                                            kq5Var222.h = z;
                                                            kq5Var222.i = z3;
                                                            kq5Var222.j = z2;
                                                            kq5Var222.k = z4;
                                                            kq5Var222.l = i3;
                                                            kq5Var222.m = i5;
                                                            kq5Var222.n = i7;
                                                            kq5Var222.o = i6;
                                                            kq5Var222.p = j;
                                                            kq5Var222.a = true;
                                                            kq5Var222.b = true;
                                                            lq5Var.k = false;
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
                                            kq5 kq5Var2222 = lq5Var.n;
                                            kq5Var2222.c = wx7Var;
                                            kq5Var2222.d = h;
                                            kq5Var2222.e = i11;
                                            kq5Var2222.f = h2;
                                            kq5Var2222.g = i12;
                                            kq5Var2222.h = z;
                                            kq5Var2222.i = z3;
                                            kq5Var2222.j = z2;
                                            kq5Var2222.k = z4;
                                            kq5Var2222.l = i3;
                                            kq5Var2222.m = i5;
                                            kq5Var2222.n = i7;
                                            kq5Var2222.o = i6;
                                            kq5Var2222.p = j;
                                            kq5Var2222.a = true;
                                            kq5Var2222.b = true;
                                            lq5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (lq5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = wx7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                j = 0;
                                kq5 kq5Var22222 = lq5Var.n;
                                kq5Var22222.c = wx7Var;
                                kq5Var22222.d = h;
                                kq5Var22222.e = i11;
                                kq5Var22222.f = h2;
                                kq5Var22222.g = i12;
                                kq5Var22222.h = z;
                                kq5Var22222.i = z3;
                                kq5Var22222.j = z2;
                                kq5Var22222.k = z4;
                                kq5Var22222.l = i3;
                                kq5Var22222.m = i5;
                                kq5Var22222.n = i7;
                                kq5Var22222.o = i6;
                                kq5Var22222.p = j;
                                kq5Var22222.a = true;
                                kq5Var22222.b = true;
                                lq5Var.k = false;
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
        lq5 lq5Var = this.k;
        boolean z = this.n;
        lq5Var.i = i;
        lq5Var.l = j2;
        lq5Var.j = j;
        lq5Var.s = z;
        if (!lq5Var.b || i != 1) {
            if (!lq5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        kq5 kq5Var = lq5Var.m;
        lq5Var.m = lq5Var.n;
        lq5Var.n = kq5Var;
        kq5Var.b = false;
        kq5Var.a = false;
        lq5Var.h = 0;
        lq5Var.k = true;
    }

    @Override // d24
    public final void d() {
    }
}
