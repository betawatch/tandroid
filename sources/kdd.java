// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class kdd extends jdd {
    public static final pdd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = pdd.h(null, windowInsets);
    }

    public kdd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar, windowInsets);
    }

    @Override // gdd, mdd
    public vw5 f(int i) {
        return vw5.c(this.c.getInsets(ndd.a(i)));
    }

    @Override // gdd, mdd
    public vw5 g(int i) {
        return vw5.c(this.c.getInsetsIgnoringVisibility(ndd.a(i)));
    }

    @Override // gdd, mdd
    public boolean p(int i) {
        return this.c.isVisible(ndd.a(i));
    }

    @Override // gdd, mdd
    public final void d(View view) {
    }
}
