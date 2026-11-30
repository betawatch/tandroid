// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hs4 implements r2a {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public hs4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // r2a
    public final boolean c() {
        return true;
    }

    @Override // r2a
    public final boolean d() {
        return false;
    }

    @Override // r2a
    public final q2a e(long j) {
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
            t2a t2aVar = new t2a(0L, this.d);
            return new q2a(t2aVar, t2aVar);
        }
        int f = egc.f(jArr, j, true);
        t2a t2aVar2 = new t2a(jArr[f], jArr2[f]);
        return new q2a(t2aVar2, t2aVar2);
    }

    @Override // r2a
    public final long h() {
        return this.c;
    }
}
