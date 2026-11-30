// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ui5 extends wg0 {
    public int h;

    @Override // p74
    public final void b(long j, long j2, long j3, List list, no6[] no6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            llb.c();
        }
    }

    @Override // p74
    public final int d() {
        return this.h;
    }

    @Override // p74
    public final int o() {
        return 0;
    }

    @Override // p74
    public final Object r() {
        return null;
    }
}
