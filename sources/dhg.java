// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class dhg {
    public static final pgg a;

    static {
        pgg pggVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            pggVar = new pgg((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            pggVar = new pgg((byte) 1);
        }
        a = pggVar;
    }
}
