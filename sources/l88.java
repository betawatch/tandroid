// default package

import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l88 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u98 b;

    public /* synthetic */ l88(u98 u98Var, byte b) {
        this.a = b;
        this.b = u98Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        u98 u98Var = this.b;
        switch (b) {
            case 0:
                if (u98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var = new b13(null, false);
                        b13Var.r = new jt6(u98Var, view, (byte) 16);
                        u98Var.presentFragment(b13Var);
                    }
                    break;
                }
                break;
            case 1:
                if (u98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                        String M0 = ki6.M0(2131747108, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        alertDialog$Builder.e(new CharSequence[]{ki6.M0(2131747150, null), ki6.M0(2131747211, null)}, new y30(u98Var, b3));
                        alertDialog$Builder.j(ki6.M0(2131752564, null), null);
                        u98Var.showDialog(deVar);
                    }
                    break;
                }
                break;
            case 2:
                if (u98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var2 = new b13(null, false);
                        b13Var2.r = new m88(u98Var, b2);
                        u98Var.presentFragment(b13Var2);
                    }
                    break;
                }
                break;
            default:
                if (u98Var.getParentActivity() != null) {
                    if (motionEvent.getAction() == 1) {
                        b13 b13Var3 = new b13(null, false);
                        b13Var3.r = new m88(u98Var, b3);
                        u98Var.presentFragment(b13Var3);
                    }
                    break;
                }
                break;
        }
        return true;
    }
}
