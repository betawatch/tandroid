// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class a82 extends lk8 {
    public final /* synthetic */ s30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a82(s30 s30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = s30Var;
    }

    @Override // lk8
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zv1.E6(menu, ((zv1) ((d82) this.G.e).b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override // lk8
    public final void j(boolean z) {
        ((d82) this.G.e).b0(this, z);
    }

    @Override // lk8
    public final void k(lk8 lk8Var) {
        ((d82) this.G.e).c0(lk8Var);
    }

    @Override // lk8
    public final void l(pz pzVar) {
        ((d82) this.G.e).b.d1(pzVar, true);
    }
}
