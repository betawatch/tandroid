// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ev4 implements y7a {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public ev4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // y7a
    public final boolean d() {
        return true;
    }

    @Override // y7a
    public final boolean e() {
        return false;
    }

    @Override // y7a
    public final x7a f(long j) {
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
            a8a a8aVar = new a8a(0L, this.d);
            return new x7a(a8aVar, a8aVar);
        }
        int f = pmc.f(jArr, j, true);
        a8a a8aVar2 = new a8a(jArr[f], jArr2[f]);
        return new x7a(a8aVar2, a8aVar2);
    }

    @Override // y7a
    public final long h() {
        return this.c;
    }
}
