// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ia2 extends vy8 {
    public final /* synthetic */ int J;
    public final /* synthetic */ ma2 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia2(ma2 ma2Var, Context context, int i, krd krdVar, int i2) {
        super(context, i, null, krdVar);
        this.K = ma2Var;
        this.J = i2;
    }

    @Override // vy8
    public final void h(e10 e10Var, ActionMode actionMode) {
        oa2 oa2Var = (oa2) this.K.e;
        if (!oa2Var.M && this.J == 11 && e10Var.isFocused() && e10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                rx1.M6(menu, ((rx1) oa2Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // vy8
    public final void j(boolean z) {
        oa2 oa2Var = (oa2) this.K.e;
        d93 d93Var = oa2.H1;
        oa2Var.q0(this, z);
    }

    @Override // vy8
    public final void k(vy8 vy8Var) {
        oa2 oa2Var = (oa2) this.K.e;
        d93 d93Var = oa2.H1;
        oa2Var.r0(vy8Var);
    }

    @Override // vy8
    public final void l(e10 e10Var) {
        ((oa2) this.K.e).d.A0(e10Var, true);
    }

    @Override // vy8
    public final boolean m(ArrayList arrayList) {
        oa2 oa2Var = (oa2) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        e10 e10Var = this.d;
        e10Var.getText().replace(e10Var.getSelectionStart(), e10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < oa2Var.b0) {
            for (int length = oa2Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = oa2Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            oa2Var.c0[i] = (CharSequence) arrayList.remove(0);
            oa2Var.e0++;
            i++;
        }
        d93 d93Var = oa2.H1;
        oa2Var.C0();
        oa2Var.z0 = (oa2Var.I0 + i) - 1;
        oa2Var.O.setItemAnimator(oa2Var.P);
        oa2Var.N.f();
        return true;
    }
}
