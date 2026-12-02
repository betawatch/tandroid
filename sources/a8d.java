// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
