// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ave {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = bv3.d;
        int i2 = dv3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = bv3.d;
        int i2 = dv3.a;
        return j2;
    }

    public static final long c(int i, fv3 fv3Var) {
        if (fv3Var.compareTo(fv3.d) > 0) {
            return d(i, fv3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, fv3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, fv3 fv3Var) {
        TimeUnit timeUnit = fv3Var.a;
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
