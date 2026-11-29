// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class l5d extends k5d {
    public gs5 n;

    public l5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar, windowInsets);
        this.n = null;
    }

    @Override // q5d
    public t5d b() {
        return t5d.h(null, this.c.consumeStableInsets());
    }

    @Override // q5d
    public t5d c() {
        return t5d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // q5d
    public final gs5 i() {
        gs5 gs5Var = this.n;
        if (gs5Var != null) {
            return gs5Var;
        }
        WindowInsets windowInsets = this.c;
        gs5 b = gs5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // q5d
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // q5d
    public void s(gs5 gs5Var) {
        this.n = gs5Var;
    }
}
