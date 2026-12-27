// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rs5 extends oj0 {
    public int h;

    @Override // fe4
    public final void b(long j, long j2, long j3, List list, lz6[] lz6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            ujd.a();
        }
    }

    @Override // fe4
    public final int d() {
        return this.h;
    }

    @Override // fe4
    public final int o() {
        return 0;
    }

    @Override // fe4
    public final Object r() {
        return null;
    }
}
