// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tae implements mf4 {
    public final byte a;
    public final int b;
    public final List c;
    public final te8 d;
    public final SparseIntArray e;
    public final re f;
    public final syb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final ef9 k;
    public rs4 l;
    public of4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public wae r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public tae(int i, int i2, syb sybVar, ywd ywdVar, re reVar) {
        this.f = reVar;
        this.a = i;
        this.b = i2;
        this.g = sybVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(ywdVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(ywdVar);
        }
        this.d = new te8(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new ef9((byte) 1);
        this.m = of4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (wae) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new kga(new l8b(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // mf4
    public final int b(nf4 nf4Var, q41 q41Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((pg3) nf4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            ef9 ef9Var = this.k;
            if (j2 != -1 && !z2 && !ef9Var.d) {
                int i = this.t;
                ywd ywdVar = ef9Var.b;
                te8 te8Var = ef9Var.c;
                if (i <= 0) {
                    ef9Var.a((pg3) nf4Var);
                    return 0;
                }
                if (ef9Var.f) {
                    if (ef9Var.h == -9223372036854775807L) {
                        ef9Var.a((pg3) nf4Var);
                        return 0;
                    }
                    if (ef9Var.e) {
                        long j4 = ef9Var.g;
                        if (j4 == -9223372036854775807L) {
                            ef9Var.a((pg3) nf4Var);
                            return 0;
                        }
                        ef9Var.i = ywdVar.c(ef9Var.h) - ywdVar.b(j4);
                        ef9Var.a((pg3) nf4Var);
                        return 0;
                    }
                    pg3 pg3Var = (pg3) nf4Var;
                    int min = (int) Math.min(112800L, pg3Var.c);
                    if (pg3Var.d != 0) {
                        q41Var.a = 0L;
                        return 1;
                    }
                    te8Var.K(min);
                    pg3Var.f = 0;
                    pg3Var.e(te8Var.a, 0, min, false);
                    int i2 = te8Var.b;
                    int i3 = te8Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (te8Var.a[i2] == 71) {
                            j = y9h.a(te8Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    ef9Var.g = j;
                    ef9Var.e = true;
                    return 0;
                }
                pg3 pg3Var2 = (pg3) nf4Var;
                long j5 = pg3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (pg3Var2.d != j6) {
                    q41Var.a = j6;
                    return 1;
                }
                te8Var.K(min2);
                pg3Var2.f = 0;
                pg3Var2.e(te8Var.a, 0, min2, false);
                int i4 = te8Var.b;
                int i5 = te8Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = te8Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * e38.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = y9h.a(te8Var, i6, i);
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
                ef9Var.h = j3;
                ef9Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = ef9Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    rs4 rs4Var = new rs4(new wph((byte) 14), new jr(this.t, ef9Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = rs4Var;
                    this.m.F0(rs4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.F0(new if0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((pg3) nf4Var).d != 0) {
                    q41Var.a = 0L;
                    return b;
                }
            }
            rs4 rs4Var2 = this.l;
            r2 = z;
            if (rs4Var2 != null) {
                r2 = z;
                if (rs4Var2.c != null) {
                    return rs4Var2.a((pg3) nf4Var, q41Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        te8 te8Var2 = this.d;
        byte[] bArr2 = te8Var2.a;
        if (9400 - te8Var2.b < 188) {
            int a2 = te8Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, te8Var2.b, bArr2, r2, a2);
            }
            te8Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = te8Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = te8Var2.b;
                int i11 = te8Var2.c;
                byte[] bArr3 = te8Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                te8Var2.N(i12);
                int i13 = i12 + e38.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw we8.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = te8Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = te8Var2.m();
                if ((8388608 & m) != 0) {
                    te8Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                wae waeVar = (m & 16) != 0 ? (wae) sparseArray.get(i17) : null;
                if (waeVar == null) {
                    te8Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        te8Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        waeVar.c();
                    }
                }
                if (z3) {
                    int A = te8Var2.A();
                    i16 |= (te8Var2.A() & 64) != 0 ? b4 : r2;
                    te8Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    te8Var2.M(i13);
                    waeVar.a(i16, te8Var2);
                    te8Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                te8Var2.N(i13);
                return r2;
            }
            int i20 = te8Var2.c;
            int read = ((pg3) nf4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    wae waeVar2 = (wae) sparseArray.valueAt(i21);
                    if (waeVar2 instanceof un8) {
                        un8 un8Var = (un8) waeVar2;
                        byte b6 = (!z2 || un8Var.e()) ? b : r2;
                        byte b7 = un8Var.c;
                        if (((b7 == 3 && un8Var.j == -1) || b7 == b) && ((!z2 || !(un8Var.a instanceof bq5)) && b6 != 0)) {
                            un8Var.a(1, new te8());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            te8Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // mf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(nf4 nf4Var) {
        byte[] bArr = this.d.a;
        pg3 pg3Var = (pg3) nf4Var;
        pg3Var.e(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * e38.R2) + i] != 71) {
                    break;
                }
            }
            pg3Var.j(i, false);
            return true;
        }
        return false;
    }

    @Override // mf4
    public final void d(long j, long j2) {
        rs4 rs4Var;
        i4h.q(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ywd ywdVar = (ywd) list.get(i);
            boolean z = ywdVar.e() == -9223372036854775807L;
            if (!z) {
                long d = ywdVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                ywdVar.g(j2);
            }
        }
        if (j2 != 0 && (rs4Var = this.l) != null) {
            rs4Var.d(j2);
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
                ((wae) sparseArray.valueAt(i2)).c();
                i2++;
            }
        }
    }

    @Override // mf4
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        if ((this.b & 1) == 0) {
            of4Var = new mq4(of4Var, this.g);
        }
        this.m = of4Var;
    }

    @Override // mf4
    public final mf4 a() {
        return this;
    }

    @Override // mf4
    public final void release() {
    }
}
