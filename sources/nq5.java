// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class nq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ dr5 b;

    public nq5(dr5 dr5Var, int i) {
        this.b = dr5Var;
        this.a = i;
    }

    public final void a(hg4 hg4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = hg4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            hg4Var.S = elapsedRealtime;
            final int i = this.a;
            pl.e3(new Runnable() { // from class: lq5
                @Override // java.lang.Runnable
                public final void run() {
                    es7.f(i).k(es7.W1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
