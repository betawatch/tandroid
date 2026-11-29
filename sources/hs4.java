// default package

import android.util.SparseArray;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hs4 implements s1a {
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

    @Override // s1a
    public final boolean c() {
        return true;
    }

    @Override // s1a
    public final boolean d() {
        return false;
    }

    @Override // s1a
    public final r1a e(long j) {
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
            u1a u1aVar = new u1a(0L, this.d);
            return new r1a(u1aVar, u1aVar);
        }
        int f = ifc.f(jArr, j, true);
        u1a u1aVar2 = new u1a(jArr[f], jArr2[f]);
        return new r1a(u1aVar2, u1aVar2);
    }

    @Override // s1a
    public final long h() {
        return this.c;
    }
}
