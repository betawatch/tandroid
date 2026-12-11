// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jp8 extends qp8 {
    public final /* synthetic */ lp8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp8(lp8 lp8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = lp8Var;
    }

    @Override // qp8
    public final void h(zz zzVar, ActionMode actionMode) {
        if (zzVar.isFocused() && zzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                hw1.F6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // qp8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // qp8
    public final void k(qp8 qp8Var) {
        this.G.d.q0(qp8Var);
    }
}
