// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class sc4 implements cr4 {
    @Override // cr4
    public final void a() {
        wc4.b = SystemClock.elapsedRealtime();
    }

    @Override // cr4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = wc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            wc4.c = elapsedRealtime;
        }
        wc4.b = 0L;
    }
}
