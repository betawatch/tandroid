// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class h67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public fj4 b;

    public h67(k67 k67Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        fj4 fj4Var = this.b;
        if (fj4Var != null) {
            c67 c67Var = ((g67) fj4Var.b).n;
            c67Var.h = true;
            c67Var.p(true);
        }
    }
}
