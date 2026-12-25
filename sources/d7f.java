// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class d7f {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = vy3.d;
        int i2 = xy3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = vy3.d;
        int i2 = xy3.a;
        return j2;
    }

    public static final long c(int i, zy3 zy3Var) {
        if (zy3Var.compareTo(zy3.d) > 0) {
            return d(i, zy3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, zy3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, zy3 zy3Var) {
        TimeUnit timeUnit = zy3Var.a;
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
