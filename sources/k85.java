// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
