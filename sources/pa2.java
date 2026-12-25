// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pa2 extends ay8 {
    public final /* synthetic */ ra2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa2(ra2 ra2Var, Context context, int i) {
        super(context, i, null, null);
        this.J = ra2Var;
    }

    @Override // ay8
    public final void h(g10 g10Var, ActionMode actionMode) {
        if (g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                wx1.L6(menu, ((wx1) ((ta2) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // ay8
    public final void j(boolean z) {
        ta2 ta2Var = (ta2) this.J.e;
        k93 k93Var = ta2.H1;
        ta2Var.p0(this, z);
    }

    @Override // ay8
    public final void k(ay8 ay8Var) {
        ta2 ta2Var = (ta2) this.J.e;
        k93 k93Var = ta2.H1;
        ta2Var.q0(ay8Var);
    }

    @Override // ay8
    public final void l(g10 g10Var) {
        ((ta2) this.J.e).d.A0(g10Var, true);
    }
}
