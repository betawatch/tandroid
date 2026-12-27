// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class o9f extends n9f {
    public t26 n;

    public o9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar, windowInsets);
        this.n = null;
    }

    @Override // t9f
    public w9f b() {
        return w9f.h(null, this.c.consumeStableInsets());
    }

    @Override // t9f
    public w9f c() {
        return w9f.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // t9f
    public final t26 i() {
        t26 t26Var = this.n;
        if (t26Var != null) {
            return t26Var;
        }
        WindowInsets windowInsets = this.c;
        t26 b = t26.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // t9f
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // t9f
    public void s(t26 t26Var) {
        this.n = t26Var;
    }
}
