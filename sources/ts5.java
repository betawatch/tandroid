// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ts5 extends oj0 {
    public int h;

    @Override // ge4
    public final void b(long j, long j2, long j3, List list, zz6[] zz6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            dld.a();
        }
    }

    @Override // ge4
    public final int d() {
        return this.h;
    }

    @Override // ge4
    public final int o() {
        return 0;
    }

    @Override // ge4
    public final Object r() {
        return null;
    }
}
