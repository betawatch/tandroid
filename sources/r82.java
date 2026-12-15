// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r82 extends uq8 {
    public final /* synthetic */ t82 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r82(t82 t82Var, Context context, int i) {
        super(context, i, null, null);
        this.G = t82Var;
    }

    @Override // uq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.D6(menu, ((gw1) ((v82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // uq8
    public final void j(boolean z) {
        v82 v82Var = (v82) this.G.e;
        f73 f73Var = v82.E1;
        v82Var.q0(this, z);
    }

    @Override // uq8
    public final void k(uq8 uq8Var) {
        v82 v82Var = (v82) this.G.e;
        f73 f73Var = v82.E1;
        v82Var.r0(uq8Var);
    }

    @Override // uq8
    public final void l(a00 a00Var) {
        ((v82) this.G.e).d.A0(a00Var, true);
    }
}
