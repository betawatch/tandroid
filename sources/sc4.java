// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class sc4 implements br4 {
    @Override // br4
    public final void a() {
        wc4.b = SystemClock.elapsedRealtime();
    }

    @Override // br4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = wc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            wc4.c = elapsedRealtime;
        }
        wc4.b = 0L;
    }
}
