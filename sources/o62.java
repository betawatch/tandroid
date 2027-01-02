// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o62 extends jk8 {
    public final /* synthetic */ int J;
    public final /* synthetic */ st K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o62(st stVar, Context context, int i, ave aveVar, int i2) {
        super(context, i, null, aveVar);
        this.K = stVar;
        this.J = i2;
    }

    @Override // jk8
    public final void h(k00 k00Var, ActionMode actionMode) {
        s62 s62Var = (s62) this.K.e;
        if (!s62Var.M && this.J == 11 && k00Var.isFocused() && k00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                ku1.M6(menu, ((ku1) s62Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // jk8
    public final void j(boolean z) {
        s62 s62Var = (s62) this.K.e;
        q33 q33Var = s62.H1;
        s62Var.q0(this, z);
    }

    @Override // jk8
    public final void k(jk8 jk8Var) {
        s62 s62Var = (s62) this.K.e;
        q33 q33Var = s62.H1;
        s62Var.r0(jk8Var);
    }

    @Override // jk8
    public final void l(k00 k00Var) {
        ((s62) this.K.e).d.A0(k00Var, true);
    }

    @Override // jk8
    public final boolean m(ArrayList arrayList) {
        s62 s62Var = (s62) this.K.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        k00 k00Var = this.d;
        k00Var.getText().replace(k00Var.getSelectionStart(), k00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < s62Var.b0) {
            for (int length = s62Var.c0.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = s62Var.c0;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            s62Var.c0[i] = (CharSequence) arrayList.remove(0);
            s62Var.e0++;
            i++;
        }
        q33 q33Var = s62.H1;
        s62Var.C0();
        s62Var.z0 = (s62Var.I0 + i) - 1;
        s62Var.O.setItemAnimator(s62Var.P);
        s62Var.N.f();
        return true;
    }
}
