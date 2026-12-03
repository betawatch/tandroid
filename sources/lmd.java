// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class lmd {
    public static final xld a;

    static {
        xld xldVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            xldVar = new xld((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            xldVar = new xld((byte) 1);
        }
        a = xldVar;
    }
}
