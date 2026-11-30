// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ja1 extends nx0 {
    public final ia1 l1;
    public final /* synthetic */ zm5[] m1;
    public final /* synthetic */ ma1 n1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(Activity activity, zm5[] zm5VarArr, int i, ma1 ma1Var) {
        super(activity, false);
        this.m1 = zm5VarArr;
        this.n1 = ma1Var;
        zm5VarArr[0].setFragmentStack(new ArrayList());
        ia1 ia1Var = new ia1(this, i);
        this.l1 = ia1Var;
        ia1Var.E = true;
        ((ActionBarLayout) zm5VarArr[0]).b(-1, ia1Var);
        ((ActionBarLayout) zm5VarArr[0]).e0();
        ViewGroup view = zm5VarArr[0].getView();
        int i2 = this.u0;
        view.setPadding(i2, 0, i2, 0);
        ia1Var.O = ma1Var;
        if (ma1Var.e0() != null) {
            ia1Var.c.setText(ma1Var.e0());
        }
        this.b = zm5VarArr[0].getView();
        this.w0 = false;
        setOnDismissListener(new o1(this, (byte) 10));
    }

    @Override // nx0
    public final boolean D() {
        return false;
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        this.m1[0] = null;
        this.n1.onDismiss();
    }

    @Override // nx0, android.app.Dialog
    public final void onBackPressed() {
        zm5[] zm5VarArr = this.m1;
        zm5 zm5Var = zm5VarArr[0];
        if (zm5Var == null || zm5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) zm5VarArr[0]).G();
        }
    }
}
