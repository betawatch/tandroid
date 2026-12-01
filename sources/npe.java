// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class npe {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = jt3.d;
        int i2 = lt3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = jt3.d;
        int i2 = lt3.a;
        return j2;
    }

    public static final long c(int i, nt3 nt3Var) {
        if (nt3Var.compareTo(nt3.d) > 0) {
            return d(i, nt3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, nt3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, nt3 nt3Var) {
        TimeUnit timeUnit = nt3Var.a;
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
