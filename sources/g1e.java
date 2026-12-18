// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class g1e {
    public static final s0e a;

    static {
        s0e s0eVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            s0eVar = new s0e((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            s0eVar = new s0e((byte) 1);
        }
        a = s0eVar;
    }
}
