// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
