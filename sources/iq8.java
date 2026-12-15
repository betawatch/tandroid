// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class iq8 extends qq8 {
    public final /* synthetic */ lq8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq8(lq8 lq8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = lq8Var;
    }

    @Override // qq8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // qq8
    public final void k(qq8 qq8Var) {
        this.G.d.q0(qq8Var);
    }

    @Override // qq8
    public final boolean m(ArrayList arrayList) {
        nq8 nq8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        a00 a00Var = this.d;
        a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < nq8Var.n) {
            for (int length = nq8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = nq8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            nq8Var.w[i] = (CharSequence) arrayList.remove(0);
            nq8Var.E++;
            i++;
        }
        nq8Var.w0();
        nq8Var.h0 = (nq8Var.o0 + i) - 1;
        nq8Var.b.f();
        return true;
    }

    @Override // qq8
    public final void h(a00 a00Var, ActionMode actionMode) {
    }
}
