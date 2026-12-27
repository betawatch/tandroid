// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class r9f extends q9f {
    public static final w9f r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = w9f.h(null, windowInsets);
    }

    public r9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar, windowInsets);
    }

    @Override // n9f, t9f
    public t26 f(int i) {
        return t26.c(this.c.getInsets(u9f.a(i)));
    }

    @Override // n9f, t9f
    public t26 g(int i) {
        return t26.c(this.c.getInsetsIgnoringVisibility(u9f.a(i)));
    }

    @Override // n9f, t9f
    public boolean p(int i) {
        return this.c.isVisible(u9f.a(i));
    }

    @Override // n9f, t9f
    public final void d(View view) {
    }
}
