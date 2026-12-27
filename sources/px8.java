// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class px8 extends vx8 {
    public final /* synthetic */ qx8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px8(qx8 qx8Var, Context context, int i, nw6 nw6Var) {
        super(context, i, nw6Var, null);
        this.J = qx8Var;
    }

    @Override // vx8
    public final boolean f() {
        sx8 sx8Var = this.J.d;
        vqd vqdVar = sx8Var.c;
        View I = vqdVar.I(this);
        qo9 W = I == null ? null : vqdVar.W(I);
        if (W != null) {
            int b = W.b();
            int i = sx8Var.H;
            if (i == sx8Var.n && b == (sx8Var.r0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // vx8
    public final boolean g(vx8 vx8Var) {
        int b;
        sx8 sx8Var = this.J.d;
        vqd vqdVar = sx8Var.c;
        View I = vqdVar.I(vx8Var);
        qo9 W = I == null ? null : vqdVar.W(I);
        if (W == null || (b = W.b()) == -1) {
            return false;
        }
        return sx8Var.x[b - sx8Var.r0];
    }

    @Override // vx8
    public final void h(e10 e10Var, ActionMode actionMode) {
        if (e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                qx1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // vx8
    public final void i(vx8 vx8Var, boolean z) {
        int b;
        sx8 sx8Var = this.J.d;
        sx8Var.c.getChildCount();
        if (z && sx8Var.P) {
            Arrays.fill(sx8Var.x, false);
            for (int i = sx8Var.r0; i < sx8Var.r0 + sx8Var.H; i++) {
                qo9 N = sx8Var.c.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof vx8) {
                        ((vx8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(vx8Var, z);
        vqd vqdVar = sx8Var.c;
        View I = vqdVar.I(vx8Var);
        qo9 W = I == null ? null : vqdVar.W(I);
        if (W != null && (b = W.b()) != -1) {
            sx8Var.x[b - sx8Var.r0] = z;
        }
        sx8Var.s0();
    }

    @Override // vx8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // vx8
    public final void k(vx8 vx8Var) {
        this.J.d.x0(vx8Var);
    }

    @Override // vx8
    public final boolean m(ArrayList arrayList) {
        sx8 sx8Var = this.J.d;
        if (!arrayList.isEmpty()) {
            sx8Var.c.getClass();
            int U = RecyclerView.U(this) - sx8Var.r0;
            if (U >= 0) {
                e10 e10Var = this.d;
                e10Var.getText().replace(e10Var.getSelectionStart(), e10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < sx8Var.n) {
                    for (int length = sx8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = sx8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    sx8Var.w[i] = (CharSequence) arrayList.remove(0);
                    sx8Var.H++;
                    i++;
                }
                sx8Var.D0();
                sx8Var.k0 = (sx8Var.r0 + i) - 1;
                sx8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // vx8
    public final boolean p() {
        return this.J.d.P;
    }
}
