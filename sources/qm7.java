// default package

import android.util.Pair;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qm7 implements b7a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public qm7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? wkc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = wkc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // b7a
    public final long a() {
        return -1L;
    }

    @Override // b7a
    public final long b() {
        return 0L;
    }

    @Override // w6a
    public final boolean c() {
        return true;
    }

    @Override // w6a
    public final boolean d() {
        return false;
    }

    @Override // b7a
    public final long e(long j) {
        return wkc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // w6a
    public final v6a f(long j) {
        Pair i = i(wkc.i0(wkc.j(j, 0L, this.c)), this.b, this.a);
        y6a y6aVar = new y6a(wkc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new v6a(y6aVar, y6aVar);
    }

    @Override // b7a
    public final int g() {
        return -2147483647;
    }

    @Override // w6a
    public final long h() {
        return this.c;
    }
}
