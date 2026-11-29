// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class cjd {
    public static final oid a;

    static {
        oid oidVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            oidVar = new oid((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            oidVar = new oid((byte) 1);
        }
        a = oidVar;
    }
}
