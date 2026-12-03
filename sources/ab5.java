// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ab5 extends ny8 {
    public final /* synthetic */ dd5 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab5(dd5 dd5Var, LaunchActivity launchActivity, wb5 wb5Var, lc5 lc5Var, za5 za5Var) {
        super(launchActivity, wb5Var, lc5Var, za5Var);
        this.t1 = dd5Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        this.t1.b.invalidate();
    }
}
