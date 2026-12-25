// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jd1 extends h01 {
    public final id1 k1;
    public final /* synthetic */ dx5[] l1;
    public final /* synthetic */ md1 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd1(Activity activity, dx5[] dx5VarArr, int i, md1 md1Var) {
        super(activity, false);
        this.l1 = dx5VarArr;
        this.m1 = md1Var;
        dx5VarArr[0].setFragmentStack(new ArrayList());
        id1 id1Var = new id1(this, i);
        this.k1 = id1Var;
        id1Var.H = true;
        ((ActionBarLayout) dx5VarArr[0]).b(-1, id1Var);
        ((ActionBarLayout) dx5VarArr[0]).e0();
        ViewGroup view = dx5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        id1Var.R = md1Var;
        if (md1Var.v0() != null) {
            id1Var.c.setText(md1Var.v0());
        }
        this.b = dx5VarArr[0].getView();
        this.x0 = false;
        setOnDismissListener(new n1(this, (byte) 10));
    }

    @Override // h01
    public final boolean A() {
        return false;
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.l1[0] = null;
        this.m1.onDismiss();
    }

    @Override // h01, android.app.Dialog
    public final void onBackPressed() {
        dx5[] dx5VarArr = this.l1;
        dx5 dx5Var = dx5VarArr[0];
        if (dx5Var == null || dx5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) dx5VarArr[0]).F();
        }
    }
}
