// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gqc implements rf4 {
    public final byte a;
    public final int b;
    public final List c;
    public final yd8 d;
    public final SparseIntArray e;
    public final re f;
    public final sxb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final ie9 k;
    public xs4 l;
    public tf4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public jqc r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public gqc(int i, int i2, sxb sxbVar, kcc kccVar, re reVar) {
        this.f = reVar;
        this.a = i;
        this.b = i2;
        this.g = sxbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(kccVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(kccVar);
        }
        this.d = new yd8(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new ie9((byte) 1);
        this.m = tf4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (jqc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new sfa(new t7b(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // rf4
    public final int b(sf4 sf4Var, u41 u41Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((vg3) sf4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            ie9 ie9Var = this.k;
            if (j2 != -1 && !z2 && !ie9Var.d) {
                int i = this.t;
                kcc kccVar = ie9Var.b;
                yd8 yd8Var = ie9Var.c;
                if (i <= 0) {
                    ie9Var.a((vg3) sf4Var);
                    return 0;
                }
                if (ie9Var.f) {
                    if (ie9Var.h == -9223372036854775807L) {
                        ie9Var.a((vg3) sf4Var);
                        return 0;
                    }
                    if (ie9Var.e) {
                        long j4 = ie9Var.g;
                        if (j4 == -9223372036854775807L) {
                            ie9Var.a((vg3) sf4Var);
                            return 0;
                        }
                        ie9Var.i = kccVar.c(ie9Var.h) - kccVar.b(j4);
                        ie9Var.a((vg3) sf4Var);
                        return 0;
                    }
                    vg3 vg3Var = (vg3) sf4Var;
                    int min = (int) Math.min(112800L, vg3Var.c);
                    if (vg3Var.d != 0) {
                        u41Var.a = 0L;
                        return 1;
                    }
                    yd8Var.K(min);
                    vg3Var.f = 0;
                    vg3Var.h(yd8Var.a, 0, min, false);
                    int i2 = yd8Var.b;
                    int i3 = yd8Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (yd8Var.a[i2] == 71) {
                            j = fpf.a(yd8Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    ie9Var.g = j;
                    ie9Var.e = true;
                    return 0;
                }
                vg3 vg3Var2 = (vg3) sf4Var;
                long j5 = vg3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (vg3Var2.d != j6) {
                    u41Var.a = j6;
                    return 1;
                }
                yd8Var.K(min2);
                vg3Var2.f = 0;
                vg3Var2.h(yd8Var.a, 0, min2, false);
                int i4 = yd8Var.b;
                int i5 = yd8Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = yd8Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * v28.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = fpf.a(yd8Var, i6, i);
                                if (a != -9223372036854775807L) {
                                    j3 = a;
                                    break;
                                }
                            }
                        }
                        i7++;
                    }
                    i6--;
                }
                ie9Var.h = j3;
                ie9Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = ie9Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    xs4 xs4Var = new xs4(new h5g((byte) 14), new lr(this.t, ie9Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = xs4Var;
                    this.m.z1(xs4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.z1(new kf0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((vg3) sf4Var).d != 0) {
                    u41Var.a = 0L;
                    return b;
                }
            }
            xs4 xs4Var2 = this.l;
            r2 = z;
            if (xs4Var2 != null) {
                r2 = z;
                if (xs4Var2.c != null) {
                    return xs4Var2.a((vg3) sf4Var, u41Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        yd8 yd8Var2 = this.d;
        byte[] bArr2 = yd8Var2.a;
        if (9400 - yd8Var2.b < 188) {
            int a2 = yd8Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, yd8Var2.b, bArr2, r2, a2);
            }
            yd8Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = yd8Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = yd8Var2.b;
                int i11 = yd8Var2.c;
                byte[] bArr3 = yd8Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                yd8Var2.N(i12);
                int i13 = i12 + v28.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw be8.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = yd8Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = yd8Var2.m();
                if ((8388608 & m) != 0) {
                    yd8Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                jqc jqcVar = (m & 16) != 0 ? (jqc) sparseArray.get(i17) : null;
                if (jqcVar == null) {
                    yd8Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        yd8Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        jqcVar.c();
                    }
                }
                if (z3) {
                    int A = yd8Var2.A();
                    i16 |= (yd8Var2.A() & 64) != 0 ? b4 : r2;
                    yd8Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    yd8Var2.M(i13);
                    jqcVar.a(i16, yd8Var2);
                    yd8Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                yd8Var2.N(i13);
                return r2;
            }
            int i20 = yd8Var2.c;
            int read = ((vg3) sf4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    jqc jqcVar2 = (jqc) sparseArray.valueAt(i21);
                    if (jqcVar2 instanceof ym8) {
                        ym8 ym8Var = (ym8) jqcVar2;
                        byte b6 = (!z2 || ym8Var.e()) ? b : r2;
                        byte b7 = ym8Var.c;
                        if (((b7 == 3 && ym8Var.j == -1) || b7 == b) && ((!z2 || !(ym8Var.a instanceof gq5)) && b6 != 0)) {
                            ym8Var.a(1, new yd8());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            yd8Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // rf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(sf4 sf4Var) {
        byte[] bArr = this.d.a;
        vg3 vg3Var = (vg3) sf4Var;
        vg3Var.h(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * v28.R2) + i] != 71) {
                    break;
                }
            }
            vg3Var.i(i, false);
            return true;
        }
        return false;
    }

    @Override // rf4
    public final void d(long j, long j2) {
        xs4 xs4Var;
        tjf.q(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            kcc kccVar = (kcc) list.get(i);
            boolean z = kccVar.e() == -9223372036854775807L;
            if (!z) {
                long d = kccVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                kccVar.g(j2);
            }
        }
        if (j2 != 0 && (xs4Var = this.l) != null) {
            xs4Var.d(j2);
        }
        this.d.K(0);
        this.e.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.h;
            if (i2 >= sparseArray.size()) {
                this.s = 0;
                return;
            } else {
                ((jqc) sparseArray.valueAt(i2)).c();
                i2++;
            }
        }
    }

    @Override // rf4
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override // rf4
    public final void f(tf4 tf4Var) {
        if ((this.b & 1) == 0) {
            tf4Var = new tq4(tf4Var, this.g);
        }
        this.m = tf4Var;
    }

    @Override // rf4
    public final rf4 a() {
        return this;
    }

    @Override // rf4
    public final void release() {
    }
}
