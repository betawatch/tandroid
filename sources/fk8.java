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
public final class fk8 extends lk8 {
    public final /* synthetic */ gk8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk8(gk8 gk8Var, Context context, int i, b97 b97Var) {
        super(context, i, b97Var, null);
        this.G = gk8Var;
    }

    @Override // lk8
    public final boolean f() {
        ik8 ik8Var = this.G.d;
        srb srbVar = ik8Var.c;
        View G = srbVar.G(this);
        xa9 U = G == null ? null : srbVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = ik8Var.E;
            if (i == ik8Var.n && b == (ik8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // lk8
    public final boolean g(lk8 lk8Var) {
        int b;
        ik8 ik8Var = this.G.d;
        srb srbVar = ik8Var.c;
        View G = srbVar.G(lk8Var);
        xa9 U = G == null ? null : srbVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return ik8Var.x[b - ik8Var.o0];
    }

    @Override // lk8
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zv1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // lk8
    public final void i(lk8 lk8Var, boolean z) {
        int b;
        ik8 ik8Var = this.G.d;
        ik8Var.c.getChildCount();
        if (z && ik8Var.M) {
            Arrays.fill(ik8Var.x, false);
            for (int i = ik8Var.o0; i < ik8Var.o0 + ik8Var.E; i++) {
                xa9 L = ik8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof lk8) {
                        ((lk8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(lk8Var, z);
        srb srbVar = ik8Var.c;
        View G = srbVar.G(lk8Var);
        xa9 U = G == null ? null : srbVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            ik8Var.x[b - ik8Var.o0] = z;
        }
        ik8Var.k0();
    }

    @Override // lk8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // lk8
    public final void k(lk8 lk8Var) {
        this.G.d.p0(lk8Var);
    }

    @Override // lk8
    public final boolean m(ArrayList arrayList) {
        ik8 ik8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            ik8Var.c.getClass();
            int S = RecyclerView.S(this) - ik8Var.o0;
            if (S >= 0) {
                pz pzVar = this.d;
                pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < ik8Var.n) {
                    for (int length = ik8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = ik8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    ik8Var.w[i] = (CharSequence) arrayList.remove(0);
                    ik8Var.E++;
                    i++;
                }
                ik8Var.v0();
                ik8Var.h0 = (ik8Var.o0 + i) - 1;
                ik8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // lk8
    public final boolean p() {
        return this.G.d.M;
    }
}
