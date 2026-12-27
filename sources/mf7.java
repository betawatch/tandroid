// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class mf7 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public kc5 b;

    public mf7(pf7 pf7Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        kc5 kc5Var = this.b;
        if (kc5Var != null) {
            hf7 hf7Var = ((lf7) kc5Var.b).n;
            hf7Var.h = true;
            hf7Var.p(true);
        }
    }
}
