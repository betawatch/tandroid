// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class q47 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public yj3 b;

    public q47(t47 t47Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        yj3 yj3Var = this.b;
        if (yj3Var != null) {
            l47 l47Var = ((p47) yj3Var.b).n;
            l47Var.h = true;
            l47Var.p(true);
        }
    }
}
