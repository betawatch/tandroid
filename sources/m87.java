// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class m87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public vl4 b;

    public m87(p87 p87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        vl4 vl4Var = this.b;
        if (vl4Var != null) {
            h87 h87Var = ((l87) vl4Var.b).n;
            h87Var.h = true;
            h87Var.p(true);
        }
    }
}
