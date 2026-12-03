// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
