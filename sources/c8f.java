// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class c8f extends b8f {
    public static final h8f r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = h8f.h(null, windowInsets);
    }

    public c8f(h8f h8fVar, WindowInsets windowInsets) {
        super(h8fVar, windowInsets);
    }

    @Override // y7f, e8f
    public r26 f(int i) {
        return r26.c(this.c.getInsets(f8f.a(i)));
    }

    @Override // y7f, e8f
    public r26 g(int i) {
        return r26.c(this.c.getInsetsIgnoringVisibility(f8f.a(i)));
    }

    @Override // y7f, e8f
    public boolean p(int i) {
        return this.c.isVisible(f8f.a(i));
    }

    @Override // y7f, e8f
    public final void d(View view) {
    }
}
