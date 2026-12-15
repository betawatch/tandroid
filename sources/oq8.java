// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oq8 extends uq8 {
    public final /* synthetic */ pq8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oq8(pq8 pq8Var, Context context, int i, ec7 ec7Var) {
        super(context, i, ec7Var, null);
        this.G = pq8Var;
    }

    @Override // uq8
    public final boolean f() {
        rq8 rq8Var = this.G.d;
        uyb uybVar = rq8Var.c;
        View H = uybVar.H(this);
        fh9 V = H == null ? null : uybVar.V(H);
        if (V != null) {
            int b = V.b();
            int i = rq8Var.E;
            if (i == rq8Var.n && b == (rq8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // uq8
    public final boolean g(uq8 uq8Var) {
        int b;
        rq8 rq8Var = this.G.d;
        uyb uybVar = rq8Var.c;
        View H = uybVar.H(uq8Var);
        fh9 V = H == null ? null : uybVar.V(H);
        if (V == null || (b = V.b()) == -1) {
            return false;
        }
        return rq8Var.x[b - rq8Var.o0];
    }

    @Override // uq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // uq8
    public final void i(uq8 uq8Var, boolean z) {
        int b;
        rq8 rq8Var = this.G.d;
        rq8Var.c.getChildCount();
        if (z && rq8Var.M) {
            Arrays.fill(rq8Var.x, false);
            for (int i = rq8Var.o0; i < rq8Var.o0 + rq8Var.E; i++) {
                fh9 M = rq8Var.c.M(i);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof uq8) {
                        ((uq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(uq8Var, z);
        uyb uybVar = rq8Var.c;
        View H = uybVar.H(uq8Var);
        fh9 V = H == null ? null : uybVar.V(H);
        if (V != null && (b = V.b()) != -1) {
            rq8Var.x[b - rq8Var.o0] = z;
        }
        rq8Var.l0();
    }

    @Override // uq8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // uq8
    public final void k(uq8 uq8Var) {
        this.G.d.q0(uq8Var);
    }

    @Override // uq8
    public final boolean m(ArrayList arrayList) {
        rq8 rq8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            rq8Var.c.getClass();
            int T = RecyclerView.T(this) - rq8Var.o0;
            if (T >= 0) {
                a00 a00Var = this.d;
                a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = T + 1;
                while (!arrayList.isEmpty() && i < rq8Var.n) {
                    for (int length = rq8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = rq8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    rq8Var.w[i] = (CharSequence) arrayList.remove(0);
                    rq8Var.E++;
                    i++;
                }
                rq8Var.w0();
                rq8Var.h0 = (rq8Var.o0 + i) - 1;
                rq8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // uq8
    public final boolean p() {
        return this.G.d.M;
    }
}
