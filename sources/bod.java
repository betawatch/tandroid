// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class bod {
    public static final nnd a;

    static {
        nnd nndVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            nndVar = new nnd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            nndVar = new nnd((byte) 1);
        }
        a = nndVar;
    }
}
