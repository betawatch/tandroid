// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class bnf {
    public static final nmf a;

    static {
        nmf nmfVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            nmfVar = new nmf((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            nmfVar = new nmf((byte) 1);
        }
        a = nmfVar;
    }
}
