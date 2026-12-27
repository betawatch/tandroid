// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ka2 extends vy8 {
    public final /* synthetic */ ma2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka2(ma2 ma2Var, Context context, int i) {
        super(context, i, null, null);
        this.J = ma2Var;
    }

    @Override // vy8
    public final void h(e10 e10Var, ActionMode actionMode) {
        if (e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                rx1.M6(menu, ((rx1) ((oa2) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // vy8
    public final void j(boolean z) {
        oa2 oa2Var = (oa2) this.J.e;
        d93 d93Var = oa2.H1;
        oa2Var.q0(this, z);
    }

    @Override // vy8
    public final void k(vy8 vy8Var) {
        oa2 oa2Var = (oa2) this.J.e;
        d93 d93Var = oa2.H1;
        oa2Var.r0(vy8Var);
    }

    @Override // vy8
    public final void l(e10 e10Var) {
        ((oa2) this.J.e).d.A0(e10Var, true);
    }
}
