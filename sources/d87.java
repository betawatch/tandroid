// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public so4 b;

    public d87(g87 g87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        so4 so4Var = this.b;
        if (so4Var != null) {
            y77 y77Var = ((c87) so4Var.b).n;
            y77Var.h = true;
            y77Var.p(true);
        }
    }
}
