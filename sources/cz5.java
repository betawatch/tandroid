// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cz5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ sz5 b;

    public cz5(sz5 sz5Var, int i) {
        this.b = sz5Var;
        this.a = i;
    }

    public final void a(fm4 fm4Var, final String str, final long j, final long j2, final boolean z) {
        this.b.u.put(str, new long[]{j, j2});
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = fm4Var.S;
        if (j3 == 0 || j3 < elapsedRealtime - 100 || j == j2) {
            fm4Var.S = elapsedRealtime;
            final int i = this.a;
            cn.g3(new Runnable() { // from class: az5
                @Override // java.lang.Runnable
                public final void run() {
                    v28.f(i).k(v28.Y1, str, Long.valueOf(j), Long.valueOf(j2), Boolean.valueOf(z));
                }
            });
        }
    }
}
