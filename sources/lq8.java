// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lq8 extends tq8 {
    public final /* synthetic */ oq8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq8(oq8 oq8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = oq8Var;
    }

    @Override // tq8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // tq8
    public final void k(tq8 tq8Var) {
        this.G.d.q0(tq8Var);
    }

    @Override // tq8
    public final boolean m(ArrayList arrayList) {
        qq8 qq8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        a00 a00Var = this.d;
        a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < qq8Var.n) {
            for (int length = qq8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = qq8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            qq8Var.w[i] = (CharSequence) arrayList.remove(0);
            qq8Var.E++;
            i++;
        }
        qq8Var.w0();
        qq8Var.h0 = (qq8Var.o0 + i) - 1;
        qq8Var.b.f();
        return true;
    }

    @Override // tq8
    public final void h(a00 a00Var, ActionMode actionMode) {
    }
}
