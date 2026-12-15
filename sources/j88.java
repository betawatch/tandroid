// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j88 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s98 b;

    public /* synthetic */ j88(s98 s98Var, byte b) {
        this.a = b;
        this.b = s98Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        s98 s98Var = this.b;
        switch (b) {
            case 0:
                if (s98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var = new b13(null, false);
                        b13Var.r = new ht6(s98Var, view, (byte) 16);
                        s98Var.presentFragment(b13Var);
                    }
                    break;
                }
                break;
            case 1:
                if (s98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(s98Var.getParentActivity());
                        String M0 = ii6.M0(2131747108, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{ii6.M0(2131747150, null), ii6.M0(2131747211, null)}, new y30(s98Var, b3));
                        alertDialog$Builder.j(ii6.M0(2131752564, null), null);
                        s98Var.showDialog(deVar);
                    }
                    break;
                }
                break;
            case 2:
                if (s98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var2 = new b13(null, false);
                        b13Var2.r = new k88(s98Var, b2);
                        s98Var.presentFragment(b13Var2);
                    }
                    break;
                }
                break;
            default:
                if (s98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var3 = new b13(null, false);
                        b13Var3.r = new k88(s98Var, b3);
                        s98Var.presentFragment(b13Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
