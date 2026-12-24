// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class i8f {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = xy3.d;
        int i2 = zy3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = xy3.d;
        int i2 = zy3.a;
        return j2;
    }

    public static final long c(int i, bz3 bz3Var) {
        if (bz3Var.compareTo(bz3.d) > 0) {
            return d(i, bz3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, bz3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, bz3 bz3Var) {
        TimeUnit timeUnit = bz3Var.a;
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
