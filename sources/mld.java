// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
