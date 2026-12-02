// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class im8 extends pm8 {
    public final /* synthetic */ km8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im8(km8 km8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = km8Var;
    }

    @Override // pm8
    public final void h(bz bzVar, ActionMode actionMode) {
        if (bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                ov1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // pm8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // pm8
    public final void k(pm8 pm8Var) {
        this.G.d.p0(pm8Var);
    }
}
