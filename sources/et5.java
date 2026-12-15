// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class et5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ut5 b;

    public et5(ut5 ut5Var, int i) {
        this.b = ut5Var;
        this.a = i;
    }

    public final void a(oh4 oh4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = oh4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            oh4Var.S = elapsedRealtime;
            final int i = this.a;
            bm.f3(new Runnable() { // from class: ct5
                @Override // java.lang.Runnable
                public final void run() {
                    uv7.f(i).k(uv7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
