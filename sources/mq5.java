// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class mq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ cr5 b;

    public mq5(cr5 cr5Var, int i) {
        this.b = cr5Var;
        this.a = i;
    }

    public final void a(gg4 gg4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = gg4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            gg4Var.S = elapsedRealtime;
            final int i = this.a;
            ol.d3(new Runnable() { // from class: kq5
                @Override // java.lang.Runnable
                public final void run() {
                    es7.f(i).k(es7.W1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
