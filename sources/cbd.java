// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class cbd extends bbd {
    public xv5 n;

    public cbd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar, windowInsets);
        this.n = null;
    }

    @Override // hbd
    public kbd b() {
        return kbd.h(null, this.c.consumeStableInsets());
    }

    @Override // hbd
    public kbd c() {
        return kbd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // hbd
    public final xv5 i() {
        xv5 xv5Var = this.n;
        if (xv5Var != null) {
            return xv5Var;
        }
        WindowInsets windowInsets = this.c;
        xv5 b = xv5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // hbd
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // hbd
    public void s(xv5 xv5Var) {
        this.n = xv5Var;
    }
}
