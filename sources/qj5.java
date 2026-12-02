// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class qj5 extends gh0 {
    public int h;

    @Override // k84
    public final void b(long j, long j2, long j3, List list, lp6[] lp6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            rmb.c();
        }
    }

    @Override // k84
    public final int d() {
        return this.h;
    }

    @Override // k84
    public final int o() {
        return 0;
    }

    @Override // k84
    public final Object r() {
        return null;
    }
}
