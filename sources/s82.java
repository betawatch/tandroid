// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class s82 extends wq8 {
    public final /* synthetic */ t82 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s82(t82 t82Var, Context context, int i, o82 o82Var, cyb cybVar) {
        super(context, i, o82Var, cybVar);
        this.G = t82Var;
        ((v82) t82Var.e).L.getChildCount();
    }

    @Override // wq8
    public final boolean f() {
        v82 v82Var = (v82) this.G.e;
        wyb wybVar = v82Var.L;
        View H = wybVar.H(this);
        hh9 V = H == null ? null : wybVar.V(H);
        if (V != null) {
            int b = V.b();
            int i = v82Var.b0;
            if (i == v82Var.V && b == (v82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // wq8
    public final boolean g(wq8 wq8Var) {
        int b;
        v82 v82Var = (v82) this.G.e;
        wyb wybVar = v82Var.L;
        View H = wybVar.H(wq8Var);
        hh9 V = H == null ? null : wybVar.V(H);
        if (V == null || (b = V.b()) == -1) {
            return false;
        }
        return v82Var.a0[b - v82Var.F0];
    }

    @Override // wq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        v82 v82Var = (v82) this.G.e;
        if (v82Var.J && a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.D6(menu, ((gw1) v82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // wq8
    public final void i(wq8 wq8Var, boolean z) {
        int b;
        v82 v82Var = (v82) this.G.e;
        if (z && v82Var.o0 && !v82Var.n0) {
            Arrays.fill(v82Var.a0, false);
            for (int i = v82Var.F0; i < v82Var.F0 + v82Var.b0; i++) {
                hh9 M = v82Var.L.M(i);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof wq8) {
                        ((wq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(wq8Var, z);
        wyb wybVar = v82Var.L;
        View H = wybVar.H(wq8Var);
        hh9 V = H == null ? null : wybVar.V(H);
        if (V != null && (b = V.b()) != -1) {
            v82Var.a0[b - v82Var.F0] = z;
        }
        v82Var.i0();
    }

    @Override // wq8
    public final void j(boolean z) {
        v82 v82Var = (v82) this.G.e;
        f73 f73Var = v82.E1;
        v82Var.q0(this, z);
    }

    @Override // wq8
    public final void k(wq8 wq8Var) {
        v82 v82Var = (v82) this.G.e;
        f73 f73Var = v82.E1;
        v82Var.r0(wq8Var);
    }

    @Override // wq8
    public final void l(a00 a00Var) {
        ((v82) this.G.e).d.A0(a00Var, true);
    }

    @Override // wq8
    public final boolean m(ArrayList arrayList) {
        v82 v82Var = (v82) this.G.e;
        if (!arrayList.isEmpty()) {
            v82Var.L.getClass();
            int T = RecyclerView.T(this) - v82Var.F0;
            if (T >= 0) {
                a00 a00Var = this.d;
                a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = T + 1;
                while (!arrayList.isEmpty() && i < v82Var.V) {
                    for (int length = v82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = v82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    v82Var.W[i] = (CharSequence) arrayList.remove(0);
                    v82Var.b0++;
                    i++;
                }
                v82Var.C0();
                v82Var.w0 = (v82Var.F0 + i) - 1;
                v82Var.L.setItemAnimator(v82Var.M);
                v82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override // wq8
    public final boolean p() {
        return ((v82) this.G.e).o0;
    }
}
