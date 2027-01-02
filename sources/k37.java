// default package

import android.view.ActionProvider;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class k37 implements ActionProvider.VisibilityListener {
    public final ActionProvider a;
    public kg4 b;

    public k37(n37 n37Var, ActionProvider actionProvider) {
        this.a = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        kg4 kg4Var = this.b;
        if (kg4Var != null) {
            f37 f37Var = ((j37) kg4Var.a).n;
            f37Var.h = true;
            f37Var.p(true);
        }
    }
}
