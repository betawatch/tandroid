// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class a8d extends z7d {
    public static final e8d s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = e8d.h(null, windowInsets);
    }

    public a8d(e8d e8dVar, WindowInsets windowInsets) {
        super(e8dVar, windowInsets);
    }

    @Override // z7d, v7d, b8d
    public lt5 f(int i) {
        return lt5.c(this.c.getInsets(d8d.a(i)));
    }

    @Override // z7d, v7d, b8d
    public lt5 g(int i) {
        return lt5.c(this.c.getInsetsIgnoringVisibility(d8d.a(i)));
    }

    @Override // z7d, v7d, b8d
    public boolean p(int i) {
        return this.c.isVisible(d8d.a(i));
    }
}
