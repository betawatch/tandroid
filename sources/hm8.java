// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class hm8 extends om8 {
    public final /* synthetic */ jm8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm8(jm8 jm8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = jm8Var;
    }

    @Override // om8
    public final void h(bz bzVar, ActionMode actionMode) {
        if (bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                ov1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // om8
    public final void j(boolean z) {
        this.G.d.n0(this, z);
    }

    @Override // om8
    public final void k(om8 om8Var) {
        this.G.d.o0(om8Var);
    }
}
