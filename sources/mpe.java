// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class mpe {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = kt3.d;
        int i2 = mt3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = kt3.d;
        int i2 = mt3.a;
        return j2;
    }

    public static final long c(int i, ot3 ot3Var) {
        if (ot3Var.compareTo(ot3.d) > 0) {
            return d(i, ot3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, ot3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, ot3 ot3Var) {
        TimeUnit timeUnit = ot3Var.a;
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
