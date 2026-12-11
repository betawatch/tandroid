// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r82 extends qp8 {
    public final /* synthetic */ t82 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r82(t82 t82Var, Context context, int i) {
        super(context, i, null, null);
        this.G = t82Var;
    }

    @Override // qp8
    public final void h(zz zzVar, ActionMode actionMode) {
        if (zzVar.isFocused() && zzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                hw1.F6(menu, ((hw1) ((v82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // qp8
    public final void j(boolean z) {
        v82 v82Var = (v82) this.G.e;
        r63 r63Var = v82.E1;
        v82Var.p0(this, z);
    }

    @Override // qp8
    public final void k(qp8 qp8Var) {
        v82 v82Var = (v82) this.G.e;
        r63 r63Var = v82.E1;
        v82Var.q0(qp8Var);
    }

    @Override // qp8
    public final void l(zz zzVar) {
        ((v82) this.G.e).d.A0(zzVar, true);
    }
}
