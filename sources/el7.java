// default package

import android.util.Pair;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class el7 implements x5a {
    public final long[] a;
    public final long[] b;
    public final long c;

    public el7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? wjc.T(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = wjc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // x5a
    public final long a() {
        return -1L;
    }

    @Override // x5a
    public final long b() {
        return 0L;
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
        Pair i = i(wjc.i0(wjc.j(j, 0L, this.c)), this.b, this.a);
        u5a u5aVar = new u5a(wjc.T(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new r5a(u5aVar, u5aVar);
    }

    @Override // x5a
    public final long f(long j) {
        return wjc.T(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // x5a
    public final int g() {
        return -2147483647;
    }

    @Override // s5a
    public final long h() {
        return this.c;
    }
}
