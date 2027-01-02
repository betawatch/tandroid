// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class nog {
    public static final zng a;

    static {
        zng zngVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            zngVar = new zng((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            zngVar = new zng((byte) 1);
        }
        a = zngVar;
    }
}
