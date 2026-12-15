// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ndd extends mdd {
    public static final rdd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = rdd.h(null, windowInsets);
    }

    public ndd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar, windowInsets);
    }

    @Override // mdd, idd, odd
    public xw5 f(int i) {
        return xw5.c(this.c.getInsets(qdd.a(i)));
    }

    @Override // mdd, idd, odd
    public xw5 g(int i) {
        return xw5.c(this.c.getInsetsIgnoringVisibility(qdd.a(i)));
    }

    @Override // mdd, idd, odd
    public boolean p(int i) {
        return this.c.isVisible(qdd.a(i));
    }
}
