// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mh4 implements cw4 {
    @Override // cw4
    public final void a() {
        qh4.b = SystemClock.elapsedRealtime();
    }

    @Override // cw4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = qh4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            qh4.c = elapsedRealtime;
        }
        qh4.b = 0L;
    }
}
