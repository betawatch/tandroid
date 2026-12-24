// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ct5 extends rj0 {
    public int h;

    @Override // ne4
    public final void b(long j, long j2, long j3, List list, h07[] h07VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            w5c.e();
        }
    }

    @Override // ne4
    public final int d() {
        return this.h;
    }

    @Override // ne4
    public final int o() {
        return 0;
    }

    @Override // ne4
    public final Object r() {
        return null;
    }
}
