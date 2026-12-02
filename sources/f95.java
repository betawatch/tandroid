// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class f95 {
    public final vo7 a;
    public final d95 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public en3 h;

    public f95(vo7 vo7Var, d95 d95Var) {
        this.a = vo7Var;
        this.b = d95Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
