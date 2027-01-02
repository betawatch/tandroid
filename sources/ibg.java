// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ibg extends hbg {
    public static final mbg s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        s = mbg.h(null, windowInsets);
    }

    public ibg(mbg mbgVar, WindowInsets windowInsets) {
        super(mbgVar, windowInsets);
    }

    @Override // hbg, dbg, jbg
    public wr5 f(int i) {
        return wr5.c(this.c.getInsets(lbg.a(i)));
    }

    @Override // hbg, dbg, jbg
    public wr5 g(int i) {
        return wr5.c(this.c.getInsetsIgnoringVisibility(lbg.a(i)));
    }

    @Override // hbg, dbg, jbg
    public boolean p(int i) {
        return this.c.isVisible(lbg.a(i));
    }
}
