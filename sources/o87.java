// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class o87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public ae3 b;

    public o87(r87 r87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        ae3 ae3Var = this.b;
        if (ae3Var != null) {
            j87 j87Var = ((n87) ae3Var.b).n;
            j87Var.h = true;
            j87Var.p(true);
        }
    }
}
