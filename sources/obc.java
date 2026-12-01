// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class obc implements k94 {
    public final byte a;
    public final int b;
    public final List c;
    public final n28 d;
    public final SparseIntArray e;
    public final dd f;
    public final tjb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final j29 k;
    public bm4 l;
    public m94 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public rbc r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public obc(int i, int i2, tjb tjbVar, zxb zxbVar, dd ddVar) {
        this.f = ddVar;
        this.a = i;
        this.b = i2;
        this.g = tjbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(zxbVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(zxbVar);
        }
        this.d = new n28(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new j29((byte) 1);
        this.m = m94.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (rbc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new h3a(new xhb(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // k94
    public final int b(l94 l94Var, h21 h21Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((ic3) l94Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            j29 j29Var = this.k;
            if (j2 != -1 && !z2 && !j29Var.d) {
                int i = this.t;
                zxb zxbVar = j29Var.b;
                n28 n28Var = j29Var.c;
                if (i <= 0) {
                    j29Var.a((ic3) l94Var);
                    return 0;
                }
                if (j29Var.f) {
                    if (j29Var.h == -9223372036854775807L) {
                        j29Var.a((ic3) l94Var);
                        return 0;
                    }
                    if (j29Var.e) {
                        long j4 = j29Var.g;
                        if (j4 == -9223372036854775807L) {
                            j29Var.a((ic3) l94Var);
                            return 0;
                        }
                        j29Var.i = zxbVar.c(j29Var.h) - zxbVar.b(j4);
                        j29Var.a((ic3) l94Var);
                        return 0;
                    }
                    ic3 ic3Var = (ic3) l94Var;
                    int min = (int) Math.min(112800L, ic3Var.c);
                    if (ic3Var.d != 0) {
                        h21Var.a = 0L;
                        return 1;
                    }
                    n28Var.K(min);
                    ic3Var.f = 0;
                    ic3Var.d(n28Var.a, 0, min, false);
                    int i2 = n28Var.b;
                    int i3 = n28Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (n28Var.a[i2] == 71) {
                            j = h7f.a(n28Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    j29Var.g = j;
                    j29Var.e = true;
                    return 0;
                }
                ic3 ic3Var2 = (ic3) l94Var;
                long j5 = ic3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (ic3Var2.d != j6) {
                    h21Var.a = j6;
                    return 1;
                }
                n28Var.K(min2);
                ic3Var2.f = 0;
                ic3Var2.d(n28Var.a, 0, min2, false);
                int i4 = n28Var.b;
                int i5 = n28Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = n28Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * or7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = h7f.a(n28Var, i6, i);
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
                j29Var.h = j3;
                j29Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = j29Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    bm4 bm4Var = new bm4(new nge(), new jp(this.t, j29Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = bm4Var;
                    this.m.f0(bm4Var.a);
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
                if (((ic3) l94Var).d != 0) {
                    h21Var.a = 0L;
                    return b;
                }
            }
            bm4 bm4Var2 = this.l;
            r2 = z;
            if (bm4Var2 != null) {
                r2 = z;
                if (bm4Var2.c != null) {
                    return bm4Var2.a((ic3) l94Var, h21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        n28 n28Var2 = this.d;
        byte[] bArr2 = n28Var2.a;
        if (9400 - n28Var2.b < 188) {
            int a2 = n28Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, n28Var2.b, bArr2, r2, a2);
            }
            n28Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = n28Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = n28Var2.b;
                int i11 = n28Var2.c;
                byte[] bArr3 = n28Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                n28Var2.N(i12);
                int i13 = i12 + or7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw q28.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = n28Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = n28Var2.m();
                if ((8388608 & m) != 0) {
                    n28Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                rbc rbcVar = (m & 16) != 0 ? (rbc) sparseArray.get(i17) : null;
                if (rbcVar == null) {
                    n28Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        n28Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        rbcVar.d();
                    }
                }
                if (z3) {
                    int A = n28Var2.A();
                    i16 |= (n28Var2.A() & 64) != 0 ? b4 : r2;
                    n28Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    n28Var2.M(i13);
                    rbcVar.a(i16, n28Var2);
                    n28Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                n28Var2.N(i13);
                return r2;
            }
            int i20 = n28Var2.c;
            int read = ((ic3) l94Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    rbc rbcVar2 = (rbc) sparseArray.valueAt(i21);
                    if (rbcVar2 instanceof nb8) {
                        nb8 nb8Var = (nb8) rbcVar2;
                        byte b6 = (!z2 || nb8Var.e()) ? b : r2;
                        byte b7 = nb8Var.c;
                        if (((b7 == 3 && nb8Var.j == -1) || b7 == b) && ((!z2 || !(nb8Var.a instanceof yg5)) && b6 != 0)) {
                            nb8Var.a(1, new n28());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            n28Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // k94
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(l94 l94Var) {
        byte[] bArr = this.d.a;
        ic3 ic3Var = (ic3) l94Var;
        ic3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * or7.R2) + i] != 71) {
                    break;
                }
            }
            ic3Var.l(i, false);
            return true;
        }
        return false;
    }

    @Override // k94
    public final void d(long j, long j2) {
        bm4 bm4Var;
        y1f.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            zxb zxbVar = (zxb) list.get(i);
            boolean z = zxbVar.e() == -9223372036854775807L;
            if (!z) {
                long d = zxbVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                zxbVar.g(j2);
            }
        }
        if (j2 != 0 && (bm4Var = this.l) != null) {
            bm4Var.d(j2);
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
                ((rbc) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // k94
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override // k94
    public final void f(m94 m94Var) {
        if ((this.b & 1) == 0) {
            m94Var = new wj4(m94Var, this.g);
        }
        this.m = m94Var;
    }

    @Override // k94
    public final k94 a() {
        return this;
    }

    @Override // k94
    public final void release() {
    }
}
