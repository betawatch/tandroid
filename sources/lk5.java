// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
