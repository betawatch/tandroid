// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class u97 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public gm3 b;

    public u97(x97 x97Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        gm3 gm3Var = this.b;
        if (gm3Var != null) {
            p97 p97Var = ((t97) gm3Var.b).n;
            p97Var.h = true;
            p97Var.p(true);
        }
    }
}
