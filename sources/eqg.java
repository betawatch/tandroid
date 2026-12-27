// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class eqg {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = qy3.d;
        int i2 = sy3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = qy3.d;
        int i2 = sy3.a;
        return j2;
    }

    public static final long c(int i, uy3 uy3Var) {
        if (uy3Var.compareTo(uy3.d) > 0) {
            return d(i, uy3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, uy3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, uy3 uy3Var) {
        TimeUnit timeUnit = uy3Var.a;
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
