// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ck5 extends pi0 {
    public int h;

    @Override // r84
    public final void b(long j, long j2, long j3, List list, lq6[] lq6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            une.a();
        }
    }

    @Override // r84
    public final int d() {
        return this.h;
    }

    @Override // r84
    public final int o() {
        return 0;
    }

    @Override // r84
    public final Object r() {
        return null;
    }
}
