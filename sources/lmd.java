// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
