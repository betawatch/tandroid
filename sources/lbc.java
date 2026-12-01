// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class lbc implements l94 {
    public final byte a;
    public final int b;
    public final List c;
    public final m28 d;
    public final SparseIntArray e;
    public final dd f;
    public final sjb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final i29 k;
    public cm4 l;
    public n94 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public obc r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public lbc(int i, int i2, sjb sjbVar, xxb xxbVar, dd ddVar) {
        this.f = ddVar;
        this.a = i;
        this.b = i2;
        this.g = sjbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(xxbVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(xxbVar);
        }
        this.d = new m28(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new i29((byte) 1);
        this.m = n94.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (obc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new g3a(new whb(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // l94
    public final int b(m94 m94Var, h21 h21Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((ic3) m94Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            i29 i29Var = this.k;
            if (j2 != -1 && !z2 && !i29Var.d) {
                int i = this.t;
                xxb xxbVar = i29Var.b;
                m28 m28Var = i29Var.c;
                if (i <= 0) {
                    i29Var.a((ic3) m94Var);
                    return 0;
                }
                if (i29Var.f) {
                    if (i29Var.h == -9223372036854775807L) {
                        i29Var.a((ic3) m94Var);
                        return 0;
                    }
                    if (i29Var.e) {
                        long j4 = i29Var.g;
                        if (j4 == -9223372036854775807L) {
                            i29Var.a((ic3) m94Var);
                            return 0;
                        }
                        i29Var.i = xxbVar.c(i29Var.h) - xxbVar.b(j4);
                        i29Var.a((ic3) m94Var);
                        return 0;
                    }
                    ic3 ic3Var = (ic3) m94Var;
                    int min = (int) Math.min(112800L, ic3Var.c);
                    if (ic3Var.d != 0) {
                        h21Var.a = 0L;
                        return 1;
                    }
                    m28Var.K(min);
                    ic3Var.f = 0;
                    ic3Var.d(m28Var.a, 0, min, false);
                    int i2 = m28Var.b;
                    int i3 = m28Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (m28Var.a[i2] == 71) {
                            j = g7f.a(m28Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    i29Var.g = j;
                    i29Var.e = true;
                    return 0;
                }
                ic3 ic3Var2 = (ic3) m94Var;
                long j5 = ic3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (ic3Var2.d != j6) {
                    h21Var.a = j6;
                    return 1;
                }
                m28Var.K(min2);
                ic3Var2.f = 0;
                ic3Var2.d(m28Var.a, 0, min2, false);
                int i4 = m28Var.b;
                int i5 = m28Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = m28Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * nr7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = g7f.a(m28Var, i6, i);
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
                i29Var.h = j3;
                i29Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = i29Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    cm4 cm4Var = new cm4(new mge(), new jp(this.t, i29Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = cm4Var;
                    this.m.f0(cm4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.f0(new ad0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((ic3) m94Var).d != 0) {
                    h21Var.a = 0L;
                    return b;
                }
            }
            cm4 cm4Var2 = this.l;
            r2 = z;
            if (cm4Var2 != null) {
                r2 = z;
                if (cm4Var2.c != null) {
                    return cm4Var2.a((ic3) m94Var, h21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        m28 m28Var2 = this.d;
        byte[] bArr2 = m28Var2.a;
        if (9400 - m28Var2.b < 188) {
            int a2 = m28Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, m28Var2.b, bArr2, r2, a2);
            }
            m28Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = m28Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = m28Var2.b;
                int i11 = m28Var2.c;
                byte[] bArr3 = m28Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                m28Var2.N(i12);
                int i13 = i12 + nr7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw p28.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = m28Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = m28Var2.m();
                if ((8388608 & m) != 0) {
                    m28Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                obc obcVar = (m & 16) != 0 ? (obc) sparseArray.get(i17) : null;
                if (obcVar == null) {
                    m28Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        m28Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        obcVar.d();
                    }
                }
                if (z3) {
                    int A = m28Var2.A();
                    i16 |= (m28Var2.A() & 64) != 0 ? b4 : r2;
                    m28Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    m28Var2.M(i13);
                    obcVar.a(i16, m28Var2);
                    m28Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                m28Var2.N(i13);
                return r2;
            }
            int i20 = m28Var2.c;
            int read = ((ic3) m94Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    obc obcVar2 = (obc) sparseArray.valueAt(i21);
                    if (obcVar2 instanceof mb8) {
                        mb8 mb8Var = (mb8) obcVar2;
                        byte b6 = (!z2 || mb8Var.e()) ? b : r2;
                        byte b7 = mb8Var.c;
                        if (((b7 == 3 && mb8Var.j == -1) || b7 == b) && ((!z2 || !(mb8Var.a instanceof zg5)) && b6 != 0)) {
                            mb8Var.a(1, new m28());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            m28Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // l94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(m94 m94Var) {
        byte[] bArr = this.d.a;
        ic3 ic3Var = (ic3) m94Var;
        ic3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * nr7.R2) + i] != 71) {
                    break;
                }
            }
            ic3Var.l(i, false);
            return true;
        }
        return false;
    }

    @Override // l94
    public final void d(long j, long j2) {
        cm4 cm4Var;
        x1f.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            xxb xxbVar = (xxb) list.get(i);
            boolean z = xxbVar.e() == -9223372036854775807L;
            if (!z) {
                long d = xxbVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                xxbVar.g(j2);
            }
        }
        if (j2 != 0 && (cm4Var = this.l) != null) {
            cm4Var.d(j2);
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
                ((obc) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // l94
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override // l94
    public final void f(n94 n94Var) {
        if ((this.b & 1) == 0) {
            n94Var = new wj4(n94Var, this.g);
        }
        this.m = n94Var;
    }

    @Override // l94
    public final l94 a() {
        return this;
    }

    @Override // l94
    public final void release() {
    }
}
