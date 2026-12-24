// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class prc implements tf4 {
    public final byte a;
    public final int b;
    public final List c;
    public final ye8 d;
    public final SparseIntArray e;
    public final re f;
    public final yyb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final hf9 k;
    public zs4 l;
    public vf4 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public src r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public prc(int i, int i2, yyb yybVar, udc udcVar, re reVar) {
        this.f = reVar;
        this.a = i;
        this.b = i2;
        this.g = yybVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(udcVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(udcVar);
        }
        this.d = new ye8(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new hf9((byte) 1);
        this.m = vf4.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (src) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new rga(new s8b(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // tf4
    public final int b(uf4 uf4Var, w41 w41Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((xg3) uf4Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            hf9 hf9Var = this.k;
            if (j2 != -1 && !z2 && !hf9Var.d) {
                int i = this.t;
                udc udcVar = hf9Var.b;
                ye8 ye8Var = hf9Var.c;
                if (i <= 0) {
                    hf9Var.a((xg3) uf4Var);
                    return 0;
                }
                if (hf9Var.f) {
                    if (hf9Var.h == -9223372036854775807L) {
                        hf9Var.a((xg3) uf4Var);
                        return 0;
                    }
                    if (hf9Var.e) {
                        long j4 = hf9Var.g;
                        if (j4 == -9223372036854775807L) {
                            hf9Var.a((xg3) uf4Var);
                            return 0;
                        }
                        hf9Var.i = udcVar.c(hf9Var.h) - udcVar.b(j4);
                        hf9Var.a((xg3) uf4Var);
                        return 0;
                    }
                    xg3 xg3Var = (xg3) uf4Var;
                    int min = (int) Math.min(112800L, xg3Var.c);
                    if (xg3Var.d != 0) {
                        w41Var.a = 0L;
                        return 1;
                    }
                    ye8Var.K(min);
                    xg3Var.f = 0;
                    xg3Var.h(ye8Var.a, 0, min, false);
                    int i2 = ye8Var.b;
                    int i3 = ye8Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (ye8Var.a[i2] == 71) {
                            j = lqf.a(ye8Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    hf9Var.g = j;
                    hf9Var.e = true;
                    return 0;
                }
                xg3 xg3Var2 = (xg3) uf4Var;
                long j5 = xg3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (xg3Var2.d != j6) {
                    w41Var.a = j6;
                    return 1;
                }
                ye8Var.K(min2);
                xg3Var2.f = 0;
                xg3Var2.h(ye8Var.a, 0, min2, false);
                int i4 = ye8Var.b;
                int i5 = ye8Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = ye8Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * j38.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = lqf.a(ye8Var, i6, i);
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
                hf9Var.h = j3;
                hf9Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = hf9Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    zs4 zs4Var = new zs4(new q6g((byte) 14), new lr(this.t, hf9Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = zs4Var;
                    this.m.A1(zs4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.A1(new kf0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((xg3) uf4Var).d != 0) {
                    w41Var.a = 0L;
                    return b;
                }
            }
            zs4 zs4Var2 = this.l;
            r2 = z;
            if (zs4Var2 != null) {
                r2 = z;
                if (zs4Var2.c != null) {
                    return zs4Var2.a((xg3) uf4Var, w41Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        ye8 ye8Var2 = this.d;
        byte[] bArr2 = ye8Var2.a;
        if (9400 - ye8Var2.b < 188) {
            int a2 = ye8Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, ye8Var2.b, bArr2, r2, a2);
            }
            ye8Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = ye8Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = ye8Var2.b;
                int i11 = ye8Var2.c;
                byte[] bArr3 = ye8Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                ye8Var2.N(i12);
                int i13 = i12 + j38.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw bf8.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = ye8Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = ye8Var2.m();
                if ((8388608 & m) != 0) {
                    ye8Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                src srcVar = (m & 16) != 0 ? (src) sparseArray.get(i17) : null;
                if (srcVar == null) {
                    ye8Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        ye8Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        srcVar.c();
                    }
                }
                if (z3) {
                    int A = ye8Var2.A();
                    i16 |= (ye8Var2.A() & 64) != 0 ? b4 : r2;
                    ye8Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    ye8Var2.M(i13);
                    srcVar.a(i16, ye8Var2);
                    ye8Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                ye8Var2.N(i13);
                return r2;
            }
            int i20 = ye8Var2.c;
            int read = ((xg3) uf4Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    src srcVar2 = (src) sparseArray.valueAt(i21);
                    if (srcVar2 instanceof yn8) {
                        yn8 yn8Var = (yn8) srcVar2;
                        byte b6 = (!z2 || yn8Var.e()) ? b : r2;
                        byte b7 = yn8Var.c;
                        if (((b7 == 3 && yn8Var.j == -1) || b7 == b) && ((!z2 || !(yn8Var.a instanceof kq5)) && b6 != 0)) {
                            yn8Var.a(1, new ye8());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            ye8Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // tf4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(uf4 uf4Var) {
        byte[] bArr = this.d.a;
        xg3 xg3Var = (xg3) uf4Var;
        xg3Var.h(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * j38.R2) + i] != 71) {
                    break;
                }
            }
            xg3Var.i(i, false);
            return true;
        }
        return false;
    }

    @Override // tf4
    public final void d(long j, long j2) {
        zs4 zs4Var;
        alf.q(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            udc udcVar = (udc) list.get(i);
            boolean z = udcVar.e() == -9223372036854775807L;
            if (!z) {
                long d = udcVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                udcVar.g(j2);
            }
        }
        if (j2 != 0 && (zs4Var = this.l) != null) {
            zs4Var.d(j2);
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
                ((src) sparseArray.valueAt(i2)).c();
                i2++;
            }
        }
    }

    @Override // tf4
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override // tf4
    public final void f(vf4 vf4Var) {
        if ((this.b & 1) == 0) {
            vf4Var = new vq4(vf4Var, this.g);
        }
        this.m = vf4Var;
    }

    @Override // tf4
    public final tf4 a() {
        return this;
    }

    @Override // tf4
    public final void release() {
    }
}
