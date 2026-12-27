// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class la2 extends vy8 {
    public final /* synthetic */ ma2 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la2(ma2 ma2Var, Context context, int i, ha2 ha2Var, krd krdVar) {
        super(context, i, ha2Var, krdVar);
        this.J = ma2Var;
        ((oa2) ma2Var.e).O.getChildCount();
    }

    @Override // vy8
    public final boolean f() {
        oa2 oa2Var = (oa2) this.J.e;
        esd esdVar = oa2Var.O;
        View I = esdVar.I(this);
        pp9 W = I == null ? null : esdVar.W(I);
        if (W != null) {
            int b = W.b();
            int i = oa2Var.e0;
            if (i == oa2Var.b0 && b == (oa2Var.I0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // vy8
    public final boolean g(vy8 vy8Var) {
        int b;
        oa2 oa2Var = (oa2) this.J.e;
        esd esdVar = oa2Var.O;
        View I = esdVar.I(vy8Var);
        pp9 W = I == null ? null : esdVar.W(I);
        if (W == null || (b = W.b()) == -1) {
            return false;
        }
        return oa2Var.d0[b - oa2Var.I0];
    }

    @Override // vy8
    public final void h(e10 e10Var, ActionMode actionMode) {
        oa2 oa2Var = (oa2) this.J.e;
        if (oa2Var.M && e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                rx1.M6(menu, ((rx1) oa2Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // vy8
    public final void i(vy8 vy8Var, boolean z) {
        int b;
        oa2 oa2Var = (oa2) this.J.e;
        if (z && oa2Var.r0 && !oa2Var.q0) {
            Arrays.fill(oa2Var.d0, false);
            for (int i = oa2Var.I0; i < oa2Var.I0 + oa2Var.e0; i++) {
                pp9 N = oa2Var.O.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof vy8) {
                        ((vy8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(vy8Var, z);
        esd esdVar = oa2Var.O;
        View I = esdVar.I(vy8Var);
        pp9 W = I == null ? null : esdVar.W(I);
        if (W != null && (b = W.b()) != -1) {
            oa2Var.d0[b - oa2Var.I0] = z;
        }
        oa2Var.i0();
    }

    @Override // vy8
    public final void j(boolean z) {
        oa2 oa2Var = (oa2) this.J.e;
        d93 d93Var = oa2.H1;
        oa2Var.q0(this, z);
    }

    @Override // vy8
    public final void k(vy8 vy8Var) {
        oa2 oa2Var = (oa2) this.J.e;
        d93 d93Var = oa2.H1;
        oa2Var.r0(vy8Var);
    }

    @Override // vy8
    public final void l(e10 e10Var) {
        ((oa2) this.J.e).d.A0(e10Var, true);
    }

    @Override // vy8
    public final boolean m(ArrayList arrayList) {
        oa2 oa2Var = (oa2) this.J.e;
        if (!arrayList.isEmpty()) {
            oa2Var.O.getClass();
            int U = RecyclerView.U(this) - oa2Var.I0;
            if (U >= 0) {
                e10 e10Var = this.d;
                e10Var.getText().replace(e10Var.getSelectionStart(), e10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < oa2Var.b0) {
                    for (int length = oa2Var.c0.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = oa2Var.c0;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    oa2Var.c0[i] = (CharSequence) arrayList.remove(0);
                    oa2Var.e0++;
                    i++;
                }
                oa2Var.C0();
                oa2Var.z0 = (oa2Var.I0 + i) - 1;
                oa2Var.O.setItemAnimator(oa2Var.P);
                oa2Var.N.f();
                return true;
            }
        }
        return false;
    }

    @Override // vy8
    public final boolean p() {
        return ((oa2) this.J.e).r0;
    }
}
