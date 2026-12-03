// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l82 extends en8 {
    public final /* synthetic */ p30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l82(p30 p30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = p30Var;
    }

    @Override // en8
    public final void h(oz ozVar, ActionMode actionMode) {
        if (ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, ((bw1) ((o82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // en8
    public final void j(boolean z) {
        o82 o82Var = (o82) this.G.e;
        j63 j63Var = o82.E1;
        o82Var.p0(this, z);
    }

    @Override // en8
    public final void k(en8 en8Var) {
        o82 o82Var = (o82) this.G.e;
        j63 j63Var = o82.E1;
        o82Var.q0(en8Var);
    }

    @Override // en8
    public final void l(oz ozVar) {
        ((o82) this.G.e).d.A0(ozVar, true);
    }
}
