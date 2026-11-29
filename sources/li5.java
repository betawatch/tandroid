// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class li5 extends wh0 {
    public int h;

    @Override // h84
    public final void b(long j, long j2, long j3, List list, eo6[] eo6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            okb.c();
        }
    }

    @Override // h84
    public final int d() {
        return this.h;
    }

    @Override // h84
    public final int o() {
        return 0;
    }

    @Override // h84
    public final Object r() {
        return null;
    }
}
