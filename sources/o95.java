// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class o95 {
    public final gp7 a;
    public final m95 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public en3 h;

    public o95(gp7 gp7Var, m95 m95Var) {
        this.a = gp7Var;
        this.b = m95Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
