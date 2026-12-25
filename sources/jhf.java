// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class jhf {
    public static int a(long j, long j2) {
        if (j > 0 && j2 > 0) {
            long g0 = swc.g0(j, 8000000L, j2, RoundingMode.HALF_UP);
            if (g0 > 0 && g0 <= 2147483647L) {
                return (int) g0;
            }
        }
        return -2147483647;
    }
}
