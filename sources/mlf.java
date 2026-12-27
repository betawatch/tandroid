// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class mlf {
    public static final ykf a;

    static {
        ykf ykfVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            ykfVar = new ykf((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            ykfVar = new ykf((byte) 1);
        }
        a = ykfVar;
    }
}
