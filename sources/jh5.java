// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jh5 {
    public final uy7 a;
    public final hh5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public f53 h;

    public jh5(uy7 uy7Var, hh5 hh5Var) {
        this.a = uy7Var;
        this.b = hh5Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
