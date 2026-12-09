// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tp8 extends aq8 {
    public final /* synthetic */ vp8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tp8(vp8 vp8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = vp8Var;
    }

    @Override // aq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                kw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // aq8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // aq8
    public final void k(aq8 aq8Var) {
        this.G.d.p0(aq8Var);
    }
}
