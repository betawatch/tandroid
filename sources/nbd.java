// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class nbd extends mbd {
    public static final sbd r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = sbd.h(null, windowInsets);
    }

    public nbd(sbd sbdVar, WindowInsets windowInsets) {
        super(sbdVar, windowInsets);
    }

    @Override // jbd, pbd
    public yv5 f(int i) {
        return yv5.c(this.c.getInsets(qbd.a(i)));
    }

    @Override // jbd, pbd
    public yv5 g(int i) {
        return yv5.c(this.c.getInsetsIgnoringVisibility(qbd.a(i)));
    }

    @Override // jbd, pbd
    public boolean p(int i) {
        return this.c.isVisible(qbd.a(i));
    }

    @Override // jbd, pbd
    public final void d(View view) {
    }
}
