// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class s82 extends aq8 {
    public final /* synthetic */ int G;
    public final /* synthetic */ a40 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s82(a40 a40Var, Context context, int i, iwb iwbVar, int i2) {
        super(context, i, null, iwbVar);
        this.H = a40Var;
        this.G = i2;
    }

    @Override // aq8
    public final void h(a00 a00Var, ActionMode actionMode) {
        x82 x82Var = (x82) this.H.e;
        if (!x82Var.J && this.G == 11 && a00Var.isFocused() && a00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                kw1.E6(menu, ((kw1) x82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // aq8
    public final void j(boolean z) {
        x82 x82Var = (x82) this.H.e;
        t63 t63Var = x82.E1;
        x82Var.p0(this, z);
    }

    @Override // aq8
    public final void k(aq8 aq8Var) {
        x82 x82Var = (x82) this.H.e;
        t63 t63Var = x82.E1;
        x82Var.q0(aq8Var);
    }

    @Override // aq8
    public final void l(a00 a00Var) {
        ((x82) this.H.e).d.A0(a00Var, true);
    }

    @Override // aq8
    public final boolean m(ArrayList arrayList) {
        x82 x82Var = (x82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        a00 a00Var = this.d;
        a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < x82Var.V) {
            for (int length = x82Var.W.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = x82Var.W;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            x82Var.W[i] = (CharSequence) arrayList.remove(0);
            x82Var.b0++;
            i++;
        }
        t63 t63Var = x82.E1;
        x82Var.B0();
        x82Var.w0 = (x82Var.F0 + i) - 1;
        x82Var.L.setItemAnimator(x82Var.M);
        x82Var.K.f();
        return true;
    }
}
