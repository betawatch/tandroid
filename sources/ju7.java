// default package

import android.util.Pair;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ju7 implements nha {
    public final long[] a;
    public final long[] b;
    public final long c;

    public ju7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? ayc.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = ayc.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // nha
    public final long a() {
        return -1L;
    }

    @Override // nha
    public final long b() {
        return 0L;
    }

    @Override // iha
    public final boolean c() {
        return true;
    }

    @Override // nha
    public final long d(long j) {
        return ayc.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // iha
    public final boolean e() {
        return false;
    }

    @Override // iha
    public final hha f(long j) {
        Pair i = i(ayc.n0(ayc.k(j, 0L, this.c)), this.b, this.a);
        kha khaVar = new kha(ayc.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new hha(khaVar, khaVar);
    }

    @Override // nha
    public final int g() {
        return -2147483647;
    }

    @Override // iha
    public final long h() {
        return this.c;
    }
}
