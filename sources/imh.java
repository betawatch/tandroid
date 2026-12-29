// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class imh {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = rv3.d;
        int i2 = tv3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = rv3.d;
        int i2 = tv3.a;
        return j2;
    }

    public static final long c(int i, vv3 vv3Var) {
        if (vv3Var.compareTo(vv3.d) > 0) {
            return d(i, vv3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, vv3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, vv3 vv3Var) {
        TimeUnit timeUnit = vv3Var.a;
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
