// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ip8 extends qp8 {
    public final /* synthetic */ lp8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip8(lp8 lp8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = lp8Var;
    }

    @Override // qp8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // qp8
    public final void k(qp8 qp8Var) {
        this.G.d.q0(qp8Var);
    }

    @Override // qp8
    public final boolean m(ArrayList arrayList) {
        np8 np8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        zz zzVar = this.d;
        zzVar.getText().replace(zzVar.getSelectionStart(), zzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < np8Var.n) {
            for (int length = np8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = np8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            np8Var.w[i] = (CharSequence) arrayList.remove(0);
            np8Var.E++;
            i++;
        }
        np8Var.w0();
        np8Var.h0 = (np8Var.o0 + i) - 1;
        np8Var.b.f();
        return true;
    }

    @Override // qp8
    public final void h(zz zzVar, ActionMode actionMode) {
    }
}
