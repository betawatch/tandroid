// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class f05 implements aha {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public f05(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // aha
    public final boolean c() {
        return true;
    }

    @Override // aha
    public final boolean d() {
        return false;
    }

    @Override // aha
    public final zga e(long j) {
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
            cha chaVar = new cha(0L, this.d);
            return new zga(chaVar, chaVar);
        }
        int f = ghe.f(jArr, j, true);
        cha chaVar2 = new cha(jArr[f], jArr2[f]);
        return new zga(chaVar2, chaVar2);
    }

    @Override // aha
    public final long h() {
        return this.c;
    }
}
