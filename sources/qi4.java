// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class qi4 implements gx4 {
    @Override // gx4
    public final void a() {
        ui4.b = SystemClock.elapsedRealtime();
    }

    @Override // gx4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ui4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ui4.c = elapsedRealtime;
        }
        ui4.b = 0L;
    }
}
