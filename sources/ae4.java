// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
