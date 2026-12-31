// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class lvh {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = bu3.d;
        int i2 = du3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = bu3.d;
        int i2 = du3.a;
        return j2;
    }

    public static final long c(int i, fu3 fu3Var) {
        if (fu3Var.compareTo(fu3.d) > 0) {
            return d(i, fu3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, fu3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, fu3 fu3Var) {
        TimeUnit timeUnit = fu3Var.a;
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
