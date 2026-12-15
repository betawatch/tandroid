// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nq8 extends uq8 {
    public final /* synthetic */ pq8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq8(pq8 pq8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = pq8Var;
    }

    @Override // uq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // uq8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // uq8
    public final void k(uq8 uq8Var) {
        this.G.d.q0(uq8Var);
    }
}
