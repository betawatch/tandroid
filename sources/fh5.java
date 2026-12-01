// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fh5 implements kw3 {
    public final i4a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public a7c j;
    public eh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final kn7 d = new kn7(7);
    public final kn7 e = new kn7(8);
    public final kn7 f = new kn7(6);
    public long m = -9223372036854775807L;
    public final m28 o = new m28();

    public fh5(i4a i4aVar, boolean z, boolean z2) {
        this.a = i4aVar;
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
        kn7 kn7Var;
        eh5 eh5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        pw4 pw4Var = this.a.d;
        if (!this.l || this.k.c) {
            kn7 kn7Var2 = this.d;
            kn7Var2.b(i2);
            kn7 kn7Var3 = this.e;
            kn7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = kn7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    sn7 k = kld.k(3, kn7Var2.e, kn7Var2.d);
                    pw4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    kn7Var2.c();
                } else if (kn7Var3.c) {
                    jv4 jv4Var = new jv4(kn7Var3.d, 4, kn7Var3.e);
                    int g = jv4Var.g();
                    int g2 = jv4Var.g();
                    jv4Var.k();
                    this.k.e.append(g, new rn7(g, g2, jv4Var.e()));
                    kn7Var3.c();
                }
            } else if (z8 && kn7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(kn7Var2.d, kn7Var2.e));
                arrayList.add(Arrays.copyOf(kn7Var3.d, kn7Var3.e));
                sn7 k2 = kld.k(3, kn7Var2.e, kn7Var2.d);
                int i6 = k2.s;
                jv4 jv4Var2 = new jv4(kn7Var3.d, 4, kn7Var3.e);
                int g3 = jv4Var2.g();
                int g4 = jv4Var2.g();
                jv4Var2.k();
                i3 = 2;
                rn7 rn7Var = new rn7(g3, g4, jv4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = ul2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                a7c a7cVar = this.j;
                jq4 jq4Var = new jq4();
                jq4Var.a = this.i;
                jq4Var.r = pj7.n("video/mp2t");
                jq4Var.s = pj7.n("video/avc");
                jq4Var.k = format;
                jq4Var.z = k2.e;
                jq4Var.A = k2.f;
                jq4Var.K = new en2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                jq4Var.H = k2.g;
                jq4Var.v = arrayList;
                jq4Var.u = i6;
                nsb.w(jq4Var, a7cVar);
                this.l = true;
                pw4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, rn7Var);
                kn7Var2.c();
                kn7Var3.c();
            }
            kn7Var = this.f;
            if (kn7Var.b(i2)) {
                int m = kld.m(kn7Var.e, kn7Var.d);
                byte[] bArr2 = kn7Var.d;
                m28 m28Var = this.o;
                m28Var.L(m, bArr2);
                m28Var.N(4);
                pw4Var.a(j2, m28Var);
            }
            eh5Var = this.k;
            z2 = this.l;
            if (eh5Var.i != 9) {
                if (eh5Var.c) {
                    dh5 dh5Var = eh5Var.n;
                    dh5 dh5Var2 = eh5Var.m;
                    if (dh5Var.a) {
                        if (dh5Var2.a) {
                            sn7 sn7Var = dh5Var.c;
                            sn7Var.getClass();
                            sn7 sn7Var2 = dh5Var2.c;
                            sn7Var2.getClass();
                            int i10 = sn7Var2.m;
                            if (dh5Var.f == dh5Var2.f) {
                                if (dh5Var.g == dh5Var2.g) {
                                    if (dh5Var.h == dh5Var2.h) {
                                        if (dh5Var.i) {
                                            if (dh5Var2.i) {
                                            }
                                        }
                                        int i11 = dh5Var.d;
                                        int i12 = dh5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = sn7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (dh5Var.m == dh5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (dh5Var.o == dh5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = dh5Var.k;
                                        if (z9 == dh5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (eh5Var.b) {
                    dh5 dh5Var3 = eh5Var.n;
                    z3 = dh5Var3.b && ((i5 = dh5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = eh5Var.s;
                }
                boolean z10 = eh5Var.r;
                i4 = eh5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    eh5Var.r = z5;
                    eh5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                eh5Var.r = z5;
                eh5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && eh5Var.o) {
                long j4 = eh5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = eh5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = eh5Var.p;
                    if (j4 != j5) {
                        eh5Var.a.a(j3, eh5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            eh5Var.p = eh5Var.j;
            eh5Var.q = eh5Var.l;
            eh5Var.r = z;
            eh5Var.o = true;
            if (eh5Var.b) {
            }
            boolean z102 = eh5Var.r;
            i4 = eh5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            eh5Var.r = z5;
            eh5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        kn7Var = this.f;
        if (kn7Var.b(i2)) {
        }
        eh5Var = this.k;
        z2 = this.l;
        if (eh5Var.i != 9) {
        }
        if (z2) {
            long j42 = eh5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = eh5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        eh5Var.p = eh5Var.j;
        eh5Var.q = eh5Var.l;
        eh5Var.r = z;
        eh5Var.o = true;
        if (eh5Var.b) {
        }
        boolean z1022 = eh5Var.r;
        i4 = eh5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        eh5Var.r = z5;
        eh5Var.i = 24;
        if (z5) {
        }
    }

    @Override // kw3
    public final void b(m28 m28Var) {
        int i;
        this.j.getClass();
        String str = jhc.a;
        int i2 = m28Var.b;
        int i3 = m28Var.c;
        byte[] bArr = m28Var.a;
        this.g += m28Var.a();
        this.j.e(m28Var.a(), m28Var);
        while (true) {
            int b = kld.b(bArr, i2, i3, this.h);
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
        eh5 eh5Var = this.k;
        SparseArray sparseArray = eh5Var.e;
        jv4 jv4Var = eh5Var.f;
        if (eh5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = eh5Var.g;
            int length = bArr2.length;
            int i9 = eh5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                eh5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, eh5Var.h, i8);
            int i10 = eh5Var.h + i8;
            eh5Var.h = i10;
            jv4Var.e = eh5Var.g;
            jv4Var.b = 0;
            jv4Var.c = 0;
            jv4Var.a = i10;
            jv4Var.d = 0;
            jv4Var.b();
            if (jv4Var.c(8)) {
                jv4Var.k();
                int f = jv4Var.f(2);
                jv4Var.l(5);
                if (jv4Var.d()) {
                    jv4Var.g();
                    if (jv4Var.d()) {
                        int g = jv4Var.g();
                        if (!eh5Var.c) {
                            eh5Var.k = false;
                            dh5 dh5Var = eh5Var.n;
                            dh5Var.e = g;
                            dh5Var.b = true;
                            return;
                        }
                        if (jv4Var.d()) {
                            int g2 = jv4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                eh5Var.k = false;
                                return;
                            }
                            rn7 rn7Var = (rn7) sparseArray.get(g2);
                            SparseArray sparseArray2 = eh5Var.d;
                            int i11 = rn7Var.a;
                            boolean z5 = rn7Var.b;
                            sn7 sn7Var = (sn7) sparseArray2.get(i11);
                            boolean z6 = sn7Var.j;
                            int i12 = sn7Var.n;
                            int i13 = sn7Var.l;
                            if (z6) {
                                if (!jv4Var.c(2)) {
                                    return;
                                } else {
                                    jv4Var.l(2);
                                }
                            }
                            if (jv4Var.c(i13)) {
                                int f2 = jv4Var.f(i13);
                                if (sn7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!jv4Var.c(1)) {
                                        return;
                                    }
                                    z = jv4Var.e();
                                    if (z) {
                                        if (jv4Var.c(1)) {
                                            z2 = jv4Var.e();
                                            z3 = true;
                                            z4 = eh5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!jv4Var.d()) {
                                                return;
                                            } else {
                                                i3 = jv4Var.g();
                                            }
                                            i4 = sn7Var.m;
                                            if (i4 != 0) {
                                                if (!jv4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = jv4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (jv4Var.d()) {
                                                        i7 = jv4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        dh5 dh5Var2 = eh5Var.n;
                                                        dh5Var2.c = sn7Var;
                                                        dh5Var2.d = f;
                                                        dh5Var2.e = g;
                                                        dh5Var2.f = f2;
                                                        dh5Var2.g = g2;
                                                        dh5Var2.h = z;
                                                        dh5Var2.i = z3;
                                                        dh5Var2.j = z2;
                                                        dh5Var2.k = z4;
                                                        dh5Var2.l = i3;
                                                        dh5Var2.m = i5;
                                                        dh5Var2.n = i7;
                                                        dh5Var2.o = i6;
                                                        dh5Var2.p = h;
                                                        dh5Var2.a = true;
                                                        dh5Var2.b = true;
                                                        eh5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !sn7Var.o) {
                                                    if (jv4Var.d()) {
                                                        int h2 = jv4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            dh5 dh5Var22 = eh5Var.n;
                                                            dh5Var22.c = sn7Var;
                                                            dh5Var22.d = f;
                                                            dh5Var22.e = g;
                                                            dh5Var22.f = f2;
                                                            dh5Var22.g = g2;
                                                            dh5Var22.h = z;
                                                            dh5Var22.i = z3;
                                                            dh5Var22.j = z2;
                                                            dh5Var22.k = z4;
                                                            dh5Var22.l = i3;
                                                            dh5Var22.m = i5;
                                                            dh5Var22.n = i7;
                                                            dh5Var22.o = i6;
                                                            dh5Var22.p = h;
                                                            dh5Var22.a = true;
                                                            dh5Var22.b = true;
                                                            eh5Var.k = false;
                                                        }
                                                        if (jv4Var.d()) {
                                                            h = jv4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            dh5 dh5Var222 = eh5Var.n;
                                                            dh5Var222.c = sn7Var;
                                                            dh5Var222.d = f;
                                                            dh5Var222.e = g;
                                                            dh5Var222.f = f2;
                                                            dh5Var222.g = g2;
                                                            dh5Var222.h = z;
                                                            dh5Var222.i = z3;
                                                            dh5Var222.j = z2;
                                                            dh5Var222.k = z4;
                                                            dh5Var222.l = i3;
                                                            dh5Var222.m = i5;
                                                            dh5Var222.n = i7;
                                                            dh5Var222.o = i6;
                                                            dh5Var222.p = h;
                                                            dh5Var222.a = true;
                                                            dh5Var222.b = true;
                                                            eh5Var.k = false;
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
                                            dh5 dh5Var2222 = eh5Var.n;
                                            dh5Var2222.c = sn7Var;
                                            dh5Var2222.d = f;
                                            dh5Var2222.e = g;
                                            dh5Var2222.f = f2;
                                            dh5Var2222.g = g2;
                                            dh5Var2222.h = z;
                                            dh5Var2222.i = z3;
                                            dh5Var2222.j = z2;
                                            dh5Var2222.k = z4;
                                            dh5Var2222.l = i3;
                                            dh5Var2222.m = i5;
                                            dh5Var2222.n = i7;
                                            dh5Var2222.o = i6;
                                            dh5Var2222.p = h;
                                            dh5Var2222.a = true;
                                            dh5Var2222.b = true;
                                            eh5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (eh5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = sn7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                dh5 dh5Var22222 = eh5Var.n;
                                dh5Var22222.c = sn7Var;
                                dh5Var22222.d = f;
                                dh5Var22222.e = g;
                                dh5Var22222.f = f2;
                                dh5Var22222.g = g2;
                                dh5Var22222.h = z;
                                dh5Var22222.i = z3;
                                dh5Var22222.j = z2;
                                dh5Var22222.k = z4;
                                dh5Var22222.l = i3;
                                dh5Var22222.m = i5;
                                dh5Var22222.n = i7;
                                dh5Var22222.o = i6;
                                dh5Var22222.p = h;
                                dh5Var22222.a = true;
                                dh5Var22222.b = true;
                                eh5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // kw3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        kld.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        eh5 eh5Var = this.k;
        if (eh5Var != null) {
            eh5Var.k = false;
            eh5Var.o = false;
            dh5 dh5Var = eh5Var.n;
            dh5Var.b = false;
            dh5Var.a = false;
        }
    }

    @Override // kw3
    public final void f() {
        this.j.getClass();
        String str = jhc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // kw3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // kw3
    public final void h(n94 n94Var, nbc nbcVar) {
        nbcVar.a();
        nbcVar.b();
        this.i = nbcVar.e;
        nbcVar.b();
        a7c c0 = n94Var.c0(nbcVar.d, 2);
        this.j = c0;
        this.k = new eh5(c0, this.b, this.c);
        this.a.b(n94Var, nbcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        eh5 eh5Var = this.k;
        boolean z = this.n;
        eh5Var.i = i;
        eh5Var.l = j2;
        eh5Var.j = j;
        eh5Var.s = z;
        if (!eh5Var.b || i != 1) {
            if (!eh5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        dh5 dh5Var = eh5Var.m;
        eh5Var.m = eh5Var.n;
        eh5Var.n = dh5Var;
        dh5Var.b = false;
        dh5Var.a = false;
        eh5Var.h = 0;
        eh5Var.k = true;
    }

    @Override // kw3
    public final void e() {
    }
}
