// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class sod {
    public static final eod a;

    static {
        eod eodVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            eodVar = new eod((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            eodVar = new eod((byte) 1);
        }
        a = eodVar;
    }
}
