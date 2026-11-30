// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cb4 implements lp4 {
    @Override // lp4
    public final void a() {
        gb4.b = SystemClock.elapsedRealtime();
    }

    @Override // lp4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = gb4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            gb4.c = elapsedRealtime;
        }
        gb4.b = 0L;
    }
}
