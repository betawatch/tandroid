// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jjc implements za4 {
    public final byte a;
    public final int b;
    public final List c;
    public final m88 d;
    public final SparseIntArray e;
    public final qd f;
    public final drb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final r89 k;
    public yn4 l;
    public bb4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public mjc r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public jjc(int i, int i2, drb drbVar, w5c w5cVar, qd qdVar) {
        this.f = qdVar;
        this.a = i;
        this.b = i2;
        this.g = drbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(w5cVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(w5cVar);
        }
        this.d = new m88(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new r89((byte) 1);
        this.m = bb4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (mjc) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new g9a(new zob(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // za4
    public final int b(ab4 ab4Var, b31 b31Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((sd3) ab4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            r89 r89Var = this.k;
            if (j2 != -1 && !z2 && !r89Var.d) {
                int i = this.t;
                w5c w5cVar = r89Var.b;
                m88 m88Var = r89Var.c;
                if (i <= 0) {
                    r89Var.a((sd3) ab4Var);
                    return 0;
                }
                if (r89Var.f) {
                    if (r89Var.h == -9223372036854775807L) {
                        r89Var.a((sd3) ab4Var);
                        return 0;
                    }
                    if (r89Var.e) {
                        long j4 = r89Var.g;
                        if (j4 == -9223372036854775807L) {
                            r89Var.a((sd3) ab4Var);
                            return 0;
                        }
                        r89Var.i = w5cVar.c(r89Var.h) - w5cVar.b(j4);
                        r89Var.a((sd3) ab4Var);
                        return 0;
                    }
                    sd3 sd3Var = (sd3) ab4Var;
                    int min = (int) Math.min(112800L, sd3Var.c);
                    if (sd3Var.d != 0) {
                        b31Var.a = 0L;
                        return 1;
                    }
                    m88Var.K(min);
                    sd3Var.f = 0;
                    sd3Var.d(m88Var.a, 0, min, false);
                    int i2 = m88Var.b;
                    int i3 = m88Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (m88Var.a[i2] == 71) {
                            j = fgf.a(m88Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    r89Var.g = j;
                    r89Var.e = true;
                    return 0;
                }
                sd3 sd3Var2 = (sd3) ab4Var;
                long j5 = sd3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (sd3Var2.d != j6) {
                    b31Var.a = j6;
                    return 1;
                }
                m88Var.K(min2);
                sd3Var2.f = 0;
                sd3Var2.d(m88Var.a, 0, min2, false);
                int i4 = m88Var.b;
                int i5 = m88Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = m88Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * xw7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = fgf.a(m88Var, i6, i);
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
                r89Var.h = j3;
                r89Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = r89Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    yn4 yn4Var = new yn4(new gpe(), new kq(this.t, r89Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = yn4Var;
                    this.m.u0(yn4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.u0(new zd0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((sd3) ab4Var).d != 0) {
                    b31Var.a = 0L;
                    return b;
                }
            }
            yn4 yn4Var2 = this.l;
            r2 = z;
            if (yn4Var2 != null) {
                r2 = z;
                if (yn4Var2.c != null) {
                    return yn4Var2.a((sd3) ab4Var, b31Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        m88 m88Var2 = this.d;
        byte[] bArr2 = m88Var2.a;
        if (9400 - m88Var2.b < 188) {
            int a2 = m88Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, m88Var2.b, bArr2, r2, a2);
            }
            m88Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = m88Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = m88Var2.b;
                int i11 = m88Var2.c;
                byte[] bArr3 = m88Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                m88Var2.N(i12);
                int i13 = i12 + xw7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw p88.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = m88Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = m88Var2.m();
                if ((8388608 & m) != 0) {
                    m88Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                mjc mjcVar = (m & 16) != 0 ? (mjc) sparseArray.get(i17) : null;
                if (mjcVar == null) {
                    m88Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        m88Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        mjcVar.d();
                    }
                }
                if (z3) {
                    int A = m88Var2.A();
                    i16 |= (m88Var2.A() & 64) != 0 ? b4 : r2;
                    m88Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    m88Var2.M(i13);
                    mjcVar.a(i16, m88Var2);
                    m88Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                m88Var2.N(i13);
                return r2;
            }
            int i20 = m88Var2.c;
            int read = ((sd3) ab4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    mjc mjcVar2 = (mjc) sparseArray.valueAt(i21);
                    if (mjcVar2 instanceof kh8) {
                        kh8 kh8Var = (kh8) mjcVar2;
                        byte b6 = (!z2 || kh8Var.e()) ? b : r2;
                        byte b7 = kh8Var.c;
                        if (((b7 == 3 && kh8Var.j == -1) || b7 == b) && ((!z2 || !(kh8Var.a instanceof wk5)) && b6 != 0)) {
                            kh8Var.a(1, new m88());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            m88Var2.M(i20 + read);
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
        sd3 sd3Var = (sd3) ab4Var;
        sd3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * xw7.R2) + i] != 71) {
                    break;
                }
            }
            sd3Var.m(i, false);
            return true;
        }
        return false;
    }

    @Override // za4
    public final void d(long j, long j2) {
        yn4 yn4Var;
        uaf.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            w5c w5cVar = (w5c) list.get(i);
            boolean z = w5cVar.e() == -9223372036854775807L;
            if (!z) {
                long d = w5cVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                w5cVar.g(j2);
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
                ((mjc) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // za4
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override // za4
    public final void f(bb4 bb4Var) {
        if ((this.b & 1) == 0) {
            bb4Var = new sl4(bb4Var, this.g);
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
