// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class j05 implements iga {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public j05(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // iga
    public final boolean c() {
        return true;
    }

    @Override // iga
    public final boolean e() {
        return false;
    }

    @Override // iga
    public final hga f(long j) {
        SparseArray sparseArray = this.a;
        int i = this.e;
        long[] jArr = (long[]) sparseArray.get(i);
        SparseArray sparseArray2 = this.b;
        long[] jArr2 = (long[]) sparseArray2.get(i);
        if (jArr == null || jArr2 == null) {
            jArr = (long[]) sparseArray.get(i);
            jArr2 = (long[]) sparseArray2.get(i);
            if (jArr == null || jArr2 == null) {
                jArr = (long[]) sparseArray.valueAt(0);
                jArr2 = (long[]) sparseArray2.valueAt(0);
            }
        }
        if (jArr.length == 0 || j < jArr[0]) {
            kga kgaVar = new kga(0L, this.d);
            return new hga(kgaVar, kgaVar);
        }
        int f = swc.f(jArr, j, true);
        kga kgaVar2 = new kga(jArr[f], jArr2[f]);
        return new hga(kgaVar2, kgaVar2);
    }

    @Override // iga
    public final long h() {
        return this.c;
    }
}
