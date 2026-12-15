// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pq8 extends wq8 {
    public final /* synthetic */ rq8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq8(rq8 rq8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = rq8Var;
    }

    @Override // wq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // wq8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // wq8
    public final void k(wq8 wq8Var) {
        this.G.d.q0(wq8Var);
    }
}
