// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class gse {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = ju3.d;
        int i2 = lu3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = ju3.d;
        int i2 = lu3.a;
        return j2;
    }

    public static final long c(int i, nu3 nu3Var) {
        if (nu3Var.compareTo(nu3.d) > 0) {
            return d(i, nu3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, nu3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, nu3 nu3Var) {
        TimeUnit timeUnit = nu3Var.a;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long convert = timeUnit.convert(4611686018426999999L, timeUnit2);
        if ((-convert) <= j && j <= convert) {
            return b(timeUnit2.convert(j, timeUnit));
        }
        long convert2 = TimeUnit.MILLISECONDS.convert(j, timeUnit);
        long j2 = convert2 >= -4611686018427387903L ? 4611686018427387903L : -4611686018427387903L;
        convert2 = j2;
        return a(convert2);
    }
}
