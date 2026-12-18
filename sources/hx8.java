// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hx8 extends nx8 {
    public final /* synthetic */ ix8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hx8(ix8 ix8Var, Context context, int i, k67 k67Var) {
        super(context, i, k67Var, null);
        this.J = ix8Var;
    }

    @Override // nx8
    public final boolean f() {
        kx8 kx8Var = this.J.d;
        a7c a7cVar = kx8Var.c;
        View I = a7cVar.I(this);
        co9 W = I == null ? null : a7cVar.W(I);
        if (W != null) {
            int b = W.b();
            int i = kx8Var.H;
            if (i == kx8Var.n && b == (kx8Var.r0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // nx8
    public final boolean g(nx8 nx8Var) {
        int b;
        kx8 kx8Var = this.J.d;
        a7c a7cVar = kx8Var.c;
        View I = a7cVar.I(nx8Var);
        co9 W = I == null ? null : a7cVar.W(I);
        if (W == null || (b = W.b()) == -1) {
            return false;
        }
        return kx8Var.x[b - kx8Var.r0];
    }

    @Override // nx8
    public final void h(g00 g00Var, ActionMode actionMode) {
        if (g00Var.isFocused() && g00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zw1.K6(menu, this.J.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // nx8
    public final void i(nx8 nx8Var, boolean z) {
        int b;
        kx8 kx8Var = this.J.d;
        kx8Var.c.getChildCount();
        if (z && kx8Var.P) {
            Arrays.fill(kx8Var.x, false);
            for (int i = kx8Var.r0; i < kx8Var.r0 + kx8Var.H; i++) {
                co9 N = kx8Var.c.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof nx8) {
                        ((nx8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(nx8Var, z);
        a7c a7cVar = kx8Var.c;
        View I = a7cVar.I(nx8Var);
        co9 W = I == null ? null : a7cVar.W(I);
        if (W != null && (b = W.b()) != -1) {
            kx8Var.x[b - kx8Var.r0] = z;
        }
        kx8Var.r0();
    }

    @Override // nx8
    public final void j(boolean z) {
        this.J.d.v0(this, z);
    }

    @Override // nx8
    public final void k(nx8 nx8Var) {
        this.J.d.w0(nx8Var);
    }

    @Override // nx8
    public final boolean m(ArrayList arrayList) {
        kx8 kx8Var = this.J.d;
        if (!arrayList.isEmpty()) {
            kx8Var.c.getClass();
            int U = RecyclerView.U(this) - kx8Var.r0;
            if (U >= 0) {
                g00 g00Var = this.d;
                g00Var.getText().replace(g00Var.getSelectionStart(), g00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < kx8Var.n) {
                    for (int length = kx8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = kx8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    kx8Var.w[i] = (CharSequence) arrayList.remove(0);
                    kx8Var.H++;
                    i++;
                }
                kx8Var.D0();
                kx8Var.k0 = (kx8Var.r0 + i) - 1;
                kx8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // nx8
    public final boolean p() {
        return this.J.d.P;
    }
}
