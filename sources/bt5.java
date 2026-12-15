// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class bt5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ rt5 b;

    public bt5(rt5 rt5Var, int i) {
        this.b = rt5Var;
        this.a = i;
    }

    public final void a(nh4 nh4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = nh4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            nh4Var.S = elapsedRealtime;
            final int i = this.a;
            bm.f3(new Runnable() { // from class: zs5
                @Override // java.lang.Runnable
                public final void run() {
                    rv7.f(i).k(rv7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
