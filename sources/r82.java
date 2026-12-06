// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class r82 extends to8 {
    public final /* synthetic */ v30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r82(v30 v30Var, Context context, int i, n82 n82Var, nvb nvbVar) {
        super(context, i, n82Var, nvbVar);
        this.G = v30Var;
        ((t82) v30Var.e).L.getChildCount();
    }

    @Override // to8
    public final boolean f() {
        t82 t82Var = (t82) this.G.e;
        iwb iwbVar = t82Var.L;
        View G = iwbVar.G(this);
        ef9 U = G == null ? null : iwbVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = t82Var.b0;
            if (i == t82Var.V && b == (t82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // to8
    public final boolean g(to8 to8Var) {
        int b;
        t82 t82Var = (t82) this.G.e;
        iwb iwbVar = t82Var.L;
        View G = iwbVar.G(to8Var);
        ef9 U = G == null ? null : iwbVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return t82Var.a0[b - t82Var.F0];
    }

    @Override // to8
    public final void h(uz uzVar, ActionMode actionMode) {
        t82 t82Var = (t82) this.G.e;
        if (t82Var.J && uzVar.isFocused() && uzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.E6(menu, ((gw1) t82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // to8
    public final void i(to8 to8Var, boolean z) {
        int b;
        t82 t82Var = (t82) this.G.e;
        if (z && t82Var.o0 && !t82Var.n0) {
            Arrays.fill(t82Var.a0, false);
            for (int i = t82Var.F0; i < t82Var.F0 + t82Var.b0; i++) {
                ef9 L = t82Var.L.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof to8) {
                        ((to8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(to8Var, z);
        iwb iwbVar = t82Var.L;
        View G = iwbVar.G(to8Var);
        ef9 U = G == null ? null : iwbVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            t82Var.a0[b - t82Var.F0] = z;
        }
        t82Var.h0();
    }

    @Override // to8
    public final void j(boolean z) {
        t82 t82Var = (t82) this.G.e;
        n63 n63Var = t82.E1;
        t82Var.p0(this, z);
    }

    @Override // to8
    public final void k(to8 to8Var) {
        t82 t82Var = (t82) this.G.e;
        n63 n63Var = t82.E1;
        t82Var.q0(to8Var);
    }

    @Override // to8
    public final void l(uz uzVar) {
        ((t82) this.G.e).d.A0(uzVar, true);
    }

    @Override // to8
    public final boolean m(ArrayList arrayList) {
        t82 t82Var = (t82) this.G.e;
        if (!arrayList.isEmpty()) {
            t82Var.L.getClass();
            int S = RecyclerView.S(this) - t82Var.F0;
            if (S >= 0) {
                uz uzVar = this.d;
                uzVar.getText().replace(uzVar.getSelectionStart(), uzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < t82Var.V) {
                    for (int length = t82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = t82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    t82Var.W[i] = (CharSequence) arrayList.remove(0);
                    t82Var.b0++;
                    i++;
                }
                t82Var.B0();
                t82Var.w0 = (t82Var.F0 + i) - 1;
                t82Var.L.setItemAnimator(t82Var.M);
                t82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override // to8
    public final boolean p() {
        return ((t82) this.G.e).o0;
    }
}
