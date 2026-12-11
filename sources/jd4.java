// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jd4 implements qr4 {
    @Override // qr4
    public final void a() {
        nd4.b = SystemClock.elapsedRealtime();
    }

    @Override // qr4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = nd4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            nd4.c = elapsedRealtime;
        }
        nd4.b = 0L;
    }
}
