// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rgc implements bb4 {
    public final byte a;
    public final int b;
    public final List c;
    public final s68 d;
    public final SparseIntArray e;
    public final qd f;
    public final rob g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final u69 k;
    public ao4 l;
    public db4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public ugc r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public rgc(int i, int i2, rob robVar, c3c c3cVar, qd qdVar) {
        this.f = qdVar;
        this.a = i;
        this.b = i2;
        this.g = robVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(c3cVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(c3cVar);
        }
        this.d = new s68(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new u69((byte) 1);
        this.m = db4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (ugc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new i7a(new qgc(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // bb4
    public final int b(cb4 cb4Var, e31 e31Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((yd3) cb4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            u69 u69Var = this.k;
            if (j2 != -1 && !z2 && !u69Var.d) {
                int i = this.t;
                c3c c3cVar = u69Var.b;
                s68 s68Var = u69Var.c;
                if (i <= 0) {
                    u69Var.a((yd3) cb4Var);
                    return 0;
                }
                if (u69Var.f) {
                    if (u69Var.h == -9223372036854775807L) {
                        u69Var.a((yd3) cb4Var);
                        return 0;
                    }
                    if (u69Var.e) {
                        long j4 = u69Var.g;
                        if (j4 == -9223372036854775807L) {
                            u69Var.a((yd3) cb4Var);
                            return 0;
                        }
                        u69Var.i = c3cVar.c(u69Var.h) - c3cVar.b(j4);
                        u69Var.a((yd3) cb4Var);
                        return 0;
                    }
                    yd3 yd3Var = (yd3) cb4Var;
                    int min = (int) Math.min(112800L, yd3Var.c);
                    if (yd3Var.d != 0) {
                        e31Var.a = 0L;
                        return 1;
                    }
                    s68Var.K(min);
                    yd3Var.f = 0;
                    yd3Var.f(s68Var.a, 0, min, false);
                    int i2 = s68Var.b;
                    int i3 = s68Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (s68Var.a[i2] == 71) {
                            j = zcf.a(s68Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    u69Var.g = j;
                    u69Var.e = true;
                    return 0;
                }
                yd3 yd3Var2 = (yd3) cb4Var;
                long j5 = yd3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (yd3Var2.d != j6) {
                    e31Var.a = j6;
                    return 1;
                }
                s68Var.K(min2);
                yd3Var2.f = 0;
                yd3Var2.f(s68Var.a, 0, min2, false);
                int i4 = s68Var.b;
                int i5 = s68Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = s68Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * rv7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = zcf.a(s68Var, i6, i);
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
                u69Var.h = j3;
                u69Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = u69Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    ao4 ao4Var = new ao4(new ule(), new kq(this.t, u69Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = ao4Var;
                    this.m.w0(ao4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.w0(new zd0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((yd3) cb4Var).d != 0) {
                    e31Var.a = 0L;
                    return b;
                }
            }
            ao4 ao4Var2 = this.l;
            r2 = z;
            if (ao4Var2 != null) {
                r2 = z;
                if (ao4Var2.c != null) {
                    return ao4Var2.a((yd3) cb4Var, e31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        s68 s68Var2 = this.d;
        byte[] bArr2 = s68Var2.a;
        if (9400 - s68Var2.b < 188) {
            int a2 = s68Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, s68Var2.b, bArr2, r2, a2);
            }
            s68Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = s68Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = s68Var2.b;
                int i11 = s68Var2.c;
                byte[] bArr3 = s68Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                s68Var2.N(i12);
                int i13 = i12 + rv7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw v68.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = s68Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = s68Var2.m();
                if ((8388608 & m) != 0) {
                    s68Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                ugc ugcVar = (m & 16) != 0 ? (ugc) sparseArray.get(i17) : null;
                if (ugcVar == null) {
                    s68Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        s68Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        ugcVar.d();
                    }
                }
                if (z3) {
                    int A = s68Var2.A();
                    i16 |= (s68Var2.A() & 64) != 0 ? b4 : r2;
                    s68Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    s68Var2.M(i13);
                    ugcVar.a(i16, s68Var2);
                    s68Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                s68Var2.N(i13);
                return r2;
            }
            int i20 = s68Var2.c;
            int read = ((yd3) cb4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    ugc ugcVar2 = (ugc) sparseArray.valueAt(i21);
                    if (ugcVar2 instanceof tf8) {
                        tf8 tf8Var = (tf8) ugcVar2;
                        byte b6 = (!z2 || tf8Var.e()) ? b : r2;
                        byte b7 = tf8Var.c;
                        if (((b7 == 3 && tf8Var.j == -1) || b7 == b) && ((!z2 || !(tf8Var.a instanceof ik5)) && b6 != 0)) {
                            tf8Var.a(1, new s68());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            s68Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // bb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(cb4 cb4Var) {
        byte[] bArr = this.d.a;
        yd3 yd3Var = (yd3) cb4Var;
        yd3Var.f(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * rv7.R2) + i] != 71) {
                    break;
                }
            }
            yd3Var.l(i, false);
            return true;
        }
        return false;
    }

    @Override // bb4
    public final void d(long j, long j2) {
        ao4 ao4Var;
        k7f.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            c3c c3cVar = (c3c) list.get(i);
            boolean z = c3cVar.e() == -9223372036854775807L;
            if (!z) {
                long d = c3cVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                c3cVar.g(j2);
            }
        }
        if (j2 != 0 && (ao4Var = this.l) != null) {
            ao4Var.d(j2);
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
                ((ugc) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // bb4
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        if ((this.b & 1) == 0) {
            db4Var = new vl4(db4Var, this.g);
        }
        this.m = db4Var;
    }

    @Override // bb4
    public final bb4 a() {
        return this;
    }

    @Override // bb4
    public final void release() {
    }
}
