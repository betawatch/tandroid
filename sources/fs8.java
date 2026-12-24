// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class fs8 extends ms8 {
    public final /* synthetic */ hs8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs8(hs8 hs8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = hs8Var;
    }

    @Override // ms8
    public final void h(b00 b00Var, ActionMode actionMode) {
        if (b00Var.isFocused() && b00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zv1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // ms8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // ms8
    public final void k(ms8 ms8Var) {
        this.G.d.q0(ms8Var);
    }
}
