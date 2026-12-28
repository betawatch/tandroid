// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k82 extends lq8 {
    public final /* synthetic */ m82 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k82(m82 m82Var, Context context, int i) {
        super(context, i, null, null);
        this.J = m82Var;
    }

    @Override // lq8
    public final void h(p00 p00Var, ActionMode actionMode) {
        if (p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yv1.M6(menu, ((yv1) ((o82) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // lq8
    public final void j(boolean z) {
        o82 o82Var = (o82) this.J.e;
        h63 h63Var = o82.H1;
        o82Var.q0(this, z);
    }

    @Override // lq8
    public final void k(lq8 lq8Var) {
        o82 o82Var = (o82) this.J.e;
        h63 h63Var = o82.H1;
        o82Var.r0(lq8Var);
    }

    @Override // lq8
    public final void l(p00 p00Var) {
        ((o82) this.J.e).d.A0(p00Var, true);
    }
}
