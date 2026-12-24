// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class jqd extends iqd {
    public b36 n;

    public jqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar, windowInsets);
        this.n = null;
    }

    @Override // oqd
    public rqd b() {
        return rqd.h(null, this.c.consumeStableInsets());
    }

    @Override // oqd
    public rqd c() {
        return rqd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // oqd
    public final b36 i() {
        b36 b36Var = this.n;
        if (b36Var != null) {
            return b36Var;
        }
        WindowInsets windowInsets = this.c;
        b36 b = b36.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // oqd
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // oqd
    public void s(b36 b36Var) {
        this.n = b36Var;
    }
}
