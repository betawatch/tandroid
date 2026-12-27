// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ji4 implements ax4 {
    @Override // ax4
    public final void a() {
        ni4.b = SystemClock.elapsedRealtime();
    }

    @Override // ax4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ni4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ni4.c = elapsedRealtime;
        }
        ni4.b = 0L;
    }
}
