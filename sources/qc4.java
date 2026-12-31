// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qc4 implements oq4 {
    @Override // oq4
    public final void a() {
        sc4.b = SystemClock.elapsedRealtime();
    }

    @Override // oq4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = sc4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            sc4.c = elapsedRealtime;
        }
        sc4.b = 0L;
    }
}
