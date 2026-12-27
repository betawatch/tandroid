// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fd1 extends d01 {
    public final ed1 k1;
    public final /* synthetic */ yw5[] l1;
    public final /* synthetic */ id1 m1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd1(Activity activity, yw5[] yw5VarArr, int i, id1 id1Var) {
        super(activity, false);
        this.l1 = yw5VarArr;
        this.m1 = id1Var;
        yw5VarArr[0].setFragmentStack(new ArrayList());
        ed1 ed1Var = new ed1(this, i);
        this.k1 = ed1Var;
        ed1Var.H = true;
        ((ActionBarLayout) yw5VarArr[0]).b(-1, ed1Var);
        ((ActionBarLayout) yw5VarArr[0]).e0();
        ViewGroup view = yw5VarArr[0].getView();
        int i2 = this.v0;
        view.setPadding(i2, 0, i2, 0);
        ed1Var.R = id1Var;
        if (id1Var.Y() != null) {
            ed1Var.c.setText(id1Var.Y());
        }
        this.b = yw5VarArr[0].getView();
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
        yw5[] yw5VarArr = this.l1;
        yw5 yw5Var = yw5VarArr[0];
        if (yw5Var == null || yw5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) yw5VarArr[0]).F();
        }
    }

    @Override // d01
    public final boolean z() {
        return false;
    }
}
