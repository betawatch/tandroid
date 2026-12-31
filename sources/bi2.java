// default package

import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bi2 implements a3a {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public bi2(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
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

    @Override // a3a
    public final boolean d() {
        return true;
    }

    @Override // a3a
    public final boolean e() {
        return false;
    }

    @Override // a3a
    public final z2a f(long j) {
        long[] jArr = this.e;
        int f = pjf.f(jArr, j, true);
        long j2 = jArr[f];
        long[] jArr2 = this.c;
        c3a c3aVar = new c3a(j2, jArr2[f]);
        if (j2 >= j || f == this.a - 1) {
            return new z2a(c3aVar, c3aVar);
        }
        int i = f + 1;
        return new z2a(c3aVar, new c3a(jArr[i], jArr2[i]));
    }

    @Override // a3a
    public final long h() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
