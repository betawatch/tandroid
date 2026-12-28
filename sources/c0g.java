// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c0g extends b0g {
    public static final g0g s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = g0g.h(null, windowInsets);
    }

    public c0g(g0g g0gVar, WindowInsets windowInsets) {
        super(g0gVar, windowInsets);
    }

    @Override // b0g, xzf, d0g
    public dx5 f(int i) {
        return dx5.c(this.c.getInsets(f0g.a(i)));
    }

    @Override // b0g, xzf, d0g
    public dx5 g(int i) {
        return dx5.c(this.c.getInsetsIgnoringVisibility(f0g.a(i)));
    }

    @Override // b0g, xzf, d0g
    public boolean p(int i) {
        return this.c.isVisible(f0g.a(i));
    }
}
