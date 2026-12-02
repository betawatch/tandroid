// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jm8 extends pm8 {
    public final /* synthetic */ km8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm8(km8 km8Var, Context context, int i, yu7 yu7Var) {
        super(context, i, yu7Var, null);
        this.G = km8Var;
    }

    @Override // pm8
    public final boolean f() {
        mm8 mm8Var = this.G.d;
        utb utbVar = mm8Var.c;
        View G = utbVar.G(this);
        zc9 U = G == null ? null : utbVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = mm8Var.E;
            if (i == mm8Var.n && b == (mm8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // pm8
    public final boolean g(pm8 pm8Var) {
        int b;
        mm8 mm8Var = this.G.d;
        utb utbVar = mm8Var.c;
        View G = utbVar.G(pm8Var);
        zc9 U = G == null ? null : utbVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return mm8Var.x[b - mm8Var.o0];
    }

    @Override // pm8
    public final void h(bz bzVar, ActionMode actionMode) {
        if (bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                ov1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // pm8
    public final void i(pm8 pm8Var, boolean z) {
        int b;
        mm8 mm8Var = this.G.d;
        mm8Var.c.getChildCount();
        if (z && mm8Var.M) {
            Arrays.fill(mm8Var.x, false);
            for (int i = mm8Var.o0; i < mm8Var.o0 + mm8Var.E; i++) {
                zc9 L = mm8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof pm8) {
                        ((pm8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(pm8Var, z);
        utb utbVar = mm8Var.c;
        View G = utbVar.G(pm8Var);
        zc9 U = G == null ? null : utbVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            mm8Var.x[b - mm8Var.o0] = z;
        }
        mm8Var.k0();
    }

    @Override // pm8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // pm8
    public final void k(pm8 pm8Var) {
        this.G.d.p0(pm8Var);
    }

    @Override // pm8
    public final boolean m(ArrayList arrayList) {
        mm8 mm8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            mm8Var.c.getClass();
            int S = RecyclerView.S(this) - mm8Var.o0;
            if (S >= 0) {
                bz bzVar = this.d;
                bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < mm8Var.n) {
                    for (int length = mm8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = mm8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    mm8Var.w[i] = (CharSequence) arrayList.remove(0);
                    mm8Var.E++;
                    i++;
                }
                mm8Var.v0();
                mm8Var.h0 = (mm8Var.o0 + i) - 1;
                mm8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // pm8
    public final boolean p() {
        return this.G.d.M;
    }
}
