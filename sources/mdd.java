// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class mdd extends ldd {
    public static final rdd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = rdd.h(null, windowInsets);
    }

    public mdd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar, windowInsets);
    }

    @Override // idd, odd
    public xw5 f(int i) {
        return xw5.c(this.c.getInsets(pdd.a(i)));
    }

    @Override // idd, odd
    public xw5 g(int i) {
        return xw5.c(this.c.getInsetsIgnoringVisibility(pdd.a(i)));
    }

    @Override // idd, odd
    public boolean p(int i) {
        return this.c.isVisible(pdd.a(i));
    }

    @Override // idd, odd
    public final void d(View view) {
    }
}
