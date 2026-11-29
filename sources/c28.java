// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c28 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;

    public /* synthetic */ c28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                if (j38Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        qz2 qz2Var = new qz2(null, false);
                        qz2Var.r = new qo6(j38Var, view, (byte) 14);
                        j38Var.presentFragment(qz2Var);
                    }
                    break;
                }
                break;
            case 1:
                if (j38Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j38Var.getParentActivity());
                        String M0 = nd6.M0(2131747161, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{nd6.M0(2131747203, null), nd6.M0(2131747264, null)}, new r30(j38Var, b3));
                        alertDialog$Builder.j(nd6.M0(2131752538, null), null);
                        j38Var.showDialog(ieVar);
                    }
                    break;
                }
                break;
            case 2:
                if (j38Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        qz2 qz2Var2 = new qz2(null, false);
                        qz2Var2.r = new d28(j38Var, b2);
                        j38Var.presentFragment(qz2Var2);
                    }
                    break;
                }
                break;
            default:
                if (j38Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        qz2 qz2Var3 = new qz2(null, false);
                        qz2Var3.r = new d28(j38Var, b3);
                        j38Var.presentFragment(qz2Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
