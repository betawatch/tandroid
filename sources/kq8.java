// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kq8 extends qq8 {
    public final /* synthetic */ lq8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq8(lq8 lq8Var, Context context, int i, zb7 zb7Var) {
        super(context, i, zb7Var, null);
        this.G = lq8Var;
    }

    @Override // qq8
    public final boolean f() {
        nq8 nq8Var = this.G.d;
        lyb lybVar = nq8Var.c;
        View H = lybVar.H(this);
        bh9 V = H == null ? null : lybVar.V(H);
        if (V != null) {
            int b = V.b();
            int i = nq8Var.E;
            if (i == nq8Var.n && b == (nq8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // qq8
    public final boolean g(qq8 qq8Var) {
        int b;
        nq8 nq8Var = this.G.d;
        lyb lybVar = nq8Var.c;
        View H = lybVar.H(qq8Var);
        bh9 V = H == null ? null : lybVar.V(H);
        if (V == null || (b = V.b()) == -1) {
            return false;
        }
        return nq8Var.x[b - nq8Var.o0];
    }

    @Override // qq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // qq8
    public final void i(qq8 qq8Var, boolean z) {
        int b;
        nq8 nq8Var = this.G.d;
        nq8Var.c.getChildCount();
        if (z && nq8Var.M) {
            Arrays.fill(nq8Var.x, false);
            for (int i = nq8Var.o0; i < nq8Var.o0 + nq8Var.E; i++) {
                bh9 M = nq8Var.c.M(i);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof qq8) {
                        ((qq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(qq8Var, z);
        lyb lybVar = nq8Var.c;
        View H = lybVar.H(qq8Var);
        bh9 V = H == null ? null : lybVar.V(H);
        if (V != null && (b = V.b()) != -1) {
            nq8Var.x[b - nq8Var.o0] = z;
        }
        nq8Var.l0();
    }

    @Override // qq8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // qq8
    public final void k(qq8 qq8Var) {
        this.G.d.q0(qq8Var);
    }

    @Override // qq8
    public final boolean m(ArrayList arrayList) {
        nq8 nq8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            nq8Var.c.getClass();
            int T = RecyclerView.T(this) - nq8Var.o0;
            if (T >= 0) {
                a00 a00Var = this.d;
                a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = T + 1;
                while (!arrayList.isEmpty() && i < nq8Var.n) {
                    for (int length = nq8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = nq8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    nq8Var.w[i] = (CharSequence) arrayList.remove(0);
                    nq8Var.E++;
                    i++;
                }
                nq8Var.w0();
                nq8Var.h0 = (nq8Var.o0 + i) - 1;
                nq8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // qq8
    public final boolean p() {
        return this.G.d.M;
    }
}
