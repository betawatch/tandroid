// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ha2 extends vx8 {
    public final /* synthetic */ int J;
    public final /* synthetic */ la2 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ha2(la2 la2Var, Context context, int i, bqd bqdVar, int i2) {
        super(context, i, null, bqdVar);
        this.K = la2Var;
        this.J = i2;
    }

    @Override // vx8
    public final void h(e10 e10Var, ActionMode actionMode) {
        na2 na2Var = (na2) this.K.e;
        if (!na2Var.M && this.J == 11 && e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                qx1.M6(menu, ((qx1) na2Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // vx8
    public final void j(boolean z) {
        na2 na2Var = (na2) this.K.e;
        c93 c93Var = na2.H1;
        na2Var.q0(this, z);
    }

    @Override // vx8
    public final void k(vx8 vx8Var) {
        na2 na2Var = (na2) this.K.e;
        c93 c93Var = na2.H1;
        na2Var.r0(vx8Var);
    }

    @Override // vx8
    public final void l(e10 e10Var) {
        ((na2) this.K.e).d.A0(e10Var, true);
    }

    @Override // vx8
    public final boolean m(ArrayList arrayList) {
        na2 na2Var = (na2) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        e10 e10Var = this.d;
        e10Var.getText().replace(e10Var.getSelectionStart(), e10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < na2Var.b0) {
            for (int length = na2Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = na2Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            na2Var.c0[i] = (CharSequence) arrayList.remove(0);
            na2Var.e0++;
            i++;
        }
        c93 c93Var = na2.H1;
        na2Var.C0();
        na2Var.z0 = (na2Var.I0 + i) - 1;
        na2Var.O.setItemAnimator(na2Var.P);
        na2Var.N.f();
        return true;
    }
}
