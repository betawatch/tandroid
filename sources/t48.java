// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t48 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;

    public /* synthetic */ t48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                if (b68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var = new h03(null, false);
                        h03Var.r = new qq6(b68Var, view, (byte) 14);
                        b68Var.presentFragment(h03Var);
                    }
                    break;
                }
                break;
            case 1:
                if (b68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(b68Var.getParentActivity());
                        String M0 = pf6.M0(2131747180, null);
                        pd pdVar = alertDialog$Builder.a;
                        pdVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{pf6.M0(2131747222, null), pf6.M0(2131747283, null)}, new o30(b68Var, b3));
                        alertDialog$Builder.j(pf6.M0(2131752562, null), null);
                        b68Var.showDialog(pdVar);
                    }
                    break;
                }
                break;
            case 2:
                if (b68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var2 = new h03(null, false);
                        h03Var2.r = new u48(b68Var, b2);
                        b68Var.presentFragment(h03Var2);
                    }
                    break;
                }
                break;
            default:
                if (b68Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        h03 h03Var3 = new h03(null, false);
                        h03Var3.r = new u48(b68Var, b3);
                        b68Var.presentFragment(h03Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
