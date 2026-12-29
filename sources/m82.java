// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m82 extends ds8 {
    public final /* synthetic */ n82 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m82(n82 n82Var, Context context, int i, i82 i82Var, ule uleVar) {
        super(context, i, i82Var, uleVar);
        this.J = n82Var;
        ((p82) n82Var.e).O.getChildCount();
    }

    @Override // ds8
    public final boolean f() {
        p82 p82Var = (p82) this.J.e;
        ome omeVar = p82Var.O;
        View I = omeVar.I(this);
        ci9 W = I == null ? null : omeVar.W(I);
        if (W != null) {
            int b = W.b();
            int i = p82Var.e0;
            if (i == p82Var.b0 && b == (p82Var.I0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // ds8
    public final boolean g(ds8 ds8Var) {
        int b;
        p82 p82Var = (p82) this.J.e;
        ome omeVar = p82Var.O;
        View I = omeVar.I(ds8Var);
        ci9 W = I == null ? null : omeVar.W(I);
        if (W == null || (b = W.b()) == -1) {
            return false;
        }
        return p82Var.d0[b - p82Var.I0];
    }

    @Override // ds8
    public final void h(p00 p00Var, ActionMode actionMode) {
        p82 p82Var = (p82) this.J.e;
        if (p82Var.M && p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yv1.M6(menu, ((yv1) p82Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // ds8
    public final void i(ds8 ds8Var, boolean z) {
        int b;
        p82 p82Var = (p82) this.J.e;
        if (z && p82Var.r0 && !p82Var.q0) {
            Arrays.fill(p82Var.d0, false);
            for (int i = p82Var.I0; i < p82Var.I0 + p82Var.e0; i++) {
                ci9 N = p82Var.O.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof ds8) {
                        ((ds8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(ds8Var, z);
        ome omeVar = p82Var.O;
        View I = omeVar.I(ds8Var);
        ci9 W = I == null ? null : omeVar.W(I);
        if (W != null && (b = W.b()) != -1) {
            p82Var.d0[b - p82Var.I0] = z;
        }
        p82Var.i0();
    }

    @Override // ds8
    public final void j(boolean z) {
        p82 p82Var = (p82) this.J.e;
        i63 i63Var = p82.H1;
        p82Var.q0(this, z);
    }

    @Override // ds8
    public final void k(ds8 ds8Var) {
        p82 p82Var = (p82) this.J.e;
        i63 i63Var = p82.H1;
        p82Var.r0(ds8Var);
    }

    @Override // ds8
    public final void l(p00 p00Var) {
        ((p82) this.J.e).d.A0(p00Var, true);
    }

    @Override // ds8
    public final boolean m(ArrayList arrayList) {
        p82 p82Var = (p82) this.J.e;
        if (!arrayList.isEmpty()) {
            p82Var.O.getClass();
            int U = RecyclerView.U(this) - p82Var.I0;
            if (U >= 0) {
                p00 p00Var = this.d;
                p00Var.getText().replace(p00Var.getSelectionStart(), p00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < p82Var.b0) {
                    for (int length = p82Var.c0.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = p82Var.c0;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    p82Var.c0[i] = (CharSequence) arrayList.remove(0);
                    p82Var.e0++;
                    i++;
                }
                p82Var.C0();
                p82Var.z0 = (p82Var.I0 + i) - 1;
                p82Var.O.setItemAnimator(p82Var.P);
                p82Var.N.f();
                return true;
            }
        }
        return false;
    }

    @Override // ds8
    public final boolean p() {
        return ((p82) this.J.e).r0;
    }
}
