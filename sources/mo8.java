// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mo8 extends to8 {
    public final /* synthetic */ oo8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo8(oo8 oo8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = oo8Var;
    }

    @Override // to8
    public final void h(uz uzVar, ActionMode actionMode) {
        if (uzVar.isFocused() && uzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // to8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // to8
    public final void k(to8 to8Var) {
        this.G.d.p0(to8Var);
    }
}
