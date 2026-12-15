// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i88 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r98 b;

    public /* synthetic */ i88(r98 r98Var, byte b) {
        this.a = b;
        this.b = r98Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        r98 r98Var = this.b;
        switch (b) {
            case 0:
                if (r98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var = new b13(null, false);
                        b13Var.r = new gt6(r98Var, view, (byte) 16);
                        r98Var.presentFragment(b13Var);
                    }
                    break;
                }
                break;
            case 1:
                if (r98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(r98Var.getParentActivity());
                        String M0 = hi6.M0(2131747108, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{hi6.M0(2131747150, null), hi6.M0(2131747211, null)}, new y30(r98Var, b3));
                        alertDialog$Builder.j(hi6.M0(2131752564, null), null);
                        r98Var.showDialog(deVar);
                    }
                    break;
                }
                break;
            case 2:
                if (r98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var2 = new b13(null, false);
                        b13Var2.r = new j88(r98Var, b2);
                        r98Var.presentFragment(b13Var2);
                    }
                    break;
                }
                break;
            default:
                if (r98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var3 = new b13(null, false);
                        b13Var3.r = new j88(r98Var, b3);
                        r98Var.presentFragment(b13Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
