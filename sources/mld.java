// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class mld {
    public static final ykd a;

    static {
        ykd ykdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            ykdVar = new ykd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            ykdVar = new ykd((byte) 1);
        }
        a = ykdVar;
    }
}
