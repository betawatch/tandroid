// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class g95 {
    public final vo7 a;
    public final e95 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public fn3 h;

    public g95(vo7 vo7Var, e95 e95Var) {
        this.a = vo7Var;
        this.b = e95Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
