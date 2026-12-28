// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class b0g extends a0g {
    public static final g0g r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = g0g.h(null, windowInsets);
    }

    public b0g(g0g g0gVar, WindowInsets windowInsets) {
        super(g0gVar, windowInsets);
    }

    @Override // xzf, d0g
    public dx5 f(int i) {
        return dx5.c(this.c.getInsets(e0g.a(i)));
    }

    @Override // xzf, d0g
    public dx5 g(int i) {
        return dx5.c(this.c.getInsetsIgnoringVisibility(e0g.a(i)));
    }

    @Override // xzf, d0g
    public boolean p(int i) {
        return this.c.isVisible(e0g.a(i));
    }

    @Override // xzf, d0g
    public final void d(View view) {
    }
}
