// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class sb5 {
    public final gr7 a;
    public final qb5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public f33 h;

    public sb5(gr7 gr7Var, qb5 qb5Var) {
        this.a = gr7Var;
        this.b = qb5Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
