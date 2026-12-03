// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
