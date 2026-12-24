// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class gud {
    public static final std a;

    static {
        std stdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            stdVar = new std((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            stdVar = new std((byte) 1);
        }
        a = stdVar;
    }
}
