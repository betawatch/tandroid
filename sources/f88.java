// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f88 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o98 b;

    public /* synthetic */ f88(o98 o98Var, byte b) {
        this.a = b;
        this.b = o98Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        o98 o98Var = this.b;
        switch (b) {
            case 0:
                if (o98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var = new b13(null, false);
                        b13Var.r = new et6(o98Var, view, (byte) 16);
                        o98Var.presentFragment(b13Var);
                    }
                    break;
                }
                break;
            case 1:
                if (o98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(o98Var.getParentActivity());
                        String M0 = fi6.M0(2131747108, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{fi6.M0(2131747150, null), fi6.M0(2131747211, null)}, new y30(o98Var, b3));
                        alertDialog$Builder.j(fi6.M0(2131752564, null), null);
                        o98Var.showDialog(deVar);
                    }
                    break;
                }
                break;
            case 2:
                if (o98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var2 = new b13(null, false);
                        b13Var2.r = new g88(o98Var, b2);
                        o98Var.presentFragment(b13Var2);
                    }
                    break;
                }
                break;
            default:
                if (o98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var3 = new b13(null, false);
                        b13Var3.r = new g88(o98Var, b3);
                        o98Var.presentFragment(b13Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
