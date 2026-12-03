// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class j67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public gj4 b;

    public j67(m67 m67Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        gj4 gj4Var = this.b;
        if (gj4Var != null) {
            e67 e67Var = ((i67) gj4Var.b).n;
            e67Var.h = true;
            e67Var.p(true);
        }
    }
}
