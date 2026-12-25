// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gf7 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public jo4 b;

    public gf7(jf7 jf7Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        jo4 jo4Var = this.b;
        if (jo4Var != null) {
            bf7 bf7Var = ((ff7) jo4Var.b).n;
            bf7Var.h = true;
            bf7Var.p(true);
        }
    }
}
