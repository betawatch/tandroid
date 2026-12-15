// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class q87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public yl4 b;

    public q87(t87 t87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        yl4 yl4Var = this.b;
        if (yl4Var != null) {
            l87 l87Var = ((p87) yl4Var.b).n;
            l87Var.h = true;
            l87Var.p(true);
        }
    }
}
