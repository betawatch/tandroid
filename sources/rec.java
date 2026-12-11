// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rec implements la4 {
    public final byte a;
    public final int b;
    public final List c;
    public final o58 d;
    public final SparseIntArray e;
    public final pd f;
    public final zmb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final q59 k;
    public kn4 l;
    public na4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public uec r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public rec(int i, int i2, zmb zmbVar, d1c d1cVar, pd pdVar) {
        this.f = pdVar;
        this.a = i;
        this.b = i2;
        this.g = zmbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(d1cVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(d1cVar);
        }
        this.d = new o58(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new q59((byte) 1);
        this.m = na4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (uec) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new b6a(new qec(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // la4
    public final int b(ma4 ma4Var, e31 e31Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((kd3) ma4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            q59 q59Var = this.k;
            if (j2 != -1 && !z2 && !q59Var.d) {
                int i = this.t;
                d1c d1cVar = q59Var.b;
                o58 o58Var = q59Var.c;
                if (i <= 0) {
                    q59Var.a((kd3) ma4Var);
                    return 0;
                }
                if (q59Var.f) {
                    if (q59Var.h == -9223372036854775807L) {
                        q59Var.a((kd3) ma4Var);
                        return 0;
                    }
                    if (q59Var.e) {
                        long j4 = q59Var.g;
                        if (j4 == -9223372036854775807L) {
                            q59Var.a((kd3) ma4Var);
                            return 0;
                        }
                        q59Var.i = d1cVar.c(q59Var.h) - d1cVar.b(j4);
                        q59Var.a((kd3) ma4Var);
                        return 0;
                    }
                    kd3 kd3Var = (kd3) ma4Var;
                    int min = (int) Math.min(112800L, kd3Var.c);
                    if (kd3Var.d != 0) {
                        e31Var.a = 0L;
                        return 1;
                    }
                    o58Var.K(min);
                    kd3Var.f = 0;
                    kd3Var.d(o58Var.a, 0, min, false);
                    int i2 = o58Var.b;
                    int i3 = o58Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (o58Var.a[i2] == 71) {
                            j = uaf.a(o58Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    q59Var.g = j;
                    q59Var.e = true;
                    return 0;
                }
                kd3 kd3Var2 = (kd3) ma4Var;
                long j5 = kd3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (kd3Var2.d != j6) {
                    e31Var.a = j6;
                    return 1;
                }
                o58Var.K(min2);
                kd3Var2.f = 0;
                kd3Var2.d(o58Var.a, 0, min2, false);
                int i4 = o58Var.b;
                int i5 = o58Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = o58Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * ru7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = uaf.a(o58Var, i6, i);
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
                q59Var.h = j3;
                q59Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = q59Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    kn4 kn4Var = new kn4(new rje(), new jq(this.t, q59Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = kn4Var;
                    this.m.Q0(kn4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.Q0(new yd0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((kd3) ma4Var).d != 0) {
                    e31Var.a = 0L;
                    return b;
                }
            }
            kn4 kn4Var2 = this.l;
            r2 = z;
            if (kn4Var2 != null) {
                r2 = z;
                if (kn4Var2.c != null) {
                    return kn4Var2.a((kd3) ma4Var, e31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        o58 o58Var2 = this.d;
        byte[] bArr2 = o58Var2.a;
        if (9400 - o58Var2.b < 188) {
            int a2 = o58Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, o58Var2.b, bArr2, r2, a2);
            }
            o58Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = o58Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = o58Var2.b;
                int i11 = o58Var2.c;
                byte[] bArr3 = o58Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                o58Var2.N(i12);
                int i13 = i12 + ru7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw r58.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = o58Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = o58Var2.m();
                if ((8388608 & m) != 0) {
                    o58Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                uec uecVar = (m & 16) != 0 ? (uec) sparseArray.get(i17) : null;
                if (uecVar == null) {
                    o58Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        o58Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        uecVar.d();
                    }
                }
                if (z3) {
                    int A = o58Var2.A();
                    i16 |= (o58Var2.A() & 64) != 0 ? b4 : r2;
                    o58Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    o58Var2.M(i13);
                    uecVar.a(i16, o58Var2);
                    o58Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                o58Var2.N(i13);
                return r2;
            }
            int i20 = o58Var2.c;
            int read = ((kd3) ma4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    uec uecVar2 = (uec) sparseArray.valueAt(i21);
                    if (uecVar2 instanceof oe8) {
                        oe8 oe8Var = (oe8) uecVar2;
                        byte b6 = (!z2 || oe8Var.e()) ? b : r2;
                        byte b7 = oe8Var.c;
                        if (((b7 == 3 && oe8Var.j == -1) || b7 == b) && ((!z2 || !(oe8Var.a instanceof lj5)) && b6 != 0)) {
                            oe8Var.a(1, new o58());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            o58Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // la4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(ma4 ma4Var) {
        byte[] bArr = this.d.a;
        kd3 kd3Var = (kd3) ma4Var;
        kd3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * ru7.R2) + i] != 71) {
                    break;
                }
            }
            kd3Var.l(i, false);
            return true;
        }
        return false;
    }

    @Override // la4
    public final void d(long j, long j2) {
        kn4 kn4Var;
        g5f.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            d1c d1cVar = (d1c) list.get(i);
            boolean z = d1cVar.e() == -9223372036854775807L;
            if (!z) {
                long d = d1cVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                d1cVar.g(j2);
            }
        }
        if (j2 != 0 && (kn4Var = this.l) != null) {
            kn4Var.d(j2);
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
                ((uec) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // la4
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override // la4
    public final void f(na4 na4Var) {
        if ((this.b & 1) == 0) {
            na4Var = new hl4(na4Var, this.g);
        }
        this.m = na4Var;
    }

    @Override // la4
    public final la4 a() {
        return this;
    }

    @Override // la4
    public final void release() {
    }
}
