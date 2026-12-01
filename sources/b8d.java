// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class b8d extends a8d {
    public static final f8d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = f8d.h(null, windowInsets);
    }

    public b8d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar, windowInsets);
    }

    @Override // a8d, w7d, c8d
    public kt5 f(int i) {
        return kt5.c(this.c.getInsets(e8d.a(i)));
    }

    @Override // a8d, w7d, c8d
    public kt5 g(int i) {
        return kt5.c(this.c.getInsetsIgnoringVisibility(e8d.a(i)));
    }

    @Override // a8d, w7d, c8d
    public boolean p(int i) {
        return this.c.isVisible(e8d.a(i));
    }
}
