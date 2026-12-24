// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class lv4 implements v9a {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public lv4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // v9a
    public final boolean d() {
        return true;
    }

    @Override // v9a
    public final boolean e() {
        return false;
    }

    @Override // v9a
    public final u9a f(long j) {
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
            x9a x9aVar = new x9a(0L, this.d);
            return new u9a(x9aVar, x9aVar);
        }
        int f = spc.f(jArr, j, true);
        x9a x9aVar2 = new x9a(jArr[f], jArr2[f]);
        return new u9a(x9aVar2, x9aVar2);
    }

    @Override // v9a
    public final long h() {
        return this.c;
    }
}
