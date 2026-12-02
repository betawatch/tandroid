// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class o57 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public li4 b;

    public o57(r57 r57Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        li4 li4Var = this.b;
        if (li4Var != null) {
            j57 j57Var = ((n57) li4Var.b).n;
            j57Var.h = true;
            j57Var.p(true);
        }
    }
}
