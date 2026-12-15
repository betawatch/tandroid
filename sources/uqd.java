// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class uqd {
    public static final gqd a;

    static {
        gqd gqdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            gqdVar = new gqd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            gqdVar = new gqd((byte) 1);
        }
        a = gqdVar;
    }
}
