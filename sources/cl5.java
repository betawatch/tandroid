// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cl5 implements dy3 {
    public final kaa a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public wec j;
    public bl5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final pr7 d = new pr7(7);
    public final pr7 e = new pr7(8);
    public final pr7 f = new pr7(6);
    public long m = -9223372036854775807L;
    public final m88 o = new m88();

    public cl5(kaa kaaVar, boolean z, boolean z2) {
        this.a = kaaVar;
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
        pr7 pr7Var;
        bl5 bl5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        xy4 xy4Var = this.a.d;
        if (!this.l || this.k.c) {
            pr7 pr7Var2 = this.d;
            pr7Var2.b(i2);
            pr7 pr7Var3 = this.e;
            pr7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = pr7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    xr7 k = eud.k(3, pr7Var2.e, pr7Var2.d);
                    xy4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    pr7Var2.c();
                } else if (pr7Var3.c) {
                    qx4 qx4Var = new qx4(pr7Var3.d, 4, pr7Var3.e);
                    int g = qx4Var.g();
                    int g2 = qx4Var.g();
                    qx4Var.k();
                    this.k.e.append(g, new wr7(g, g2, qx4Var.e()));
                    pr7Var3.c();
                }
            } else if (z8 && pr7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(pr7Var2.d, pr7Var2.e));
                arrayList.add(Arrays.copyOf(pr7Var3.d, pr7Var3.e));
                xr7 k2 = eud.k(3, pr7Var2.e, pr7Var2.d);
                int i6 = k2.s;
                qx4 qx4Var2 = new qx4(pr7Var3.d, 4, pr7Var3.e);
                int g3 = qx4Var2.g();
                int g4 = qx4Var2.g();
                qx4Var2.k();
                i3 = 2;
                wr7 wr7Var = new wr7(g3, g4, qx4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = bn2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                wec wecVar = this.j;
                hs4 hs4Var = new hs4();
                hs4Var.a = this.i;
                hs4Var.r = yn7.n("video/mp2t");
                hs4Var.s = yn7.n("video/avc");
                hs4Var.k = format;
                hs4Var.z = k2.e;
                hs4Var.A = k2.f;
                hs4Var.K = new lo2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                hs4Var.H = k2.g;
                hs4Var.v = arrayList;
                hs4Var.u = i6;
                m0c.v(hs4Var, wecVar);
                this.l = true;
                xy4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, wr7Var);
                pr7Var2.c();
                pr7Var3.c();
            }
            pr7Var = this.f;
            if (pr7Var.b(i2)) {
                int m = eud.m(pr7Var.e, pr7Var.d);
                byte[] bArr2 = pr7Var.d;
                m88 m88Var = this.o;
                m88Var.L(m, bArr2);
                m88Var.N(4);
                xy4Var.a(j2, m88Var);
            }
            bl5Var = this.k;
            z2 = this.l;
            if (bl5Var.i != 9) {
                if (bl5Var.c) {
                    al5 al5Var = bl5Var.n;
                    al5 al5Var2 = bl5Var.m;
                    if (al5Var.a) {
                        if (al5Var2.a) {
                            xr7 xr7Var = al5Var.c;
                            xr7Var.getClass();
                            xr7 xr7Var2 = al5Var2.c;
                            xr7Var2.getClass();
                            int i10 = xr7Var2.m;
                            if (al5Var.f == al5Var2.f) {
                                if (al5Var.g == al5Var2.g) {
                                    if (al5Var.h == al5Var2.h) {
                                        if (al5Var.i) {
                                            if (al5Var2.i) {
                                            }
                                        }
                                        int i11 = al5Var.d;
                                        int i12 = al5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = xr7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (al5Var.m == al5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (al5Var.o == al5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = al5Var.k;
                                        if (z9 == al5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (bl5Var.b) {
                    al5 al5Var3 = bl5Var.n;
                    z3 = al5Var3.b && ((i5 = al5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = bl5Var.s;
                }
                boolean z10 = bl5Var.r;
                i4 = bl5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    bl5Var.r = z5;
                    bl5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                bl5Var.r = z5;
                bl5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && bl5Var.o) {
                long j4 = bl5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = bl5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = bl5Var.p;
                    if (j4 != j5) {
                        bl5Var.a.a(j3, bl5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            bl5Var.p = bl5Var.j;
            bl5Var.q = bl5Var.l;
            bl5Var.r = z;
            bl5Var.o = true;
            if (bl5Var.b) {
            }
            boolean z102 = bl5Var.r;
            i4 = bl5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            bl5Var.r = z5;
            bl5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        pr7Var = this.f;
        if (pr7Var.b(i2)) {
        }
        bl5Var = this.k;
        z2 = this.l;
        if (bl5Var.i != 9) {
        }
        if (z2) {
            long j42 = bl5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = bl5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        bl5Var.p = bl5Var.j;
        bl5Var.q = bl5Var.l;
        bl5Var.r = z;
        bl5Var.o = true;
        if (bl5Var.b) {
        }
        boolean z1022 = bl5Var.r;
        i4 = bl5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        bl5Var.r = z5;
        bl5Var.i = 24;
        if (z5) {
        }
    }

    @Override // dy3
    public final void b(m88 m88Var) {
        int i;
        this.j.getClass();
        String str = spc.a;
        int i2 = m88Var.b;
        int i3 = m88Var.c;
        byte[] bArr = m88Var.a;
        this.g += m88Var.a();
        this.j.e(m88Var.a(), m88Var);
        while (true) {
            int b = eud.b(bArr, i2, i3, this.h);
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
        bl5 bl5Var = this.k;
        SparseArray sparseArray = bl5Var.e;
        qx4 qx4Var = bl5Var.f;
        if (bl5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = bl5Var.g;
            int length = bArr2.length;
            int i9 = bl5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                bl5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, bl5Var.h, i8);
            int i10 = bl5Var.h + i8;
            bl5Var.h = i10;
            qx4Var.e = bl5Var.g;
            qx4Var.b = 0;
            qx4Var.c = 0;
            qx4Var.a = i10;
            qx4Var.d = 0;
            qx4Var.b();
            if (qx4Var.c(8)) {
                qx4Var.k();
                int f = qx4Var.f(2);
                qx4Var.l(5);
                if (qx4Var.d()) {
                    qx4Var.g();
                    if (qx4Var.d()) {
                        int g = qx4Var.g();
                        if (!bl5Var.c) {
                            bl5Var.k = false;
                            al5 al5Var = bl5Var.n;
                            al5Var.e = g;
                            al5Var.b = true;
                            return;
                        }
                        if (qx4Var.d()) {
                            int g2 = qx4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                bl5Var.k = false;
                                return;
                            }
                            wr7 wr7Var = (wr7) sparseArray.get(g2);
                            SparseArray sparseArray2 = bl5Var.d;
                            int i11 = wr7Var.a;
                            boolean z5 = wr7Var.b;
                            xr7 xr7Var = (xr7) sparseArray2.get(i11);
                            boolean z6 = xr7Var.j;
                            int i12 = xr7Var.n;
                            int i13 = xr7Var.l;
                            if (z6) {
                                if (!qx4Var.c(2)) {
                                    return;
                                } else {
                                    qx4Var.l(2);
                                }
                            }
                            if (qx4Var.c(i13)) {
                                int f2 = qx4Var.f(i13);
                                if (xr7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!qx4Var.c(1)) {
                                        return;
                                    }
                                    z = qx4Var.e();
                                    if (z) {
                                        if (qx4Var.c(1)) {
                                            z2 = qx4Var.e();
                                            z3 = true;
                                            z4 = bl5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!qx4Var.d()) {
                                                return;
                                            } else {
                                                i3 = qx4Var.g();
                                            }
                                            i4 = xr7Var.m;
                                            if (i4 != 0) {
                                                if (!qx4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = qx4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (qx4Var.d()) {
                                                        i7 = qx4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        al5 al5Var2 = bl5Var.n;
                                                        al5Var2.c = xr7Var;
                                                        al5Var2.d = f;
                                                        al5Var2.e = g;
                                                        al5Var2.f = f2;
                                                        al5Var2.g = g2;
                                                        al5Var2.h = z;
                                                        al5Var2.i = z3;
                                                        al5Var2.j = z2;
                                                        al5Var2.k = z4;
                                                        al5Var2.l = i3;
                                                        al5Var2.m = i5;
                                                        al5Var2.n = i7;
                                                        al5Var2.o = i6;
                                                        al5Var2.p = h;
                                                        al5Var2.a = true;
                                                        al5Var2.b = true;
                                                        bl5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !xr7Var.o) {
                                                    if (qx4Var.d()) {
                                                        int h2 = qx4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            al5 al5Var22 = bl5Var.n;
                                                            al5Var22.c = xr7Var;
                                                            al5Var22.d = f;
                                                            al5Var22.e = g;
                                                            al5Var22.f = f2;
                                                            al5Var22.g = g2;
                                                            al5Var22.h = z;
                                                            al5Var22.i = z3;
                                                            al5Var22.j = z2;
                                                            al5Var22.k = z4;
                                                            al5Var22.l = i3;
                                                            al5Var22.m = i5;
                                                            al5Var22.n = i7;
                                                            al5Var22.o = i6;
                                                            al5Var22.p = h;
                                                            al5Var22.a = true;
                                                            al5Var22.b = true;
                                                            bl5Var.k = false;
                                                        }
                                                        if (qx4Var.d()) {
                                                            h = qx4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            al5 al5Var222 = bl5Var.n;
                                                            al5Var222.c = xr7Var;
                                                            al5Var222.d = f;
                                                            al5Var222.e = g;
                                                            al5Var222.f = f2;
                                                            al5Var222.g = g2;
                                                            al5Var222.h = z;
                                                            al5Var222.i = z3;
                                                            al5Var222.j = z2;
                                                            al5Var222.k = z4;
                                                            al5Var222.l = i3;
                                                            al5Var222.m = i5;
                                                            al5Var222.n = i7;
                                                            al5Var222.o = i6;
                                                            al5Var222.p = h;
                                                            al5Var222.a = true;
                                                            al5Var222.b = true;
                                                            bl5Var.k = false;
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
                                            al5 al5Var2222 = bl5Var.n;
                                            al5Var2222.c = xr7Var;
                                            al5Var2222.d = f;
                                            al5Var2222.e = g;
                                            al5Var2222.f = f2;
                                            al5Var2222.g = g2;
                                            al5Var2222.h = z;
                                            al5Var2222.i = z3;
                                            al5Var2222.j = z2;
                                            al5Var2222.k = z4;
                                            al5Var2222.l = i3;
                                            al5Var2222.m = i5;
                                            al5Var2222.n = i7;
                                            al5Var2222.o = i6;
                                            al5Var2222.p = h;
                                            al5Var2222.a = true;
                                            al5Var2222.b = true;
                                            bl5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (bl5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = xr7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                al5 al5Var22222 = bl5Var.n;
                                al5Var22222.c = xr7Var;
                                al5Var22222.d = f;
                                al5Var22222.e = g;
                                al5Var22222.f = f2;
                                al5Var22222.g = g2;
                                al5Var22222.h = z;
                                al5Var22222.i = z3;
                                al5Var22222.j = z2;
                                al5Var22222.k = z4;
                                al5Var22222.l = i3;
                                al5Var22222.m = i5;
                                al5Var22222.n = i7;
                                al5Var22222.o = i6;
                                al5Var22222.p = h;
                                al5Var22222.a = true;
                                al5Var22222.b = true;
                                bl5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // dy3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        eud.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        bl5 bl5Var = this.k;
        if (bl5Var != null) {
            bl5Var.k = false;
            bl5Var.o = false;
            al5 al5Var = bl5Var.n;
            al5Var.b = false;
            al5Var.a = false;
        }
    }

    @Override // dy3
    public final void f() {
        this.j.getClass();
        String str = spc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // dy3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // dy3
    public final void h(bb4 bb4Var, ljc ljcVar) {
        ljcVar.a();
        ljcVar.b();
        this.i = ljcVar.e;
        ljcVar.b();
        wec r0 = bb4Var.r0(ljcVar.d, 2);
        this.j = r0;
        this.k = new bl5(r0, this.b, this.c);
        this.a.b(bb4Var, ljcVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        bl5 bl5Var = this.k;
        boolean z = this.n;
        bl5Var.i = i;
        bl5Var.l = j2;
        bl5Var.j = j;
        bl5Var.s = z;
        if (!bl5Var.b || i != 1) {
            if (!bl5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        al5 al5Var = bl5Var.m;
        bl5Var.m = bl5Var.n;
        bl5Var.n = al5Var;
        al5Var.b = false;
        al5Var.a = false;
        bl5Var.h = 0;
        bl5Var.k = true;
    }

    @Override // dy3
    public final void e() {
    }
}
