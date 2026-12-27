// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class py8 extends vy8 {
    public final /* synthetic */ qy8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py8(qy8 qy8Var, Context context, int i, pw6 pw6Var) {
        super(context, i, pw6Var, null);
        this.J = qy8Var;
    }

    @Override // vy8
    public final boolean f() {
        sy8 sy8Var = this.J.d;
        esd esdVar = sy8Var.c;
        View I = esdVar.I(this);
        pp9 W = I == null ? null : esdVar.W(I);
        if (W != null) {
            int b = W.b();
            int i = sy8Var.H;
            if (i == sy8Var.n && b == (sy8Var.r0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // vy8
    public final boolean g(vy8 vy8Var) {
        int b;
        sy8 sy8Var = this.J.d;
        esd esdVar = sy8Var.c;
        View I = esdVar.I(vy8Var);
        pp9 W = I == null ? null : esdVar.W(I);
        if (W == null || (b = W.b()) == -1) {
            return false;
        }
        return sy8Var.x[b - sy8Var.r0];
    }

    @Override // vy8
    public final void h(e10 e10Var, ActionMode actionMode) {
        if (e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                rx1.M6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // vy8
    public final void i(vy8 vy8Var, boolean z) {
        int b;
        sy8 sy8Var = this.J.d;
        sy8Var.c.getChildCount();
        if (z && sy8Var.P) {
            Arrays.fill(sy8Var.x, false);
            for (int i = sy8Var.r0; i < sy8Var.r0 + sy8Var.H; i++) {
                pp9 N = sy8Var.c.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof vy8) {
                        ((vy8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(vy8Var, z);
        esd esdVar = sy8Var.c;
        View I = esdVar.I(vy8Var);
        pp9 W = I == null ? null : esdVar.W(I);
        if (W != null && (b = W.b()) != -1) {
            sy8Var.x[b - sy8Var.r0] = z;
        }
        sy8Var.s0();
    }

    @Override // vy8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // vy8
    public final void k(vy8 vy8Var) {
        this.J.d.x0(vy8Var);
    }

    @Override // vy8
    public final boolean m(ArrayList arrayList) {
        sy8 sy8Var = this.J.d;
        if (!arrayList.isEmpty()) {
            sy8Var.c.getClass();
            int U = RecyclerView.U(this) - sy8Var.r0;
            if (U >= 0) {
                e10 e10Var = this.d;
                e10Var.getText().replace(e10Var.getSelectionStart(), e10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < sy8Var.n) {
                    for (int length = sy8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = sy8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    sy8Var.w[i] = (CharSequence) arrayList.remove(0);
                    sy8Var.H++;
                    i++;
                }
                sy8Var.D0();
                sy8Var.k0 = (sy8Var.r0 + i) - 1;
                sy8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // vy8
    public final boolean p() {
        return this.J.d.P;
    }
}
