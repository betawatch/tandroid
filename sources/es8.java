// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class es8 extends ms8 {
    public final /* synthetic */ hs8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es8(hs8 hs8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = hs8Var;
    }

    @Override // ms8
    public final void j(boolean z) {
        this.G.d.p0(this, z);
    }

    @Override // ms8
    public final void k(ms8 ms8Var) {
        this.G.d.q0(ms8Var);
    }

    @Override // ms8
    public final boolean m(ArrayList arrayList) {
        js8 js8Var = this.G.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        b00 b00Var = this.d;
        b00Var.getText().replace(b00Var.getSelectionStart(), b00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < js8Var.n) {
            for (int length = js8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = js8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            js8Var.w[i] = (CharSequence) arrayList.remove(0);
            js8Var.E++;
            i++;
        }
        js8Var.w0();
        js8Var.h0 = (js8Var.o0 + i) - 1;
        js8Var.b.f();
        return true;
    }

    @Override // ms8
    public final void h(b00 b00Var, ActionMode actionMode) {
    }
}
