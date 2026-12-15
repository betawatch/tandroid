// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class an5 extends fi0 {
    public int h;

    @Override // ca4
    public final void b(long j, long j2, long j3, List list, ys6[] ys6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            prb.a();
        }
    }

    @Override // ca4
    public final int d() {
        return this.h;
    }

    @Override // ca4
    public final int o() {
        return 0;
    }

    @Override // ca4
    public final Object r() {
        return null;
    }
}
