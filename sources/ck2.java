// default package

import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ck2 implements a8a {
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

    @Override // a8a
    public final boolean d() {
        return true;
    }

    @Override // a8a
    public final boolean e() {
        return false;
    }

    @Override // a8a
    public final z7a f(long j) {
        long[] jArr = this.e;
        int f = smc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.c;
        c8a c8aVar = new c8a(j2, jArr2[f]);
        if (j2 >= j || f == this.a - 1) {
            return new z7a(c8aVar, c8aVar);
        }
        int i = f + 1;
        return new z7a(c8aVar, new c8a(jArr[i], jArr2[i]));
    }

    @Override // a8a
    public final long h() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
