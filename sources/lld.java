// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class lld {
    public static final xkd a;

    static {
        xkd xkdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            xkdVar = new xkd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            xkdVar = new xkd((byte) 1);
        }
        a = xkdVar;
    }
}
