// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u57 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public fx6 b;

    public u57(x57 x57Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        fx6 fx6Var = this.b;
        if (fx6Var != null) {
            p57 p57Var = ((t57) fx6Var.b).n;
            p57Var.h = true;
            p57Var.p(true);
        }
    }
}
