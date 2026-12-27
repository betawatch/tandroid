// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ox8 extends vx8 {
    public final /* synthetic */ qx8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox8(qx8 qx8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = qx8Var;
    }

    @Override // vx8
    public final void h(e10 e10Var, ActionMode actionMode) {
        if (e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                qx1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // vx8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // vx8
    public final void k(vx8 vx8Var) {
        this.J.d.x0(vx8Var);
    }
}
