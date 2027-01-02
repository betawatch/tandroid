// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ebg extends dbg {
    public wr5 n;

    public ebg(mbg mbgVar, WindowInsets windowInsets) {
        super(mbgVar, windowInsets);
        this.n = null;
    }

    @Override // jbg
    public mbg b() {
        return mbg.h(null, this.c.consumeStableInsets());
    }

    @Override // jbg
    public mbg c() {
        return mbg.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // jbg
    public final wr5 i() {
        wr5 wr5Var = this.n;
        if (wr5Var != null) {
            return wr5Var;
        }
        WindowInsets windowInsets = this.c;
        wr5 b = wr5.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // jbg
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // jbg
    public void s(wr5 wr5Var) {
        this.n = wr5Var;
    }
}
