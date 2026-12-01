// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class hm8 extends pm8 {
    public final /* synthetic */ km8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hm8(km8 km8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = km8Var;
    }

    @Override // pm8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // pm8
    public final void k(pm8 pm8Var) {
        this.G.d.p0(pm8Var);
    }

    @Override // pm8
    public final boolean m(ArrayList arrayList) {
        mm8 mm8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        bz bzVar = this.d;
        bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < mm8Var.n) {
            for (int length = mm8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = mm8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            mm8Var.w[i] = (CharSequence) arrayList.remove(0);
            mm8Var.E++;
            i++;
        }
        mm8Var.v0();
        mm8Var.h0 = (mm8Var.o0 + i) - 1;
        mm8Var.b.f();
        return true;
    }

    @Override // pm8
    public final void h(bz bzVar, ActionMode actionMode) {
    }
}
