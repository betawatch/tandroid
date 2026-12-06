// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nb1 extends qy0 {
    public final mb1 h1;
    public final /* synthetic */ fp5[] i1;
    public final /* synthetic */ qb1 j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb1(Activity activity, fp5[] fp5VarArr, int i, qb1 qb1Var) {
        super(activity, false);
        this.i1 = fp5VarArr;
        this.j1 = qb1Var;
        fp5VarArr[0].setFragmentStack(new ArrayList());
        mb1 mb1Var = new mb1(this, i);
        this.h1 = mb1Var;
        mb1Var.E = true;
        ((ActionBarLayout) fp5VarArr[0]).b(-1, mb1Var);
        ((ActionBarLayout) fp5VarArr[0]).e0();
        ViewGroup view = fp5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        mb1Var.O = qb1Var;
        if (qb1Var.c0() != null) {
            mb1Var.c.setText(qb1Var.c0());
        }
        this.b = fp5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new o1(this, (byte) 10));
    }

    @Override // qy0
    public final boolean A() {
        return false;
    }

    @Override // qy0, android.app.Dialog, android.content.DialogInterface, dh0
    public final void dismiss() {
        super.dismiss();
        this.i1[0] = null;
        this.j1.onDismiss();
    }

    @Override // qy0, android.app.Dialog
    public final void onBackPressed() {
        fp5[] fp5VarArr = this.i1;
        fp5 fp5Var = fp5VarArr[0];
        if (fp5Var == null || fp5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) fp5VarArr[0]).G();
        }
    }
}
