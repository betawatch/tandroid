// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cl8 extends kl8 {
    public final /* synthetic */ fl8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cl8(fl8 fl8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = fl8Var;
    }

    @Override // kl8
    public final void j(boolean z) {
        this.G.d.n0(this, z);
    }

    @Override // kl8
    public final void k(kl8 kl8Var) {
        this.G.d.o0(kl8Var);
    }

    @Override // kl8
    public final boolean m(ArrayList arrayList) {
        hl8 hl8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        py pyVar = this.d;
        pyVar.getText().replace(pyVar.getSelectionStart(), pyVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < hl8Var.n) {
            for (int length = hl8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = hl8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            hl8Var.w[i] = (CharSequence) arrayList.remove(0);
            hl8Var.E++;
            i++;
        }
        hl8Var.u0();
        hl8Var.h0 = (hl8Var.o0 + i) - 1;
        hl8Var.b.f();
        return true;
    }

    @Override // kl8
    public final void h(py pyVar, ActionMode actionMode) {
    }
}
