// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class l82 extends mo8 {
    public final /* synthetic */ q30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l82(q30 q30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = q30Var;
    }

    @Override // mo8
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, ((bw1) ((o82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // mo8
    public final void j(boolean z) {
        o82 o82Var = (o82) this.G.e;
        j63 j63Var = o82.E1;
        o82Var.p0(this, z);
    }

    @Override // mo8
    public final void k(mo8 mo8Var) {
        o82 o82Var = (o82) this.G.e;
        j63 j63Var = o82.E1;
        o82Var.q0(mo8Var);
    }

    @Override // mo8
    public final void l(pz pzVar) {
        ((o82) this.G.e).d.A0(pzVar, true);
    }
}
