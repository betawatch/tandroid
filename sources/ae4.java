// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ae4 implements gs4 {
    @Override // gs4
    public final void a() {
        ee4.b = SystemClock.elapsedRealtime();
    }

    @Override // gs4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ee4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ee4.c = elapsedRealtime;
        }
        ee4.b = 0L;
    }
}
