// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class dgf {
    public static int a(long j, long j2) {
        if (j > 0 && j2 > 0) {
            long g0 = ovc.g0(j, 8000000L, j2, RoundingMode.HALF_UP);
            if (g0 > 0 && g0 <= 2147483647L) {
                return (int) g0;
            }
        }
        return -2147483647;
    }
}
