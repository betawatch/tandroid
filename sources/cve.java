// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class cve {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = cv3.d;
        int i2 = ev3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = cv3.d;
        int i2 = ev3.a;
        return j2;
    }

    public static final long c(int i, gv3 gv3Var) {
        if (gv3Var.compareTo(gv3.d) > 0) {
            return d(i, gv3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, gv3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, gv3 gv3Var) {
        TimeUnit timeUnit = gv3Var.a;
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
