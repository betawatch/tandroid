// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cd4 implements kr4 {
    @Override // kr4
    public final void a() {
        gd4.b = SystemClock.elapsedRealtime();
    }

    @Override // kr4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = gd4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            gd4.c = elapsedRealtime;
        }
        gd4.b = 0L;
    }
}
