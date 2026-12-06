// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lo8 extends to8 {
    public final /* synthetic */ oo8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo8(oo8 oo8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = oo8Var;
    }

    @Override // to8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // to8
    public final void k(to8 to8Var) {
        this.G.d.p0(to8Var);
    }

    @Override // to8
    public final boolean m(ArrayList arrayList) {
        qo8 qo8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        uz uzVar = this.d;
        uzVar.getText().replace(uzVar.getSelectionStart(), uzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < qo8Var.n) {
            for (int length = qo8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = qo8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            qo8Var.w[i] = (CharSequence) arrayList.remove(0);
            qo8Var.E++;
            i++;
        }
        qo8Var.v0();
        qo8Var.h0 = (qo8Var.o0 + i) - 1;
        qo8Var.b.f();
        return true;
    }

    @Override // to8
    public final void h(uz uzVar, ActionMode actionMode) {
    }
}
