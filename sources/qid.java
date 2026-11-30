// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class qid {
    public static final cid a;

    static {
        cid cidVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            cidVar = new cid((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            cidVar = new cid((byte) 1);
        }
        a = cidVar;
    }
}
