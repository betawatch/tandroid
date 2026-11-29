// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ek8 extends lk8 {
    public final /* synthetic */ gk8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek8(gk8 gk8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = gk8Var;
    }

    @Override // lk8
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zv1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // lk8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // lk8
    public final void k(lk8 lk8Var) {
        this.G.d.p0(lk8Var);
    }
}
