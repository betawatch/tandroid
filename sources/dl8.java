// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dl8 extends kl8 {
    public final /* synthetic */ fl8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dl8(fl8 fl8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = fl8Var;
    }

    @Override // kl8
    public final void h(py pyVar, ActionMode actionMode) {
        if (pyVar.isFocused() && pyVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                cv1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // kl8
    public final void j(boolean z) {
        this.G.d.n0(this, z);
    }

    @Override // kl8
    public final void k(kl8 kl8Var) {
        this.G.d.o0(kl8Var);
    }
}
