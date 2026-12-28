// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qe4 implements bt4 {
    @Override // bt4
    public final void a() {
        ue4.b = SystemClock.elapsedRealtime();
    }

    @Override // bt4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ue4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ue4.c = elapsedRealtime;
        }
        ue4.b = 0L;
    }
}
