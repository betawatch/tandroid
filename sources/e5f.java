// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e5f implements xb4 {
    public final byte a;
    public final int b;
    public final List c;
    public final r88 d;
    public final SparseIntArray e;
    public final ne f;
    public final dpb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final x79 k;
    public wo4 l;
    public zb4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public h5f r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public e5f(int i, int i2, dpb dpbVar, bre breVar, ne neVar) {
        this.f = neVar;
        this.a = i;
        this.b = i2;
        this.g = dpbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(breVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(breVar);
        }
        this.d = new r88(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new x79((byte) 1);
        this.m = zb4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (h5f) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new k8a(new uk9(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // xb4
    public final int b(yb4 yb4Var, p31 p31Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((td3) yb4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            x79 x79Var = this.k;
            if (j2 != -1 && !z2 && !x79Var.d) {
                int i = this.t;
                bre breVar = x79Var.b;
                r88 r88Var = x79Var.c;
                if (i <= 0) {
                    x79Var.a((td3) yb4Var);
                    return 0;
                }
                if (x79Var.f) {
                    if (x79Var.h == -9223372036854775807L) {
                        x79Var.a((td3) yb4Var);
                        return 0;
                    }
                    if (x79Var.e) {
                        long j4 = x79Var.g;
                        if (j4 == -9223372036854775807L) {
                            x79Var.a((td3) yb4Var);
                            return 0;
                        }
                        x79Var.i = breVar.c(x79Var.h) - breVar.b(j4);
                        x79Var.a((td3) yb4Var);
                        return 0;
                    }
                    td3 td3Var = (td3) yb4Var;
                    int min = (int) Math.min(112800L, td3Var.c);
                    if (td3Var.d != 0) {
                        p31Var.a = 0L;
                        return 1;
                    }
                    r88Var.K(min);
                    td3Var.f = 0;
                    td3Var.i(r88Var.a, 0, min, false);
                    int i2 = r88Var.b;
                    int i3 = r88Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (r88Var.a[i2] == 71) {
                            j = m4i.a(r88Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    x79Var.g = j;
                    x79Var.e = true;
                    return 0;
                }
                td3 td3Var2 = (td3) yb4Var;
                long j5 = td3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (td3Var2.d != j6) {
                    p31Var.a = j6;
                    return 1;
                }
                r88Var.K(min2);
                td3Var2.f = 0;
                td3Var2.i(r88Var.a, 0, min2, false);
                int i4 = r88Var.b;
                int i5 = r88Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = r88Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * ex7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = m4i.a(r88Var, i6, i);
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
                x79Var.h = j3;
                x79Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = x79Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    wo4 wo4Var = new wo4(new yji((byte) 14), new wq(this.t, x79Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = wo4Var;
                    this.m.h1(wo4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.h1(new pe0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((td3) yb4Var).d != 0) {
                    p31Var.a = 0L;
                    return b;
                }
            }
            wo4 wo4Var2 = this.l;
            r2 = z;
            if (wo4Var2 != null) {
                r2 = z;
                if (wo4Var2.c != null) {
                    return wo4Var2.a((td3) yb4Var, p31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        r88 r88Var2 = this.d;
        byte[] bArr2 = r88Var2.a;
        if (9400 - r88Var2.b < 188) {
            int a2 = r88Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, r88Var2.b, bArr2, r2, a2);
            }
            r88Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = r88Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = r88Var2.b;
                int i11 = r88Var2.c;
                byte[] bArr3 = r88Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                r88Var2.N(i12);
                int i13 = i12 + ex7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw u88.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = r88Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = r88Var2.m();
                if ((8388608 & m) != 0) {
                    r88Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                h5f h5fVar = (m & 16) != 0 ? (h5f) sparseArray.get(i17) : null;
                if (h5fVar == null) {
                    r88Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        r88Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        h5fVar.g();
                    }
                }
                if (z3) {
                    int A = r88Var2.A();
                    i16 |= (r88Var2.A() & 64) != 0 ? b4 : r2;
                    r88Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    r88Var2.M(i13);
                    h5fVar.a(i16, r88Var2);
                    r88Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                r88Var2.N(i13);
                return r2;
            }
            int i20 = r88Var2.c;
            int read = ((td3) yb4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    h5f h5fVar2 = (h5f) sparseArray.valueAt(i21);
                    if (h5fVar2 instanceof ih8) {
                        ih8 ih8Var = (ih8) h5fVar2;
                        byte b6 = (!z2 || ih8Var.c()) ? b : r2;
                        byte b7 = ih8Var.c;
                        if (((b7 == 3 && ih8Var.j == -1) || b7 == b) && ((!z2 || !(ih8Var.a instanceof pk5)) && b6 != 0)) {
                            ih8Var.a(1, new r88());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            r88Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // xb4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(yb4 yb4Var) {
        byte[] bArr = this.d.a;
        td3 td3Var = (td3) yb4Var;
        td3Var.i(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * ex7.R2) + i] != 71) {
                    break;
                }
            }
            td3Var.h(i, false);
            return true;
        }
        return false;
    }

    @Override // xb4
    public final void d(long j, long j2) {
        wo4 wo4Var;
        wyh.q(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            bre breVar = (bre) list.get(i);
            boolean z = breVar.e() == -9223372036854775807L;
            if (!z) {
                long d = breVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                breVar.g(j2);
            }
        }
        if (j2 != 0 && (wo4Var = this.l) != null) {
            wo4Var.d(j2);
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
                ((h5f) sparseArray.valueAt(i2)).g();
                i2++;
            }
        }
    }

    @Override // xb4
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override // xb4
    public final void f(zb4 zb4Var) {
        if ((this.b & 1) == 0) {
            zb4Var = new tm4(zb4Var, this.g);
        }
        this.m = zb4Var;
    }

    @Override // xb4
    public final xb4 a() {
        return this;
    }

    @Override // xb4
    public final void release() {
    }
}
