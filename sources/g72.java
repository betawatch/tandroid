// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class g72 extends in8 {
    public final /* synthetic */ st J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g72(st stVar, Context context, int i, c72 c72Var, wue wueVar) {
        super(context, i, c72Var, wueVar);
        this.J = stVar;
        ((i72) stVar.e).O.getChildCount();
    }

    @Override // in8
    public final boolean f() {
        i72 i72Var = (i72) this.J.e;
        pve pveVar = i72Var.O;
        View I = pveVar.I(this);
        rc9 W = I == null ? null : pveVar.W(I);
        if (W != null) {
            int b = W.b();
            int i = i72Var.e0;
            if (i == i72Var.b0 && b == (i72Var.I0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // in8
    public final boolean g(in8 in8Var) {
        int b;
        i72 i72Var = (i72) this.J.e;
        pve pveVar = i72Var.O;
        View I = pveVar.I(in8Var);
        rc9 W = I == null ? null : pveVar.W(I);
        if (W == null || (b = W.b()) == -1) {
            return false;
        }
        return i72Var.d0[b - i72Var.I0];
    }

    @Override // in8
    public final void h(l00 l00Var, ActionMode actionMode) {
        i72 i72Var = (i72) this.J.e;
        if (i72Var.M && l00Var.isFocused() && l00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                wu1.M6(menu, ((wu1) i72Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // in8
    public final void i(in8 in8Var, boolean z) {
        int b;
        i72 i72Var = (i72) this.J.e;
        if (z && i72Var.r0 && !i72Var.q0) {
            Arrays.fill(i72Var.d0, false);
            for (int i = i72Var.I0; i < i72Var.I0 + i72Var.e0; i++) {
                rc9 N = i72Var.O.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof in8) {
                        ((in8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(in8Var, z);
        pve pveVar = i72Var.O;
        View I = pveVar.I(in8Var);
        rc9 W = I == null ? null : pveVar.W(I);
        if (W != null && (b = W.b()) != -1) {
            i72Var.d0[b - i72Var.I0] = z;
        }
        i72Var.h0();
    }

    @Override // in8
    public final void j(boolean z) {
        i72 i72Var = (i72) this.J.e;
        t43 t43Var = i72.H1;
        i72Var.p0(this, z);
    }

    @Override // in8
    public final void k(in8 in8Var) {
        i72 i72Var = (i72) this.J.e;
        t43 t43Var = i72.H1;
        i72Var.q0(in8Var);
    }

    @Override // in8
    public final void l(l00 l00Var) {
        ((i72) this.J.e).d.z0(l00Var, true);
    }

    @Override // in8
    public final boolean m(ArrayList arrayList) {
        i72 i72Var = (i72) this.J.e;
        if (!arrayList.isEmpty()) {
            i72Var.O.getClass();
            int U = RecyclerView.U(this) - i72Var.I0;
            if (U >= 0) {
                l00 l00Var = this.d;
                l00Var.getText().replace(l00Var.getSelectionStart(), l00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < i72Var.b0) {
                    for (int length = i72Var.c0.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = i72Var.c0;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    i72Var.c0[i] = (CharSequence) arrayList.remove(0);
                    i72Var.e0++;
                    i++;
                }
                i72Var.B0();
                i72Var.z0 = (i72Var.I0 + i) - 1;
                i72Var.O.setItemAnimator(i72Var.P);
                i72Var.N.f();
                return true;
            }
        }
        return false;
    }

    @Override // in8
    public final boolean p() {
        return ((i72) this.J.e).r0;
    }
}
