// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class gac implements p84 {
    public final byte a;
    public final int b;
    public final List c;
    public final i18 d;
    public final SparseIntArray e;
    public final ed f;
    public final nib g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final f19 k;
    public el4 l;
    public r84 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public jac r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public gac(int i, int i2, nib nibVar, rwb rwbVar, ed edVar) {
        this.f = edVar;
        this.a = i;
        this.b = i2;
        this.g = nibVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(rwbVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(rwbVar);
        }
        this.d = new i18(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new f19((byte) 1);
        this.m = r84.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (jac) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new e2a(new gbb(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // p84
    public final int b(q84 q84Var, w11 w11Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((ob3) q84Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            f19 f19Var = this.k;
            if (j2 != -1 && !z2 && !f19Var.d) {
                int i = this.t;
                rwb rwbVar = f19Var.b;
                i18 i18Var = f19Var.c;
                if (i <= 0) {
                    f19Var.a((ob3) q84Var);
                    return 0;
                }
                if (f19Var.f) {
                    if (f19Var.h == -9223372036854775807L) {
                        f19Var.a((ob3) q84Var);
                        return 0;
                    }
                    if (f19Var.e) {
                        long j4 = f19Var.g;
                        if (j4 == -9223372036854775807L) {
                            f19Var.a((ob3) q84Var);
                            return 0;
                        }
                        f19Var.i = rwbVar.c(f19Var.h) - rwbVar.b(j4);
                        f19Var.a((ob3) q84Var);
                        return 0;
                    }
                    ob3 ob3Var = (ob3) q84Var;
                    int min = (int) Math.min(112800L, ob3Var.c);
                    if (ob3Var.d != 0) {
                        w11Var.a = 0L;
                        return 1;
                    }
                    i18Var.K(min);
                    ob3Var.f = 0;
                    ob3Var.d(i18Var.a, 0, min, false);
                    int i2 = i18Var.b;
                    int i3 = i18Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (i18Var.a[i2] == 71) {
                            j = b6f.a(i18Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    f19Var.g = j;
                    f19Var.e = true;
                    return 0;
                }
                ob3 ob3Var2 = (ob3) q84Var;
                long j5 = ob3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (ob3Var2.d != j6) {
                    w11Var.a = j6;
                    return 1;
                }
                i18Var.K(min2);
                ob3Var2.f = 0;
                ob3Var2.d(i18Var.a, 0, min2, false);
                int i4 = i18Var.b;
                int i5 = i18Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = i18Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * lq7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = b6f.a(i18Var, i6, i);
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
                f19Var.h = j3;
                f19Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = f19Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    el4 el4Var = new el4(new jfe(), new kp(this.t, f19Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = el4Var;
                    this.m.m0(el4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.m0(new qc0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((ob3) q84Var).d != 0) {
                    w11Var.a = 0L;
                    return b;
                }
            }
            el4 el4Var2 = this.l;
            r2 = z;
            if (el4Var2 != null) {
                r2 = z;
                if (el4Var2.c != null) {
                    return el4Var2.a((ob3) q84Var, w11Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        i18 i18Var2 = this.d;
        byte[] bArr2 = i18Var2.a;
        if (9400 - i18Var2.b < 188) {
            int a2 = i18Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, i18Var2.b, bArr2, r2, a2);
            }
            i18Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = i18Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = i18Var2.b;
                int i11 = i18Var2.c;
                byte[] bArr3 = i18Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                i18Var2.N(i12);
                int i13 = i12 + lq7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw l18.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = i18Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = i18Var2.m();
                if ((8388608 & m) != 0) {
                    i18Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                jac jacVar = (m & 16) != 0 ? (jac) sparseArray.get(i17) : null;
                if (jacVar == null) {
                    i18Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        i18Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        jacVar.d();
                    }
                }
                if (z3) {
                    int A = i18Var2.A();
                    i16 |= (i18Var2.A() & 64) != 0 ? b4 : r2;
                    i18Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    i18Var2.M(i13);
                    jacVar.a(i16, i18Var2);
                    i18Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                i18Var2.N(i13);
                return r2;
            }
            int i20 = i18Var2.c;
            int read = ((ob3) q84Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    jac jacVar2 = (jac) sparseArray.valueAt(i21);
                    if (jacVar2 instanceof ia8) {
                        ia8 ia8Var = (ia8) jacVar2;
                        byte b6 = (!z2 || ia8Var.e()) ? b : r2;
                        byte b7 = ia8Var.c;
                        if (((b7 == 3 && ia8Var.j == -1) || b7 == b) && ((!z2 || !(ia8Var.a instanceof bg5)) && b6 != 0)) {
                            ia8Var.a(1, new i18());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            i18Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // p84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(q84 q84Var) {
        byte[] bArr = this.d.a;
        ob3 ob3Var = (ob3) q84Var;
        ob3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * lq7.R2) + i] != 71) {
                    break;
                }
            }
            ob3Var.m(i, false);
            return true;
        }
        return false;
    }

    @Override // p84
    public final void d(long j, long j2) {
        el4 el4Var;
        u0f.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            rwb rwbVar = (rwb) list.get(i);
            boolean z = rwbVar.e() == -9223372036854775807L;
            if (!z) {
                long d = rwbVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                rwbVar.g(j2);
            }
        }
        if (j2 != 0 && (el4Var = this.l) != null) {
            el4Var.d(j2);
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
                ((jac) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // p84
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override // p84
    public final void f(r84 r84Var) {
        if ((this.b & 1) == 0) {
            r84Var = new zi4(r84Var, this.g);
        }
        this.m = r84Var;
    }

    @Override // p84
    public final p84 a() {
        return this;
    }

    @Override // p84
    public final void release() {
    }
}
