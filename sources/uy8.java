// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uy8 extends az8 {
    public final /* synthetic */ vy8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy8(vy8 vy8Var, Context context, int i, jx6 jx6Var) {
        super(context, i, jx6Var, null);
        this.J = vy8Var;
    }

    @Override // az8
    public final boolean f() {
        xy8 xy8Var = this.J.d;
        b9c b9cVar = xy8Var.c;
        View I = b9cVar.I(this);
        vp9 W = I == null ? null : b9cVar.W(I);
        if (W != null) {
            int b = W.b();
            int i = xy8Var.H;
            if (i == xy8Var.n && b == (xy8Var.r0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // az8
    public final boolean g(az8 az8Var) {
        int b;
        xy8 xy8Var = this.J.d;
        b9c b9cVar = xy8Var.c;
        View I = b9cVar.I(az8Var);
        vp9 W = I == null ? null : b9cVar.W(I);
        if (W == null || (b = W.b()) == -1) {
            return false;
        }
        return xy8Var.x[b - xy8Var.r0];
    }

    @Override // az8
    public final void h(g10 g10Var, ActionMode actionMode) {
        if (g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yx1.L6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // az8
    public final void i(az8 az8Var, boolean z) {
        int b;
        xy8 xy8Var = this.J.d;
        xy8Var.c.getChildCount();
        if (z && xy8Var.P) {
            Arrays.fill(xy8Var.x, false);
            for (int i = xy8Var.r0; i < xy8Var.r0 + xy8Var.H; i++) {
                vp9 N = xy8Var.c.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof az8) {
                        ((az8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(az8Var, z);
        b9c b9cVar = xy8Var.c;
        View I = b9cVar.I(az8Var);
        vp9 W = I == null ? null : b9cVar.W(I);
        if (W != null && (b = W.b()) != -1) {
            xy8Var.x[b - xy8Var.r0] = z;
        }
        xy8Var.r0();
    }

    @Override // az8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // az8
    public final void k(az8 az8Var) {
        this.J.d.x0(az8Var);
    }

    @Override // az8
    public final boolean m(ArrayList arrayList) {
        xy8 xy8Var = this.J.d;
        if (!arrayList.isEmpty()) {
            xy8Var.c.getClass();
            int U = RecyclerView.U(this) - xy8Var.r0;
            if (U >= 0) {
                g10 g10Var = this.d;
                g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < xy8Var.n) {
                    for (int length = xy8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = xy8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    xy8Var.w[i] = (CharSequence) arrayList.remove(0);
                    xy8Var.H++;
                    i++;
                }
                xy8Var.D0();
                xy8Var.k0 = (xy8Var.r0 + i) - 1;
                xy8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // az8
    public final boolean p() {
        return this.J.d.P;
    }
}
