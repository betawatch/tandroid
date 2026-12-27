// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h9e implements lf4 {
    public final byte a;
    public final int b;
    public final List c;
    public final td8 d;
    public final SparseIntArray e;
    public final re f;
    public final lxb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final ee9 k;
    public qs4 l;
    public nf4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public k9e r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public h9e(int i, int i2, lxb lxbVar, lvd lvdVar, re reVar) {
        this.f = reVar;
        this.a = i;
        this.b = i2;
        this.g = lxbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(lvdVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(lvdVar);
        }
        this.d = new td8(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new ee9((byte) 1);
        this.m = nf4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (k9e) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new lfa(new m7b(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((og3) mf4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            ee9 ee9Var = this.k;
            if (j2 != -1 && !z2 && !ee9Var.d) {
                int i = this.t;
                lvd lvdVar = ee9Var.b;
                td8 td8Var = ee9Var.c;
                if (i <= 0) {
                    ee9Var.a((og3) mf4Var);
                    return 0;
                }
                if (ee9Var.f) {
                    if (ee9Var.h == -9223372036854775807L) {
                        ee9Var.a((og3) mf4Var);
                        return 0;
                    }
                    if (ee9Var.e) {
                        long j4 = ee9Var.g;
                        if (j4 == -9223372036854775807L) {
                            ee9Var.a((og3) mf4Var);
                            return 0;
                        }
                        ee9Var.i = lvdVar.c(ee9Var.h) - lvdVar.b(j4);
                        ee9Var.a((og3) mf4Var);
                        return 0;
                    }
                    og3 og3Var = (og3) mf4Var;
                    int min = (int) Math.min(112800L, og3Var.c);
                    if (og3Var.d != 0) {
                        p41Var.a = 0L;
                        return 1;
                    }
                    td8Var.K(min);
                    og3Var.f = 0;
                    og3Var.e(td8Var.a, 0, min, false);
                    int i2 = td8Var.b;
                    int i3 = td8Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (td8Var.a[i2] == 71) {
                            j = l8h.a(td8Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    ee9Var.g = j;
                    ee9Var.e = true;
                    return 0;
                }
                og3 og3Var2 = (og3) mf4Var;
                long j5 = og3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (og3Var2.d != j6) {
                    p41Var.a = j6;
                    return 1;
                }
                td8Var.K(min2);
                og3Var2.f = 0;
                og3Var2.e(td8Var.a, 0, min2, false);
                int i4 = td8Var.b;
                int i5 = td8Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = td8Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * q28.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = l8h.a(td8Var, i6, i);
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
                ee9Var.h = j3;
                ee9Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = ee9Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    qs4 qs4Var = new qs4(new hoh((byte) 14), new jr(this.t, ee9Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = qs4Var;
                    this.m.E0(qs4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.E0(new if0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((og3) mf4Var).d != 0) {
                    p41Var.a = 0L;
                    return b;
                }
            }
            qs4 qs4Var2 = this.l;
            r2 = z;
            if (qs4Var2 != null) {
                r2 = z;
                if (qs4Var2.c != null) {
                    return qs4Var2.a((og3) mf4Var, p41Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        td8 td8Var2 = this.d;
        byte[] bArr2 = td8Var2.a;
        if (9400 - td8Var2.b < 188) {
            int a2 = td8Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, td8Var2.b, bArr2, r2, a2);
            }
            td8Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = td8Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = td8Var2.b;
                int i11 = td8Var2.c;
                byte[] bArr3 = td8Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                td8Var2.N(i12);
                int i13 = i12 + q28.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw wd8.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = td8Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = td8Var2.m();
                if ((8388608 & m) != 0) {
                    td8Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                k9e k9eVar = (m & 16) != 0 ? (k9e) sparseArray.get(i17) : null;
                if (k9eVar == null) {
                    td8Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        td8Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        k9eVar.c();
                    }
                }
                if (z3) {
                    int A = td8Var2.A();
                    i16 |= (td8Var2.A() & 64) != 0 ? b4 : r2;
                    td8Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    td8Var2.M(i13);
                    k9eVar.a(i16, td8Var2);
                    td8Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                td8Var2.N(i13);
                return r2;
            }
            int i20 = td8Var2.c;
            int read = ((og3) mf4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    k9e k9eVar2 = (k9e) sparseArray.valueAt(i21);
                    if (k9eVar2 instanceof um8) {
                        um8 um8Var = (um8) k9eVar2;
                        byte b6 = (!z2 || um8Var.e()) ? b : r2;
                        byte b7 = um8Var.c;
                        if (((b7 == 3 && um8Var.j == -1) || b7 == b) && ((!z2 || !(um8Var.a instanceof zp5)) && b6 != 0)) {
                            um8Var.a(1, new td8());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            td8Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // lf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(mf4 mf4Var) {
        byte[] bArr = this.d.a;
        og3 og3Var = (og3) mf4Var;
        og3Var.e(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * q28.R2) + i] != 71) {
                    break;
                }
            }
            og3Var.j(i, false);
            return true;
        }
        return false;
    }

    @Override // lf4
    public final void d(long j, long j2) {
        qs4 qs4Var;
        v2h.q(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            lvd lvdVar = (lvd) list.get(i);
            boolean z = lvdVar.e() == -9223372036854775807L;
            if (!z) {
                long d = lvdVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                lvdVar.g(j2);
            }
        }
        if (j2 != 0 && (qs4Var = this.l) != null) {
            qs4Var.d(j2);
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
                ((k9e) sparseArray.valueAt(i2)).c();
                i2++;
            }
        }
    }

    @Override // lf4
    public final List e() {
        uv4 uv4Var = r06.b;
        return up9.e;
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        if ((this.b & 1) == 0) {
            nf4Var = new lq4(nf4Var, this.g);
        }
        this.m = nf4Var;
    }

    @Override // lf4
    public final lf4 a() {
        return this;
    }

    @Override // lf4
    public final void release() {
    }
}
