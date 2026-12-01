// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class o57 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public li4 b;

    public o57(r57 r57Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        li4 li4Var = this.b;
        if (li4Var != null) {
            j57 j57Var = ((n57) li4Var.b).n;
            j57Var.h = true;
            j57Var.p(true);
        }
    }
}
