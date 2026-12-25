// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class l2e {
    public static final x1e a;

    static {
        x1e x1eVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            x1eVar = new x1e((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            x1eVar = new x1e((byte) 1);
        }
        a = x1eVar;
    }
}
