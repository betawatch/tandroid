// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
