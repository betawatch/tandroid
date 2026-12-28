// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class fd5 {
    public final or7 a;
    public final dd5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public k23 h;

    public fd5(or7 or7Var, dd5 dd5Var) {
        this.a = or7Var;
        this.b = dd5Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
