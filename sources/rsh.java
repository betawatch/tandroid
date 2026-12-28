// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class rsh {
    public static int a(long j, long j2) {
        if (j > 0 && j2 > 0) {
            long g0 = t7f.g0(j, 8000000L, j2, RoundingMode.HALF_UP);
            if (g0 > 0 && g0 <= 2147483647L) {
                return (int) g0;
            }
        }
        return -2147483647;
    }
}
