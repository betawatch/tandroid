// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gx8 extends nx8 {
    public final /* synthetic */ ix8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx8(ix8 ix8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = ix8Var;
    }

    @Override // nx8
    public final void h(g00 g00Var, ActionMode actionMode) {
        if (g00Var.isFocused() && g00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zw1.K6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // nx8
    public final void j(boolean z) {
        this.J.d.v0(this, z);
    }

    @Override // nx8
    public final void k(nx8 nx8Var) {
        this.J.d.w0(nx8Var);
    }
}
