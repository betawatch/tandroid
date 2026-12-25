// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class na2 extends ay8 {
    public final /* synthetic */ int J;
    public final /* synthetic */ ra2 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na2(ra2 ra2Var, Context context, int i, z6c z6cVar, int i2) {
        super(context, i, null, z6cVar);
        this.K = ra2Var;
        this.J = i2;
    }

    @Override // ay8
    public final void h(g10 g10Var, ActionMode actionMode) {
        ta2 ta2Var = (ta2) this.K.e;
        if (!ta2Var.M && this.J == 11 && g10Var.isFocused() && g10Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                wx1.L6(menu, ((wx1) ta2Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // ay8
    public final void j(boolean z) {
        ta2 ta2Var = (ta2) this.K.e;
        k93 k93Var = ta2.H1;
        ta2Var.p0(this, z);
    }

    @Override // ay8
    public final void k(ay8 ay8Var) {
        ta2 ta2Var = (ta2) this.K.e;
        k93 k93Var = ta2.H1;
        ta2Var.q0(ay8Var);
    }

    @Override // ay8
    public final void l(g10 g10Var) {
        ((ta2) this.K.e).d.A0(g10Var, true);
    }

    @Override // ay8
    public final boolean m(ArrayList arrayList) {
        ta2 ta2Var = (ta2) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        g10 g10Var = this.d;
        g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < ta2Var.b0) {
            for (int length = ta2Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = ta2Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            ta2Var.c0[i] = (CharSequence) arrayList.remove(0);
            ta2Var.e0++;
            i++;
        }
        k93 k93Var = ta2.H1;
        ta2Var.C0();
        ta2Var.z0 = (ta2Var.I0 + i) - 1;
        ta2Var.O.setItemAnimator(ta2Var.P);
        ta2Var.N.f();
        return true;
    }
}
