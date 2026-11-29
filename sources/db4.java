// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class db4 implements lp4 {
    @Override // lp4
    public final void a() {
        hb4.b = SystemClock.elapsedRealtime();
    }

    @Override // lp4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = hb4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            hb4.c = elapsedRealtime;
        }
        hb4.b = 0L;
    }
}
