// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class nu4 implements q6a {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public nu4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // q6a
    public final boolean c() {
        return true;
    }

    @Override // q6a
    public final boolean d() {
        return false;
    }

    @Override // q6a
    public final p6a f(long j) {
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
            s6a s6aVar = new s6a(0L, this.d);
            return new p6a(s6aVar, s6aVar);
        }
        int f = nkc.f(jArr, j, true);
        s6a s6aVar2 = new s6a(jArr[f], jArr2[f]);
        return new p6a(s6aVar2, s6aVar2);
    }

    @Override // q6a
    public final long h() {
        return this.c;
    }
}
