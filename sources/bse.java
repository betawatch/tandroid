// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class bse {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = fu3.d;
        int i2 = hu3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = fu3.d;
        int i2 = hu3.a;
        return j2;
    }

    public static final long c(int i, ju3 ju3Var) {
        if (ju3Var.compareTo(ju3.d) > 0) {
            return d(i, ju3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, ju3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, ju3 ju3Var) {
        TimeUnit timeUnit = ju3Var.a;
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
