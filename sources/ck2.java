// default package

import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ck2 implements u7a {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public ck2(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length <= 0) {
            this.f = 0L;
        } else {
            int i = length - 1;
            this.f = jArr2[i] + jArr3[i];
        }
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
        long[] jArr = this.e;
        int f = gmc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.c;
        w7a w7aVar = new w7a(j2, jArr2[f]);
        if (j2 >= j || f == this.a - 1) {
            return new t7a(w7aVar, w7aVar);
        }
        int i = f + 1;
        return new t7a(w7aVar, new w7a(jArr[i], jArr2[i]));
    }

    @Override // u7a
    public final long h() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
