// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ii4 implements zw4 {
    @Override // zw4
    public final void a() {
        mi4.b = SystemClock.elapsedRealtime();
    }

    @Override // zw4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = mi4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            mi4.c = elapsedRealtime;
        }
        mi4.b = 0L;
    }
}
