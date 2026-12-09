// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sp8 extends aq8 {
    public final /* synthetic */ vp8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp8(vp8 vp8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = vp8Var;
    }

    @Override // aq8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // aq8
    public final void k(aq8 aq8Var) {
        this.G.d.p0(aq8Var);
    }

    @Override // aq8
    public final boolean m(ArrayList arrayList) {
        xp8 xp8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        a00 a00Var = this.d;
        a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < xp8Var.n) {
            for (int length = xp8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = xp8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            xp8Var.w[i] = (CharSequence) arrayList.remove(0);
            xp8Var.E++;
            i++;
        }
        xp8Var.v0();
        xp8Var.h0 = (xp8Var.o0 + i) - 1;
        xp8Var.b.f();
        return true;
    }

    @Override // aq8
    public final void h(a00 a00Var, ActionMode actionMode) {
    }
}
