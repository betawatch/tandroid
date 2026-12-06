// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class cec implements ia4 {
    public final byte a;
    public final int b;
    public final List c;
    public final r48 d;
    public final SparseIntArray e;
    public final rd f;
    public final hmb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final r49 k;
    public hn4 l;
    public ka4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public fec r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public cec(int i, int i2, hmb hmbVar, o0c o0cVar, rd rdVar) {
        this.f = rdVar;
        this.a = i;
        this.b = i2;
        this.g = hmbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(o0cVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(o0cVar);
        }
        this.d = new r48(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new r49((byte) 1);
        this.m = ka4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (fec) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new p5a(new bec(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // ia4
    public final int b(ja4 ja4Var, z21 z21Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((hd3) ja4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            r49 r49Var = this.k;
            if (j2 != -1 && !z2 && !r49Var.d) {
                int i = this.t;
                o0c o0cVar = r49Var.b;
                r48 r48Var = r49Var.c;
                if (i <= 0) {
                    r49Var.a((hd3) ja4Var);
                    return 0;
                }
                if (r49Var.f) {
                    if (r49Var.h == -9223372036854775807L) {
                        r49Var.a((hd3) ja4Var);
                        return 0;
                    }
                    if (r49Var.e) {
                        long j4 = r49Var.g;
                        if (j4 == -9223372036854775807L) {
                            r49Var.a((hd3) ja4Var);
                            return 0;
                        }
                        r49Var.i = o0cVar.c(r49Var.h) - o0cVar.b(j4);
                        r49Var.a((hd3) ja4Var);
                        return 0;
                    }
                    hd3 hd3Var = (hd3) ja4Var;
                    int min = (int) Math.min(112800L, hd3Var.c);
                    if (hd3Var.d != 0) {
                        z21Var.a = 0L;
                        return 1;
                    }
                    r48Var.K(min);
                    hd3Var.f = 0;
                    hd3Var.d(r48Var.a, 0, min, false);
                    int i2 = r48Var.b;
                    int i3 = r48Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (r48Var.a[i2] == 71) {
                            j = faf.a(r48Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    r49Var.g = j;
                    r49Var.e = true;
                    return 0;
                }
                hd3 hd3Var2 = (hd3) ja4Var;
                long j5 = hd3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (hd3Var2.d != j6) {
                    z21Var.a = j6;
                    return 1;
                }
                r48Var.K(min2);
                hd3Var2.f = 0;
                hd3Var2.d(r48Var.a, 0, min2, false);
                int i4 = r48Var.b;
                int i5 = r48Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = r48Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * yt7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = faf.a(r48Var, i6, i);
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
                r49Var.h = j3;
                r49Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = r49Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    hn4 hn4Var = new hn4(new fje(), new cq(this.t, r49Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = hn4Var;
                    this.m.l0(hn4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.l0(new td0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((hd3) ja4Var).d != 0) {
                    z21Var.a = 0L;
                    return b;
                }
            }
            hn4 hn4Var2 = this.l;
            r2 = z;
            if (hn4Var2 != null) {
                r2 = z;
                if (hn4Var2.c != null) {
                    return hn4Var2.a((hd3) ja4Var, z21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        r48 r48Var2 = this.d;
        byte[] bArr2 = r48Var2.a;
        if (9400 - r48Var2.b < 188) {
            int a2 = r48Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, r48Var2.b, bArr2, r2, a2);
            }
            r48Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = r48Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = r48Var2.b;
                int i11 = r48Var2.c;
                byte[] bArr3 = r48Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                r48Var2.N(i12);
                int i13 = i12 + yt7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw u48.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = r48Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = r48Var2.m();
                if ((8388608 & m) != 0) {
                    r48Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                fec fecVar = (m & 16) != 0 ? (fec) sparseArray.get(i17) : null;
                if (fecVar == null) {
                    r48Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        r48Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        fecVar.d();
                    }
                }
                if (z3) {
                    int A = r48Var2.A();
                    i16 |= (r48Var2.A() & 64) != 0 ? b4 : r2;
                    r48Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    r48Var2.M(i13);
                    fecVar.a(i16, r48Var2);
                    r48Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                r48Var2.N(i13);
                return r2;
            }
            int i20 = r48Var2.c;
            int read = ((hd3) ja4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    fec fecVar2 = (fec) sparseArray.valueAt(i21);
                    if (fecVar2 instanceof sd8) {
                        sd8 sd8Var = (sd8) fecVar2;
                        byte b6 = (!z2 || sd8Var.e()) ? b : r2;
                        byte b7 = sd8Var.c;
                        if (((b7 == 3 && sd8Var.j == -1) || b7 == b) && ((!z2 || !(sd8Var.a instanceof ii5)) && b6 != 0)) {
                            sd8Var.a(1, new r48());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            r48Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // ia4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(ja4 ja4Var) {
        byte[] bArr = this.d.a;
        hd3 hd3Var = (hd3) ja4Var;
        hd3Var.d(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * yt7.R2) + i] != 71) {
                    break;
                }
            }
            hd3Var.l(i, false);
            return true;
        }
        return false;
    }

    @Override // ia4
    public final void d(long j, long j2) {
        hn4 hn4Var;
        u4f.p(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            o0c o0cVar = (o0c) list.get(i);
            boolean z = o0cVar.e() == -9223372036854775807L;
            if (!z) {
                long d = o0cVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                o0cVar.g(j2);
            }
        }
        if (j2 != 0 && (hn4Var = this.l) != null) {
            hn4Var.d(j2);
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
                ((fec) sparseArray.valueAt(i2)).d();
                i2++;
            }
        }
    }

    @Override // ia4
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        if ((this.b & 1) == 0) {
            ka4Var = new dl4(ka4Var, this.g);
        }
        this.m = ka4Var;
    }

    @Override // ia4
    public final ia4 a() {
        return this;
    }

    @Override // ia4
    public final void release() {
    }
}
