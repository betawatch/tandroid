// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class re4 implements ct4 {
    @Override // ct4
    public final void a() {
        ve4.b = SystemClock.elapsedRealtime();
    }

    @Override // ct4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = ve4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            ve4.c = elapsedRealtime;
        }
        ve4.b = 0L;
    }
}
