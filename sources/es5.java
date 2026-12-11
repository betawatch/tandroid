// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class es5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ us5 b;

    public es5(us5 us5Var, int i) {
        this.b = us5Var;
        this.a = i;
    }

    public final void a(xg4 xg4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = xg4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            xg4Var.S = elapsedRealtime;
            final int i = this.a;
            am.f3(new Runnable() { // from class: cs5
                @Override // java.lang.Runnable
                public final void run() {
                    ru7.f(i).k(ru7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
