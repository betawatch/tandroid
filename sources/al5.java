// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class al5 extends zh0 {
    public int h;

    @Override // j94
    public final void b(long j, long j2, long j3, List list, xq6[] xq6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            fpb.b();
        }
    }

    @Override // j94
    public final int d() {
        return this.h;
    }

    @Override // j94
    public final int o() {
        return 0;
    }

    @Override // j94
    public final Object r() {
        return null;
    }
}
