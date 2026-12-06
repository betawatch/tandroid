// default package

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class oi5 implements jx3 {
    public final r6a a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public p9c j;
    public ni5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final ro7 d = new ro7(7);
    public final ro7 e = new ro7(8);
    public final ro7 f = new ro7(6);
    public long m = -9223372036854775807L;
    public final r48 o = new r48();

    public oi5(r6a r6aVar, boolean z, boolean z2) {
        this.a = r6aVar;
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
        ro7 ro7Var;
        ni5 ni5Var;
        boolean z2;
        long j3;
        boolean z3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        int i5;
        yx4 yx4Var = this.a.d;
        if (!this.l || this.k.c) {
            ro7 ro7Var2 = this.d;
            ro7Var2.b(i2);
            ro7 ro7Var3 = this.e;
            ro7Var3.b(i2);
            boolean z7 = this.l;
            boolean z8 = ro7Var2.c;
            if (z7) {
                i3 = 2;
                z = false;
                if (z8) {
                    zo7 k = fod.k(3, ro7Var2.e, ro7Var2.d);
                    yx4Var.o(k.s);
                    this.k.d.append(k.d, k);
                    ro7Var2.c();
                } else if (ro7Var3.c) {
                    qw4 qw4Var = new qw4(ro7Var3.d, 4, ro7Var3.e);
                    int g = qw4Var.g();
                    int g2 = qw4Var.g();
                    qw4Var.k();
                    this.k.e.append(g, new yo7(g, g2, qw4Var.e()));
                    ro7Var3.c();
                }
            } else if (z8 && ro7Var3.c) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf(ro7Var2.d, ro7Var2.e));
                arrayList.add(Arrays.copyOf(ro7Var3.d, ro7Var3.e));
                zo7 k2 = fod.k(3, ro7Var2.e, ro7Var2.d);
                int i6 = k2.s;
                qw4 qw4Var2 = new qw4(ro7Var3.d, 4, ro7Var3.e);
                int g3 = qw4Var2.g();
                int g4 = qw4Var2.g();
                qw4Var2.k();
                i3 = 2;
                yo7 yo7Var = new yo7(g3, g4, qw4Var2.e());
                int i7 = k2.a;
                int i8 = k2.b;
                z = false;
                int i9 = k2.c;
                byte[] bArr = mm2.a;
                String format = String.format("avc1.%02X%02X%02X", Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9));
                p9c p9cVar = this.j;
                nr4 nr4Var = new nr4();
                nr4Var.a = this.i;
                nr4Var.r = al7.n("video/mp2t");
                nr4Var.s = al7.n("video/avc");
                nr4Var.k = format;
                nr4Var.z = k2.e;
                nr4Var.A = k2.f;
                nr4Var.K = new wn2(k2.p, k2.q, k2.r, null, k2.h + 8, k2.i + 8);
                nr4Var.H = k2.g;
                nr4Var.v = arrayList;
                nr4Var.u = i6;
                pvb.v(nr4Var, p9cVar);
                this.l = true;
                yx4Var.o(i6);
                this.k.d.append(k2.d, k2);
                this.k.e.append(g3, yo7Var);
                ro7Var2.c();
                ro7Var3.c();
            }
            ro7Var = this.f;
            if (ro7Var.b(i2)) {
                int m = fod.m(ro7Var.e, ro7Var.d);
                byte[] bArr2 = ro7Var.d;
                r48 r48Var = this.o;
                r48Var.L(m, bArr2);
                r48Var.N(4);
                yx4Var.a(j2, r48Var);
            }
            ni5Var = this.k;
            z2 = this.l;
            if (ni5Var.i != 9) {
                if (ni5Var.c) {
                    mi5 mi5Var = ni5Var.n;
                    mi5 mi5Var2 = ni5Var.m;
                    if (mi5Var.a) {
                        if (mi5Var2.a) {
                            zo7 zo7Var = mi5Var.c;
                            zo7Var.getClass();
                            zo7 zo7Var2 = mi5Var2.c;
                            zo7Var2.getClass();
                            int i10 = zo7Var2.m;
                            if (mi5Var.f == mi5Var2.f) {
                                if (mi5Var.g == mi5Var2.g) {
                                    if (mi5Var.h == mi5Var2.h) {
                                        if (mi5Var.i) {
                                            if (mi5Var2.i) {
                                            }
                                        }
                                        int i11 = mi5Var.d;
                                        int i12 = mi5Var2.d;
                                        if (i11 != i12) {
                                            if (i11 != 0) {
                                            }
                                        }
                                        int i13 = zo7Var.m;
                                        if (i13 == 0) {
                                            if (i10 == 0) {
                                                if (mi5Var.m == mi5Var2.m) {
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                            if (i10 == 1) {
                                                if (mi5Var.o == mi5Var2.o) {
                                                }
                                            }
                                        }
                                        boolean z9 = mi5Var.k;
                                        if (z9 == mi5Var2.k) {
                                            if (z9) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (ni5Var.b) {
                    mi5 mi5Var3 = ni5Var.n;
                    z3 = mi5Var3.b && ((i5 = mi5Var3.e) == 7 || i5 == i3);
                } else {
                    z3 = ni5Var.s;
                }
                boolean z10 = ni5Var.r;
                i4 = ni5Var.i;
                if (i4 != 5) {
                    z6 = z3 ? true : true;
                    z4 = false;
                    z5 = z10 | z4;
                    ni5Var.r = z5;
                    ni5Var.i = 24;
                    if (z5) {
                        return;
                    }
                    this.n = false;
                    return;
                }
                z4 = z6;
                z5 = z10 | z4;
                ni5Var.r = z5;
                ni5Var.i = 24;
                if (z5) {
                }
            }
            if (z2 && ni5Var.o) {
                long j4 = ni5Var.j;
                int i14 = i + ((int) (j - j4));
                j3 = ni5Var.q;
                if (j3 != -9223372036854775807L) {
                    long j5 = ni5Var.p;
                    if (j4 != j5) {
                        ni5Var.a.a(j3, ni5Var.r ? 1 : 0, (int) (j4 - j5), i14, null);
                    }
                }
            }
            ni5Var.p = ni5Var.j;
            ni5Var.q = ni5Var.l;
            ni5Var.r = z;
            ni5Var.o = true;
            if (ni5Var.b) {
            }
            boolean z102 = ni5Var.r;
            i4 = ni5Var.i;
            if (i4 != 5) {
            }
            z4 = z6;
            z5 = z102 | z4;
            ni5Var.r = z5;
            ni5Var.i = 24;
            if (z5) {
            }
        }
        i3 = 2;
        z = false;
        ro7Var = this.f;
        if (ro7Var.b(i2)) {
        }
        ni5Var = this.k;
        z2 = this.l;
        if (ni5Var.i != 9) {
        }
        if (z2) {
            long j42 = ni5Var.j;
            int i142 = i + ((int) (j - j42));
            j3 = ni5Var.q;
            if (j3 != -9223372036854775807L) {
            }
        }
        ni5Var.p = ni5Var.j;
        ni5Var.q = ni5Var.l;
        ni5Var.r = z;
        ni5Var.o = true;
        if (ni5Var.b) {
        }
        boolean z1022 = ni5Var.r;
        i4 = ni5Var.i;
        if (i4 != 5) {
        }
        z4 = z6;
        z5 = z1022 | z4;
        ni5Var.r = z5;
        ni5Var.i = 24;
        if (z5) {
        }
    }

    @Override // jx3
    public final void b(r48 r48Var) {
        int i;
        this.j.getClass();
        String str = dkc.a;
        int i2 = r48Var.b;
        int i3 = r48Var.c;
        byte[] bArr = r48Var.a;
        this.g += r48Var.a();
        this.j.e(r48Var.a(), r48Var);
        while (true) {
            int b = fod.b(bArr, i2, i3, this.h);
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
        ni5 ni5Var = this.k;
        SparseArray sparseArray = ni5Var.e;
        qw4 qw4Var = ni5Var.f;
        if (ni5Var.k) {
            int i8 = i2 - i;
            byte[] bArr2 = ni5Var.g;
            int length = bArr2.length;
            int i9 = ni5Var.h + i8;
            if (length < i9) {
                bArr2 = Arrays.copyOf(bArr2, i9 << 1);
                ni5Var.g = bArr2;
            }
            System.arraycopy(bArr, i, bArr2, ni5Var.h, i8);
            int i10 = ni5Var.h + i8;
            ni5Var.h = i10;
            qw4Var.e = ni5Var.g;
            qw4Var.b = 0;
            qw4Var.c = 0;
            qw4Var.a = i10;
            qw4Var.d = 0;
            qw4Var.b();
            if (qw4Var.c(8)) {
                qw4Var.k();
                int f = qw4Var.f(2);
                qw4Var.l(5);
                if (qw4Var.d()) {
                    qw4Var.g();
                    if (qw4Var.d()) {
                        int g = qw4Var.g();
                        if (!ni5Var.c) {
                            ni5Var.k = false;
                            mi5 mi5Var = ni5Var.n;
                            mi5Var.e = g;
                            mi5Var.b = true;
                            return;
                        }
                        if (qw4Var.d()) {
                            int g2 = qw4Var.g();
                            if (sparseArray.indexOfKey(g2) < 0) {
                                ni5Var.k = false;
                                return;
                            }
                            yo7 yo7Var = (yo7) sparseArray.get(g2);
                            SparseArray sparseArray2 = ni5Var.d;
                            int i11 = yo7Var.a;
                            boolean z5 = yo7Var.b;
                            zo7 zo7Var = (zo7) sparseArray2.get(i11);
                            boolean z6 = zo7Var.j;
                            int i12 = zo7Var.n;
                            int i13 = zo7Var.l;
                            if (z6) {
                                if (!qw4Var.c(2)) {
                                    return;
                                } else {
                                    qw4Var.l(2);
                                }
                            }
                            if (qw4Var.c(i13)) {
                                int f2 = qw4Var.f(i13);
                                if (zo7Var.k) {
                                    z = false;
                                    z2 = false;
                                } else {
                                    if (!qw4Var.c(1)) {
                                        return;
                                    }
                                    z = qw4Var.e();
                                    if (z) {
                                        if (qw4Var.c(1)) {
                                            z2 = qw4Var.e();
                                            z3 = true;
                                            z4 = ni5Var.i != 5;
                                            if (z4) {
                                                i3 = 0;
                                            } else if (!qw4Var.d()) {
                                                return;
                                            } else {
                                                i3 = qw4Var.g();
                                            }
                                            i4 = zo7Var.m;
                                            if (i4 != 0) {
                                                if (!qw4Var.c(i12)) {
                                                    return;
                                                }
                                                i5 = qw4Var.f(i12);
                                                if (z5 && !z) {
                                                    if (qw4Var.d()) {
                                                        i7 = qw4Var.h();
                                                        i6 = 0;
                                                        h = 0;
                                                        mi5 mi5Var2 = ni5Var.n;
                                                        mi5Var2.c = zo7Var;
                                                        mi5Var2.d = f;
                                                        mi5Var2.e = g;
                                                        mi5Var2.f = f2;
                                                        mi5Var2.g = g2;
                                                        mi5Var2.h = z;
                                                        mi5Var2.i = z3;
                                                        mi5Var2.j = z2;
                                                        mi5Var2.k = z4;
                                                        mi5Var2.l = i3;
                                                        mi5Var2.m = i5;
                                                        mi5Var2.n = i7;
                                                        mi5Var2.o = i6;
                                                        mi5Var2.p = h;
                                                        mi5Var2.a = true;
                                                        mi5Var2.b = true;
                                                        ni5Var.k = false;
                                                    }
                                                    return;
                                                }
                                            } else {
                                                if (i4 == 1 && !zo7Var.o) {
                                                    if (qw4Var.d()) {
                                                        int h2 = qw4Var.h();
                                                        if (!z5 || z) {
                                                            i6 = h2;
                                                            i5 = 0;
                                                            i7 = 0;
                                                            h = 0;
                                                            mi5 mi5Var22 = ni5Var.n;
                                                            mi5Var22.c = zo7Var;
                                                            mi5Var22.d = f;
                                                            mi5Var22.e = g;
                                                            mi5Var22.f = f2;
                                                            mi5Var22.g = g2;
                                                            mi5Var22.h = z;
                                                            mi5Var22.i = z3;
                                                            mi5Var22.j = z2;
                                                            mi5Var22.k = z4;
                                                            mi5Var22.l = i3;
                                                            mi5Var22.m = i5;
                                                            mi5Var22.n = i7;
                                                            mi5Var22.o = i6;
                                                            mi5Var22.p = h;
                                                            mi5Var22.a = true;
                                                            mi5Var22.b = true;
                                                            ni5Var.k = false;
                                                        }
                                                        if (qw4Var.d()) {
                                                            h = qw4Var.h();
                                                            i7 = 0;
                                                            i6 = h2;
                                                            i5 = 0;
                                                            mi5 mi5Var222 = ni5Var.n;
                                                            mi5Var222.c = zo7Var;
                                                            mi5Var222.d = f;
                                                            mi5Var222.e = g;
                                                            mi5Var222.f = f2;
                                                            mi5Var222.g = g2;
                                                            mi5Var222.h = z;
                                                            mi5Var222.i = z3;
                                                            mi5Var222.j = z2;
                                                            mi5Var222.k = z4;
                                                            mi5Var222.l = i3;
                                                            mi5Var222.m = i5;
                                                            mi5Var222.n = i7;
                                                            mi5Var222.o = i6;
                                                            mi5Var222.p = h;
                                                            mi5Var222.a = true;
                                                            mi5Var222.b = true;
                                                            ni5Var.k = false;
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
                                            mi5 mi5Var2222 = ni5Var.n;
                                            mi5Var2222.c = zo7Var;
                                            mi5Var2222.d = f;
                                            mi5Var2222.e = g;
                                            mi5Var2222.f = f2;
                                            mi5Var2222.g = g2;
                                            mi5Var2222.h = z;
                                            mi5Var2222.i = z3;
                                            mi5Var2222.j = z2;
                                            mi5Var2222.k = z4;
                                            mi5Var2222.l = i3;
                                            mi5Var2222.m = i5;
                                            mi5Var2222.n = i7;
                                            mi5Var2222.o = i6;
                                            mi5Var2222.p = h;
                                            mi5Var2222.a = true;
                                            mi5Var2222.b = true;
                                            ni5Var.k = false;
                                        }
                                        return;
                                    }
                                    z2 = false;
                                }
                                z3 = z2;
                                if (ni5Var.i != 5) {
                                }
                                if (z4) {
                                }
                                i4 = zo7Var.m;
                                if (i4 != 0) {
                                }
                                i6 = 0;
                                i7 = 0;
                                h = 0;
                                mi5 mi5Var22222 = ni5Var.n;
                                mi5Var22222.c = zo7Var;
                                mi5Var22222.d = f;
                                mi5Var22222.e = g;
                                mi5Var22222.f = f2;
                                mi5Var22222.g = g2;
                                mi5Var22222.h = z;
                                mi5Var22222.i = z3;
                                mi5Var22222.j = z2;
                                mi5Var22222.k = z4;
                                mi5Var22222.l = i3;
                                mi5Var22222.m = i5;
                                mi5Var22222.n = i7;
                                mi5Var22222.o = i6;
                                mi5Var22222.p = h;
                                mi5Var22222.a = true;
                                mi5Var22222.b = true;
                                ni5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // jx3
    public final void d() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        fod.a(this.h);
        this.d.c();
        this.e.c();
        this.f.c();
        this.a.d.d(0);
        ni5 ni5Var = this.k;
        if (ni5Var != null) {
            ni5Var.k = false;
            ni5Var.o = false;
            mi5 mi5Var = ni5Var.n;
            mi5Var.b = false;
            mi5Var.a = false;
        }
    }

    @Override // jx3
    public final void f() {
        this.j.getClass();
        String str = dkc.a;
        this.a.d.d(0);
        a(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        a(0, 0, this.g, this.m);
    }

    @Override // jx3
    public final void g(int i, long j) {
        this.m = j;
        this.n |= (i & 2) != 0;
    }

    @Override // jx3
    public final void h(ka4 ka4Var, eec eecVar) {
        eecVar.a();
        eecVar.b();
        this.i = eecVar.e;
        eecVar.b();
        p9c a0 = ka4Var.a0(eecVar.d, 2);
        this.j = a0;
        this.k = new ni5(a0, this.b, this.c);
        this.a.b(ka4Var, eecVar);
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.d(i);
            this.e.d(i);
        }
        this.f.d(i);
        ni5 ni5Var = this.k;
        boolean z = this.n;
        ni5Var.i = i;
        ni5Var.l = j2;
        ni5Var.j = j;
        ni5Var.s = z;
        if (!ni5Var.b || i != 1) {
            if (!ni5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        mi5 mi5Var = ni5Var.m;
        ni5Var.m = ni5Var.n;
        ni5Var.n = mi5Var;
        mi5Var.b = false;
        mi5Var.a = false;
        ni5Var.h = 0;
        ni5Var.k = true;
    }

    @Override // jx3
    public final void e() {
    }
}
