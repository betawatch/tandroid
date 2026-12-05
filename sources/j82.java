// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j82 extends mo8 {
    public final /* synthetic */ int G;
    public final /* synthetic */ q30 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j82(q30 q30Var, Context context, int i, hvb hvbVar, int i2) {
        super(context, i, null, hvbVar);
        this.H = q30Var;
        this.G = i2;
    }

    @Override // mo8
    public final void h(pz pzVar, ActionMode actionMode) {
        o82 o82Var = (o82) this.H.e;
        if (!o82Var.J && this.G == 11 && pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, ((bw1) o82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // mo8
    public final void j(boolean z) {
        o82 o82Var = (o82) this.H.e;
        j63 j63Var = o82.E1;
        o82Var.p0(this, z);
    }

    @Override // mo8
    public final void k(mo8 mo8Var) {
        o82 o82Var = (o82) this.H.e;
        j63 j63Var = o82.E1;
        o82Var.q0(mo8Var);
    }

    @Override // mo8
    public final void l(pz pzVar) {
        ((o82) this.H.e).d.A0(pzVar, true);
    }

    @Override // mo8
    public final boolean m(ArrayList arrayList) {
        o82 o82Var = (o82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        pz pzVar = this.d;
        pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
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
