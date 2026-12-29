// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l82 extends ds8 {
    public final /* synthetic */ n82 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l82(n82 n82Var, Context context, int i) {
        super(context, i, null, null);
        this.J = n82Var;
    }

    @Override // ds8
    public final void h(p00 p00Var, ActionMode actionMode) {
        if (p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yv1.M6(menu, ((yv1) ((p82) this.J.e).d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // ds8
    public final void j(boolean z) {
        p82 p82Var = (p82) this.J.e;
        i63 i63Var = p82.H1;
        p82Var.q0(this, z);
    }

    @Override // ds8
    public final void k(ds8 ds8Var) {
        p82 p82Var = (p82) this.J.e;
        i63 i63Var = p82.H1;
        p82Var.r0(ds8Var);
    }

    @Override // ds8
    public final void l(p00 p00Var) {
        ((p82) this.J.e).d.A0(p00Var, true);
    }
}
