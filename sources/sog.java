// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class sog {
    public static final eog a;

    static {
        eog eogVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            eogVar = new eog((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            eogVar = new eog((byte) 1);
        }
        a = eogVar;
    }
}
