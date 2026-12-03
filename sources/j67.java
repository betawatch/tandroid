// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class j67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public gj4 b;

    public j67(m67 m67Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        gj4 gj4Var = this.b;
        if (gj4Var != null) {
            e67 e67Var = ((i67) gj4Var.b).n;
            e67Var.h = true;
            e67Var.p(true);
        }
    }
}
