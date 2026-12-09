// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class em5 extends ei0 {
    public int h;

    @Override // n94
    public final void b(long j, long j2, long j3, List list, cs6[] cs6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            bqb.b();
        }
    }

    @Override // n94
    public final int d() {
        return this.h;
    }

    @Override // n94
    public final int o() {
        return 0;
    }

    @Override // n94
    public final Object r() {
        return null;
    }
}
