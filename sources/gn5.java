// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class gn5 extends vi0 {
    public int h;

    @Override // sa4
    public final void b(long j, long j2, long j3, List list, iu6[] iu6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            rfe.a();
        }
    }

    @Override // sa4
    public final int d() {
        return this.h;
    }

    @Override // sa4
    public final int o() {
        return 0;
    }

    @Override // sa4
    public final Object r() {
        return null;
    }
}
