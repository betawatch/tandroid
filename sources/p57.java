// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class p57 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public mi4 b;

    public p57(s57 s57Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        mi4 mi4Var = this.b;
        if (mi4Var != null) {
            k57 k57Var = ((o57) mi4Var.b).n;
            k57Var.h = true;
            k57Var.p(true);
        }
    }
}
