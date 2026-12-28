// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eq8 extends lq8 {
    public final /* synthetic */ gq8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eq8(gq8 gq8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = gq8Var;
    }

    @Override // lq8
    public final void h(p00 p00Var, ActionMode actionMode) {
        if (p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yv1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // lq8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // lq8
    public final void k(lq8 lq8Var) {
        this.J.d.x0(lq8Var);
    }
}
