// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mq8 extends uq8 {
    public final /* synthetic */ pq8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq8(pq8 pq8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = pq8Var;
    }

    @Override // uq8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // uq8
    public final void k(uq8 uq8Var) {
        this.G.d.q0(uq8Var);
    }

    @Override // uq8
    public final boolean m(ArrayList arrayList) {
        rq8 rq8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        a00 a00Var = this.d;
        a00Var.getText().replace(a00Var.getSelectionStart(), a00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < rq8Var.n) {
            for (int length = rq8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = rq8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            rq8Var.w[i] = (CharSequence) arrayList.remove(0);
            rq8Var.E++;
            i++;
        }
        rq8Var.w0();
        rq8Var.h0 = (rq8Var.o0 + i) - 1;
        rq8Var.b.f();
        return true;
    }

    @Override // uq8
    public final void h(a00 a00Var, ActionMode actionMode) {
    }
}
