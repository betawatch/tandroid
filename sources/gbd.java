// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class gbd extends fbd {
    public static final kbd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = kbd.h(null, windowInsets);
    }

    public gbd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar, windowInsets);
    }

    @Override // fbd, bbd, hbd
    public xv5 f(int i) {
        return xv5.c(this.c.getInsets(jbd.a(i)));
    }

    @Override // fbd, bbd, hbd
    public xv5 g(int i) {
        return xv5.c(this.c.getInsetsIgnoringVisibility(jbd.a(i)));
    }

    @Override // fbd, bbd, hbd
    public boolean p(int i) {
        return this.c.isVisible(jbd.a(i));
    }
}
