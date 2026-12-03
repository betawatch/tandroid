// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class m82 extends fn8 {
    public final /* synthetic */ q30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m82(q30 q30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = q30Var;
    }

    @Override // fn8
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                cw1.E6(menu, ((cw1) ((p82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // fn8
    public final void j(boolean z) {
        p82 p82Var = (p82) this.G.e;
        k63 k63Var = p82.E1;
        p82Var.p0(this, z);
    }

    @Override // fn8
    public final void k(fn8 fn8Var) {
        p82 p82Var = (p82) this.G.e;
        k63 k63Var = p82.E1;
        p82Var.q0(fn8Var);
    }

    @Override // fn8
    public final void l(pz pzVar) {
        ((p82) this.G.e).d.A0(pzVar, true);
    }
}
