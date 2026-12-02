// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class rp5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ hq5 b;

    public rp5(hq5 hq5Var, int i) {
        this.b = hq5Var;
        this.a = i;
    }

    public final void a(kf4 kf4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = kf4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            kf4Var.S = elapsedRealtime;
            final int i = this.a;
            gl.d3(new Runnable() { // from class: pp5
                @Override // java.lang.Runnable
                public final void run() {
                    or7.f(i).k(or7.W1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
