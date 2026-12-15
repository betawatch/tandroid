// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bn5 extends fi0 {
    public int h;

    @Override // da4
    public final void b(long j, long j2, long j3, List list, zs6[] zs6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            trb.a();
        }
    }

    @Override // da4
    public final int d() {
        return this.h;
    }

    @Override // da4
    public final int o() {
        return 0;
    }

    @Override // da4
    public final Object r() {
        return null;
    }
}
