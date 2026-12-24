// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ty8 extends az8 {
    public final /* synthetic */ vy8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ty8(vy8 vy8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = vy8Var;
    }

    @Override // az8
    public final void h(g10 g10Var, ActionMode actionMode) {
        if (g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yx1.L6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // az8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // az8
    public final void k(az8 az8Var) {
        this.J.d.x0(az8Var);
    }
}
