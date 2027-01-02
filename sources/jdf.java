// default package

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jdf implements e84 {
    public final byte a;
    public final int b;
    public final List c;
    public final r18 d;
    public final SparseIntArray e;
    public final pe f;
    public final kcb g;
    public final SparseArray h;
    public final SparseBooleanArray i;
    public final SparseBooleanArray j;
    public final fz8 k;
    public qk4 l;
    public g84 m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public mdf r;
    public int s;
    public int t;

    /* JADX WARN: Multi-variable type inference failed */
    public jdf(int i, int i2, kcb kcbVar, c0f c0fVar, pe peVar) {
        this.f = peVar;
        this.a = i;
        this.b = i2;
        this.g = kcbVar;
        if (i == 1 || i == 2) {
            this.c = Collections.singletonList(c0fVar);
        } else {
            ArrayList arrayList = new ArrayList();
            this.c = arrayList;
            arrayList.add(c0fVar);
        }
        this.d = new r18(0, new byte[9400]);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.i = sparseBooleanArray;
        this.j = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.e = new SparseIntArray();
        this.k = new fz8((byte) 1);
        this.m = g84.v;
        this.t = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray.put(sparseArray2.keyAt(i3), (mdf) sparseArray2.valueAt(i3));
        }
        sparseArray.put(0, new ay9(new lq8(this)));
        this.r = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    @Override // e84
    public final int b(f84 f84Var, y21 y21Var) {
        byte b;
        ?? r2;
        byte b2;
        byte b3;
        byte b4;
        boolean z;
        long j;
        long j2 = ((ab3) f84Var).c;
        byte b5 = this.a;
        boolean z2 = b5 == 2;
        if (this.o) {
            long j3 = -9223372036854775807L;
            fz8 fz8Var = this.k;
            if (j2 != -1 && !z2 && !fz8Var.d) {
                int i = this.t;
                c0f c0fVar = fz8Var.b;
                r18 r18Var = fz8Var.c;
                if (i <= 0) {
                    fz8Var.a((ab3) f84Var);
                    return 0;
                }
                if (fz8Var.f) {
                    if (fz8Var.h == -9223372036854775807L) {
                        fz8Var.a((ab3) f84Var);
                        return 0;
                    }
                    if (fz8Var.e) {
                        long j4 = fz8Var.g;
                        if (j4 == -9223372036854775807L) {
                            fz8Var.a((ab3) f84Var);
                            return 0;
                        }
                        fz8Var.i = c0fVar.c(fz8Var.h) - c0fVar.b(j4);
                        fz8Var.a((ab3) f84Var);
                        return 0;
                    }
                    ab3 ab3Var = (ab3) f84Var;
                    int min = (int) Math.min(112800L, ab3Var.c);
                    if (ab3Var.d != 0) {
                        y21Var.a = 0L;
                        return 1;
                    }
                    r18Var.K(min);
                    ab3Var.f = 0;
                    ab3Var.j(r18Var.a, 0, min, false);
                    int i2 = r18Var.b;
                    int i3 = r18Var.c;
                    while (true) {
                        if (i2 >= i3) {
                            j = -9223372036854775807L;
                            break;
                        }
                        if (r18Var.a[i2] == 71) {
                            j = oei.a(r18Var, i2, i);
                            if (j != -9223372036854775807L) {
                                break;
                            }
                        }
                        i2++;
                    }
                    fz8Var.g = j;
                    fz8Var.e = true;
                    return 0;
                }
                ab3 ab3Var2 = (ab3) f84Var;
                long j5 = ab3Var2.c;
                int min2 = (int) Math.min(112800L, j5);
                long j6 = j5 - min2;
                if (ab3Var2.d != j6) {
                    y21Var.a = j6;
                    return 1;
                }
                r18Var.K(min2);
                ab3Var2.f = 0;
                ab3Var2.j(r18Var.a, 0, min2, false);
                int i4 = r18Var.b;
                int i5 = r18Var.c;
                int i6 = i5 - 188;
                while (true) {
                    if (i6 < i4) {
                        break;
                    }
                    byte[] bArr = r18Var.a;
                    int i7 = -4;
                    int i8 = 0;
                    while (true) {
                        if (i7 > 4) {
                            break;
                        }
                        int i9 = (i7 * jq7.R2) + i6;
                        if (i9 < i4 || i9 >= i5 || bArr[i9] != 71) {
                            i8 = 0;
                        } else {
                            i8++;
                            if (i8 == 5) {
                                long a = oei.a(r18Var, i6, i);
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
                fz8Var.h = j3;
                fz8Var.f = true;
                return 0;
            }
            if (this.p) {
                b = 1;
                z = false;
                b2 = b5;
            } else {
                this.p = true;
                long j7 = fz8Var.i;
                if (j7 != -9223372036854775807L) {
                    b = 1;
                    b2 = b5;
                    z = false;
                    qk4 qk4Var = new qk4(new cri((byte) 14), new yq(this.t, fz8Var.b), j7, 1 + j7, 0L, j2, 188L, 940);
                    this.l = qk4Var;
                    this.m.I1(qk4Var.a);
                } else {
                    b = 1;
                    z = false;
                    b2 = b5;
                    this.m.I1(new je0(j7));
                }
            }
            if (this.q) {
                this.q = z;
                d(0L, 0L);
                if (((ab3) f84Var).d != 0) {
                    y21Var.a = 0L;
                    return b;
                }
            }
            qk4 qk4Var2 = this.l;
            r2 = z;
            if (qk4Var2 != null) {
                r2 = z;
                if (qk4Var2.c != null) {
                    return qk4Var2.a((ab3) f84Var, y21Var);
                }
            }
        } else {
            b = 1;
            r2 = 0;
            b2 = b5;
        }
        r18 r18Var2 = this.d;
        byte[] bArr2 = r18Var2.a;
        if (9400 - r18Var2.b < 188) {
            int a2 = r18Var2.a();
            if (a2 > 0) {
                System.arraycopy(bArr2, r18Var2.b, bArr2, r2, a2);
            }
            r18Var2.L(a2, bArr2);
        }
        while (true) {
            int a3 = r18Var2.a();
            SparseArray sparseArray = this.h;
            if (a3 >= 188) {
                int i10 = r18Var2.b;
                int i11 = r18Var2.c;
                byte[] bArr3 = r18Var2.a;
                int i12 = i10;
                while (i12 < i11 && bArr3[i12] != 71) {
                    i12++;
                }
                r18Var2.N(i12);
                int i13 = i12 + jq7.R2;
                if (i13 > i11) {
                    int i14 = (i12 - i10) + this.s;
                    this.s = i14;
                    b3 = b2;
                    b4 = 2;
                    if (b3 == 2 && i14 > 376) {
                        throw u18.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
                    }
                } else {
                    b3 = b2;
                    b4 = 2;
                    this.s = r2;
                }
                int i15 = r18Var2.c;
                if (i13 > i15) {
                    return r2;
                }
                int m = r18Var2.m();
                if ((8388608 & m) != 0) {
                    r18Var2.N(i13);
                    return r2;
                }
                int i16 = (4194304 & m) != 0 ? 1 : r2;
                int i17 = (2096896 & m) >> 8;
                boolean z3 = (m & 32) != 0 ? true : r2;
                mdf mdfVar = (m & 16) != 0 ? (mdf) sparseArray.get(i17) : null;
                if (mdfVar == null) {
                    r18Var2.N(i13);
                    return r2;
                }
                if (b3 != b4) {
                    int i18 = m & 15;
                    SparseIntArray sparseIntArray = this.e;
                    int i19 = sparseIntArray.get(i17, i18 - 1);
                    sparseIntArray.put(i17, i18);
                    if (i19 == i18) {
                        r18Var2.N(i13);
                        return r2;
                    }
                    if (i18 != ((i19 + 1) & 15)) {
                        mdfVar.b();
                    }
                }
                if (z3) {
                    int A = r18Var2.A();
                    i16 |= (r18Var2.A() & 64) != 0 ? b4 : r2;
                    r18Var2.O(A - 1);
                }
                boolean z4 = this.o;
                if (b3 == b4 || z4 || !this.j.get(i17, r2)) {
                    r18Var2.M(i13);
                    mdfVar.a(i16, r18Var2);
                    r18Var2.M(i15);
                }
                if (b3 != b4 && !z4 && this.o && j2 != -1) {
                    this.q = true;
                }
                r18Var2.N(i13);
                return r2;
            }
            int i20 = r18Var2.c;
            int read = ((ab3) f84Var).read(bArr2, i20, 9400 - i20);
            if (read == -1) {
                int i21 = r2;
                while (i21 < sparseArray.size()) {
                    mdf mdfVar2 = (mdf) sparseArray.valueAt(i21);
                    if (mdfVar2 instanceof v98) {
                        v98 v98Var = (v98) mdfVar2;
                        byte b6 = (!z2 || v98Var.d()) ? b : r2;
                        byte b7 = v98Var.c;
                        if (((b7 == 3 && v98Var.j == -1) || b7 == b) && ((!z2 || !(v98Var.a instanceof rf5)) && b6 != 0)) {
                            v98Var.a(1, new r18());
                        }
                    }
                    i21++;
                    b = 1;
                }
                return -1;
            }
            r18Var2.M(i20 + read);
            b = 1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        r1 = r1 + 1;
     */
    @Override // e84
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(f84 f84Var) {
        byte[] bArr = this.d.a;
        ab3 ab3Var = (ab3) f84Var;
        ab3Var.j(bArr, 0, 940, false);
        int i = 0;
        while (i < 188) {
            for (int i2 = 0; i2 < 5; i2++) {
                if (bArr[(i2 * jq7.R2) + i] != 71) {
                    break;
                }
            }
            ab3Var.h(i, false);
            return true;
        }
        return false;
    }

    @Override // e84
    public final void d(long j, long j2) {
        qk4 qk4Var;
        d7i.q(this.a != 2);
        List list = this.c;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            c0f c0fVar = (c0f) list.get(i);
            boolean z = c0fVar.e() == -9223372036854775807L;
            if (!z) {
                long d = c0fVar.d();
                z = (d == -9223372036854775807L || d == 0 || d == j2) ? false : true;
            }
            if (z) {
                c0fVar.g(j2);
            }
        }
        if (j2 != 0 && (qk4Var = this.l) != null) {
            qk4Var.d(j2);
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
                ((mdf) sparseArray.valueAt(i2)).b();
                i2++;
            }
        }
    }

    @Override // e84
    public final List e() {
        sn4 sn4Var = xp5.b;
        return da9.e;
    }

    @Override // e84
    public final void f(g84 g84Var) {
        if ((this.b & 1) == 0) {
            g84Var = new mi4(g84Var, this.g);
        }
        this.m = g84Var;
    }

    @Override // e84
    public final e84 a() {
        return this;
    }

    @Override // e84
    public final void release() {
    }
}
