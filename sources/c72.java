// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class c72 extends kl8 {
    public final /* synthetic */ int G;
    public final /* synthetic */ s20 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c72(s20 s20Var, Context context, int i, trb trbVar, int i2) {
        super(context, i, null, trbVar);
        this.H = s20Var;
        this.G = i2;
    }

    @Override // kl8
    public final void h(py pyVar, ActionMode actionMode) {
        h72 h72Var = (h72) this.H.e;
        if (!h72Var.n && this.G == 11 && pyVar.isFocused() && pyVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                cv1.D6(menu, ((cv1) h72Var.b.Z1).h, false, true, true, true);
            }
        }
    }

    @Override // kl8
    public final void j(boolean z) {
        ((h72) this.H.e).b0(this, z);
    }

    @Override // kl8
    public final void k(kl8 kl8Var) {
        ((h72) this.H.e).c0(kl8Var);
    }

    @Override // kl8
    public final void l(py pyVar) {
        ((h72) this.H.e).b.d1(pyVar, true);
    }

    @Override // kl8
    public final boolean m(ArrayList arrayList) {
        h72 h72Var = (h72) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        py pyVar = this.d;
        pyVar.getText().replace(pyVar.getSelectionStart(), pyVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < h72Var.K) {
            for (int length = h72Var.L.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = h72Var.L;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            h72Var.L[i] = (CharSequence) arrayList.remove(0);
            h72Var.N++;
            i++;
        }
        h72Var.n0();
        h72Var.l0 = (h72Var.u0 + i) - 1;
        h72Var.s.setItemAnimator(h72Var.w);
        h72Var.r.f();
        return true;
    }
}
