// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fq8 extends lq8 {
    public final /* synthetic */ gq8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq8(gq8 gq8Var, Context context, int i, hq6 hq6Var) {
        super(context, i, hq6Var, null);
        this.J = gq8Var;
    }

    @Override // lq8
    public final boolean f() {
        iq8 iq8Var = this.J.d;
        qje qjeVar = iq8Var.c;
        View I = qjeVar.I(this);
        kg9 W = I == null ? null : qjeVar.W(I);
        if (W != null) {
            int b = W.b();
            int i = iq8Var.H;
            if (i == iq8Var.n && b == (iq8Var.r0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // lq8
    public final boolean g(lq8 lq8Var) {
        int b;
        iq8 iq8Var = this.J.d;
        qje qjeVar = iq8Var.c;
        View I = qjeVar.I(lq8Var);
        kg9 W = I == null ? null : qjeVar.W(I);
        if (W == null || (b = W.b()) == -1) {
            return false;
        }
        return iq8Var.x[b - iq8Var.r0];
    }

    @Override // lq8
    public final void h(p00 p00Var, ActionMode actionMode) {
        if (p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yv1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // lq8
    public final void i(lq8 lq8Var, boolean z) {
        int b;
        iq8 iq8Var = this.J.d;
        iq8Var.c.getChildCount();
        if (z && iq8Var.P) {
            Arrays.fill(iq8Var.x, false);
            for (int i = iq8Var.r0; i < iq8Var.r0 + iq8Var.H; i++) {
                kg9 N = iq8Var.c.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof lq8) {
                        ((lq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(lq8Var, z);
        qje qjeVar = iq8Var.c;
        View I = qjeVar.I(lq8Var);
        kg9 W = I == null ? null : qjeVar.W(I);
        if (W != null && (b = W.b()) != -1) {
            iq8Var.x[b - iq8Var.r0] = z;
        }
        iq8Var.s0();
    }

    @Override // lq8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // lq8
    public final void k(lq8 lq8Var) {
        this.J.d.x0(lq8Var);
    }

    @Override // lq8
    public final boolean m(ArrayList arrayList) {
        iq8 iq8Var = this.J.d;
        if (!arrayList.isEmpty()) {
            iq8Var.c.getClass();
            int U = RecyclerView.U(this) - iq8Var.r0;
            if (U >= 0) {
                p00 p00Var = this.d;
                p00Var.getText().replace(p00Var.getSelectionStart(), p00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < iq8Var.n) {
                    for (int length = iq8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = iq8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    iq8Var.w[i] = (CharSequence) arrayList.remove(0);
                    iq8Var.H++;
                    i++;
                }
                iq8Var.D0();
                iq8Var.k0 = (iq8Var.r0 + i) - 1;
                iq8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // lq8
    public final boolean p() {
        return this.J.d.P;
    }
}
