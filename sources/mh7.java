// default package

import android.util.Pair;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mh7 implements vy9 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public mh7(long j, long[] jArr, long[] jArr2) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? ojf.X(jArr2[jArr2.length - 1]) : j;
    }

    public static Pair i(long j, long[] jArr, long[] jArr2) {
        int f = ojf.f(jArr, j, true);
        long j2 = jArr[f];
        long j3 = jArr2[f];
        int i = f + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? 0.0d : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // vy9
    public final long a() {
        return -1L;
    }

    @Override // vy9
    public final long b() {
        return 0L;
    }

    @Override // vy9
    public final long c(long j) {
        return ojf.X(((Long) i(j, this.a, this.b).second).longValue());
    }

    @Override // qy9
    public final boolean d() {
        return true;
    }

    @Override // qy9
    public final boolean e() {
        return false;
    }

    @Override // qy9
    public final py9 f(long j) {
        Pair i = i(ojf.n0(ojf.k(j, 0L, this.c)), this.b, this.a);
        sy9 sy9Var = new sy9(ojf.X(((Long) i.first).longValue()), ((Long) i.second).longValue());
        return new py9(sy9Var, sy9Var);
    }

    @Override // vy9
    public final int g() {
        return -2147483647;
    }

    @Override // qy9
    public final long h() {
        return this.c;
    }
}
