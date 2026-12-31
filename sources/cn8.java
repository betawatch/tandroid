// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class cn8 extends in8 {
    public final /* synthetic */ st J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cn8(st stVar, Context context, int i) {
        super(context, i, null, null);
        this.J = stVar;
    }

    @Override // in8
    public final void h(l00 l00Var, ActionMode actionMode) {
        if (l00Var.isFocused() && l00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                wu1.M6(menu, ((fn8) this.J.e).f.h, false, true, true, true);
            }
        }
    }

    @Override // in8
    public final void j(boolean z) {
        ((fn8) this.J.e).v0(this, z);
    }

    @Override // in8
    public final void k(in8 in8Var) {
        ((fn8) this.J.e).w0(in8Var);
    }
}
