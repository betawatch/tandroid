// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s82 extends qp8 {
    public final /* synthetic */ t82 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s82(t82 t82Var, Context context, int i, o82 o82Var, ewb ewbVar) {
        super(context, i, o82Var, ewbVar);
        this.G = t82Var;
        ((v82) t82Var.e).L.getChildCount();
    }

    @Override // qp8
    public final boolean f() {
        v82 v82Var = (v82) this.G.e;
        zwb zwbVar = v82Var.L;
        View G = zwbVar.G(this);
        zf9 U = G == null ? null : zwbVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = v82Var.b0;
            if (i == v82Var.V && b == (v82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // qp8
    public final boolean g(qp8 qp8Var) {
        int b;
        v82 v82Var = (v82) this.G.e;
        zwb zwbVar = v82Var.L;
        View G = zwbVar.G(qp8Var);
        zf9 U = G == null ? null : zwbVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return v82Var.a0[b - v82Var.F0];
    }

    @Override // qp8
    public final void h(zz zzVar, ActionMode actionMode) {
        v82 v82Var = (v82) this.G.e;
        if (v82Var.J && zzVar.isFocused() && zzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                hw1.F6(menu, ((hw1) v82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // qp8
    public final void i(qp8 qp8Var, boolean z) {
        int b;
        v82 v82Var = (v82) this.G.e;
        if (z && v82Var.o0 && !v82Var.n0) {
            Arrays.fill(v82Var.a0, false);
            for (int i = v82Var.F0; i < v82Var.F0 + v82Var.b0; i++) {
                zf9 L = v82Var.L.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof qp8) {
                        ((qp8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(qp8Var, z);
        zwb zwbVar = v82Var.L;
        View G = zwbVar.G(qp8Var);
        zf9 U = G == null ? null : zwbVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            v82Var.a0[b - v82Var.F0] = z;
        }
        v82Var.h0();
    }

    @Override // qp8
    public final void j(boolean z) {
        v82 v82Var = (v82) this.G.e;
        r63 r63Var = v82.E1;
        v82Var.p0(this, z);
    }

    @Override // qp8
    public final void k(qp8 qp8Var) {
        v82 v82Var = (v82) this.G.e;
        r63 r63Var = v82.E1;
        v82Var.q0(qp8Var);
    }

    @Override // qp8
    public final void l(zz zzVar) {
        ((v82) this.G.e).d.A0(zzVar, true);
    }

    @Override // qp8
    public final boolean m(ArrayList arrayList) {
        v82 v82Var = (v82) this.G.e;
        if (!arrayList.isEmpty()) {
            v82Var.L.getClass();
            int S = RecyclerView.S(this) - v82Var.F0;
            if (S >= 0) {
                zz zzVar = this.d;
                zzVar.getText().replace(zzVar.getSelectionStart(), zzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < v82Var.V) {
                    for (int length = v82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = v82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    v82Var.W[i] = (CharSequence) arrayList.remove(0);
                    v82Var.b0++;
                    i++;
                }
                v82Var.B0();
                v82Var.w0 = (v82Var.F0 + i) - 1;
                v82Var.L.setItemAnimator(v82Var.M);
                v82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override // qp8
    public final boolean p() {
        return ((v82) this.G.e).o0;
    }
}
