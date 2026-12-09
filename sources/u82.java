// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class u82 extends aq8 {
    public final /* synthetic */ a40 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u82(a40 a40Var, Context context, int i) {
        super(context, i, null, null);
        this.G = a40Var;
    }

    @Override // aq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                kw1.E6(menu, ((kw1) ((x82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // aq8
    public final void j(boolean z) {
        x82 x82Var = (x82) this.G.e;
        t63 t63Var = x82.E1;
        x82Var.p0(this, z);
    }

    @Override // aq8
    public final void k(aq8 aq8Var) {
        x82 x82Var = (x82) this.G.e;
        t63 t63Var = x82.E1;
        x82Var.q0(aq8Var);
    }

    @Override // aq8
    public final void l(a00 a00Var) {
        ((x82) this.G.e).d.A0(a00Var, true);
    }
}
