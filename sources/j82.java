// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j82 extends en8 {
    public final /* synthetic */ int G;
    public final /* synthetic */ p30 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j82(p30 p30Var, Context context, int i, rtb rtbVar, int i2) {
        super(context, i, null, rtbVar);
        this.H = p30Var;
        this.G = i2;
    }

    @Override // en8
    public final void h(oz ozVar, ActionMode actionMode) {
        o82 o82Var = (o82) this.H.e;
        if (!o82Var.J && this.G == 11 && ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, ((bw1) o82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // en8
    public final void j(boolean z) {
        o82 o82Var = (o82) this.H.e;
        j63 j63Var = o82.E1;
        o82Var.p0(this, z);
    }

    @Override // en8
    public final void k(en8 en8Var) {
        o82 o82Var = (o82) this.H.e;
        j63 j63Var = o82.E1;
        o82Var.q0(en8Var);
    }

    @Override // en8
    public final void l(oz ozVar) {
        ((o82) this.H.e).d.A0(ozVar, true);
    }

    @Override // en8
    public final boolean m(ArrayList arrayList) {
        o82 o82Var = (o82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        oz ozVar = this.d;
        ozVar.getText().replace(ozVar.getSelectionStart(), ozVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < o82Var.V) {
            for (int length = o82Var.W.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = o82Var.W;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            o82Var.W[i] = (CharSequence) arrayList.remove(0);
            o82Var.b0++;
            i++;
        }
        j63 j63Var = o82.E1;
        o82Var.B0();
        o82Var.w0 = (o82Var.F0 + i) - 1;
        o82Var.L.setItemAnimator(o82Var.M);
        o82Var.K.f();
        return true;
    }
}
