// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class u97 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public gm3 b;

    public u97(x97 x97Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        gm3 gm3Var = this.b;
        if (gm3Var != null) {
            p97 p97Var = ((t97) gm3Var.b).n;
            p97Var.h = true;
            p97Var.p(true);
        }
    }
}
