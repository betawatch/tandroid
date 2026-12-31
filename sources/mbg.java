// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mbg extends lbg {
    public static final qbg s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = qbg.h(null, windowInsets);
    }

    public mbg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar, windowInsets);
    }

    @Override // lbg, hbg, nbg
    public ut5 f(int i) {
        return ut5.c(this.c.getInsets(pbg.a(i)));
    }

    @Override // lbg, hbg, nbg
    public ut5 g(int i) {
        return ut5.c(this.c.getInsetsIgnoringVisibility(pbg.a(i)));
    }

    @Override // lbg, hbg, nbg
    public boolean p(int i) {
        return this.c.isVisible(pbg.a(i));
    }
}
