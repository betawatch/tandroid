// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b82 extends lk8 {
    public final /* synthetic */ s30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b82(s30 s30Var, Context context, int i, x72 x72Var, wqb wqbVar) {
        super(context, i, x72Var, wqbVar);
        this.G = s30Var;
        ((d82) s30Var.e).s.getChildCount();
    }

    @Override // lk8
    public final boolean f() {
        d82 d82Var = (d82) this.G.e;
        srb srbVar = d82Var.s;
        View G = srbVar.G(this);
        xa9 U = G == null ? null : srbVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = d82Var.N;
            if (i == d82Var.K && b == (d82Var.u0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // lk8
    public final boolean g(lk8 lk8Var) {
        int b;
        d82 d82Var = (d82) this.G.e;
        srb srbVar = d82Var.s;
        View G = srbVar.G(lk8Var);
        xa9 U = G == null ? null : srbVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return d82Var.M[b - d82Var.u0];
    }

    @Override // lk8
    public final void h(pz pzVar, ActionMode actionMode) {
        d82 d82Var = (d82) this.G.e;
        if (d82Var.n && pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zv1.E6(menu, ((zv1) d82Var.b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override // lk8
    public final void i(lk8 lk8Var, boolean z) {
        int b;
        d82 d82Var = (d82) this.G.e;
        if (z && d82Var.d0 && !d82Var.c0) {
            Arrays.fill(d82Var.M, false);
            for (int i = d82Var.u0; i < d82Var.u0 + d82Var.N; i++) {
                xa9 L = d82Var.s.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof lk8) {
                        ((lk8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(lk8Var, z);
        srb srbVar = d82Var.s;
        View G = srbVar.G(lk8Var);
        xa9 U = G == null ? null : srbVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            d82Var.M[b - d82Var.u0] = z;
        }
        d82Var.S();
    }

    @Override // lk8
    public final void j(boolean z) {
        ((d82) this.G.e).b0(this, z);
    }

    @Override // lk8
    public final void k(lk8 lk8Var) {
        ((d82) this.G.e).c0(lk8Var);
    }

    @Override // lk8
    public final void l(pz pzVar) {
        ((d82) this.G.e).b.d1(pzVar, true);
    }

    @Override // lk8
    public final boolean m(ArrayList arrayList) {
        d82 d82Var = (d82) this.G.e;
        if (!arrayList.isEmpty()) {
            d82Var.s.getClass();
            int S = RecyclerView.S(this) - d82Var.u0;
            if (S >= 0) {
                pz pzVar = this.d;
                pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < d82Var.K) {
                    for (int length = d82Var.L.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = d82Var.L;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    d82Var.L[i] = (CharSequence) arrayList.remove(0);
                    d82Var.N++;
                    i++;
                }
                d82Var.n0();
                d82Var.l0 = (d82Var.u0 + i) - 1;
                d82Var.s.setItemAnimator(d82Var.w);
                d82Var.r.f();
                return true;
            }
        }
        return false;
    }

    @Override // lk8
    public final boolean p() {
        return ((d82) this.G.e).d0;
    }
}
