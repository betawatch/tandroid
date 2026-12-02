// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class a8d extends z7d {
    public static final f8d r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = f8d.h(null, windowInsets);
    }

    public a8d(f8d f8dVar, WindowInsets windowInsets) {
        super(f8dVar, windowInsets);
    }

    @Override // w7d, c8d
    public kt5 f(int i) {
        return kt5.c(this.c.getInsets(d8d.a(i)));
    }

    @Override // w7d, c8d
    public kt5 g(int i) {
        return kt5.c(this.c.getInsetsIgnoringVisibility(d8d.a(i)));
    }

    @Override // w7d, c8d
    public boolean p(int i) {
        return this.c.isVisible(d8d.a(i));
    }

    @Override // w7d, c8d
    public final void d(View view) {
    }
}
