// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class idd extends hdd {
    public static final ndd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = ndd.h(null, windowInsets);
    }

    public idd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar, windowInsets);
    }

    @Override // edd, kdd
    public uw5 f(int i) {
        return uw5.c(this.c.getInsets(ldd.a(i)));
    }

    @Override // edd, kdd
    public uw5 g(int i) {
        return uw5.c(this.c.getInsetsIgnoringVisibility(ldd.a(i)));
    }

    @Override // edd, kdd
    public boolean p(int i) {
        return this.c.isVisible(ldd.a(i));
    }

    @Override // edd, kdd
    public final void d(View view) {
    }
}
