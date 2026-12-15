// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class s87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public yl4 b;

    public s87(v87 v87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        yl4 yl4Var = this.b;
        if (yl4Var != null) {
            n87 n87Var = ((r87) yl4Var.b).n;
            n87Var.h = true;
            n87Var.p(true);
        }
    }
}
