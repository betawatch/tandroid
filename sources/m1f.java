// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class m1f implements wb4 {
    public final byte a;
    public final int b;
    public final List c;
    public final z68 d;
    public final SparseIntArray e;
    public final ne f;
    public final vmb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final e69 k;
    public vo4 l;
    public yb4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public p1f r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public m1f(int i, int i2, vmb vmbVar, aoe aoeVar, ne neVar) {
        this.f = neVar;
        this.a = i;
        this.b = i2;
        this.g = vmbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(aoeVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(aoeVar);
        }
        this.d = new z68(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new e69((byte) 1);
        this.m = yb4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (p1f) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new p6a(new cj9(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // wb4
    public final int b(xb4 xb4Var, o31 o31Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((sd3) xb4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            e69 e69Var = this.k;
            if (j2 != -1 && !z2 && !e69Var.d) {
                int i = this.t;
                aoe aoeVar = e69Var.b;
                z68 z68Var = e69Var.c;
                if (i <= 0) {
                    e69Var.a((sd3) xb4Var);
                    return 0;
                }
                if (e69Var.f) {
                    if (e69Var.h == -9223372036854775807L) {
                        e69Var.a((sd3) xb4Var);
                        return 0;
                    }
                    if (e69Var.e) {
                        long j4 = e69Var.g;
                        if (j4 == -9223372036854775807L) {
                            e69Var.a((sd3) xb4Var);
                            return 0;
                        }
                        e69Var.i = aoeVar.c(e69Var.h) - aoeVar.b(j4);
                        e69Var.a((sd3) xb4Var);
                        return 0;
                    }
                    sd3 sd3Var = (sd3) xb4Var;
                    int min = (int) Math.min(112800L, sd3Var.c);
                    if (sd3Var.d != 0) {
                        o31Var.a = 0L;
                        return 1;
                    }
                    z68Var.K(min);
                    sd3Var.f = 0;
                    sd3Var.i(z68Var.a, 0, min, false);
                    int i2 = z68Var.b;
                    int i3 = z68Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (z68Var.a[i2] == 71) {
                            j = w0i.a(z68Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    e69Var.g = j;
                    e69Var.e = true;
                    return 0;
                }
                sd3 sd3Var2 = (sd3) xb4Var;
                long j5 = sd3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (sd3Var2.d != j6) {
                    o31Var.a = j6;
                    return 1;
                }
                z68Var.K(min2);
                sd3Var2.f = 0;
                sd3Var2.i(z68Var.a, 0, min2, false);
                int i4 = z68Var.b;
                int i5 = z68Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = z68Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * yv7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = w0i.a(z68Var, i6, i);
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
                e69Var.h = j3;
                e69Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = e69Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    vo4 vo4Var = new vo4(new egi((byte) 14), new wq(this.t, e69Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = vo4Var;
                    this.m.Z0(vo4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.Z0(new pe0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((sd3) xb4Var).d != 0) {
                    o31Var.a = 0L;
                    return b;
                }
            }
            vo4 vo4Var2 = this.l;
            r2 = z;
            if (vo4Var2 != null) {
                r2 = z;
                if (vo4Var2.c != null) {
                    return vo4Var2.a((sd3) xb4Var, o31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        z68 z68Var2 = this.d;
        byte[] bArr2 = z68Var2.a;
        if (9400 - z68Var2.b < 188) {
            int a2 = z68Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, z68Var2.b, bArr2, r2, a2);
            }
            z68Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = z68Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = z68Var2.b;
                int i11 = z68Var2.c;
                byte[] bArr3 = z68Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                z68Var2.N(i12);
                int i13 = i12 + yv7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw c78.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = z68Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = z68Var2.m();
                if ((8388608 & m) != 0) {
                    z68Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                p1f p1fVar = (m & 16) != 0 ? (p1f) sparseArray.get(i17) : null;
                if (p1fVar == null) {
                    z68Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        z68Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        p1fVar.g();
                    }
                }
                if (z3) {
                    int A = z68Var2.A();
                    i16 |= (z68Var2.A() & 64) != 0 ? b4 : r2;
                    z68Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    z68Var2.M(i13);
                    p1fVar.a(i16, z68Var2);
                    z68Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                z68Var2.N(i13);
                return r2;
            }
            int i20 = z68Var2.c;
            int read = ((sd3) xb4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    p1f p1fVar2 = (p1f) sparseArray.valueAt(i21);
                    if (p1fVar2 instanceof qf8) {
                        qf8 qf8Var = (qf8) p1fVar2;
                        byte b6 = (!z2 || qf8Var.c()) ? b : r2;
                        byte b7 = qf8Var.c;
                        if (((b7 == 3 && qf8Var.j == -1) || b7 == b) && ((!z2 || !(qf8Var.a instanceof nk5)) && b6 != 0)) {
                            qf8Var.a(1, new z68());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            z68Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // wb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(xb4 xb4Var) {
        byte[] bArr = this.d.a;
        sd3 sd3Var = (sd3) xb4Var;
        sd3Var.i(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * yv7.R2) + i] != 71) {
                    break;
                }
            }
            sd3Var.h(i, false);
            return true;
        }
        return false;
    }

    @Override // wb4
    public final void d(long j, long j2) {
        vo4 vo4Var;
        evh.q(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            aoe aoeVar = (aoe) list.get(i);
            boolean z = aoeVar.e() == -9223372036854775807L;
            if (!z) {
                long d = aoeVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                aoeVar.g(j2);
            }
        }
        if (j2 != 0 && (vo4Var = this.l) != null) {
            vo4Var.d(j2);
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
                ((p1f) sparseArray.valueAt(i2)).g();
                i2++;
            }
        }
    }

    @Override // wb4
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override // wb4
    public final void f(yb4 yb4Var) {
        if ((this.b & 1) == 0) {
            yb4Var = new sm4(yb4Var, this.g);
        }
        this.m = yb4Var;
    }

    @Override // wb4
    public final wb4 a() {
        return this;
    }

    @Override // wb4
    public final void release() {
    }
}
