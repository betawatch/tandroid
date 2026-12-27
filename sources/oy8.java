// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class oy8 extends vy8 {
    public final /* synthetic */ qy8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oy8(qy8 qy8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = qy8Var;
    }

    @Override // vy8
    public final void h(e10 e10Var, ActionMode actionMode) {
        if (e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                rx1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // vy8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // vy8
    public final void k(vy8 vy8Var) {
        this.J.d.x0(vy8Var);
    }
}
