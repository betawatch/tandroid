// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class lqe {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = eu3.d;
        int i2 = gu3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = eu3.d;
        int i2 = gu3.a;
        return j2;
    }

    public static final long c(int i, iu3 iu3Var) {
        if (iu3Var.compareTo(iu3.d) > 0) {
            return d(i, iu3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, iu3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, iu3 iu3Var) {
        TimeUnit timeUnit = iu3Var.a;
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
