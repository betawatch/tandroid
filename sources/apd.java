// default package

import android.view.WindowInsets;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class apd extends zod {
    public x26 n;

    public apd(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar, windowInsets);
        this.n = null;
    }

    @Override // fpd
    public ipd b() {
        return ipd.h(null, this.c.consumeStableInsets());
    }

    @Override // fpd
    public ipd c() {
        return ipd.h(null, this.c.consumeSystemWindowInsets());
    }

    @Override // fpd
    public final x26 i() {
        x26 x26Var = this.n;
        if (x26Var != null) {
            return x26Var;
        }
        WindowInsets windowInsets = this.c;
        x26 b = x26.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.n = b;
        return b;
    }

    @Override // fpd
    public boolean n() {
        return this.c.isConsumed();
    }

    @Override // fpd
    public void s(x26 x26Var) {
        this.n = x26Var;
    }
}
