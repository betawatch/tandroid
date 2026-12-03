// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class rc4 implements ar4 {
    @Override // ar4
    public final void a() {
        vc4.b = SystemClock.elapsedRealtime();
    }

    @Override // ar4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = vc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            vc4.c = elapsedRealtime;
        }
        vc4.b = 0L;
    }
}
