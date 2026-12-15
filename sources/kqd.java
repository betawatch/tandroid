// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class kqd {
    public static final wpd a;

    static {
        wpd wpdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            wpdVar = new wpd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            wpdVar = new wpd((byte) 1);
        }
        a = wpdVar;
    }
}
