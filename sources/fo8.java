// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fo8 extends mo8 {
    public final /* synthetic */ ho8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo8(ho8 ho8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = ho8Var;
    }

    @Override // mo8
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // mo8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // mo8
    public final void k(mo8 mo8Var) {
        this.G.d.p0(mo8Var);
    }
}
