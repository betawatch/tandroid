// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class oh5 {
    public final jy7 a;
    public final mh5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public l53 h;

    public oh5(jy7 jy7Var, mh5 mh5Var) {
        this.a = jy7Var;
        this.b = mh5Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
