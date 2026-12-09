// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class kbd extends jbd {
    public yv5 n;

    public kbd(sbd sbdVar, WindowInsets windowInsets) {
        super(sbdVar, windowInsets);
        this.n = null;
    }

    @Override // pbd
    public sbd b() {
        return sbd.h(null, this.c.consumeStableInsets());
    }

    @Override // pbd
    public sbd c() {
        return sbd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // pbd
    public final yv5 i() {
        yv5 yv5Var = this.n;
        if (yv5Var != null) {
            return yv5Var;
        }
        WindowInsets windowInsets = this.c;
        yv5 b = yv5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // pbd
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // pbd
    public void s(yv5 yv5Var) {
        this.n = yv5Var;
    }
}
