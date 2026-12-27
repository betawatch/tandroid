// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nx8 extends vx8 {
    public final /* synthetic */ qx8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nx8(qx8 qx8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = qx8Var;
    }

    @Override // vx8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // vx8
    public final void k(vx8 vx8Var) {
        this.J.d.x0(vx8Var);
    }

    @Override // vx8
    public final boolean m(ArrayList arrayList) {
        sx8 sx8Var = this.J.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        e10 e10Var = this.d;
        e10Var.getText().replace(e10Var.getSelectionStart(), e10Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < sx8Var.n) {
            for (int length = sx8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = sx8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            sx8Var.w[i] = (CharSequence) arrayList.remove(0);
            sx8Var.H++;
            i++;
        }
        sx8Var.D0();
        sx8Var.k0 = (sx8Var.r0 + i) - 1;
        sx8Var.b.f();
        return true;
    }

    @Override // vx8
    public final void h(e10 e10Var, ActionMode actionMode) {
    }
}
