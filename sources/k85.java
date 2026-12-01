// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class k85 {
    public final fo7 a;
    public final i85 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public lm3 h;

    public k85(fo7 fo7Var, i85 i85Var) {
        this.a = fo7Var;
        this.b = i85Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
