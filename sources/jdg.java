// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class jdg {
    public static final vcg a;

    static {
        vcg vcgVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            vcgVar = new vcg((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            vcgVar = new vcg((byte) 1);
        }
        a = vcgVar;
    }
}
