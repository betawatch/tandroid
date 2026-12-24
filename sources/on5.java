// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class on5 extends fi0 {
    public int h;

    @Override // aa4
    public final void b(long j, long j2, long j3, List list, du6[] du6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            cub.a();
        }
    }

    @Override // aa4
    public final int d() {
        return this.h;
    }

    @Override // aa4
    public final int o() {
        return 0;
    }

    @Override // aa4
    public final Object r() {
        return null;
    }
}
