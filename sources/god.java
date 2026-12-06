// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class god {
    public static final snd a;

    static {
        snd sndVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            sndVar = new snd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            sndVar = new snd((byte) 1);
        }
        a = sndVar;
    }
}
