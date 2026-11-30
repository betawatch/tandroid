// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class ikd {
    public static final ujd a;

    static {
        ujd ujdVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            ujdVar = new ujd((byte) 0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            ujdVar = new ujd((byte) 1);
        }
        a = ujdVar;
    }
}
