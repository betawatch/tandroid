// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class oi4 implements ex4 {
    @Override // ex4
    public final void a() {
        si4.b = SystemClock.elapsedRealtime();
    }

    @Override // ex4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = si4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            si4.c = elapsedRealtime;
        }
        si4.b = 0L;
    }
}
