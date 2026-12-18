// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class u92 extends nx8 {
    public final /* synthetic */ w92 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u92(w92 w92Var, Context context, int i) {
        super(context, i, null, null);
        this.J = w92Var;
    }

    @Override // nx8
    public final void h(g00 g00Var, ActionMode actionMode) {
        if (g00Var.isFocused() && g00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zw1.K6(menu, ((zw1) ((y92) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // nx8
    public final void j(boolean z) {
        y92 y92Var = (y92) this.J.e;
        i83 i83Var = y92.H1;
        y92Var.p0(this, z);
    }

    @Override // nx8
    public final void k(nx8 nx8Var) {
        y92 y92Var = (y92) this.J.e;
        i83 i83Var = y92.H1;
        y92Var.q0(nx8Var);
    }

    @Override // nx8
    public final void l(g00 g00Var) {
        ((y92) this.J.e).d.A0(g00Var, true);
    }
}
