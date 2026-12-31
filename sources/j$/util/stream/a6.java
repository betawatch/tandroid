package j$.util.stream;

import j$.util.Spliterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public abstract class a6 {
    public static long a(long j, long j2, long j3) {
        if (j >= 0) {
            return Math.max(-1L, Math.min(j - j2, j3));
        }
        return -1L;
    }

    public static long b(long j, long j2) {
        long j3 = j2 >= 0 ? j + j2 : Long.MAX_VALUE;
        if (j3 >= 0) {
            return j3;
        }
        return Long.MAX_VALUE;
    }

    public static int c(long j) {
        return e7.t | (j != -1 ? e7.u : 0);
    }

    public static x5 d(c0 c0Var, long j, long j2) {
        if (j >= 0) {
            return new x5(c0Var, c(j2), j, j2);
        }
        j$.time.g.a(j);
        return null;
    }

    public static t5 e(c1 c1Var, long j, long j2) {
        if (j >= 0) {
            return new t5(c1Var, c(j2), j, j2);
        }
        j$.time.g.a(j);
        return null;
    }

    public static v5 f(l1 l1Var, long j, long j2) {
        if (j >= 0) {
            return new v5(l1Var, c(j2), j, j2);
        }
        j$.time.g.a(j);
        return null;
    }

    public static r5 g(h5 h5Var, long j, long j2) {
        if (j >= 0) {
            return new r5(h5Var, c(j2), j, j2);
        }
        j$.time.g.a(j);
        return null;
    }

    public static Spliterator h(f7 f7Var, Spliterator spliterator, long j, long j2) {
        long b = b(j, j2);
        int i = y5.a[f7Var.ordinal()];
        if (i == 1) {
            return new y7(spliterator, j, b);
        }
        if (i == 2) {
            return new v7((Spliterator.OfInt) spliterator, j, b);
        }
        if (i == 3) {
            return new w7((j$.util.z0) spliterator, j, b);
        }
        if (i == 4) {
            return new u7((j$.util.u0) spliterator, j, b);
        }
        throw new IllegalStateException("Unknown shape " + f7Var);
    }
}
