// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class bv4 implements u7a {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public bv4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // u7a
    public final boolean d() {
        return true;
    }

    @Override // u7a
    public final boolean e() {
        return false;
    }

    @Override // u7a
    public final t7a f(long j) {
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
            w7a w7aVar = new w7a(0L, this.d);
            return new t7a(w7aVar, w7aVar);
        }
        int f = gmc.f(jArr, j, true);
        w7a w7aVar2 = new w7a(jArr[f], jArr2[f]);
        return new t7a(w7aVar2, w7aVar2);
    }

    @Override // u7a
    public final long h() {
        return this.c;
    }
}
