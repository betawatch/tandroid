// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class obd extends nbd {
    public static final sbd s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = sbd.h(null, windowInsets);
    }

    public obd(sbd sbdVar, WindowInsets windowInsets) {
        super(sbdVar, windowInsets);
    }

    @Override // nbd, jbd, pbd
    public yv5 f(int i) {
        return yv5.c(this.c.getInsets(rbd.a(i)));
    }

    @Override // nbd, jbd, pbd
    public yv5 g(int i) {
        return yv5.c(this.c.getInsetsIgnoringVisibility(rbd.a(i)));
    }

    @Override // nbd, jbd, pbd
    public boolean p(int i) {
        return this.c.isVisible(rbd.a(i));
    }
}
