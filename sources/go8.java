// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class go8 extends mo8 {
    public final /* synthetic */ ho8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public go8(ho8 ho8Var, Context context, int i, is7 is7Var) {
        super(context, i, is7Var, null);
        this.G = ho8Var;
    }

    @Override // mo8
    public final boolean f() {
        jo8 jo8Var = this.G.d;
        bwb bwbVar = jo8Var.c;
        View G = bwbVar.G(this);
        ue9 U = G == null ? null : bwbVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = jo8Var.E;
            if (i == jo8Var.n && b == (jo8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // mo8
    public final boolean g(mo8 mo8Var) {
        int b;
        jo8 jo8Var = this.G.d;
        bwb bwbVar = jo8Var.c;
        View G = bwbVar.G(mo8Var);
        ue9 U = G == null ? null : bwbVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return jo8Var.x[b - jo8Var.o0];
    }

    @Override // mo8
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // mo8
    public final void i(mo8 mo8Var, boolean z) {
        int b;
        jo8 jo8Var = this.G.d;
        jo8Var.c.getChildCount();
        if (z && jo8Var.M) {
            Arrays.fill(jo8Var.x, false);
            for (int i = jo8Var.o0; i < jo8Var.o0 + jo8Var.E; i++) {
                ue9 L = jo8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof mo8) {
                        ((mo8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(mo8Var, z);
        bwb bwbVar = jo8Var.c;
        View G = bwbVar.G(mo8Var);
        ue9 U = G == null ? null : bwbVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            jo8Var.x[b - jo8Var.o0] = z;
        }
        jo8Var.k0();
    }

    @Override // mo8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // mo8
    public final void k(mo8 mo8Var) {
        this.G.d.p0(mo8Var);
    }

    @Override // mo8
    public final boolean m(ArrayList arrayList) {
        jo8 jo8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            jo8Var.c.getClass();
            int S = RecyclerView.S(this) - jo8Var.o0;
            if (S >= 0) {
                pz pzVar = this.d;
                pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < jo8Var.n) {
                    for (int length = jo8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = jo8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    jo8Var.w[i] = (CharSequence) arrayList.remove(0);
                    jo8Var.E++;
                    i++;
                }
                jo8Var.v0();
                jo8Var.h0 = (jo8Var.o0 + i) - 1;
                jo8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // mo8
    public final boolean p() {
        return this.G.d.M;
    }
}
