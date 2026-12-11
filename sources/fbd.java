// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class fbd extends ebd {
    public static final kbd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = kbd.h(null, windowInsets);
    }

    public fbd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar, windowInsets);
    }

    @Override // bbd, hbd
    public xv5 f(int i) {
        return xv5.c(this.c.getInsets(ibd.a(i)));
    }

    @Override // bbd, hbd
    public xv5 g(int i) {
        return xv5.c(this.c.getInsetsIgnoringVisibility(ibd.a(i)));
    }

    @Override // bbd, hbd
    public boolean p(int i) {
        return this.c.isVisible(ibd.a(i));
    }

    @Override // bbd, hbd
    public final void d(View view) {
    }
}
