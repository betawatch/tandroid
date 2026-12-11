// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class rse {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = lu3.d;
        int i2 = nu3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = lu3.d;
        int i2 = nu3.a;
        return j2;
    }

    public static final long c(int i, pu3 pu3Var) {
        if (pu3Var.compareTo(pu3.d) > 0) {
            return d(i, pu3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, pu3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, pu3 pu3Var) {
        TimeUnit timeUnit = pu3Var.a;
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
