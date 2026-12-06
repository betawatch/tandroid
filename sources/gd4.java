// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gd4 implements mr4 {
    @Override // mr4
    public final void a() {
        kd4.b = SystemClock.elapsedRealtime();
    }

    @Override // mr4
    public final void b() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = kd4.b;
        if (j != 0 && elapsedRealtime - j > 300000) {
            kd4.c = elapsedRealtime;
        }
        kd4.b = 0L;
    }
}
