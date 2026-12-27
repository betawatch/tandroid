// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class d8f extends c8f {
    public static final h8f s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = h8f.h(null, windowInsets);
    }

    public d8f(h8f h8fVar, WindowInsets windowInsets) {
        super(h8fVar, windowInsets);
    }

    @Override // c8f, y7f, e8f
    public r26 f(int i) {
        return r26.c(this.c.getInsets(g8f.a(i)));
    }

    @Override // c8f, y7f, e8f
    public r26 g(int i) {
        return r26.c(this.c.getInsetsIgnoringVisibility(g8f.a(i)));
    }

    @Override // c8f, y7f, e8f
    public boolean p(int i) {
        return this.c.isVisible(g8f.a(i));
    }
}
