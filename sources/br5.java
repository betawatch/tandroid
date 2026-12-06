// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class br5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ rr5 b;

    public br5(rr5 rr5Var, int i) {
        this.b = rr5Var;
        this.a = i;
    }

    public final void a(ug4 ug4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = ug4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            ug4Var.S = elapsedRealtime;
            final int i = this.a;
            ul.e3(new Runnable() { // from class: zq5
                @Override // java.lang.Runnable
                public final void run() {
                    yt7.f(i).k(yt7.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
