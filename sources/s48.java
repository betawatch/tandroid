// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s48 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a68 b;

    public /* synthetic */ s48(a68 a68Var, byte b) {
        this.a = b;
        this.b = a68Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        a68 a68Var = this.b;
        switch (b) {
            case 0:
                if (a68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var = new h03(null, false);
                        h03Var.r = new pq6(a68Var, view, (byte) 14);
                        a68Var.presentFragment(h03Var);
                    }
                    break;
                }
                break;
            case 1:
                if (a68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(a68Var.getParentActivity());
                        String M0 = of6.M0(2131747180, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{of6.M0(2131747222, null), of6.M0(2131747283, null)}, new o30(a68Var, b3));
                        alertDialog$Builder.j(of6.M0(2131752562, null), null);
                        a68Var.showDialog(pdVar);
                    }
                    break;
                }
                break;
            case 2:
                if (a68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var2 = new h03(null, false);
                        h03Var2.r = new t48(a68Var, b2);
                        a68Var.presentFragment(h03Var2);
                    }
                    break;
                }
                break;
            default:
                if (a68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var3 = new h03(null, false);
                        h03Var3.r = new t48(a68Var, b3);
                        a68Var.presentFragment(h03Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
