// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class hcc implements fa4 {
    public final byte a;
    public final int b;
    public final List c;
    public final d38 d;
    public final SparseIntArray e;
    public final md f;
    public final mkb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final a39 k;
    public wm4 l;
    public ha4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public kcc r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public hcc(int i, int i2, mkb mkbVar, ryb rybVar, md mdVar) {
        this.f = mdVar;
        this.a = i;
        this.b = i2;
        this.g = mkbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(rybVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(rybVar);
        }
        this.d = new d38(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new a39((byte) 1);
        this.m = ha4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (kcc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new x3a(new qib(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // fa4
    public final int b(ga4 ga4Var, u21 u21Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((cd3) ga4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            a39 a39Var = this.k;
            if (j2 != -1 && !z2 && !a39Var.d) {
                int i = this.t;
                ryb rybVar = a39Var.b;
                d38 d38Var = a39Var.c;
                if (i <= 0) {
                    a39Var.a((cd3) ga4Var);
                    return 0;
                }
                if (a39Var.f) {
                    if (a39Var.h == -9223372036854775807L) {
                        a39Var.a((cd3) ga4Var);
                        return 0;
                    }
                    if (a39Var.e) {
                        long j4 = a39Var.g;
                        if (j4 == -9223372036854775807L) {
                            a39Var.a((cd3) ga4Var);
                            return 0;
                        }
                        a39Var.i = rybVar.c(a39Var.h) - rybVar.b(j4);
                        a39Var.a((cd3) ga4Var);
                        return 0;
                    }
                    cd3 cd3Var = (cd3) ga4Var;
                    int min = (int) Math.min(112800L, cd3Var.c);
                    if (cd3Var.d != 0) {
                        u21Var.a = 0L;
                        return 1;
                    }
                    d38Var.K(min);
                    cd3Var.f = 0;
                    cd3Var.d(d38Var.a, 0, min, false);
                    int i2 = d38Var.b;
                    int i3 = d38Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (d38Var.a[i2] == 71) {
                            j = f8f.a(d38Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    a39Var.g = j;
                    a39Var.e = true;
                    return 0;
                }
                cd3 cd3Var2 = (cd3) ga4Var;
                long j5 = cd3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (cd3Var2.d != j6) {
                    u21Var.a = j6;
                    return 1;
                }
                d38Var.K(min2);
                cd3Var2.f = 0;
                cd3Var2.d(d38Var.a, 0, min2, false);
                int i4 = d38Var.b;
                int i5 = d38Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = d38Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * es7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = f8f.a(d38Var, i6, i);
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
                a39Var.h = j3;
                a39Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = a39Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    wm4 wm4Var = new wm4(new khe(), new xp(this.t, a39Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = wm4Var;
                    this.m.m0(wm4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.m0(new od0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((cd3) ga4Var).d != 0) {
                    u21Var.a = 0L;
                    return b;
                }
            }
            wm4 wm4Var2 = this.l;
            r2 = z;
            if (wm4Var2 != null) {
                r2 = z;
                if (wm4Var2.c != null) {
                    return wm4Var2.a((cd3) ga4Var, u21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        d38 d38Var2 = this.d;
        byte[] bArr2 = d38Var2.a;
        if (9400 - d38Var2.b < 188) {
            int a2 = d38Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, d38Var2.b, bArr2, r2, a2);
            }
            d38Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = d38Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = d38Var2.b;
                int i11 = d38Var2.c;
                byte[] bArr3 = d38Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                d38Var2.N(i12);
                int i13 = i12 + es7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw g38.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = d38Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = d38Var2.m();
                if ((8388608 & m) != 0) {
                    d38Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                kcc kccVar = (m & 16) != 0 ? (kcc) sparseArray.get(i17) : null;
                if (kccVar == null) {
                    d38Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        d38Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        kccVar.d();
                    }
                }
                if (z3) {
                    int A = d38Var2.A();
                    i16 |= (d38Var2.A() & 64) != 0 ? b4 : r2;
                    d38Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    d38Var2.M(i13);
                    kccVar.a(i16, d38Var2);
                    d38Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                d38Var2.N(i13);
                return r2;
            }
            int i20 = d38Var2.c;
            int read = ((cd3) ga4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    kcc kccVar2 = (kcc) sparseArray.valueAt(i21);
                    if (kccVar2 instanceof dc8) {
                        dc8 dc8Var = (dc8) kccVar2;
                        byte b6 = (!z2 || dc8Var.e()) ? b : r2;
                        byte b7 = dc8Var.c;
                        if (((b7 == 3 && dc8Var.j == -1) || b7 == b) && ((!z2 || !(dc8Var.a instanceof uh5)) && b6 != 0)) {
                            dc8Var.a(1, new d38());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            d38Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // fa4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(ga4 ga4Var) {
        byte[] bArr = this.d.a;
        cd3 cd3Var = (cd3) ga4Var;
        cd3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * es7.R2) + i] != 71) {
                    break;
                }
            }
            cd3Var.l(i, false);
            return true;
        }
        return false;
    }

    @Override // fa4
    public final void d(long j, long j2) {
        wm4 wm4Var;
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
        if (j2 != 0 && (wm4Var = this.l) != null) {
            wm4Var.d(j2);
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
                ((kcc) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // fa4
    public final List e() {
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        if ((this.b & 1) == 0) {
            ha4Var = new qk4(ha4Var, this.g);
        }
        this.m = ha4Var;
    }

    @Override // fa4
    public final fa4 a() {
        return this;
    }

    @Override // fa4
    public final void release() {
    }
}
