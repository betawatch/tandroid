// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rn5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ho5 b;

    public rn5(ho5 ho5Var, int i) {
        this.b = ho5Var;
        this.a = i;
    }

    public final void a(je4 je4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = je4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            je4Var.S = elapsedRealtime;
            final int i = this.a;
            gl.d3(new Runnable() { // from class: pn5
                @Override // java.lang.Runnable
                public final void run() {
                    ep7.f(i).k(ep7.W1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
