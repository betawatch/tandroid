// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class o37 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public ui4 b;

    public o37(r37 r37Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        ui4 ui4Var = this.b;
        if (ui4Var != null) {
            j37 j37Var = ((n37) ui4Var.b).n;
            j37Var.h = true;
            j37Var.p(true);
        }
    }
}
