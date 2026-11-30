// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class goe {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = ps3.d;
        int i2 = rs3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = ps3.d;
        int i2 = rs3.a;
        return j2;
    }

    public static final long c(int i, ts3 ts3Var) {
        if (ts3Var.compareTo(ts3.d) > 0) {
            return d(i, ts3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, ts3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, ts3 ts3Var) {
        TimeUnit timeUnit = ts3Var.a;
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
