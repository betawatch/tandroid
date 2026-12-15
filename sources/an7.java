// default package

import android.util.Pair;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class an7 implements z7a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public an7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? gmc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = gmc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // z7a
    public final long a() {
        return -1L;
    }

    @Override // z7a
    public final long b() {
        return 0L;
    }

    @Override // z7a
    public final long c(long j) {
        return gmc.T(((Long) i(j, this.a, this.b).second).longValue());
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
        Pair i = i(gmc.i0(gmc.j(j, 0L, this.c)), this.b, this.a);
        w7a w7aVar = new w7a(gmc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new t7a(w7aVar, w7aVar);
    }

    @Override // z7a
    public final int g() {
        return -2147483647;
    }

    @Override // u7a
    public final long h() {
        return this.c;
    }
}
