// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class i67 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public gj4 b;

    public i67(l67 l67Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        gj4 gj4Var = this.b;
        if (gj4Var != null) {
            d67 d67Var = ((h67) gj4Var.b).n;
            d67Var.h = true;
            d67Var.p(true);
        }
    }
}
