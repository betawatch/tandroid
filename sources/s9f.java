// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s9f extends r9f {
    public static final w9f s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = w9f.h(null, windowInsets);
    }

    public s9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar, windowInsets);
    }

    @Override // r9f, n9f, t9f
    public t26 f(int i) {
        return t26.c(this.c.getInsets(v9f.a(i)));
    }

    @Override // r9f, n9f, t9f
    public t26 g(int i) {
        return t26.c(this.c.getInsetsIgnoringVisibility(v9f.a(i)));
    }

    @Override // r9f, n9f, t9f
    public boolean p(int i) {
        return this.c.isVisible(v9f.a(i));
    }
}
