// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rj5 implements lx3 {
    public final f7a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public dac j;
    public qj5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final lp7 d = new lp7(7);
    public final lp7 e = new lp7(8);
    public final lp7 f = new lp7(6);
    public long m = -9223372036854775807L;
    public final o58 o = new o58();

    public rj5(f7a f7aVar, boolean z, boolean z2) {
        this.a = f7aVar;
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
        lp7 lp7Var;
        qj5 qj5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        ay4 ay4Var = this.a.d;
        if (!this.l || this.k.c) {
            lp7 lp7Var2 = this.d;
            lp7Var2.b(i2);
            lp7 lp7Var3 = this.e;
            lp7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = lp7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    tp7 k = rod.k(3, lp7Var2.e, lp7Var2.d);
                    ay4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    lp7Var2.c();
                } else if (lp7Var3.c) {
                    tw4 tw4Var = new tw4(lp7Var3.d, 4, lp7Var3.e);
                    int g = tw4Var.g();
                    int g2 = tw4Var.g();
                    tw4Var.k();
                    this.k.e.append(g, new sp7(g, g2, tw4Var.e()));
                    lp7Var3.c();
                }
            } else if (z8 && lp7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(lp7Var2.d, lp7Var2.e));
                arrayList.add(Arrays.copyOf(lp7Var3.d, lp7Var3.e));
                tp7 k2 = rod.k(3, lp7Var2.e, lp7Var2.d);
                int i6 = k2.s;
                tw4 tw4Var2 = new tw4(lp7Var3.d, 4, lp7Var3.e);
                int g3 = tw4Var2.g();
                int g4 = tw4Var2.g();
                tw4Var2.k();
                i3 = 2;
                sp7 sp7Var = new sp7(g3, g4, tw4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = rm2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                dac dacVar = this.j;
                rr4 rr4Var = new rr4();
                rr4Var.a = this.i;
                rr4Var.r = tl7.n("video/mp2t");
                rr4Var.s = tl7.n("video/avc");
                rr4Var.k = format;
                rr4Var.z = k2.e;
                rr4Var.A = k2.f;
                rr4Var.K = new bo2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                rr4Var.H = k2.g;
                rr4Var.v = arrayList;
                rr4Var.u = i6;
                gwb.v(rr4Var, dacVar);
                this.l = true;
                ay4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, sp7Var);
                lp7Var2.c();
                lp7Var3.c();
            }
            lp7Var = this.f;
            if (lp7Var.b(i2)) {
                int m = rod.m(lp7Var.e, lp7Var.d);
                byte[] bArr2 = lp7Var.d;
                o58 o58Var = this.o;
                o58Var.L(m, bArr2);
                o58Var.N(4);
                ay4Var.a(j2, o58Var);
            }
            qj5Var = this.k;
            z2 = this.l;
            if (qj5Var.i != 9) {
                if (qj5Var.c) {
                    pj5 pj5Var = qj5Var.n;
                    pj5 pj5Var2 = qj5Var.m;
                    if (pj5Var.a) {
                        if (pj5Var2.a) {
                            tp7 tp7Var = pj5Var.c;
                            tp7Var.getClass();
                            tp7 tp7Var2 = pj5Var2.c;
                            tp7Var2.getClass();
                            int i10 = tp7Var2.m;
                            if (pj5Var.f == pj5Var2.f) {
                                if (pj5Var.g == pj5Var2.g) {
                                    if (pj5Var.h == pj5Var2.h) {
                                        if (pj5Var.i) {
                                            if (pj5Var2.i) {
                                            }
                                        }
                                        int i11 = pj5Var.d;
                                        int i12 = pj5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = tp7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (pj5Var.m == pj5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (pj5Var.o == pj5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = pj5Var.k;
                                        if (z9 == pj5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (qj5Var.b) {
                    pj5 pj5Var3 = qj5Var.n;
                    z3 = pj5Var3.b && ((i5 = pj5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = qj5Var.s;
                }
                boolean z10 = qj5Var.r;
                i4 = qj5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    qj5Var.r = z5;
                    qj5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                qj5Var.r = z5;
                qj5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && qj5Var.o) {
                long j4 = qj5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = qj5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = qj5Var.p;
                    if (j4 != j5) {
                        qj5Var.a.a(j3, qj5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            qj5Var.p = qj5Var.j;
            qj5Var.q = qj5Var.l;
            qj5Var.r = z;
            qj5Var.o = true;
            if (qj5Var.b) {
            }
            boolean z102 = qj5Var.r;
            i4 = qj5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            qj5Var.r = z5;
            qj5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        lp7Var = this.f;
        if (lp7Var.b(i2)) {
        }
        qj5Var = this.k;
        z2 = this.l;
        if (qj5Var.i != 9) {
        }
        if (z2) {
            long j42 = qj5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = qj5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        qj5Var.p = qj5Var.j;
        qj5Var.q = qj5Var.l;
        qj5Var.r = z;
        qj5Var.o = true;
        if (qj5Var.b) {
        }
        boolean z1022 = qj5Var.r;
        i4 = qj5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        qj5Var.r = z5;
        qj5Var.i = 24;
        if (z5) {
        }
    }

    @Override // lx3
    public final void b(o58 o58Var) {
        int i;
        this.j.getClass();
        String str = nkc.a;
        int i2 = o58Var.b;
        int i3 = o58Var.c;
        byte[] bArr = o58Var.a;
        this.g += o58Var.a();
        this.j.e(o58Var.a(), o58Var);
        while (true) {
            int b = rod.b(bArr, i2, i3, this.h);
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
        qj5 qj5Var = this.k;
        SparseArray sparseArray = qj5Var.e;
        tw4 tw4Var = qj5Var.f;
        if (qj5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = qj5Var.g;
            int length = bArr2.length;
            int i9 = qj5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                qj5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, qj5Var.h, i8);
            int i10 = qj5Var.h + i8;
            qj5Var.h = i10;
            tw4Var.e = qj5Var.g;
            tw4Var.b = 0;
            tw4Var.c = 0;
            tw4Var.a = i10;
            tw4Var.d = 0;
            tw4Var.b();
            if (tw4Var.c(8)) {
                tw4Var.k();
                int f = tw4Var.f(2);
                tw4Var.l(5);
                if (tw4Var.d()) {
                    tw4Var.g();
                    if (tw4Var.d()) {
                        int g = tw4Var.g();
                        if (!qj5Var.c) {
                            qj5Var.k = false;
                            pj5 pj5Var = qj5Var.n;
                            pj5Var.e = g;
                            pj5Var.b = true;
                            return;
                        }
                        if (tw4Var.d()) {
                            int g2 = tw4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                qj5Var.k = false;
                                return;
                            }
                            sp7 sp7Var = (sp7) sparseArray.get(g2);
                            SparseArray sparseArray2 = qj5Var.d;
                            int i11 = sp7Var.a;
                            boolean z5 = sp7Var.b;
                            tp7 tp7Var = (tp7) sparseArray2.get(i11);
                            boolean z6 = tp7Var.j;
                            int i12 = tp7Var.n;
                            int i13 = tp7Var.l;
                            if (z6) {
                                if (!tw4Var.c(2)) {
                                    return;
                                } else {
                                    tw4Var.l(2);
                                }
                            }
                            if (tw4Var.c(i13)) {
                                int f2 = tw4Var.f(i13);
                                if (tp7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!tw4Var.c(1)) {
                                        return;
                                    }
                                    z = tw4Var.e();
                                    if (z) {
                                        if (tw4Var.c(1)) {
                                            z2 = tw4Var.e();
                                            z3 = true;
                                            z4 = qj5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!tw4Var.d()) {
                                                return;
                                            } else {
                                                i3 = tw4Var.g();
                                            }
                                            i4 = tp7Var.m;
                                            if (i4 != 0) {
                                                if (!tw4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = tw4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (tw4Var.d()) {
                                                        i7 = tw4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        pj5 pj5Var2 = qj5Var.n;
                                                        pj5Var2.c = tp7Var;
                                                        pj5Var2.d = f;
                                                        pj5Var2.e = g;
                                                        pj5Var2.f = f2;
                                                        pj5Var2.g = g2;
                                                        pj5Var2.h = z;
                                                        pj5Var2.i = z3;
                                                        pj5Var2.j = z2;
                                                        pj5Var2.k = z4;
                                                        pj5Var2.l = i3;
                                                        pj5Var2.m = i5;
                                                        pj5Var2.n = i7;
                                                        pj5Var2.o = i6;
                                                        pj5Var2.p = h;
                                                        pj5Var2.a = true;
                                                        pj5Var2.b = true;
                                                        qj5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !tp7Var.o) {
                                                    if (tw4Var.d()) {
                                                        int h2 = tw4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            pj5 pj5Var22 = qj5Var.n;
                                                            pj5Var22.c = tp7Var;
                                                            pj5Var22.d = f;
                                                            pj5Var22.e = g;
                                                            pj5Var22.f = f2;
                                                            pj5Var22.g = g2;
                                                            pj5Var22.h = z;
                                                            pj5Var22.i = z3;
                                                            pj5Var22.j = z2;
                                                            pj5Var22.k = z4;
                                                            pj5Var22.l = i3;
                                                            pj5Var22.m = i5;
                                                            pj5Var22.n = i7;
                                                            pj5Var22.o = i6;
                                                            pj5Var22.p = h;
                                                            pj5Var22.a = true;
                                                            pj5Var22.b = true;
                                                            qj5Var.k = false;
                                                        }
                                                        if (tw4Var.d()) {
                                                            h = tw4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            pj5 pj5Var222 = qj5Var.n;
                                                            pj5Var222.c = tp7Var;
                                                            pj5Var222.d = f;
                                                            pj5Var222.e = g;
                                                            pj5Var222.f = f2;
                                                            pj5Var222.g = g2;
                                                            pj5Var222.h = z;
                                                            pj5Var222.i = z3;
                                                            pj5Var222.j = z2;
                                                            pj5Var222.k = z4;
                                                            pj5Var222.l = i3;
                                                            pj5Var222.m = i5;
                                                            pj5Var222.n = i7;
                                                            pj5Var222.o = i6;
                                                            pj5Var222.p = h;
                                                            pj5Var222.a = true;
                                                            pj5Var222.b = true;
                                                            qj5Var.k = false;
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
                                            pj5 pj5Var2222 = qj5Var.n;
                                            pj5Var2222.c = tp7Var;
                                            pj5Var2222.d = f;
                                            pj5Var2222.e = g;
                                            pj5Var2222.f = f2;
                                            pj5Var2222.g = g2;
                                            pj5Var2222.h = z;
                                            pj5Var2222.i = z3;
                                            pj5Var2222.j = z2;
                                            pj5Var2222.k = z4;
                                            pj5Var2222.l = i3;
                                            pj5Var2222.m = i5;
                                            pj5Var2222.n = i7;
                                            pj5Var2222.o = i6;
                                            pj5Var2222.p = h;
                                            pj5Var2222.a = true;
                                            pj5Var2222.b = true;
                                            qj5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (qj5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = tp7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                pj5 pj5Var22222 = qj5Var.n;
                                pj5Var22222.c = tp7Var;
                                pj5Var22222.d = f;
                                pj5Var22222.e = g;
                                pj5Var22222.f = f2;
                                pj5Var22222.g = g2;
                                pj5Var22222.h = z;
                                pj5Var22222.i = z3;
                                pj5Var22222.j = z2;
                                pj5Var22222.k = z4;
                                pj5Var22222.l = i3;
                                pj5Var22222.m = i5;
                                pj5Var22222.n = i7;
                                pj5Var22222.o = i6;
                                pj5Var22222.p = h;
                                pj5Var22222.a = true;
                                pj5Var22222.b = true;
                                qj5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // lx3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        rod.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        qj5 qj5Var = this.k;
        if (qj5Var != null) {
            qj5Var.k = false;
            qj5Var.o = false;
            pj5 pj5Var = qj5Var.n;
            pj5Var.b = false;
            pj5Var.a = false;
        }
    }

    @Override // lx3
    public final void f() {
        this.j.getClass();
        String str = nkc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // lx3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // lx3
    public final void h(na4 na4Var, tec tecVar) {
        tecVar.a();
        tecVar.b();
        this.i = tecVar.e;
        tecVar.b();
        dac o0 = na4Var.o0(tecVar.d, 2);
        this.j = o0;
        this.k = new qj5(o0, this.b, this.c);
        this.a.b(na4Var, tecVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        qj5 qj5Var = this.k;
        boolean z = this.n;
        qj5Var.i = i;
        qj5Var.l = j2;
        qj5Var.j = j;
        qj5Var.s = z;
        if (!qj5Var.b || i != 1) {
            if (!qj5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        pj5 pj5Var = qj5Var.m;
        qj5Var.m = qj5Var.n;
        qj5Var.n = pj5Var;
        pj5Var.b = false;
        pj5Var.a = false;
        qj5Var.h = 0;
        qj5Var.k = true;
    }

    @Override // lx3
    public final void e() {
    }
}
