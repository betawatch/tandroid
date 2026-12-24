// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class gud {
    public static final std a;

    static {
        std stdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            stdVar = new std((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            stdVar = new std((byte) 1);
        }
        a = stdVar;
    }
}
