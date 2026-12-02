// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class lk5 extends th0 {
    public int h;

    @Override // f94
    public final void b(long j, long j2, long j3, List list, fq6[] fq6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            knb.c();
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
