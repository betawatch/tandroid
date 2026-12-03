// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class n82 extends fn8 {
    public final /* synthetic */ q30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n82(q30 q30Var, Context context, int i, j82 j82Var, stb stbVar) {
        super(context, i, j82Var, stbVar);
        this.G = q30Var;
        ((p82) q30Var.e).L.getChildCount();
    }

    @Override // fn8
    public final boolean f() {
        p82 p82Var = (p82) this.G.e;
        mub mubVar = p82Var.L;
        View G = mubVar.G(this);
        pd9 U = G == null ? null : mubVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = p82Var.b0;
            if (i == p82Var.V && b == (p82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // fn8
    public final boolean g(fn8 fn8Var) {
        int b;
        p82 p82Var = (p82) this.G.e;
        mub mubVar = p82Var.L;
        View G = mubVar.G(fn8Var);
        pd9 U = G == null ? null : mubVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return p82Var.a0[b - p82Var.F0];
    }

    @Override // fn8
    public final void h(pz pzVar, ActionMode actionMode) {
        p82 p82Var = (p82) this.G.e;
        if (p82Var.J && pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                cw1.E6(menu, ((cw1) p82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // fn8
    public final void i(fn8 fn8Var, boolean z) {
        int b;
        p82 p82Var = (p82) this.G.e;
        if (z && p82Var.o0 && !p82Var.n0) {
            Arrays.fill(p82Var.a0, false);
            for (int i = p82Var.F0; i < p82Var.F0 + p82Var.b0; i++) {
                pd9 L = p82Var.L.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof fn8) {
                        ((fn8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(fn8Var, z);
        mub mubVar = p82Var.L;
        View G = mubVar.G(fn8Var);
        pd9 U = G == null ? null : mubVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            p82Var.a0[b - p82Var.F0] = z;
        }
        p82Var.h0();
    }

    @Override // fn8
    public final void j(boolean z) {
        p82 p82Var = (p82) this.G.e;
        k63 k63Var = p82.E1;
        p82Var.p0(this, z);
    }

    @Override // fn8
    public final void k(fn8 fn8Var) {
        p82 p82Var = (p82) this.G.e;
        k63 k63Var = p82.E1;
        p82Var.q0(fn8Var);
    }

    @Override // fn8
    public final void l(pz pzVar) {
        ((p82) this.G.e).d.A0(pzVar, true);
    }

    @Override // fn8
    public final boolean m(ArrayList arrayList) {
        p82 p82Var = (p82) this.G.e;
        if (!arrayList.isEmpty()) {
            p82Var.L.getClass();
            int S = RecyclerView.S(this) - p82Var.F0;
            if (S >= 0) {
                pz pzVar = this.d;
                pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < p82Var.V) {
                    for (int length = p82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = p82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    p82Var.W[i] = (CharSequence) arrayList.remove(0);
                    p82Var.b0++;
                    i++;
                }
                p82Var.B0();
                p82Var.w0 = (p82Var.F0 + i) - 1;
                p82Var.L.setItemAnimator(p82Var.M);
                p82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override // fn8
    public final boolean p() {
        return ((p82) this.G.e).o0;
    }
}
