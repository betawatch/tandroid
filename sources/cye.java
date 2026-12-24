// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class cye {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = dv3.d;
        int i2 = fv3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = dv3.d;
        int i2 = fv3.a;
        return j2;
    }

    public static final long c(int i, hv3 hv3Var) {
        if (hv3Var.compareTo(hv3.d) > 0) {
            return d(i, hv3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, hv3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, hv3 hv3Var) {
        TimeUnit timeUnit = hv3Var.a;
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
