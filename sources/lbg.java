// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class lbg extends kbg {
    public static final qbg r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = qbg.h(null, windowInsets);
    }

    public lbg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar, windowInsets);
    }

    @Override // hbg, nbg
    public ut5 f(int i) {
        return ut5.c(this.c.getInsets(obg.a(i)));
    }

    @Override // hbg, nbg
    public ut5 g(int i) {
        return ut5.c(this.c.getInsetsIgnoringVisibility(obg.a(i)));
    }

    @Override // hbg, nbg
    public boolean p(int i) {
        return this.c.isVisible(obg.a(i));
    }

    @Override // hbg, nbg
    public final void d(View view) {
    }
}
