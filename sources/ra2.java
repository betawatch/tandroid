// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ra2 extends az8 {
    public final /* synthetic */ ta2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ra2(ta2 ta2Var, Context context, int i) {
        super(context, i, null, null);
        this.J = ta2Var;
    }

    @Override // az8
    public final void h(g10 g10Var, ActionMode actionMode) {
        if (g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yx1.L6(menu, ((yx1) ((va2) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // az8
    public final void j(boolean z) {
        va2 va2Var = (va2) this.J.e;
        m93 m93Var = va2.H1;
        va2Var.p0(this, z);
    }

    @Override // az8
    public final void k(az8 az8Var) {
        va2 va2Var = (va2) this.J.e;
        m93 m93Var = va2.H1;
        va2Var.q0(az8Var);
    }

    @Override // az8
    public final void l(g10 g10Var) {
        ((va2) this.J.e).d.A0(g10Var, true);
    }
}
