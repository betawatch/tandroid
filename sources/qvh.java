// default package

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class qvh {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = rs3.d;
        int i2 = ts3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = rs3.d;
        int i2 = ts3.a;
        return j2;
    }

    public static final long c(int i, vs3 vs3Var) {
        if (vs3Var.compareTo(vs3.d) > 0) {
            return d(i, vs3Var);
        }
        return b(TimeUnit.NANOSECONDS.convert(i, vs3Var.a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        if (r5 > 4611686018427387903L) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final long d(long j, vs3 vs3Var) {
        TimeUnit timeUnit = vs3Var.a;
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
