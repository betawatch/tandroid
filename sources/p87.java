// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class p87 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public xl4 b;

    public p87(s87 s87Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        xl4 xl4Var = this.b;
        if (xl4Var != null) {
            k87 k87Var = ((o87) xl4Var.b).n;
            k87Var.h = true;
            k87Var.p(true);
        }
    }
}
