// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ka2 extends vx8 {
    public final /* synthetic */ la2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka2(la2 la2Var, Context context, int i, ga2 ga2Var, bqd bqdVar) {
        super(context, i, ga2Var, bqdVar);
        this.J = la2Var;
        ((na2) la2Var.e).O.getChildCount();
    }

    @Override // vx8
    public final boolean f() {
        na2 na2Var = (na2) this.J.e;
        vqd vqdVar = na2Var.O;
        View I = vqdVar.I(this);
        qo9 W = I == null ? null : vqdVar.W(I);
        if (W != null) {
            int b = W.b();
            int i = na2Var.e0;
            if (i == na2Var.b0 && b == (na2Var.I0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // vx8
    public final boolean g(vx8 vx8Var) {
        int b;
        na2 na2Var = (na2) this.J.e;
        vqd vqdVar = na2Var.O;
        View I = vqdVar.I(vx8Var);
        qo9 W = I == null ? null : vqdVar.W(I);
        if (W == null || (b = W.b()) == -1) {
            return false;
        }
        return na2Var.d0[b - na2Var.I0];
    }

    @Override // vx8
    public final void h(e10 e10Var, ActionMode actionMode) {
        na2 na2Var = (na2) this.J.e;
        if (na2Var.M && e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                qx1.M6(menu, ((qx1) na2Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // vx8
    public final void i(vx8 vx8Var, boolean z) {
        int b;
        na2 na2Var = (na2) this.J.e;
        if (z && na2Var.r0 && !na2Var.q0) {
            Arrays.fill(na2Var.d0, false);
            for (int i = na2Var.I0; i < na2Var.I0 + na2Var.e0; i++) {
                qo9 N = na2Var.O.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof vx8) {
                        ((vx8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(vx8Var, z);
        vqd vqdVar = na2Var.O;
        View I = vqdVar.I(vx8Var);
        qo9 W = I == null ? null : vqdVar.W(I);
        if (W != null && (b = W.b()) != -1) {
            na2Var.d0[b - na2Var.I0] = z;
        }
        na2Var.i0();
    }

    @Override // vx8
    public final void j(boolean z) {
        na2 na2Var = (na2) this.J.e;
        c93 c93Var = na2.H1;
        na2Var.q0(this, z);
    }

    @Override // vx8
    public final void k(vx8 vx8Var) {
        na2 na2Var = (na2) this.J.e;
        c93 c93Var = na2.H1;
        na2Var.r0(vx8Var);
    }

    @Override // vx8
    public final void l(e10 e10Var) {
        ((na2) this.J.e).d.A0(e10Var, true);
    }

    @Override // vx8
    public final boolean m(ArrayList arrayList) {
        na2 na2Var = (na2) this.J.e;
        if (!arrayList.isEmpty()) {
            na2Var.O.getClass();
            int U = RecyclerView.U(this) - na2Var.I0;
            if (U >= 0) {
                e10 e10Var = this.d;
                e10Var.getText().replace(e10Var.getSelectionStart(), e10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < na2Var.b0) {
                    for (int length = na2Var.c0.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = na2Var.c0;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    na2Var.c0[i] = (CharSequence) arrayList.remove(0);
                    na2Var.e0++;
                    i++;
                }
                na2Var.C0();
                na2Var.z0 = (na2Var.I0 + i) - 1;
                na2Var.O.setItemAnimator(na2Var.P);
                na2Var.N.f();
                return true;
            }
        }
        return false;
    }

    @Override // vx8
    public final boolean p() {
        return ((na2) this.J.e).r0;
    }
}
