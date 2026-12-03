// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
