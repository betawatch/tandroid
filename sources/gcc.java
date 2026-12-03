// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class gcc implements ea4 {
    public final byte a;
    public final int b;
    public final List c;
    public final c38 d;
    public final SparseIntArray e;
    public final ld f;
    public final lkb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final z29 k;
    public vm4 l;
    public ga4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public jcc r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public gcc(int i, int i2, lkb lkbVar, ryb rybVar, ld ldVar) {
        this.f = ldVar;
        this.a = i;
        this.b = i2;
        this.g = lkbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(rybVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(rybVar);
        }
        this.d = new c38(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new z29((byte) 1);
        this.m = ga4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (jcc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new w3a(new pib(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // ea4
    public final int b(fa4 fa4Var, t21 t21Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((bd3) fa4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            z29 z29Var = this.k;
            if (j2 != -1 && !z2 && !z29Var.d) {
                int i = this.t;
                ryb rybVar = z29Var.b;
                c38 c38Var = z29Var.c;
                if (i <= 0) {
                    z29Var.a((bd3) fa4Var);
                    return 0;
                }
                if (z29Var.f) {
                    if (z29Var.h == -9223372036854775807L) {
                        z29Var.a((bd3) fa4Var);
                        return 0;
                    }
                    if (z29Var.e) {
                        long j4 = z29Var.g;
                        if (j4 == -9223372036854775807L) {
                            z29Var.a((bd3) fa4Var);
                            return 0;
                        }
                        z29Var.i = rybVar.c(z29Var.h) - rybVar.b(j4);
                        z29Var.a((bd3) fa4Var);
                        return 0;
                    }
                    bd3 bd3Var = (bd3) fa4Var;
                    int min = (int) Math.min(112800L, bd3Var.c);
                    if (bd3Var.d != 0) {
                        t21Var.a = 0L;
                        return 1;
                    }
                    c38Var.K(min);
                    bd3Var.f = 0;
                    bd3Var.d(c38Var.a, 0, min, false);
                    int i2 = c38Var.b;
                    int i3 = c38Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (c38Var.a[i2] == 71) {
                            j = f8f.a(c38Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    z29Var.g = j;
                    z29Var.e = true;
                    return 0;
                }
                bd3 bd3Var2 = (bd3) fa4Var;
                long j5 = bd3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (bd3Var2.d != j6) {
                    t21Var.a = j6;
                    return 1;
                }
                c38Var.K(min2);
                bd3Var2.f = 0;
                bd3Var2.d(c38Var.a, 0, min2, false);
                int i4 = c38Var.b;
                int i5 = c38Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = c38Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * ds7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = f8f.a(c38Var, i6, i);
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
                z29Var.h = j3;
                z29Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = z29Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    vm4 vm4Var = new vm4(new khe(), new wp(this.t, z29Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = vm4Var;
                    this.m.m0(vm4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.m0(new nd0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((bd3) fa4Var).d != 0) {
                    t21Var.a = 0L;
                    return b;
                }
            }
            vm4 vm4Var2 = this.l;
            r2 = z;
            if (vm4Var2 != null) {
                r2 = z;
                if (vm4Var2.c != null) {
                    return vm4Var2.a((bd3) fa4Var, t21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        c38 c38Var2 = this.d;
        byte[] bArr2 = c38Var2.a;
        if (9400 - c38Var2.b < 188) {
            int a2 = c38Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, c38Var2.b, bArr2, r2, a2);
            }
            c38Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = c38Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = c38Var2.b;
                int i11 = c38Var2.c;
                byte[] bArr3 = c38Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                c38Var2.N(i12);
                int i13 = i12 + ds7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw f38.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = c38Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = c38Var2.m();
                if ((8388608 & m) != 0) {
                    c38Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                jcc jccVar = (m & 16) != 0 ? (jcc) sparseArray.get(i17) : null;
                if (jccVar == null) {
                    c38Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        c38Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        jccVar.d();
                    }
                }
                if (z3) {
                    int A = c38Var2.A();
                    i16 |= (c38Var2.A() & 64) != 0 ? b4 : r2;
                    c38Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    c38Var2.M(i13);
                    jccVar.a(i16, c38Var2);
                    c38Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                c38Var2.N(i13);
                return r2;
            }
            int i20 = c38Var2.c;
            int read = ((bd3) fa4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    jcc jccVar2 = (jcc) sparseArray.valueAt(i21);
                    if (jccVar2 instanceof cc8) {
                        cc8 cc8Var = (cc8) jccVar2;
                        byte b6 = (!z2 || cc8Var.e()) ? b : r2;
                        byte b7 = cc8Var.c;
                        if (((b7 == 3 && cc8Var.j == -1) || b7 == b) && ((!z2 || !(cc8Var.a instanceof sh5)) && b6 != 0)) {
                            cc8Var.a(1, new c38());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            c38Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // ea4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(fa4 fa4Var) {
        byte[] bArr = this.d.a;
        bd3 bd3Var = (bd3) fa4Var;
        bd3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * ds7.R2) + i] != 71) {
                    break;
                }
            }
            bd3Var.l(i, false);
            return true;
        }
        return false;
    }

    @Override // ea4
    public final void d(long j, long j2) {
        vm4 vm4Var;
        v2f.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ryb rybVar = (ryb) list.get(i);
            boolean z = rybVar.e() == -9223372036854775807L;
            if (!z) {
                long d = rybVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                rybVar.g(j2);
            }
        }
        if (j2 != 0 && (vm4Var = this.l) != null) {
            vm4Var.d(j2);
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
                ((jcc) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // ea4
    public final List e() {
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        if ((this.b & 1) == 0) {
            ga4Var = new pk4(ga4Var, this.g);
        }
        this.m = ga4Var;
    }

    @Override // ea4
    public final ea4 a() {
        return this;
    }

    @Override // ea4
    public final void release() {
    }
}
