// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class dm5 extends fi0 {
    public int h;

    @Override // m94
    public final void b(long j, long j2, long j3, List list, bs6[] bs6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            xpb.b();
        }
    }

    @Override // m94
    public final int d() {
        return this.h;
    }

    @Override // m94
    public final int o() {
        return 0;
    }

    @Override // m94
    public final Object r() {
        return null;
    }
}
