// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ldd extends kdd {
    public static final pdd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = pdd.h(null, windowInsets);
    }

    public ldd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar, windowInsets);
    }

    @Override // kdd, gdd, mdd
    public vw5 f(int i) {
        return vw5.c(this.c.getInsets(odd.a(i)));
    }

    @Override // kdd, gdd, mdd
    public vw5 g(int i) {
        return vw5.c(this.c.getInsetsIgnoringVisibility(odd.a(i)));
    }

    @Override // kdd, gdd, mdd
    public boolean p(int i) {
        return this.c.isVisible(odd.a(i));
    }
}
