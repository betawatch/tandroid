// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nq8 extends tq8 {
    public final /* synthetic */ oq8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq8(oq8 oq8Var, Context context, int i, dc7 dc7Var) {
        super(context, i, dc7Var, null);
        this.G = oq8Var;
    }

    @Override // tq8
    public final boolean f() {
        qq8 qq8Var = this.G.d;
        syb sybVar = qq8Var.c;
        View H = sybVar.H(this);
        eh9 V = H == null ? null : sybVar.V(H);
        if (V != null) {
            int b = V.b();
            int i = qq8Var.E;
            if (i == qq8Var.n && b == (qq8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // tq8
    public final boolean g(tq8 tq8Var) {
        int b;
        qq8 qq8Var = this.G.d;
        syb sybVar = qq8Var.c;
        View H = sybVar.H(tq8Var);
        eh9 V = H == null ? null : sybVar.V(H);
        if (V == null || (b = V.b()) == -1) {
            return false;
        }
        return qq8Var.x[b - qq8Var.o0];
    }

    @Override // tq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        if (a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                gw1.D6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // tq8
    public final void i(tq8 tq8Var, boolean z) {
        int b;
        qq8 qq8Var = this.G.d;
        qq8Var.c.getChildCount();
        if (z && qq8Var.M) {
            Arrays.fill(qq8Var.x, false);
            for (int i = qq8Var.o0; i < qq8Var.o0 + qq8Var.E; i++) {
                eh9 M = qq8Var.c.M(i);
                if (M != null) {
                    View view = M.a;
                    if (view instanceof tq8) {
                        ((tq8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(tq8Var, z);
        syb sybVar = qq8Var.c;
        View H = sybVar.H(tq8Var);
        eh9 V = H == null ? null : sybVar.V(H);
        if (V != null && (b = V.b()) != -1) {
            qq8Var.x[b - qq8Var.o0] = z;
        }
        qq8Var.l0();
    }

    @Override // tq8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // tq8
    public final void k(tq8 tq8Var) {
        this.G.d.q0(tq8Var);
    }

    @Override // tq8
    public final boolean m(ArrayList arrayList) {
        qq8 qq8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            qq8Var.c.getClass();
            int T = RecyclerView.T(this) - qq8Var.o0;
            if (T >= 0) {
                a00 a00Var = this.d;
                a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = T + 1;
                while (!arrayList.isEmpty() && i < qq8Var.n) {
                    for (int length = qq8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = qq8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    qq8Var.w[i] = (CharSequence) arrayList.remove(0);
                    qq8Var.E++;
                    i++;
                }
                qq8Var.w0();
                qq8Var.h0 = (qq8Var.o0 + i) - 1;
                qq8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // tq8
    public final boolean p() {
        return this.G.d.M;
    }
}
