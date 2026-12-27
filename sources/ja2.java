// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ja2 extends vx8 {
    public final /* synthetic */ la2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja2(la2 la2Var, Context context, int i) {
        super(context, i, null, null);
        this.J = la2Var;
    }

    @Override // vx8
    public final void h(e10 e10Var, ActionMode actionMode) {
        if (e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                qx1.M6(menu, ((qx1) ((na2) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // vx8
    public final void j(boolean z) {
        na2 na2Var = (na2) this.J.e;
        c93 c93Var = na2.H1;
        na2Var.q0(this, z);
    }

    @Override // vx8
    public final void k(vx8 vx8Var) {
        na2 na2Var = (na2) this.J.e;
        c93 c93Var = na2.H1;
        na2Var.r0(vx8Var);
    }

    @Override // vx8
    public final void l(e10 e10Var) {
        ((na2) this.J.e).d.A0(e10Var, true);
    }
}
