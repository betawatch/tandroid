// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class kk5 extends th0 {
    public int h;

    @Override // f94
    public final void b(long j, long j2, long j3, List list, eq6[] eq6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            jnb.c();
        }
    }

    @Override // f94
    public final int d() {
        return this.h;
    }

    @Override // f94
    public final int o() {
        return 0;
    }

    @Override // f94
    public final Object r() {
        return null;
    }
}
