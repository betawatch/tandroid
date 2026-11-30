// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class jme {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = ls3.d;
        int i2 = ns3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = ls3.d;
        int i2 = ns3.a;
        return j2;
    }

    public static final long c(int i, ps3 ps3Var) {
        if (ps3Var.compareTo(ps3.d) > 0) {
            return d(i, ps3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, ps3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, ps3 ps3Var) {
        TimeUnit timeUnit = ps3Var.a;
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
