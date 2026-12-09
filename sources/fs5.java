// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class fs5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ vs5 b;

    public fs5(vs5 vs5Var, int i) {
        this.b = vs5Var;
        this.a = i;
    }

    public final void a(yg4 yg4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = yg4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            yg4Var.S = elapsedRealtime;
            final int i = this.a;
            bm.f3(new Runnable() { // from class: ds5
                @Override // java.lang.Runnable
                public final void run() {
                    dv7.f(i).k(dv7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
