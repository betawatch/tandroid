// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sx8 extends ay8 {
    public final /* synthetic */ vx8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx8(vx8 vx8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = vx8Var;
    }

    @Override // ay8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // ay8
    public final void k(ay8 ay8Var) {
        this.J.d.x0(ay8Var);
    }

    @Override // ay8
    public final boolean m(ArrayList arrayList) {
        xx8 xx8Var = this.J.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        g10 g10Var = this.d;
        g10Var.getText().replace(g10Var.getSelectionStart(), g10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < xx8Var.n) {
            for (int length = xx8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = xx8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            xx8Var.w[i] = (CharSequence) arrayList.remove(0);
            xx8Var.H++;
            i++;
        }
        xx8Var.D0();
        xx8Var.k0 = (xx8Var.r0 + i) - 1;
        xx8Var.b.f();
        return true;
    }

    @Override // ay8
    public final void h(g10 g10Var, ActionMode actionMode) {
    }
}
