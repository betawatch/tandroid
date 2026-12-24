// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pa2 extends az8 {
    public final /* synthetic */ int J;
    public final /* synthetic */ ta2 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa2(ta2 ta2Var, Context context, int i, h8c h8cVar, int i2) {
        super(context, i, null, h8cVar);
        this.K = ta2Var;
        this.J = i2;
    }

    @Override // az8
    public final void h(g10 g10Var, ActionMode actionMode) {
        va2 va2Var = (va2) this.K.e;
        if (!va2Var.M && this.J == 11 && g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yx1.L6(menu, ((yx1) va2Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // az8
    public final void j(boolean z) {
        va2 va2Var = (va2) this.K.e;
        m93 m93Var = va2.H1;
        va2Var.p0(this, z);
    }

    @Override // az8
    public final void k(az8 az8Var) {
        va2 va2Var = (va2) this.K.e;
        m93 m93Var = va2.H1;
        va2Var.q0(az8Var);
    }

    @Override // az8
    public final void l(g10 g10Var) {
        ((va2) this.K.e).d.A0(g10Var, true);
    }

    @Override // az8
    public final boolean m(ArrayList arrayList) {
        va2 va2Var = (va2) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        g10 g10Var = this.d;
        g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < va2Var.b0) {
            for (int length = va2Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = va2Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            va2Var.c0[i] = (CharSequence) arrayList.remove(0);
            va2Var.e0++;
            i++;
        }
        m93 m93Var = va2.H1;
        va2Var.C0();
        va2Var.z0 = (va2Var.I0 + i) - 1;
        va2Var.O.setItemAnimator(va2Var.P);
        va2Var.N.f();
        return true;
    }
}
