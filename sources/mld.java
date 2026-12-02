// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class mld {
    public static final ykd a;

    static {
        ykd ykdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            ykdVar = new ykd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            ykdVar = new ykd((byte) 1);
        }
        a = ykdVar;
    }
}
