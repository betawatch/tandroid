// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ br5 b;

    public lq5(br5 br5Var, int i) {
        this.b = br5Var;
        this.a = i;
    }

    public final void a(fg4 fg4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = fg4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            fg4Var.S = elapsedRealtime;
            final int i = this.a;
            ol.d3(new Runnable() { // from class: jq5
                @Override // java.lang.Runnable
                public final void run() {
                    ds7.f(i).k(ds7.W1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
