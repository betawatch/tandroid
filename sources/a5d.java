// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class a5d extends z4d {
    public lr5 n;

    public a5d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar, windowInsets);
        this.n = null;
    }

    @Override // f5d
    public i5d b() {
        return i5d.h(null, this.c.consumeStableInsets());
    }

    @Override // f5d
    public i5d c() {
        return i5d.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // f5d
    public final lr5 i() {
        lr5 lr5Var = this.n;
        if (lr5Var != null) {
            return lr5Var;
        }
        WindowInsets windowInsets = this.c;
        lr5 b = lr5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // f5d
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // f5d
    public void s(lr5 lr5Var) {
        this.n = lr5Var;
    }
}
