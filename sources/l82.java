// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class l82 extends fn8 {
    public final /* synthetic */ p30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l82(p30 p30Var, Context context, int i) {
        super(context, i, null, null);
        this.G = p30Var;
    }

    @Override // fn8
    public final void h(oz ozVar, ActionMode actionMode) {
        if (ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, ((bw1) ((o82) this.G.e).d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // fn8
    public final void j(boolean z) {
        o82 o82Var = (o82) this.G.e;
        j63 j63Var = o82.E1;
        o82Var.p0(this, z);
    }

    @Override // fn8
    public final void k(fn8 fn8Var) {
        o82 o82Var = (o82) this.G.e;
        j63 j63Var = o82.E1;
        o82Var.q0(fn8Var);
    }

    @Override // fn8
    public final void l(oz ozVar) {
        ((o82) this.G.e).d.A0(ozVar, true);
    }
}
