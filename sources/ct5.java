// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ct5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ st5 b;

    public ct5(st5 st5Var, int i) {
        this.b = st5Var;
        this.a = i;
    }

    public final void a(oh4 oh4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = oh4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            oh4Var.S = elapsedRealtime;
            final int i = this.a;
            bm.f3(new Runnable() { // from class: at5
                @Override // java.lang.Runnable
                public final void run() {
                    sv7.f(i).k(sv7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
