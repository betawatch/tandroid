// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class k82 extends fn8 {
    public final /* synthetic */ int G;
    public final /* synthetic */ q30 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k82(q30 q30Var, Context context, int i, stb stbVar, int i2) {
        super(context, i, null, stbVar);
        this.H = q30Var;
        this.G = i2;
    }

    @Override // fn8
    public final void h(pz pzVar, ActionMode actionMode) {
        p82 p82Var = (p82) this.H.e;
        if (!p82Var.J && this.G == 11 && pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                cw1.E6(menu, ((cw1) p82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // fn8
    public final void j(boolean z) {
        p82 p82Var = (p82) this.H.e;
        k63 k63Var = p82.E1;
        p82Var.p0(this, z);
    }

    @Override // fn8
    public final void k(fn8 fn8Var) {
        p82 p82Var = (p82) this.H.e;
        k63 k63Var = p82.E1;
        p82Var.q0(fn8Var);
    }

    @Override // fn8
    public final void l(pz pzVar) {
        ((p82) this.H.e).d.A0(pzVar, true);
    }

    @Override // fn8
    public final boolean m(ArrayList arrayList) {
        p82 p82Var = (p82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        pz pzVar = this.d;
        pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < p82Var.V) {
            for (int length = p82Var.W.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = p82Var.W;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            p82Var.W[i] = (CharSequence) arrayList.remove(0);
            p82Var.b0++;
            i++;
        }
        k63 k63Var = p82.E1;
        p82Var.B0();
        p82Var.w0 = (p82Var.F0 + i) - 1;
        p82Var.L.setItemAnimator(p82Var.M);
        p82Var.K.f();
        return true;
    }
}
