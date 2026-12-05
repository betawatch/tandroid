// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gu4 implements s5a {
    public final SparseArray a;
    public final SparseArray b;
    public final long c;
    public final long d;
    public final int e;

    public gu4(SparseArray sparseArray, SparseArray sparseArray2, long j, long j2, int i) {
        this.a = sparseArray;
        this.b = sparseArray2;
        this.c = j;
        this.d = j2;
        this.e = i;
    }

    @Override // s5a
    public final boolean c() {
        return true;
    }

    @Override // s5a
    public final boolean d() {
        return false;
    }

    @Override // s5a
    public final r5a e(long j) {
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
            u5a u5aVar = new u5a(0L, this.d);
            return new r5a(u5aVar, u5aVar);
        }
        int f = wjc.f(jArr, j, true);
        u5a u5aVar2 = new u5a(jArr[f], jArr2[f]);
        return new r5a(u5aVar2, u5aVar2);
    }

    @Override // s5a
    public final long h() {
        return this.c;
    }
}
