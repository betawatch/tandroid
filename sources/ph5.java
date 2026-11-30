// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class ph5 extends wg0 {
    public int h;

    @Override // n74
    public final void b(long j, long j2, long j3, List list, ln6[] ln6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            wtb.g();
        }
    }

    @Override // n74
    public final int d() {
        return this.h;
    }

    @Override // n74
    public final int o() {
        return 0;
    }

    @Override // n74
    public final Object r() {
        return null;
    }
}
