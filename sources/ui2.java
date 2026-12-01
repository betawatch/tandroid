// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ui2 implements t3a {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public ui2(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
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

    @Override // t3a
    public final boolean c() {
        return true;
    }

    @Override // t3a
    public final boolean d() {
        return false;
    }

    @Override // t3a
    public final s3a e(long j) {
        long[] jArr = this.e;
        int f = jhc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.c;
        v3a v3aVar = new v3a(j2, jArr2[f]);
        if (j2 >= j || f == this.a - 1) {
            return new s3a(v3aVar, v3aVar);
        }
        int i = f + 1;
        return new s3a(v3aVar, new v3a(jArr[i], jArr2[i]));
    }

    @Override // t3a
    public final long h() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
