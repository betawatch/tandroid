// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m82 extends fn8 {
    public final /* synthetic */ p30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m82(p30 p30Var, Context context, int i, i82 i82Var, stb stbVar) {
        super(context, i, i82Var, stbVar);
        this.G = p30Var;
        ((o82) p30Var.e).L.getChildCount();
    }

    @Override // fn8
    public final boolean f() {
        o82 o82Var = (o82) this.G.e;
        nub nubVar = o82Var.L;
        View G = nubVar.G(this);
        pd9 U = G == null ? null : nubVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = o82Var.b0;
            if (i == o82Var.V && b == (o82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // fn8
    public final boolean g(fn8 fn8Var) {
        int b;
        o82 o82Var = (o82) this.G.e;
        nub nubVar = o82Var.L;
        View G = nubVar.G(fn8Var);
        pd9 U = G == null ? null : nubVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return o82Var.a0[b - o82Var.F0];
    }

    @Override // fn8
    public final void h(oz ozVar, ActionMode actionMode) {
        o82 o82Var = (o82) this.G.e;
        if (o82Var.J && ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, ((bw1) o82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // fn8
    public final void i(fn8 fn8Var, boolean z) {
        int b;
        o82 o82Var = (o82) this.G.e;
        if (z && o82Var.o0 && !o82Var.n0) {
            Arrays.fill(o82Var.a0, false);
            for (int i = o82Var.F0; i < o82Var.F0 + o82Var.b0; i++) {
                pd9 L = o82Var.L.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof fn8) {
                        ((fn8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(fn8Var, z);
        nub nubVar = o82Var.L;
        View G = nubVar.G(fn8Var);
        pd9 U = G == null ? null : nubVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            o82Var.a0[b - o82Var.F0] = z;
        }
        o82Var.h0();
    }

    @Override // fn8
    public final void j(boolean z) {
        o82 o82Var = (o82) this.G.e;
        j63 j63Var = o82.E1;
        o82Var.p0(this, z);
    }

    @Override // fn8
    public final void k(fn8 fn8Var) {
        o82 o82Var = (o82) this.G.e;
        j63 j63Var = o82.E1;
        o82Var.q0(fn8Var);
    }

    @Override // fn8
    public final void l(oz ozVar) {
        ((o82) this.G.e).d.A0(ozVar, true);
    }

    @Override // fn8
    public final boolean m(ArrayList arrayList) {
        o82 o82Var = (o82) this.G.e;
        if (!arrayList.isEmpty()) {
            o82Var.L.getClass();
            int S = RecyclerView.S(this) - o82Var.F0;
            if (S >= 0) {
                oz ozVar = this.d;
                ozVar.getText().replace(ozVar.getSelectionStart(), ozVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < o82Var.V) {
                    for (int length = o82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = o82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    o82Var.W[i] = (CharSequence) arrayList.remove(0);
                    o82Var.b0++;
                    i++;
                }
                o82Var.B0();
                o82Var.w0 = (o82Var.F0 + i) - 1;
                o82Var.L.setItemAnimator(o82Var.M);
                o82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override // fn8
    public final boolean p() {
        return ((o82) this.G.e).o0;
    }
}
