// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class t67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public qj4 b;

    public t67(w67 w67Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        qj4 qj4Var = this.b;
        if (qj4Var != null) {
            o67 o67Var = ((s67) qj4Var.b).n;
            o67Var.h = true;
            o67Var.p(true);
        }
    }
}
