// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class k9c implements h94 {
    public final byte a;
    public final int b;
    public final List c;
    public final n08 d;
    public final SparseIntArray e;
    public final ee f;
    public final qhb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final e09 k;
    public hl4 l;
    public j94 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public n9c r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public k9c(int i, int i2, qhb qhbVar, wvb wvbVar, ee eeVar) {
        this.f = eeVar;
        this.a = i;
        this.b = i2;
        this.g = qhbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(wvbVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(wvbVar);
        }
        this.d = new n08(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new e09((byte) 1);
        this.m = j94.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (n9c) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new f1a(new ufb(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // h94
    public final int b(i94 i94Var, v21 v21Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((kc3) i94Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            e09 e09Var = this.k;
            if (j2 != -1 && !z2 && !e09Var.d) {
                int i = this.t;
                wvb wvbVar = e09Var.b;
                n08 n08Var = e09Var.c;
                if (i <= 0) {
                    e09Var.a((kc3) i94Var);
                    return 0;
                }
                if (e09Var.f) {
                    if (e09Var.h == -9223372036854775807L) {
                        e09Var.a((kc3) i94Var);
                        return 0;
                    }
                    if (e09Var.e) {
                        long j4 = e09Var.g;
                        if (j4 == -9223372036854775807L) {
                            e09Var.a((kc3) i94Var);
                            return 0;
                        }
                        e09Var.i = wvbVar.c(e09Var.h) - wvbVar.b(j4);
                        e09Var.a((kc3) i94Var);
                        return 0;
                    }
                    kc3 kc3Var = (kc3) i94Var;
                    int min = (int) Math.min(112800L, kc3Var.c);
                    if (kc3Var.d != 0) {
                        v21Var.a = 0L;
                        return 1;
                    }
                    n08Var.K(min);
                    kc3Var.f = 0;
                    kc3Var.d(n08Var.a, 0, min, false);
                    int i2 = n08Var.b;
                    int i3 = n08Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (n08Var.a[i2] == 71) {
                            j = b4f.a(n08Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    e09Var.g = j;
                    e09Var.e = true;
                    return 0;
                }
                kc3 kc3Var2 = (kc3) i94Var;
                long j5 = kc3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (kc3Var2.d != j6) {
                    v21Var.a = j6;
                    return 1;
                }
                n08Var.K(min2);
                kc3Var2.f = 0;
                kc3Var2.d(n08Var.a, 0, min2, false);
                int i4 = n08Var.b;
                int i5 = n08Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = n08Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * op7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = b4f.a(n08Var, i6, i);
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
                e09Var.h = j3;
                e09Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = e09Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    hl4 hl4Var = new hl4(new dee(), new kq(this.t, e09Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = hl4Var;
                    this.m.m0(hl4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.m0(new qd0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((kc3) i94Var).d != 0) {
                    v21Var.a = 0L;
                    return b;
                }
            }
            hl4 hl4Var2 = this.l;
            r2 = z;
            if (hl4Var2 != null) {
                r2 = z;
                if (hl4Var2.c != null) {
                    return hl4Var2.a((kc3) i94Var, v21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        n08 n08Var2 = this.d;
        byte[] bArr2 = n08Var2.a;
        if (9400 - n08Var2.b < 188) {
            int a2 = n08Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, n08Var2.b, bArr2, r2, a2);
            }
            n08Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = n08Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = n08Var2.b;
                int i11 = n08Var2.c;
                byte[] bArr3 = n08Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                n08Var2.N(i12);
                int i13 = i12 + op7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw q08.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = n08Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = n08Var2.m();
                if ((8388608 & m) != 0) {
                    n08Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                n9c n9cVar = (m & 16) != 0 ? (n9c) sparseArray.get(i17) : null;
                if (n9cVar == null) {
                    n08Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        n08Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        n9cVar.d();
                    }
                }
                if (z3) {
                    int A = n08Var2.A();
                    i16 |= (n08Var2.A() & 64) != 0 ? b4 : r2;
                    n08Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    n08Var2.M(i13);
                    n9cVar.a(i16, n08Var2);
                    n08Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                n08Var2.N(i13);
                return r2;
            }
            int i20 = n08Var2.c;
            int read = ((kc3) i94Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    n9c n9cVar2 = (n9c) sparseArray.valueAt(i21);
                    if (n9cVar2 instanceof m98) {
                        m98 m98Var = (m98) n9cVar2;
                        byte b6 = (!z2 || m98Var.e()) ? b : r2;
                        byte b7 = m98Var.c;
                        if (((b7 == 3 && m98Var.j == -1) || b7 == b) && ((!z2 || !(m98Var.a instanceof sf5)) && b6 != 0)) {
                            m98Var.a(1, new n08());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            n08Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // h94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(i94 i94Var) {
        byte[] bArr = this.d.a;
        kc3 kc3Var = (kc3) i94Var;
        kc3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * op7.R2) + i] != 71) {
                    break;
                }
            }
            kc3Var.m(i, false);
            return true;
        }
        return false;
    }

    @Override // h94
    public final void d(long j, long j2) {
        hl4 hl4Var;
        kze.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            wvb wvbVar = (wvb) list.get(i);
            boolean z = wvbVar.e() == -9223372036854775807L;
            if (!z) {
                long d = wvbVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                wvbVar.g(j2);
            }
        }
        if (j2 != 0 && (hl4Var = this.l) != null) {
            hl4Var.d(j2);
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
                ((n9c) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // h94
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override // h94
    public final void f(j94 j94Var) {
        if ((this.b & 1) == 0) {
            j94Var = new bj4(j94Var, this.g);
        }
        this.m = j94Var;
    }

    @Override // h94
    public final h94 a() {
        return this;
    }

    @Override // h94
    public final void release() {
    }
}
