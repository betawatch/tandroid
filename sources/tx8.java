// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tx8 extends ay8 {
    public final /* synthetic */ vx8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx8(vx8 vx8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = vx8Var;
    }

    @Override // ay8
    public final void h(g10 g10Var, ActionMode actionMode) {
        if (g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                wx1.L6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // ay8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // ay8
    public final void k(ay8 ay8Var) {
        this.J.d.x0(ay8Var);
    }
}
