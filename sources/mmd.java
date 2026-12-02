// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class mmd {
    public static final yld a;

    static {
        yld yldVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            yldVar = new yld((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            yldVar = new yld((byte) 1);
        }
        a = yldVar;
    }
}
