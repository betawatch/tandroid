// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ld1 extends i01 {
    public final kd1 k1;
    public final /* synthetic */ hx5[] l1;
    public final /* synthetic */ od1 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld1(Activity activity, hx5[] hx5VarArr, int i, od1 od1Var) {
        super(activity, false);
        this.l1 = hx5VarArr;
        this.m1 = od1Var;
        hx5VarArr[0].setFragmentStack(new ArrayList());
        kd1 kd1Var = new kd1(this, i);
        this.k1 = kd1Var;
        kd1Var.H = true;
        ((ActionBarLayout) hx5VarArr[0]).b(-1, kd1Var);
        ((ActionBarLayout) hx5VarArr[0]).e0();
        ViewGroup view = hx5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        kd1Var.R = od1Var;
        if (od1Var.w0() != null) {
            kd1Var.c.setText(od1Var.w0());
        }
        this.b = hx5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new n1(this, (byte) 10));
    }

    @Override // i01
    public final boolean A() {
        return false;
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.l1[0] = null;
        this.m1.onDismiss();
    }

    @Override // i01, android.app.Dialog
    public final void onBackPressed() {
        hx5[] hx5VarArr = this.l1;
        hx5 hx5Var = hx5VarArr[0];
        if (hx5Var == null || hx5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) hx5VarArr[0]).F();
        }
    }
}
