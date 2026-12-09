// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class kd4 implements sr4 {
    @Override // sr4
    public final void a() {
        od4.b = SystemClock.elapsedRealtime();
    }

    @Override // sr4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = od4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            od4.c = elapsedRealtime;
        }
        od4.b = 0L;
    }
}
