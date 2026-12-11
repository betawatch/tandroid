// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class r77 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public fj4 b;

    public r77(u77 u77Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        fj4 fj4Var = this.b;
        if (fj4Var != null) {
            m77 m77Var = ((q77) fj4Var.b).n;
            m77Var.h = true;
            m77Var.p(true);
        }
    }
}
