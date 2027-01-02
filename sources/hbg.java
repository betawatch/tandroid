// default package

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class hbg extends gbg {
    public static final mbg r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        r = mbg.h(null, windowInsets);
    }

    public hbg(mbg mbgVar, WindowInsets windowInsets) {
        super(mbgVar, windowInsets);
    }

    @Override // dbg, jbg
    public wr5 f(int i) {
        return wr5.c(this.c.getInsets(kbg.a(i)));
    }

    @Override // dbg, jbg
    public wr5 g(int i) {
        return wr5.c(this.c.getInsetsIgnoringVisibility(kbg.a(i)));
    }

    @Override // dbg, jbg
    public boolean p(int i) {
        return this.c.isVisible(kbg.a(i));
    }

    @Override // dbg, jbg
    public final void d(View view) {
    }
}
