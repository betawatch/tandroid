// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ie7 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public hn4 b;

    public ie7(le7 le7Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        hn4 hn4Var = this.b;
        if (hn4Var != null) {
            de7 de7Var = ((he7) hn4Var.b).n;
            de7Var.h = true;
            de7Var.p(true);
        }
    }
}
