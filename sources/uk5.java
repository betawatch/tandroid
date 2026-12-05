// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class uk5 extends uh0 {
    public int h;

    @Override // f94
    public final void b(long j, long j2, long j3, List list, rq6[] rq6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            xob.b();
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
