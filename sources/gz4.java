// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gz4 implements sfa {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public gz4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // sfa
    public final boolean c() {
        return true;
    }

    @Override // sfa
    public final boolean e() {
        return false;
    }

    @Override // sfa
    public final rfa f(long j) {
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
            ufa ufaVar = new ufa(0L, this.d);
            return new rfa(ufaVar, ufaVar);
        }
        int f = ovc.f(jArr, j, true);
        ufa ufaVar2 = new ufa(jArr[f], jArr2[f]);
        return new rfa(ufaVar2, ufaVar2);
    }

    @Override // sfa
    public final long h() {
        return this.c;
    }
}
