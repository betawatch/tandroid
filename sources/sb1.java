// default package

import android.app.Activity;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sb1 extends ry0 {
    public final rb1 h1;
    public final /* synthetic */ tr5[] i1;
    public final /* synthetic */ vb1 j1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb1(Activity activity, tr5[] tr5VarArr, int i, vb1 vb1Var) {
        super(activity, false);
        this.i1 = tr5VarArr;
        this.j1 = vb1Var;
        tr5VarArr[0].setFragmentStack(new ArrayList());
        rb1 rb1Var = new rb1(this, i);
        this.h1 = rb1Var;
        rb1Var.E = true;
        ((ActionBarLayout) tr5VarArr[0]).b(-1, rb1Var);
        ((ActionBarLayout) tr5VarArr[0]).d0();
        ViewGroup view = tr5VarArr[0].getView();
        int i2 = this.s0;
        view.setPadding(i2, 0, i2, 0);
        rb1Var.O = vb1Var;
        if (vb1Var.D0() != null) {
            rb1Var.c.setText(vb1Var.D0());
        }
        this.b = tr5VarArr[0].getView();
        this.u0 = false;
        setOnDismissListener(new o1(this, (byte) 10));
    }

    @Override // ry0
    public final boolean A() {
        return false;
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.i1[0] = null;
        this.j1.onDismiss();
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        tr5[] tr5VarArr = this.i1;
        tr5 tr5Var = tr5VarArr[0];
        if (tr5Var == null || tr5Var.getFragmentStack().size() <= 1) {
            super.onBackPressed();
        } else {
            ((ActionBarLayout) tr5VarArr[0]).F();
        }
    }
}
