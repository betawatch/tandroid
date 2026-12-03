// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hb1 extends ky0 {
    public final gb1 h1;
    public final /* synthetic */ qo5[] i1;
    public final /* synthetic */ kb1 j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb1(Activity activity, qo5[] qo5VarArr, int i, kb1 kb1Var) {
        super(activity, false);
        this.i1 = qo5VarArr;
        this.j1 = kb1Var;
        qo5VarArr[0].setFragmentStack(new ArrayList());
        gb1 gb1Var = new gb1(this, i);
        this.h1 = gb1Var;
        gb1Var.E = true;
        ((ActionBarLayout) qo5VarArr[0]).b(-1, gb1Var);
        ((ActionBarLayout) qo5VarArr[0]).e0();
        ViewGroup view = qo5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        gb1Var.O = kb1Var;
        if (kb1Var.V() != null) {
            gb1Var.c.setText(kb1Var.V());
        }
        this.b = qo5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new o1(this, (byte) 10));
    }

    @Override // ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        this.i1[0] = null;
        this.j1.onDismiss();
    }

    @Override // ky0, android.app.Dialog
    public final void onBackPressed() {
        qo5[] qo5VarArr = this.i1;
        qo5 qo5Var = qo5VarArr[0];
        if (qo5Var == null || qo5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) qo5VarArr[0]).G();
        }
    }

    @Override // ky0
    public final boolean z() {
        return false;
    }
}
