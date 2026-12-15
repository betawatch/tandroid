// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class dn5 extends fi0 {
    public int h;

    @Override // da4
    public final void b(long j, long j2, long j3, List list, bt6[] bt6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            vrb.a();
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
