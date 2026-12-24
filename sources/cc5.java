// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class cc5 {
    public final ls7 a;
    public final ac5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public d33 h;

    public cc5(ls7 ls7Var, ac5 ac5Var) {
        this.a = ls7Var;
        this.b = ac5Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
