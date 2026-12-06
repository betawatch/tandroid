// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class q82 extends to8 {
    public final /* synthetic */ v30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q82(v30 v30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = v30Var;
    }

    @Override // to8
    public final void h(uz uzVar, ActionMode actionMode) {
        if (uzVar.isFocused() && uzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.E6(menu, ((gw1) ((t82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // to8
    public final void j(boolean z) {
        t82 t82Var = (t82) this.G.e;
        n63 n63Var = t82.E1;
        t82Var.p0(this, z);
    }

    @Override // to8
    public final void k(to8 to8Var) {
        t82 t82Var = (t82) this.G.e;
        n63 n63Var = t82.E1;
        t82Var.q0(to8Var);
    }

    @Override // to8
    public final void l(uz uzVar) {
        ((t82) this.G.e).d.A0(uzVar, true);
    }
}
