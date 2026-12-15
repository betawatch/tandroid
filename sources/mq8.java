// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mq8 extends tq8 {
    public final /* synthetic */ oq8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq8(oq8 oq8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = oq8Var;
    }

    @Override // tq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // tq8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // tq8
    public final void k(tq8 tq8Var) {
        this.G.d.q0(tq8Var);
    }
}
