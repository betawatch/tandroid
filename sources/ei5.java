// default package

import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ei5 extends oi0 {
    public int h;

    @Override // z64
    public final void b(long j, long j2, long j3, List list, fo6[] fo6VarArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.h, elapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, elapsedRealtime)) {
                    this.h = i;
                    return;
                }
            }
            fce.a();
        }
    }

    @Override // z64
    public final int d() {
        return this.h;
    }

    @Override // z64
    public final int o() {
        return 0;
    }

    @Override // z64
    public final Object r() {
        return null;
    }
}
