// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class mc1 extends jz0 {
    public final lc1 k1;
    public final /* synthetic */ aw5[] l1;
    public final /* synthetic */ pc1 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc1(Activity activity, aw5[] aw5VarArr, int i, pc1 pc1Var) {
        super(activity, false);
        this.l1 = aw5VarArr;
        this.m1 = pc1Var;
        aw5VarArr[0].setFragmentStack(new ArrayList());
        lc1 lc1Var = new lc1(this, i);
        this.k1 = lc1Var;
        lc1Var.H = true;
        ((ActionBarLayout) aw5VarArr[0]).b(-1, lc1Var);
        ((ActionBarLayout) aw5VarArr[0]).d0();
        ViewGroup view = aw5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        lc1Var.R = pc1Var;
        if (pc1Var.O0() != null) {
            lc1Var.c.setText(pc1Var.O0());
        }
        this.b = aw5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new n1(this, (byte) 10));
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        this.l1[0] = null;
        this.m1.onDismiss();
    }

    @Override // jz0, android.app.Dialog
    public final void onBackPressed() {
        aw5[] aw5VarArr = this.l1;
        aw5 aw5Var = aw5VarArr[0];
        if (aw5Var == null || aw5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) aw5VarArr[0]).E();
        }
    }

    @Override // jz0
    public final boolean z() {
        return false;
    }
}
