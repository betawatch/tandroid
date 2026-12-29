// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class hd5 {
    public final ts7 a;
    public final fd5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public l23 h;

    public hd5(ts7 ts7Var, fd5 fd5Var) {
        this.a = ts7Var;
        this.b = fd5Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
