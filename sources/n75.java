// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class n75 {
    public final fn7 a;
    public final l75 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public tl3 h;

    public n75(fn7 fn7Var, l75 l75Var) {
        this.a = fn7Var;
        this.b = l75Var;
    }

    public final boolean a() {
        return SystemClock.uptimeMillis() - this.c < 700;
    }
}
