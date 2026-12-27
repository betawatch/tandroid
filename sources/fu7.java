// default package

import android.util.Pair;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class fu7 implements fha {
    public final long[] a;
    public final long[] b;
    public final long c;

    public fu7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? ghe.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = ghe.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // fha
    public final long a() {
        return -1L;
    }

    @Override // fha
    public final long b() {
        return 0L;
    }

    @Override // aha
    public final boolean c() {
        return true;
    }

    @Override // aha
    public final boolean d() {
        return false;
    }

    @Override // aha
    public final zga e(long j) {
        Pair i = i(ghe.n0(ghe.k(j, 0L, this.c)), this.b, this.a);
        cha chaVar = new cha(ghe.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new zga(chaVar, chaVar);
    }

    @Override // fha
    public final long f(long j) {
        return ghe.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // fha
    public final int g() {
        return -2147483647;
    }

    @Override // aha
    public final long h() {
        return this.c;
    }
}
