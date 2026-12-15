// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class kgc implements za4 {
    public final byte a;
    public final int b;
    public final List c;
    public final p68 d;
    public final SparseIntArray e;
    public final qd f;
    public final kob g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final r69 k;
    public yn4 l;
    public bb4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public ngc r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public kgc(int i, int i2, kob kobVar, u2c u2cVar, qd qdVar) {
        this.f = qdVar;
        this.a = i;
        this.b = i2;
        this.g = kobVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(u2cVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(u2cVar);
        }
        this.d = new p68(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new r69((byte) 1);
        this.m = bb4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (ngc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new f7a(new jgc(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // za4
    public final int b(ab4 ab4Var, e31 e31Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((yd3) ab4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            r69 r69Var = this.k;
            if (j2 != -1 && !z2 && !r69Var.d) {
                int i = this.t;
                u2c u2cVar = r69Var.b;
                p68 p68Var = r69Var.c;
                if (i <= 0) {
                    r69Var.a((yd3) ab4Var);
                    return 0;
                }
                if (r69Var.f) {
                    if (r69Var.h == -9223372036854775807L) {
                        r69Var.a((yd3) ab4Var);
                        return 0;
                    }
                    if (r69Var.e) {
                        long j4 = r69Var.g;
                        if (j4 == -9223372036854775807L) {
                            r69Var.a((yd3) ab4Var);
                            return 0;
                        }
                        r69Var.i = u2cVar.c(r69Var.h) - u2cVar.b(j4);
                        r69Var.a((yd3) ab4Var);
                        return 0;
                    }
                    yd3 yd3Var = (yd3) ab4Var;
                    int min = (int) Math.min(112800L, yd3Var.c);
                    if (yd3Var.d != 0) {
                        e31Var.a = 0L;
                        return 1;
                    }
                    p68Var.K(min);
                    yd3Var.f = 0;
                    yd3Var.f(p68Var.a, 0, min, false);
                    int i2 = p68Var.b;
                    int i3 = p68Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (p68Var.a[i2] == 71) {
                            j = pcf.a(p68Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    r69Var.g = j;
                    r69Var.e = true;
                    return 0;
                }
                yd3 yd3Var2 = (yd3) ab4Var;
                long j5 = yd3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (yd3Var2.d != j6) {
                    e31Var.a = j6;
                    return 1;
                }
                p68Var.K(min2);
                yd3Var2.f = 0;
                yd3Var2.f(p68Var.a, 0, min2, false);
                int i4 = p68Var.b;
                int i5 = p68Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = p68Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * ov7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = pcf.a(p68Var, i6, i);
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
                r69Var.h = j3;
                r69Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = r69Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    yn4 yn4Var = new yn4(new kle(), new kq(this.t, r69Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = yn4Var;
                    this.m.w0(yn4Var.a);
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
                if (((yd3) ab4Var).d != 0) {
                    e31Var.a = 0L;
                    return b;
                }
            }
            yn4 yn4Var2 = this.l;
            r2 = z;
            if (yn4Var2 != null) {
                r2 = z;
                if (yn4Var2.c != null) {
                    return yn4Var2.a((yd3) ab4Var, e31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        p68 p68Var2 = this.d;
        byte[] bArr2 = p68Var2.a;
        if (9400 - p68Var2.b < 188) {
            int a2 = p68Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, p68Var2.b, bArr2, r2, a2);
            }
            p68Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = p68Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = p68Var2.b;
                int i11 = p68Var2.c;
                byte[] bArr3 = p68Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                p68Var2.N(i12);
                int i13 = i12 + ov7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw s68.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = p68Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = p68Var2.m();
                if ((8388608 & m) != 0) {
                    p68Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                ngc ngcVar = (m & 16) != 0 ? (ngc) sparseArray.get(i17) : null;
                if (ngcVar == null) {
                    p68Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        p68Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        ngcVar.d();
                    }
                }
                if (z3) {
                    int A = p68Var2.A();
                    i16 |= (p68Var2.A() & 64) != 0 ? b4 : r2;
                    p68Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    p68Var2.M(i13);
                    ngcVar.a(i16, p68Var2);
                    p68Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                p68Var2.N(i13);
                return r2;
            }
            int i20 = p68Var2.c;
            int read = ((yd3) ab4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    ngc ngcVar2 = (ngc) sparseArray.valueAt(i21);
                    if (ngcVar2 instanceof qf8) {
                        qf8 qf8Var = (qf8) ngcVar2;
                        byte b6 = (!z2 || qf8Var.e()) ? b : r2;
                        byte b7 = qf8Var.c;
                        if (((b7 == 3 && qf8Var.j == -1) || b7 == b) && ((!z2 || !(qf8Var.a instanceof gk5)) && b6 != 0)) {
                            qf8Var.a(1, new p68());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            p68Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // za4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(ab4 ab4Var) {
        byte[] bArr = this.d.a;
        yd3 yd3Var = (yd3) ab4Var;
        yd3Var.f(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * ov7.R2) + i] != 71) {
                    break;
                }
            }
            yd3Var.l(i, false);
            return true;
        }
        return false;
    }

    @Override // za4
    public final void d(long j, long j2) {
        yn4 yn4Var;
        a7f.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            u2c u2cVar = (u2c) list.get(i);
            boolean z = u2cVar.e() == -9223372036854775807L;
            if (!z) {
                long d = u2cVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                u2cVar.g(j2);
            }
        }
        if (j2 != 0 && (yn4Var = this.l) != null) {
            yn4Var.d(j2);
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
                ((ngc) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // za4
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        if ((this.b & 1) == 0) {
            bb4Var = new tl4(bb4Var, this.g);
        }
        this.m = bb4Var;
    }

    @Override // za4
    public final za4 a() {
        return this;
    }

    @Override // za4
    public final void release() {
    }
}
