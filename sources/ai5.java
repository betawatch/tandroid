// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ai5 implements ex3 {
    public final z4a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public v7c j;
    public zh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final ao7 d = new ao7(7);
    public final ao7 e = new ao7(8);
    public final ao7 f = new ao7(6);
    public long m = -9223372036854775807L;
    public final d38 o = new d38();

    public ai5(z4a z4aVar, boolean z, boolean z2) {
        this.a = z4aVar;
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
        ao7 ao7Var;
        zh5 zh5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        kx4 kx4Var = this.a.d;
        if (!this.l || this.k.c) {
            ao7 ao7Var2 = this.d;
            ao7Var2.b(i2);
            ao7 ao7Var3 = this.e;
            ao7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = ao7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    io7 k = kmd.k(3, ao7Var2.e, ao7Var2.d);
                    kx4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    ao7Var2.c();
                } else if (ao7Var3.c) {
                    dw4 dw4Var = new dw4(ao7Var3.d, 4, ao7Var3.e);
                    int g = dw4Var.g();
                    int g2 = dw4Var.g();
                    dw4Var.k();
                    this.k.e.append(g, new ho7(g, g2, dw4Var.e()));
                    ao7Var3.c();
                }
            } else if (z8 && ao7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(ao7Var2.d, ao7Var2.e));
                arrayList.add(Arrays.copyOf(ao7Var3.d, ao7Var3.e));
                io7 k2 = kmd.k(3, ao7Var2.e, ao7Var2.d);
                int i6 = k2.s;
                dw4 dw4Var2 = new dw4(ao7Var3.d, 4, ao7Var3.e);
                int g3 = dw4Var2.g();
                int g4 = dw4Var2.g();
                dw4Var2.k();
                i3 = 2;
                ho7 ho7Var = new ho7(g3, g4, dw4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = jm2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                v7c v7cVar = this.j;
                dr4 dr4Var = new dr4();
                dr4Var.a = this.i;
                dr4Var.r = jk7.n("video/mp2t");
                dr4Var.s = jk7.n("video/avc");
                dr4Var.k = format;
                dr4Var.z = k2.e;
                dr4Var.A = k2.f;
                dr4Var.K = new tn2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                dr4Var.H = k2.g;
                dr4Var.v = arrayList;
                dr4Var.u = i6;
                zzb.v(dr4Var, v7cVar);
                this.l = true;
                kx4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, ho7Var);
                ao7Var2.c();
                ao7Var3.c();
            }
            ao7Var = this.f;
            if (ao7Var.b(i2)) {
                int m = kmd.m(ao7Var.e, ao7Var.d);
                byte[] bArr2 = ao7Var.d;
                d38 d38Var = this.o;
                d38Var.L(m, bArr2);
                d38Var.N(4);
                kx4Var.a(j2, d38Var);
            }
            zh5Var = this.k;
            z2 = this.l;
            if (zh5Var.i != 9) {
                if (zh5Var.c) {
                    yh5 yh5Var = zh5Var.n;
                    yh5 yh5Var2 = zh5Var.m;
                    if (yh5Var.a) {
                        if (yh5Var2.a) {
                            io7 io7Var = yh5Var.c;
                            io7Var.getClass();
                            io7 io7Var2 = yh5Var2.c;
                            io7Var2.getClass();
                            int i10 = io7Var2.m;
                            if (yh5Var.f == yh5Var2.f) {
                                if (yh5Var.g == yh5Var2.g) {
                                    if (yh5Var.h == yh5Var2.h) {
                                        if (yh5Var.i) {
                                            if (yh5Var2.i) {
                                            }
                                        }
                                        int i11 = yh5Var.d;
                                        int i12 = yh5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = io7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (yh5Var.m == yh5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (yh5Var.o == yh5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = yh5Var.k;
                                        if (z9 == yh5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (zh5Var.b) {
                    yh5 yh5Var3 = zh5Var.n;
                    z3 = yh5Var3.b && ((i5 = yh5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = zh5Var.s;
                }
                boolean z10 = zh5Var.r;
                i4 = zh5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    zh5Var.r = z5;
                    zh5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                zh5Var.r = z5;
                zh5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && zh5Var.o) {
                long j4 = zh5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = zh5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = zh5Var.p;
                    if (j4 != j5) {
                        zh5Var.a.a(j3, zh5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            zh5Var.p = zh5Var.j;
            zh5Var.q = zh5Var.l;
            zh5Var.r = z;
            zh5Var.o = true;
            if (zh5Var.b) {
            }
            boolean z102 = zh5Var.r;
            i4 = zh5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            zh5Var.r = z5;
            zh5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        ao7Var = this.f;
        if (ao7Var.b(i2)) {
        }
        zh5Var = this.k;
        z2 = this.l;
        if (zh5Var.i != 9) {
        }
        if (z2) {
            long j42 = zh5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = zh5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        zh5Var.p = zh5Var.j;
        zh5Var.q = zh5Var.l;
        zh5Var.r = z;
        zh5Var.o = true;
        if (zh5Var.b) {
        }
        boolean z1022 = zh5Var.r;
        i4 = zh5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        zh5Var.r = z5;
        zh5Var.i = 24;
        if (z5) {
        }
    }

    @Override // ex3
    public final void b(d38 d38Var) {
        int i;
        this.j.getClass();
        String str = hic.a;
        int i2 = d38Var.b;
        int i3 = d38Var.c;
        byte[] bArr = d38Var.a;
        this.g += d38Var.a();
        this.j.e(d38Var.a(), d38Var);
        while (true) {
            int b = kmd.b(bArr, i2, i3, this.h);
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
        zh5 zh5Var = this.k;
        SparseArray sparseArray = zh5Var.e;
        dw4 dw4Var = zh5Var.f;
        if (zh5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = zh5Var.g;
            int length = bArr2.length;
            int i9 = zh5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                zh5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, zh5Var.h, i8);
            int i10 = zh5Var.h + i8;
            zh5Var.h = i10;
            dw4Var.e = zh5Var.g;
            dw4Var.b = 0;
            dw4Var.c = 0;
            dw4Var.a = i10;
            dw4Var.d = 0;
            dw4Var.b();
            if (dw4Var.c(8)) {
                dw4Var.k();
                int f = dw4Var.f(2);
                dw4Var.l(5);
                if (dw4Var.d()) {
                    dw4Var.g();
                    if (dw4Var.d()) {
                        int g = dw4Var.g();
                        if (!zh5Var.c) {
                            zh5Var.k = false;
                            yh5 yh5Var = zh5Var.n;
                            yh5Var.e = g;
                            yh5Var.b = true;
                            return;
                        }
                        if (dw4Var.d()) {
                            int g2 = dw4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                zh5Var.k = false;
                                return;
                            }
                            ho7 ho7Var = (ho7) sparseArray.get(g2);
                            SparseArray sparseArray2 = zh5Var.d;
                            int i11 = ho7Var.a;
                            boolean z5 = ho7Var.b;
                            io7 io7Var = (io7) sparseArray2.get(i11);
                            boolean z6 = io7Var.j;
                            int i12 = io7Var.n;
                            int i13 = io7Var.l;
                            if (z6) {
                                if (!dw4Var.c(2)) {
                                    return;
                                } else {
                                    dw4Var.l(2);
                                }
                            }
                            if (dw4Var.c(i13)) {
                                int f2 = dw4Var.f(i13);
                                if (io7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!dw4Var.c(1)) {
                                        return;
                                    }
                                    z = dw4Var.e();
                                    if (z) {
                                        if (dw4Var.c(1)) {
                                            z2 = dw4Var.e();
                                            z3 = true;
                                            z4 = zh5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!dw4Var.d()) {
                                                return;
                                            } else {
                                                i3 = dw4Var.g();
                                            }
                                            i4 = io7Var.m;
                                            if (i4 != 0) {
                                                if (!dw4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = dw4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (dw4Var.d()) {
                                                        i7 = dw4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        yh5 yh5Var2 = zh5Var.n;
                                                        yh5Var2.c = io7Var;
                                                        yh5Var2.d = f;
                                                        yh5Var2.e = g;
                                                        yh5Var2.f = f2;
                                                        yh5Var2.g = g2;
                                                        yh5Var2.h = z;
                                                        yh5Var2.i = z3;
                                                        yh5Var2.j = z2;
                                                        yh5Var2.k = z4;
                                                        yh5Var2.l = i3;
                                                        yh5Var2.m = i5;
                                                        yh5Var2.n = i7;
                                                        yh5Var2.o = i6;
                                                        yh5Var2.p = h;
                                                        yh5Var2.a = true;
                                                        yh5Var2.b = true;
                                                        zh5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !io7Var.o) {
                                                    if (dw4Var.d()) {
                                                        int h2 = dw4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            yh5 yh5Var22 = zh5Var.n;
                                                            yh5Var22.c = io7Var;
                                                            yh5Var22.d = f;
                                                            yh5Var22.e = g;
                                                            yh5Var22.f = f2;
                                                            yh5Var22.g = g2;
                                                            yh5Var22.h = z;
                                                            yh5Var22.i = z3;
                                                            yh5Var22.j = z2;
                                                            yh5Var22.k = z4;
                                                            yh5Var22.l = i3;
                                                            yh5Var22.m = i5;
                                                            yh5Var22.n = i7;
                                                            yh5Var22.o = i6;
                                                            yh5Var22.p = h;
                                                            yh5Var22.a = true;
                                                            yh5Var22.b = true;
                                                            zh5Var.k = false;
                                                        }
                                                        if (dw4Var.d()) {
                                                            h = dw4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            yh5 yh5Var222 = zh5Var.n;
                                                            yh5Var222.c = io7Var;
                                                            yh5Var222.d = f;
                                                            yh5Var222.e = g;
                                                            yh5Var222.f = f2;
                                                            yh5Var222.g = g2;
                                                            yh5Var222.h = z;
                                                            yh5Var222.i = z3;
                                                            yh5Var222.j = z2;
                                                            yh5Var222.k = z4;
                                                            yh5Var222.l = i3;
                                                            yh5Var222.m = i5;
                                                            yh5Var222.n = i7;
                                                            yh5Var222.o = i6;
                                                            yh5Var222.p = h;
                                                            yh5Var222.a = true;
                                                            yh5Var222.b = true;
                                                            zh5Var.k = false;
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
                                            yh5 yh5Var2222 = zh5Var.n;
                                            yh5Var2222.c = io7Var;
                                            yh5Var2222.d = f;
                                            yh5Var2222.e = g;
                                            yh5Var2222.f = f2;
                                            yh5Var2222.g = g2;
                                            yh5Var2222.h = z;
                                            yh5Var2222.i = z3;
                                            yh5Var2222.j = z2;
                                            yh5Var2222.k = z4;
                                            yh5Var2222.l = i3;
                                            yh5Var2222.m = i5;
                                            yh5Var2222.n = i7;
                                            yh5Var2222.o = i6;
                                            yh5Var2222.p = h;
                                            yh5Var2222.a = true;
                                            yh5Var2222.b = true;
                                            zh5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (zh5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = io7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                yh5 yh5Var22222 = zh5Var.n;
                                yh5Var22222.c = io7Var;
                                yh5Var22222.d = f;
                                yh5Var22222.e = g;
                                yh5Var22222.f = f2;
                                yh5Var22222.g = g2;
                                yh5Var22222.h = z;
                                yh5Var22222.i = z3;
                                yh5Var22222.j = z2;
                                yh5Var22222.k = z4;
                                yh5Var22222.l = i3;
                                yh5Var22222.m = i5;
                                yh5Var22222.n = i7;
                                yh5Var22222.o = i6;
                                yh5Var22222.p = h;
                                yh5Var22222.a = true;
                                yh5Var22222.b = true;
                                zh5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // ex3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        kmd.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        zh5 zh5Var = this.k;
        if (zh5Var != null) {
            zh5Var.k = false;
            zh5Var.o = false;
            yh5 yh5Var = zh5Var.n;
            yh5Var.b = false;
            yh5Var.a = false;
        }
    }

    @Override // ex3
    public final void f() {
        this.j.getClass();
        String str = hic.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // ex3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // ex3
    public final void h(ha4 ha4Var, jcc jccVar) {
        jccVar.a();
        jccVar.b();
        this.i = jccVar.e;
        jccVar.b();
        v7c e0 = ha4Var.e0(jccVar.d, 2);
        this.j = e0;
        this.k = new zh5(e0, this.b, this.c);
        this.a.b(ha4Var, jccVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        zh5 zh5Var = this.k;
        boolean z = this.n;
        zh5Var.i = i;
        zh5Var.l = j2;
        zh5Var.j = j;
        zh5Var.s = z;
        if (!zh5Var.b || i != 1) {
            if (!zh5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        yh5 yh5Var = zh5Var.m;
        zh5Var.m = zh5Var.n;
        zh5Var.n = yh5Var;
        yh5Var.b = false;
        yh5Var.a = false;
        zh5Var.h = 0;
        zh5Var.k = true;
    }

    @Override // ex3
    public final void e() {
    }
}
