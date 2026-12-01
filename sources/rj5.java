// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class rj5 extends gh0 {
    public int h;

    @Override // l84
    public final void b(long j, long j2, long j3, List list, mp6[] mp6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            qmb.c();
        }
    }

    @Override // l84
    public final int d() {
        return this.h;
    }

    @Override // l84
    public final int o() {
        return 0;
    }

    @Override // l84
    public final Object r() {
        return null;
    }
}
