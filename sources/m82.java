// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class m82 extends ms8 {
    public final /* synthetic */ o82 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m82(o82 o82Var, Context context, int i) {
        super(context, i, null, null);
        this.G = o82Var;
    }

    @Override // ms8
    public final void h(b00 b00Var, ActionMode actionMode) {
        if (b00Var.isFocused() && b00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zv1.D6(menu, ((zv1) ((q82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // ms8
    public final void j(boolean z) {
        q82 q82Var = (q82) this.G.e;
        a73 a73Var = q82.E1;
        q82Var.q0(this, z);
    }

    @Override // ms8
    public final void k(ms8 ms8Var) {
        q82 q82Var = (q82) this.G.e;
        a73 a73Var = q82.E1;
        q82Var.r0(ms8Var);
    }

    @Override // ms8
    public final void l(b00 b00Var) {
        ((q82) this.G.e).d.A0(b00Var, true);
    }
}
