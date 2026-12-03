// default package

import java.util.Arrays;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class hj2 implements k4a {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public hj2(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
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

    @Override // k4a
    public final boolean c() {
        return true;
    }

    @Override // k4a
    public final boolean d() {
        return false;
    }

    @Override // k4a
    public final j4a e(long j) {
        long[] jArr = this.e;
        int f = hic.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.c;
        m4a m4aVar = new m4a(j2, jArr2[f]);
        if (j2 >= j || f == this.a - 1) {
            return new j4a(m4aVar, m4aVar);
        }
        int i = f + 1;
        return new j4a(m4aVar, new m4a(jArr[i], jArr2[i]));
    }

    @Override // k4a
    public final long h() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
