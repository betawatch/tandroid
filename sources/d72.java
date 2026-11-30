// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class d72 extends bk8 {
    public final /* synthetic */ s20 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d72(s20 s20Var, Context context, int i) {
        super(context, i, null, null);
        this.G = s20Var;
    }

    @Override // bk8
    public final void h(py pyVar, ActionMode actionMode) {
        if (pyVar.isFocused() && pyVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                cv1.D6(menu, ((cv1) ((g72) this.G.e).b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override // bk8
    public final void j(boolean z) {
        ((g72) this.G.e).a0(this, z);
    }

    @Override // bk8
    public final void k(bk8 bk8Var) {
        ((g72) this.G.e).b0(bk8Var);
    }

    @Override // bk8
    public final void l(py pyVar) {
        ((g72) this.G.e).b.d1(pyVar, true);
    }
}
