// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ib1 extends ly0 {
    public final hb1 h1;
    public final /* synthetic */ zo5[] i1;
    public final /* synthetic */ lb1 j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib1(Activity activity, zo5[] zo5VarArr, int i, lb1 lb1Var) {
        super(activity, false);
        this.i1 = zo5VarArr;
        this.j1 = lb1Var;
        zo5VarArr[0].setFragmentStack(new ArrayList());
        hb1 hb1Var = new hb1(this, i);
        this.h1 = hb1Var;
        hb1Var.E = true;
        ((ActionBarLayout) zo5VarArr[0]).b(-1, hb1Var);
        ((ActionBarLayout) zo5VarArr[0]).e0();
        ViewGroup view = zo5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        hb1Var.O = lb1Var;
        if (lb1Var.V() != null) {
            hb1Var.c.setText(lb1Var.V());
        }
        this.b = zo5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new o1(this, (byte) 10));
    }

    @Override // ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        this.i1[0] = null;
        this.j1.onDismiss();
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        zo5[] zo5VarArr = this.i1;
        zo5 zo5Var = zo5VarArr[0];
        if (zo5Var == null || zo5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) zo5VarArr[0]).G();
        }
    }

    @Override // ly0
    public final boolean z() {
        return false;
    }
}
