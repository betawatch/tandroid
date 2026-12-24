// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class u3e {
    public static final g3e a;

    static {
        g3e g3eVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            g3eVar = new g3e((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            g3eVar = new g3e((byte) 1);
        }
        a = g3eVar;
    }
}
