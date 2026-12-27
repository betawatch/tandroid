// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ed1 extends d01 {
    public final dd1 k1;
    public final /* synthetic */ ww5[] l1;
    public final /* synthetic */ hd1 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed1(Activity activity, ww5[] ww5VarArr, int i, hd1 hd1Var) {
        super(activity, false);
        this.l1 = ww5VarArr;
        this.m1 = hd1Var;
        ww5VarArr[0].setFragmentStack(new ArrayList());
        dd1 dd1Var = new dd1(this, i);
        this.k1 = dd1Var;
        dd1Var.H = true;
        ((ActionBarLayout) ww5VarArr[0]).b(-1, dd1Var);
        ((ActionBarLayout) ww5VarArr[0]).e0();
        ViewGroup view = ww5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        dd1Var.R = hd1Var;
        if (hd1Var.X() != null) {
            dd1Var.c.setText(hd1Var.X());
        }
        this.b = ww5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new n1(this, (byte) 10));
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        this.l1[0] = null;
        this.m1.onDismiss();
    }

    @Override // d01, android.app.Dialog
    public final void onBackPressed() {
        ww5[] ww5VarArr = this.l1;
        ww5 ww5Var = ww5VarArr[0];
        if (ww5Var == null || ww5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) ww5VarArr[0]).F();
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
