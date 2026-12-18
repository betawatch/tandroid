// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class s92 extends nx8 {
    public final /* synthetic */ int J;
    public final /* synthetic */ w92 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s92(w92 w92Var, Context context, int i, f6c f6cVar, int i2) {
        super(context, i, null, f6cVar);
        this.K = w92Var;
        this.J = i2;
    }

    @Override // nx8
    public final void h(g00 g00Var, ActionMode actionMode) {
        y92 y92Var = (y92) this.K.e;
        if (!y92Var.M && this.J == 11 && g00Var.isFocused() && g00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zw1.K6(menu, ((zw1) y92Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // nx8
    public final void j(boolean z) {
        y92 y92Var = (y92) this.K.e;
        i83 i83Var = y92.H1;
        y92Var.p0(this, z);
    }

    @Override // nx8
    public final void k(nx8 nx8Var) {
        y92 y92Var = (y92) this.K.e;
        i83 i83Var = y92.H1;
        y92Var.q0(nx8Var);
    }

    @Override // nx8
    public final void l(g00 g00Var) {
        ((y92) this.K.e).d.A0(g00Var, true);
    }

    @Override // nx8
    public final boolean m(ArrayList arrayList) {
        y92 y92Var = (y92) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        g00 g00Var = this.d;
        g00Var.getText().replace(g00Var.getSelectionStart(), g00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < y92Var.b0) {
            for (int length = y92Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = y92Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            y92Var.c0[i] = (CharSequence) arrayList.remove(0);
            y92Var.e0++;
            i++;
        }
        i83 i83Var = y92.H1;
        y92Var.C0();
        y92Var.z0 = (y92Var.I0 + i) - 1;
        y92Var.O.setItemAnimator(y92Var.P);
        y92Var.N.f();
        return true;
    }
}
