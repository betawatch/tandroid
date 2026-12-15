// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jdd extends idd {
    public static final ndd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = ndd.h(null, windowInsets);
    }

    public jdd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar, windowInsets);
    }

    @Override // idd, edd, kdd
    public uw5 f(int i) {
        return uw5.c(this.c.getInsets(mdd.a(i)));
    }

    @Override // idd, edd, kdd
    public uw5 g(int i) {
        return uw5.c(this.c.getInsetsIgnoringVisibility(mdd.a(i)));
    }

    @Override // idd, edd, kdd
    public boolean p(int i) {
        return this.c.isVisible(mdd.a(i));
    }
}
