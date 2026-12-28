// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class en5 extends vi0 {
    public int h;

    @Override // ra4
    public final void b(long j, long j2, long j3, List list, bt6[] bt6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            vce.a();
        }
    }

    @Override // ra4
    public final int d() {
        return this.h;
    }

    @Override // ra4
    public final int o() {
        return 0;
    }

    @Override // ra4
    public final Object r() {
        return null;
    }
}
