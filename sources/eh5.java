// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class eh5 implements jw3 {
    public final j4a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public c7c j;
    public dh5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final kn7 d = new kn7(7);
    public final kn7 e = new kn7(8);
    public final kn7 f = new kn7(6);
    public long m = -9223372036854775807L;
    public final n28 o = new n28();

    public eh5(j4a j4aVar, boolean z, boolean z2) {
        this.a = j4aVar;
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
        dh5 dh5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        ow4 ow4Var = this.a.d;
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
                    sn7 k = lld.k(3, kn7Var2.e, kn7Var2.d);
                    ow4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    kn7Var2.c();
                } else if (kn7Var3.c) {
                    iv4 iv4Var = new iv4(kn7Var3.d, 4, kn7Var3.e);
                    int g = iv4Var.g();
                    int g2 = iv4Var.g();
                    iv4Var.k();
                    this.k.e.append(g, new rn7(g, g2, iv4Var.e()));
                    kn7Var3.c();
                }
            } else if (z8 && kn7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(kn7Var2.d, kn7Var2.e));
                arrayList.add(Arrays.copyOf(kn7Var3.d, kn7Var3.e));
                sn7 k2 = lld.k(3, kn7Var2.e, kn7Var2.d);
                int i6 = k2.s;
                iv4 iv4Var2 = new iv4(kn7Var3.d, 4, kn7Var3.e);
                int g3 = iv4Var2.g();
                int g4 = iv4Var2.g();
                iv4Var2.k();
                i3 = 2;
                rn7 rn7Var = new rn7(g3, g4, iv4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = ul2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                c7c c7cVar = this.j;
                iq4 iq4Var = new iq4();
                iq4Var.a = this.i;
                iq4Var.r = pj7.n("video/mp2t");
                iq4Var.s = pj7.n("video/avc");
                iq4Var.k = format;
                iq4Var.z = k2.e;
                iq4Var.A = k2.f;
                iq4Var.K = new en2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                iq4Var.H = k2.g;
                iq4Var.v = arrayList;
                iq4Var.u = i6;
                psb.w(iq4Var, c7cVar);
                this.l = true;
                ow4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, rn7Var);
                kn7Var2.c();
                kn7Var3.c();
            }
            kn7Var = this.f;
            if (kn7Var.b(i2)) {
                int m = lld.m(kn7Var.e, kn7Var.d);
                byte[] bArr2 = kn7Var.d;
                n28 n28Var = this.o;
                n28Var.L(m, bArr2);
                n28Var.N(4);
                ow4Var.a(j2, n28Var);
            }
            dh5Var = this.k;
            z2 = this.l;
            if (dh5Var.i != 9) {
                if (dh5Var.c) {
                    ch5 ch5Var = dh5Var.n;
                    ch5 ch5Var2 = dh5Var.m;
                    if (ch5Var.a) {
                        if (ch5Var2.a) {
                            sn7 sn7Var = ch5Var.c;
                            sn7Var.getClass();
                            sn7 sn7Var2 = ch5Var2.c;
                            sn7Var2.getClass();
                            int i10 = sn7Var2.m;
                            if (ch5Var.f == ch5Var2.f) {
                                if (ch5Var.g == ch5Var2.g) {
                                    if (ch5Var.h == ch5Var2.h) {
                                        if (ch5Var.i) {
                                            if (ch5Var2.i) {
                                            }
                                        }
                                        int i11 = ch5Var.d;
                                        int i12 = ch5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = sn7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (ch5Var.m == ch5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (ch5Var.o == ch5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = ch5Var.k;
                                        if (z9 == ch5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (dh5Var.b) {
                    ch5 ch5Var3 = dh5Var.n;
                    z3 = ch5Var3.b && ((i5 = ch5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = dh5Var.s;
                }
                boolean z10 = dh5Var.r;
                i4 = dh5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    dh5Var.r = z5;
                    dh5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                dh5Var.r = z5;
                dh5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && dh5Var.o) {
                long j4 = dh5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = dh5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = dh5Var.p;
                    if (j4 != j5) {
                        dh5Var.a.a(j3, dh5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            dh5Var.p = dh5Var.j;
            dh5Var.q = dh5Var.l;
            dh5Var.r = z;
            dh5Var.o = true;
            if (dh5Var.b) {
            }
            boolean z102 = dh5Var.r;
            i4 = dh5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            dh5Var.r = z5;
            dh5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        kn7Var = this.f;
        if (kn7Var.b(i2)) {
        }
        dh5Var = this.k;
        z2 = this.l;
        if (dh5Var.i != 9) {
        }
        if (z2) {
            long j42 = dh5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = dh5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        dh5Var.p = dh5Var.j;
        dh5Var.q = dh5Var.l;
        dh5Var.r = z;
        dh5Var.o = true;
        if (dh5Var.b) {
        }
        boolean z1022 = dh5Var.r;
        i4 = dh5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        dh5Var.r = z5;
        dh5Var.i = 24;
        if (z5) {
        }
    }

    @Override // jw3
    public final void b(n28 n28Var) {
        int i;
        this.j.getClass();
        String str = mhc.a;
        int i2 = n28Var.b;
        int i3 = n28Var.c;
        byte[] bArr = n28Var.a;
        this.g += n28Var.a();
        this.j.e(n28Var.a(), n28Var);
        while (true) {
            int b = lld.b(bArr, i2, i3, this.h);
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
        dh5 dh5Var = this.k;
        SparseArray sparseArray = dh5Var.e;
        iv4 iv4Var = dh5Var.f;
        if (dh5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = dh5Var.g;
            int length = bArr2.length;
            int i9 = dh5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                dh5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, dh5Var.h, i8);
            int i10 = dh5Var.h + i8;
            dh5Var.h = i10;
            iv4Var.e = dh5Var.g;
            iv4Var.b = 0;
            iv4Var.c = 0;
            iv4Var.a = i10;
            iv4Var.d = 0;
            iv4Var.b();
            if (iv4Var.c(8)) {
                iv4Var.k();
                int f = iv4Var.f(2);
                iv4Var.l(5);
                if (iv4Var.d()) {
                    iv4Var.g();
                    if (iv4Var.d()) {
                        int g = iv4Var.g();
                        if (!dh5Var.c) {
                            dh5Var.k = false;
                            ch5 ch5Var = dh5Var.n;
                            ch5Var.e = g;
                            ch5Var.b = true;
                            return;
                        }
                        if (iv4Var.d()) {
                            int g2 = iv4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                dh5Var.k = false;
                                return;
                            }
                            rn7 rn7Var = (rn7) sparseArray.get(g2);
                            SparseArray sparseArray2 = dh5Var.d;
                            int i11 = rn7Var.a;
                            boolean z5 = rn7Var.b;
                            sn7 sn7Var = (sn7) sparseArray2.get(i11);
                            boolean z6 = sn7Var.j;
                            int i12 = sn7Var.n;
                            int i13 = sn7Var.l;
                            if (z6) {
                                if (!iv4Var.c(2)) {
                                    return;
                                } else {
                                    iv4Var.l(2);
                                }
                            }
                            if (iv4Var.c(i13)) {
                                int f2 = iv4Var.f(i13);
                                if (sn7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!iv4Var.c(1)) {
                                        return;
                                    }
                                    z = iv4Var.e();
                                    if (z) {
                                        if (iv4Var.c(1)) {
                                            z2 = iv4Var.e();
                                            z3 = true;
                                            z4 = dh5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!iv4Var.d()) {
                                                return;
                                            } else {
                                                i3 = iv4Var.g();
                                            }
                                            i4 = sn7Var.m;
                                            if (i4 != 0) {
                                                if (!iv4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = iv4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (iv4Var.d()) {
                                                        i7 = iv4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        ch5 ch5Var2 = dh5Var.n;
                                                        ch5Var2.c = sn7Var;
                                                        ch5Var2.d = f;
                                                        ch5Var2.e = g;
                                                        ch5Var2.f = f2;
                                                        ch5Var2.g = g2;
                                                        ch5Var2.h = z;
                                                        ch5Var2.i = z3;
                                                        ch5Var2.j = z2;
                                                        ch5Var2.k = z4;
                                                        ch5Var2.l = i3;
                                                        ch5Var2.m = i5;
                                                        ch5Var2.n = i7;
                                                        ch5Var2.o = i6;
                                                        ch5Var2.p = h;
                                                        ch5Var2.a = true;
                                                        ch5Var2.b = true;
                                                        dh5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !sn7Var.o) {
                                                    if (iv4Var.d()) {
                                                        int h2 = iv4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            ch5 ch5Var22 = dh5Var.n;
                                                            ch5Var22.c = sn7Var;
                                                            ch5Var22.d = f;
                                                            ch5Var22.e = g;
                                                            ch5Var22.f = f2;
                                                            ch5Var22.g = g2;
                                                            ch5Var22.h = z;
                                                            ch5Var22.i = z3;
                                                            ch5Var22.j = z2;
                                                            ch5Var22.k = z4;
                                                            ch5Var22.l = i3;
                                                            ch5Var22.m = i5;
                                                            ch5Var22.n = i7;
                                                            ch5Var22.o = i6;
                                                            ch5Var22.p = h;
                                                            ch5Var22.a = true;
                                                            ch5Var22.b = true;
                                                            dh5Var.k = false;
                                                        }
                                                        if (iv4Var.d()) {
                                                            h = iv4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            ch5 ch5Var222 = dh5Var.n;
                                                            ch5Var222.c = sn7Var;
                                                            ch5Var222.d = f;
                                                            ch5Var222.e = g;
                                                            ch5Var222.f = f2;
                                                            ch5Var222.g = g2;
                                                            ch5Var222.h = z;
                                                            ch5Var222.i = z3;
                                                            ch5Var222.j = z2;
                                                            ch5Var222.k = z4;
                                                            ch5Var222.l = i3;
                                                            ch5Var222.m = i5;
                                                            ch5Var222.n = i7;
                                                            ch5Var222.o = i6;
                                                            ch5Var222.p = h;
                                                            ch5Var222.a = true;
                                                            ch5Var222.b = true;
                                                            dh5Var.k = false;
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
                                            ch5 ch5Var2222 = dh5Var.n;
                                            ch5Var2222.c = sn7Var;
                                            ch5Var2222.d = f;
                                            ch5Var2222.e = g;
                                            ch5Var2222.f = f2;
                                            ch5Var2222.g = g2;
                                            ch5Var2222.h = z;
                                            ch5Var2222.i = z3;
                                            ch5Var2222.j = z2;
                                            ch5Var2222.k = z4;
                                            ch5Var2222.l = i3;
                                            ch5Var2222.m = i5;
                                            ch5Var2222.n = i7;
                                            ch5Var2222.o = i6;
                                            ch5Var2222.p = h;
                                            ch5Var2222.a = true;
                                            ch5Var2222.b = true;
                                            dh5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (dh5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = sn7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                ch5 ch5Var22222 = dh5Var.n;
                                ch5Var22222.c = sn7Var;
                                ch5Var22222.d = f;
                                ch5Var22222.e = g;
                                ch5Var22222.f = f2;
                                ch5Var22222.g = g2;
                                ch5Var22222.h = z;
                                ch5Var22222.i = z3;
                                ch5Var22222.j = z2;
                                ch5Var22222.k = z4;
                                ch5Var22222.l = i3;
                                ch5Var22222.m = i5;
                                ch5Var22222.n = i7;
                                ch5Var22222.o = i6;
                                ch5Var22222.p = h;
                                ch5Var22222.a = true;
                                ch5Var22222.b = true;
                                dh5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // jw3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        lld.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        dh5 dh5Var = this.k;
        if (dh5Var != null) {
            dh5Var.k = false;
            dh5Var.o = false;
            ch5 ch5Var = dh5Var.n;
            ch5Var.b = false;
            ch5Var.a = false;
        }
    }

    @Override // jw3
    public final void f() {
        this.j.getClass();
        String str = mhc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // jw3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // jw3
    public final void h(m94 m94Var, qbc qbcVar) {
        qbcVar.a();
        qbcVar.b();
        this.i = qbcVar.e;
        qbcVar.b();
        c7c c0 = m94Var.c0(qbcVar.d, 2);
        this.j = c0;
        this.k = new dh5(c0, this.b, this.c);
        this.a.b(m94Var, qbcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        dh5 dh5Var = this.k;
        boolean z = this.n;
        dh5Var.i = i;
        dh5Var.l = j2;
        dh5Var.j = j;
        dh5Var.s = z;
        if (!dh5Var.b || i != 1) {
            if (!dh5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        ch5 ch5Var = dh5Var.m;
        dh5Var.m = dh5Var.n;
        dh5Var.n = ch5Var;
        ch5Var.b = false;
        ch5Var.a = false;
        dh5Var.h = 0;
        dh5Var.k = true;
    }

    @Override // jw3
    public final void e() {
    }
}
