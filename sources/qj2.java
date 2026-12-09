// default package

import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qj2 implements w6a {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public qj2(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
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

    @Override // w6a
    public final boolean c() {
        return true;
    }

    @Override // w6a
    public final boolean d() {
        return false;
    }

    @Override // w6a
    public final v6a f(long j) {
        long[] jArr = this.e;
        int f = wkc.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.c;
        y6a y6aVar = new y6a(j2, jArr2[f]);
        if (j2 >= j || f == this.a - 1) {
            return new v6a(y6aVar, y6aVar);
        }
        int i = f + 1;
        return new v6a(y6aVar, new y6a(jArr[i], jArr2[i]));
    }

    @Override // w6a
    public final long h() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
