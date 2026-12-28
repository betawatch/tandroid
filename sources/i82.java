// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i82 extends lq8 {
    public final /* synthetic */ int J;
    public final /* synthetic */ m82 K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i82(m82 m82Var, Context context, int i, wie wieVar, int i2) {
        super(context, i, null, wieVar);
        this.K = m82Var;
        this.J = i2;
    }

    @Override // lq8
    public final void h(p00 p00Var, ActionMode actionMode) {
        o82 o82Var = (o82) this.K.e;
        if (!o82Var.M && this.J == 11 && p00Var.isFocused() && p00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                yv1.M6(menu, ((yv1) o82Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // lq8
    public final void j(boolean z) {
        o82 o82Var = (o82) this.K.e;
        h63 h63Var = o82.H1;
        o82Var.q0(this, z);
    }

    @Override // lq8
    public final void k(lq8 lq8Var) {
        o82 o82Var = (o82) this.K.e;
        h63 h63Var = o82.H1;
        o82Var.r0(lq8Var);
    }

    @Override // lq8
    public final void l(p00 p00Var) {
        ((o82) this.K.e).d.A0(p00Var, true);
    }

    @Override // lq8
    public final boolean m(ArrayList arrayList) {
        o82 o82Var = (o82) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        p00 p00Var = this.d;
        p00Var.getText().replace(p00Var.getSelectionStart(), p00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < o82Var.b0) {
            for (int length = o82Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = o82Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            o82Var.c0[i] = (CharSequence) arrayList.remove(0);
            o82Var.e0++;
            i++;
        }
        h63 h63Var = o82.H1;
        o82Var.C0();
        o82Var.z0 = (o82Var.I0 + i) - 1;
        o82Var.O.setItemAnimator(o82Var.P);
        o82Var.N.f();
        return true;
    }
}
